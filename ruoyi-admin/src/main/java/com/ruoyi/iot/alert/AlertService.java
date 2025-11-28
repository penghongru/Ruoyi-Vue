package com.ruoyi.iot.alert;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.domain.BsDeviceAlarm;
import com.ruoyi.business.device.domain.BsDeviceAlert;
import com.ruoyi.business.device.domain.BsProductProperty;
import com.ruoyi.business.device.service.IBsDeviceAlertService;
import com.ruoyi.business.device.service.IBsDeviceService;
import com.ruoyi.business.device.service.IBsProductPropertyService;
import com.ruoyi.business.after.service.IBsFaultBillService;
import com.ruoyi.business.after.domain.BsFaultBill;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/**
 * 告警服务
 * 负责检查和处理设备告警
 */
@Component
public class AlertService {
    private static final Logger LOGGER = LoggerFactory.getLogger(AlertService.class);

    /**
     * 告警追踪日志前缀，用于日志过滤
     * 使用方式：在日志系统中搜索 "[ALERT-TRACE]" 可以过滤出所有告警相关日志
     */
    private static final String TRACE_PREFIX = "[ALERT-TRACE]";

    @Resource
    private IBsDeviceAlertService deviceAlertService;

    @Resource
    private IBsFaultBillService faultBillService;

    @Resource
    private IBsDeviceService deviceService;

    @Resource
    private IBsProductPropertyService productPropertyService;

    // 告警任务队列（增加容量到10000）
    private final BlockingQueue<AlertTask> alertQueue = new LinkedBlockingQueue<>(10000);

    // 告警丢失计数器
    private final AtomicLong alertLossCount = new AtomicLong(0);

    // 上次记录告警丢失日志的时间
    private volatile long lastAlertLossLogTime = 0;

    // 故障状态缓存，用于跟踪设备属性的故障状态
    private final Cache<String, FaultStatus> faultStatusCache = CacheBuilder.newBuilder()
            .expireAfterWrite(24, TimeUnit.HOURS) // 24小时过期
            .maximumSize(50000)
            .build();

    // 故障状态常量
    private static final String FAULT_STATUS_ACTIVE = "进行中";
    private static final String FAULT_STATUS_RESOLVED = "已解决";
    
    /**
     * 初始化告警处理线程
     */
    @PostConstruct
    public void init() {
        // 1. 恢复故障状态缓存
        recoverFaultStatusCache();

        // 2. 启动告警处理线程
        Thread alertProcessor = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    // 批量处理告警，最多100个一批
                    List<AlertTask> batchAlerts = new ArrayList<>(100);
                    AlertTask task = alertQueue.take();
                    batchAlerts.add(task);

                    // 尝试一次性获取更多告警任务组成批量
                    alertQueue.drainTo(batchAlerts, 99);

                    // 处理批量告警
                    for (AlertTask alertTask : batchAlerts) {
                        processAlert(alertTask);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    LOGGER.warn("告警处理线程被中断");
                } catch (Exception e) {
                    LOGGER.error("处理告警任务异常", e);
                }
            }
        });
        alertProcessor.setName("alert-processor");
        alertProcessor.setDaemon(true);
        alertProcessor.start();

        LOGGER.info("告警处理线程已启动");
    }

    /**
     * 恢复故障状态缓存
     * 服务启动时从数据库加载进行中的故障单，重建故障状态缓存
     */
    private void recoverFaultStatusCache() {
        try {
            LOGGER.info("开始恢复故障状态缓存...");

            // 查询所有进行中的故障单
            BsFaultBill queryParam = new BsFaultBill();
            queryParam.setStatus(FAULT_STATUS_ACTIVE);
            List<BsFaultBill> activeFaultBills = faultBillService.selectBsFaultBillList(queryParam);

            if (activeFaultBills == null || activeFaultBills.isEmpty()) {
                LOGGER.info("没有进行中的故障单，无需恢复缓存");
                return;
            }

            // 重建故障状态缓存
            int recoveredCount = 0;
            for (BsFaultBill faultBill : activeFaultBills) {
                try {
                    // 从故障单中提取设备ID和属性ID
                    if (faultBill.getDeviceId() == null || faultBill.getPropertyId() == null) {
                        // 历史数据可能不完整，使用 DEBUG 级别静默处理
                        LOGGER.debug("故障单[{}]缺少设备ID或属性ID，跳过缓存恢复", faultBill.getId());
                        continue;
                    }

                    // 构建缓存键（格式：deviceId:propertyId）
                    String cacheKey = FaultStatus.getCacheKey(faultBill.getDeviceId(), faultBill.getPropertyId());

                    // 创建故障状态对象
                    FaultStatus faultStatus = new FaultStatus(
                        faultBill.getDeviceId(),
                        faultBill.getDeviceName(),
                        faultBill.getPropertyId(),
                        null, // propertyCode - 故障单中没有这个字段
                        faultBill.getPropertyName()
                    );

                    // 设置故障状态
                    faultStatus.setFaultBillId(faultBill.getId());
                    faultStatus.setStartTime(faultBill.getStartTime());
                    faultStatus.setInFault(true);

                    // 放入缓存
                    faultStatusCache.put(cacheKey, faultStatus);
                    recoveredCount++;

                    LOGGER.debug("恢复故障状态缓存: 设备ID={}, 属性ID={}, 故障单ID={}, 开始时间={}",
                        faultBill.getDeviceId(), faultBill.getPropertyId(), faultBill.getId(), faultBill.getStartTime());

                } catch (Exception e) {
                    LOGGER.error("恢复故障单[{}]的缓存失败", faultBill.getId(), e);
                }
            }

            LOGGER.info("故障状态缓存恢复完成，共恢复{}个进行中的故障单", recoveredCount);

        } catch (Exception e) {
            LOGGER.error("恢复故障状态缓存失败", e);
        }
    }

    /**
     * 生成告警追踪ID
     * 格式: ALT-{时间戳后8位}-{UUID前8位}
     * 例如: ALT-12345678-a1b2c3d4
     */
    private String generateTraceId() {
        String timestamp = String.valueOf(System.currentTimeMillis() % 100000000);
        String uuid = UUID.randomUUID().toString().replace("-", "").substring(0, 8);
        return "ALT-" + timestamp + "-" + uuid;
    }

    /**
     * 添加告警任务
     *
     * @param device 设备
     * @param property 属性
     * @param value 值
     */
    public void addAlertTask(BsDevice device, BsProductProperty property, String value) {
        // 生成唯一追踪ID，用于追踪整个告警处理流程
        String traceId = generateTraceId();

        if (property == null) {
            LOGGER.info("{} [{}] 告警检查跳过: 属性为空, 设备=[{}(ID:{})]",
                TRACE_PREFIX, traceId,
                device != null ? device.getName() : "null",
                device != null ? device.getId() : "null");
            return;
        }

        LOGGER.info("{} [{}] ========== 告警检查开始 ==========", TRACE_PREFIX, traceId);
        LOGGER.info("{} [{}] 设备信息: 名称=[{}], ID=[{}], 编号=[{}]",
            TRACE_PREFIX, traceId, device.getName(), device.getId(), device.getCode());
        LOGGER.info("{} [{}] 属性信息: 名称=[{}], ID=[{}], 编号=[{}], 当前值=[{}]",
            TRACE_PREFIX, traceId, property.getName(), property.getId(), property.getCode(), value);
        LOGGER.info("{} [{}] 告警配置: isAlarm=[{}], allowCustomerAlarm=[{}], alarm1=[{}], alarm2=[{}], alarm3=[{}]",
            TRACE_PREFIX, traceId, property.getIsAlarm(), property.getAllowCustomerAlarm(),
            property.getAlarm1(), property.getAlarm2(), property.getAlarm3());

        // 优先检查设备告警配置的is_alarm字段（优先级高于产品属性的isAlarm）
        if ("1".equals(property.getAllowCustomerAlarm()) && device.getBsDeviceAlarmList() != null) {
            LOGGER.info("{} [{}] 允许客户自定义告警, 设备告警配置数量=[{}]",
                TRACE_PREFIX, traceId, device.getBsDeviceAlarmList().size());

            Optional<BsDeviceAlarm> deviceAlarm = StreamUtil.of(device.getBsDeviceAlarmList())
                    .filter(alarm -> alarm.getProductPropertyId().equals(property.getId()))
                    .findFirst();
            if (deviceAlarm.isPresent()) {
                BsDeviceAlarm alarm = deviceAlarm.get();
                LOGGER.info("{} [{}] 找到设备级告警配置: isAlarm=[{}], alarm1=[{}], alarm2=[{}], alarm3=[{}]",
                    TRACE_PREFIX, traceId, alarm.getIsAlarm(), alarm.getAlarm1(), alarm.getAlarm2(), alarm.getAlarm3());

                if ("0".equals(alarm.getIsAlarm())) {
                    LOGGER.info("{} [{}] 告警检查结束: 设备级告警配置已关闭(isAlarm=0), 跳过告警", TRACE_PREFIX, traceId);
                    return;
                }
                LOGGER.info("{} [{}] 设备级告警配置已开启, 继续处理", TRACE_PREFIX, traceId);
            } else {
                LOGGER.info("{} [{}] 未找到设备级告警配置, 使用产品级配置", TRACE_PREFIX, traceId);
                if ("0".equals(property.getIsAlarm())) {
                    LOGGER.info("{} [{}] 告警检查结束: 产品级告警已关闭(isAlarm=0), 跳过告警", TRACE_PREFIX, traceId);
                    return;
                }
            }
        } else {
            LOGGER.info("{} [{}] 不允许客户自定义告警或设备告警列表为空, 使用产品级配置", TRACE_PREFIX, traceId);
            if ("0".equals(property.getIsAlarm())) {
                LOGGER.info("{} [{}] 告警检查结束: 产品级告警已关闭(isAlarm=0), 跳过告警", TRACE_PREFIX, traceId);
                return;
            }
        }

        AlertTask task = new AlertTask();
        task.setDevice(device);
        task.setProperty(property);
        task.setValue(value);
        task.setTraceId(traceId);  // 设置追踪ID

        // 设置优先级，可以根据告警级别或设备重要性设置
        int priority = 3; // 默认优先级
        if (StringUtils.isNotEmpty(property.getAlarm3())) {
            priority = 1; // 高优先级
        } else if (StringUtils.isNotEmpty(property.getAlarm2())) {
            priority = 2; // 中优先级
        }
        task.setPriority(priority);

        LOGGER.info("{} [{}] 创建告警任务: 优先级=[{}], 队列当前大小=[{}]",
            TRACE_PREFIX, traceId, priority, alertQueue.size());

        boolean offered = alertQueue.offer(task);
        if (offered) {
            LOGGER.info("{} [{}] 告警任务已加入队列, 等待处理", TRACE_PREFIX, traceId);
        } else {
            // 告警队列已满，记录丢失统计
            long lossCount = alertLossCount.incrementAndGet();
            LOGGER.error("{} [{}] 告警任务加入队列失败! 队列已满, 容量=[{}], 累计丢失=[{}]",
                TRACE_PREFIX, traceId, alertQueue.size(), lossCount);

            // 每分钟最多记录一次告警丢失日志，避免日志刷屏
            long currentTime = System.currentTimeMillis();
            if (currentTime - lastAlertLossLogTime > 60000) {
                LOGGER.error("告警队列已满(容量: {})，告警任务丢失！设备: {}, 属性: {}, 值: {}, 累计丢失: {}",
                    alertQueue.size(), device.getName(), property.getName(), value, lossCount);
                lastAlertLossLogTime = currentTime;
            }
        }
    }

    /**
     * 获取告警队列状态信息
     *
     * @return 队列状态信息
     */
    public String getAlertQueueStatus() {
        return String.format("队列大小: %d, 队列容量: 10000, 累计丢失: %d",
            alertQueue.size(), alertLossCount.get());
    }
    
    /**
     * 处理告警任务
     *
     * @param task 告警任务
     */
    private void processAlert(AlertTask task) {
        String traceId = task.getTraceId();
        if (traceId == null) {
            traceId = generateTraceId(); // 兼容旧任务
        }

        try {
            // 从任务中获取基本信息（用于日志和缓存键）
            BsDevice taskDevice = task.getDevice();
            BsProductProperty taskProperty = task.getProperty();
            String value = task.getValue();

            Long deviceId = taskDevice.getId();
            Long propertyId = taskProperty.getId();

            LOGGER.info("{} [{}] ========== 开始处理告警任务 ==========", TRACE_PREFIX, traceId);
            LOGGER.info("{} [{}] 设备=[{}(ID:{})], 属性=[{}(ID:{})], 值=[{}]",
                TRACE_PREFIX, traceId, taskDevice.getName(), deviceId,
                taskProperty.getName(), propertyId, value);

            String cacheKey = deviceId + "_" + propertyId;
            LOGGER.info("{} [{}] 缓存键=[{}]", TRACE_PREFIX, traceId, cacheKey);

            // ========== 重要：从数据库重新获取最新的告警配置 ==========
            // 这样可以确保使用用户最新修改的配置，而不是缓存中的旧配置
            LOGGER.info("{} [{}] 从数据库重新获取最新告警配置...", TRACE_PREFIX, traceId);

            // 重新获取产品属性（包含最新的告警规则）
            BsProductProperty property = productPropertyService.selectBsProductPropertyById(propertyId);
            if (property == null) {
                LOGGER.warn("{} [{}] 产品属性不存在(ID={}), 跳过告警检查", TRACE_PREFIX, traceId, propertyId);
                return;
            }

            // 重新获取设备信息（包含最新的设备级告警配置）
            BsDevice device = deviceService.selectBsDeviceById(deviceId);
            if (device == null) {
                LOGGER.warn("{} [{}] 设备不存在(ID={}), 跳过告警检查", TRACE_PREFIX, traceId, deviceId);
                return;
            }

            LOGGER.info("{} [{}] 已获取最新配置: 产品属性isAlarm=[{}], allowCustomerAlarm=[{}]",
                TRACE_PREFIX, traceId, property.getIsAlarm(), property.getAllowCustomerAlarm());

            // 获取告警配置（使用最新的产品属性）
            String alarm1 = property.getAlarm1();
            String alarm2 = property.getAlarm2();
            String alarm3 = property.getAlarm3();

            LOGGER.info("{} [{}] 产品级告警规则(最新): alarm1=[{}], alarm2=[{}], alarm3=[{}]",
                TRACE_PREFIX, traceId, alarm1, alarm2, alarm3);

            // 如果允许客户自定义告警，则尝试使用设备级配置（使用最新的设备信息）
            if ("1".equals(property.getAllowCustomerAlarm())) {
                LOGGER.info("{} [{}] 允许客户自定义告警, 查找设备级配置...", TRACE_PREFIX, traceId);

                Optional<BsDeviceAlarm> deviceAlarm = StreamUtil.of(device.getBsDeviceAlarmList())
                        .filter(alarm -> alarm.getProductPropertyId().equals(propertyId))
                        .filter(alarm -> "1".equals(alarm.getIsAlarm()))  // 只使用启用的设备告警配置
                        .findFirst();

                if (deviceAlarm.isPresent()) {
                    BsDeviceAlarm alarm = deviceAlarm.get();
                    LOGGER.info("{} [{}] 找到已启用的设备级告警配置(最新): alarm1=[{}], alarm2=[{}], alarm3=[{}]",
                        TRACE_PREFIX, traceId, alarm.getAlarm1(), alarm.getAlarm2(), alarm.getAlarm3());

                    // 只有当设备告警规则不为空时才覆盖产品级配置
                    if (StringUtils.isNotEmpty(alarm.getAlarm1()) ||
                        StringUtils.isNotEmpty(alarm.getAlarm2()) ||
                        StringUtils.isNotEmpty(alarm.getAlarm3())) {
                        alarm1 = alarm.getAlarm1();
                        alarm2 = alarm.getAlarm2();
                        alarm3 = alarm.getAlarm3();
                        LOGGER.info("{} [{}] 使用设备级告警配置覆盖产品级配置", TRACE_PREFIX, traceId);
                    } else {
                        LOGGER.info("{} [{}] 设备级告警规则全部为空, 继续使用产品级配置", TRACE_PREFIX, traceId);
                    }
                } else {
                    LOGGER.info("{} [{}] 未找到已启用的设备级告警配置, 使用产品级配置", TRACE_PREFIX, traceId);
                }
            } else {
                LOGGER.info("{} [{}] 不允许客户自定义告警(allowCustomerAlarm!=1), 使用产品级配置", TRACE_PREFIX, traceId);
            }

            LOGGER.info("{} [{}] 最终使用的告警规则: alarm1=[{}], alarm2=[{}], alarm3=[{}]",
                TRACE_PREFIX, traceId, alarm1, alarm2, alarm3);

            // 检查是否触发告警
            String triggeredAlarm = null;
            String alertLevel = null;

            // 按告警级别从高到低检查
            LOGGER.info("{} [{}] 开始检查告警条件 (从高到低: alarm3 -> alarm2 -> alarm1)...", TRACE_PREFIX, traceId);

            if (StringUtils.isNotEmpty(alarm3)) {
                boolean triggered = checkAlarmCondition(alarm3, value, traceId);
                LOGGER.info("{} [{}] 检查alarm3: 规则=[{}], 值=[{}], 结果=[{}]",
                    TRACE_PREFIX, traceId, alarm3, value, triggered ? "触发" : "未触发");
                if (triggered) {
                    triggeredAlarm = alarm3;
                    alertLevel = "3";
                }
            } else {
                LOGGER.info("{} [{}] alarm3为空, 跳过", TRACE_PREFIX, traceId);
            }

            if (triggeredAlarm == null && StringUtils.isNotEmpty(alarm2)) {
                boolean triggered = checkAlarmCondition(alarm2, value, traceId);
                LOGGER.info("{} [{}] 检查alarm2: 规则=[{}], 值=[{}], 结果=[{}]",
                    TRACE_PREFIX, traceId, alarm2, value, triggered ? "触发" : "未触发");
                if (triggered) {
                    triggeredAlarm = alarm2;
                    alertLevel = "2";
                }
            } else if (triggeredAlarm == null) {
                LOGGER.info("{} [{}] alarm2为空, 跳过", TRACE_PREFIX, traceId);
            }

            if (triggeredAlarm == null && StringUtils.isNotEmpty(alarm1)) {
                boolean triggered = checkAlarmCondition(alarm1, value, traceId);
                LOGGER.info("{} [{}] 检查alarm1: 规则=[{}], 值=[{}], 结果=[{}]",
                    TRACE_PREFIX, traceId, alarm1, value, triggered ? "触发" : "未触发");
                if (triggered) {
                    triggeredAlarm = alarm1;
                    alertLevel = "1";
                }
            } else if (triggeredAlarm == null) {
                LOGGER.info("{} [{}] alarm1为空, 跳过", TRACE_PREFIX, traceId);
            }

            // 获取当前故障状态
            FaultStatus currentFaultStatus = faultStatusCache.getIfPresent(cacheKey);
            LOGGER.info("{} [{}] 当前故障状态缓存: {}", TRACE_PREFIX, traceId,
                currentFaultStatus != null ?
                    String.format("存在(inFault=%s, faultBillId=%s)", currentFaultStatus.isInFault(), currentFaultStatus.getFaultBillId()) :
                    "不存在");

            if (triggeredAlarm != null) {
                LOGGER.info("{} [{}] >>> 告警已触发! 级别=[{}], 规则=[{}]", TRACE_PREFIX, traceId, alertLevel, triggeredAlarm);
                handleAlarmTriggered(device, property, value, triggeredAlarm, alertLevel, currentFaultStatus, cacheKey, traceId);
            } else {
                LOGGER.info("{} [{}] >>> 未触发任何告警, 检查是否需要恢复故障...", TRACE_PREFIX, traceId);
                handleAlarmResolved(device, property, currentFaultStatus, cacheKey, traceId);
            }

            LOGGER.info("{} [{}] ========== 告警任务处理完成 ==========", TRACE_PREFIX, traceId);

        } catch (Exception e) {
            LOGGER.error("{} [{}] 处理告警异常: {}", TRACE_PREFIX, traceId, e.getMessage(), e);
        }
    }

    /**
     * 处理告警触发
     *
     * @param device 设备
     * @param property 属性
     * @param value 当前值
     * @param triggeredAlarm 触发的告警规则
     * @param alertLevel 告警级别
     * @param currentFaultStatus 当前故障状态
     * @param cacheKey 缓存键
     * @param traceId 追踪ID
     */
    private void handleAlarmTriggered(BsDevice device, BsProductProperty property, String value,
                                     String triggeredAlarm, String alertLevel,
                                     FaultStatus currentFaultStatus, String cacheKey, String traceId) {
        try {
            String[] alarmParts = triggeredAlarm.split("\\|");
            String alertDesc = alarmParts.length > 1 ? alarmParts[1] : "设备告警";

            LOGGER.info("{} [{}] 处理告警触发: 告警描述=[{}], 告警级别=[{}]", TRACE_PREFIX, traceId, alertDesc, alertLevel);

            if (currentFaultStatus == null || !currentFaultStatus.isInFault()) {
                LOGGER.info("{} [{}] 首次触发告警(无现有故障状态), 开始创建故障管理单...", TRACE_PREFIX, traceId);

                // 创建故障状态
                FaultStatus faultStatus = new FaultStatus(device.getId(), device.getName(),
                                                         property.getId(), property.getCode(), property.getName());
                faultStatus.startFault(alertLevel, alertDesc, value);
                LOGGER.info("{} [{}] 故障状态已创建: 开始时间=[{}]", TRACE_PREFIX, traceId, faultStatus.getStartTime());

                // 创建故障管理单
                BsFaultBill faultBill = createFaultBill(device, property, alertDesc, faultStatus.getStartTime(), alertLevel);
                LOGGER.info("{} [{}] 准备插入故障管理单: 设备=[{}], 描述=[{}], 级别=[{}]",
                    TRACE_PREFIX, traceId, device.getName(), faultBill.getDescription(), alertLevel);

                int result = faultBillService.insertBsFaultBill(faultBill);

                if (result > 0) {
                    faultStatus.setFaultBillId(faultBill.getId());
                    faultStatusCache.put(cacheKey, faultStatus);
                    LOGGER.info("{} [{}] 故障管理单创建成功! ID=[{}], 已加入缓存", TRACE_PREFIX, traceId, faultBill.getId());

                    // 创建设备告警记录
                    LOGGER.info("{} [{}] 开始创建设备告警记录...", TRACE_PREFIX, traceId);
                    createDeviceAlert(device, property, alertLevel, alertDesc, value, traceId);
                } else {
                    LOGGER.error("{} [{}] 故障管理单创建失败! insertBsFaultBill返回=[{}]", TRACE_PREFIX, traceId, result);
                }

            } else {
                LOGGER.info("{} [{}] 故障已存在(faultBillId=[{}]), 更新最后告警时间",
                    TRACE_PREFIX, traceId, currentFaultStatus.getFaultBillId());
                currentFaultStatus.updateLastAlertTime();
                faultStatusCache.put(cacheKey, currentFaultStatus);
                LOGGER.info("{} [{}] 故障状态已更新, 最后告警时间=[{}]", TRACE_PREFIX, traceId, currentFaultStatus.getLastAlertTime());
            }

        } catch (Exception e) {
            LOGGER.error("{} [{}] 处理告警触发异常: {}", TRACE_PREFIX, traceId, e.getMessage(), e);
        }
    }

    /**
     * 处理告警恢复
     *
     * @param device 设备
     * @param property 属性
     * @param currentFaultStatus 当前故障状态
     * @param cacheKey 缓存键
     * @param traceId 追踪ID
     */
    private void handleAlarmResolved(BsDevice device, BsProductProperty property,
                                   FaultStatus currentFaultStatus, String cacheKey, String traceId) {
        try {
            if (currentFaultStatus != null && currentFaultStatus.isInFault()) {
                LOGGER.info("{} [{}] 检测到故障恢复, 开始结束故障管理单...", TRACE_PREFIX, traceId);
                LOGGER.info("{} [{}] 故障信息: faultBillId=[{}], 开始时间=[{}], 持续时间=[{}]ms",
                    TRACE_PREFIX, traceId, currentFaultStatus.getFaultBillId(),
                    currentFaultStatus.getStartTime(), currentFaultStatus.getFaultDuration());

                // 更新故障管理单状态
                BsFaultBill faultBill = faultBillService.selectBsFaultBillById(currentFaultStatus.getFaultBillId());
                if (faultBill != null) {
                    LOGGER.info("{} [{}] 查询到故障管理单: ID=[{}], 当前状态=[{}]",
                        TRACE_PREFIX, traceId, faultBill.getId(), faultBill.getStatus());

                    faultBill.setStatus(FAULT_STATUS_RESOLVED);
                    faultBill.setEndTime(new Date());
                    // 将毫秒转换为秒存储到数据库
                    faultBill.setDuration(currentFaultStatus.getFaultDuration() / 1000);

                    int result = faultBillService.updateBsFaultBill(faultBill);
                    if (result > 0) {
                        LOGGER.info("{} [{}] 故障管理单已结束! ID=[{}], 持续时间=[{}]秒",
                            TRACE_PREFIX, traceId, faultBill.getId(), faultBill.getDuration());
                    } else {
                        LOGGER.error("{} [{}] 故障管理单结束失败! ID=[{}], updateBsFaultBill返回=[{}]",
                            TRACE_PREFIX, traceId, faultBill.getId(), result);
                    }
                } else {
                    LOGGER.warn("{} [{}] 未找到故障管理单! faultBillId=[{}]",
                        TRACE_PREFIX, traceId, currentFaultStatus.getFaultBillId());
                }

                // 结束故障状态
                currentFaultStatus.endFault();
                faultStatusCache.invalidate(cacheKey);
                LOGGER.info("{} [{}] 故障状态已清除, 缓存已失效", TRACE_PREFIX, traceId);
            } else {
                LOGGER.info("{} [{}] 无需恢复故障(无现有故障状态或故障已结束)", TRACE_PREFIX, traceId);
            }

        } catch (Exception e) {
            LOGGER.error("{} [{}] 处理告警恢复异常: {}", TRACE_PREFIX, traceId, e.getMessage(), e);
        }
    }

    /**
     * 检查告警规则
     * 
     * @param alarm 告警规则
     * @param value 当前值
     * @param device 设备
     * @return 是否触发告警
     */
    public boolean checkAlarm(String alarm, String value, BsDevice device) {
        String[] split = alarm.split("\\|");
        String alarmMsg = split[1];
        String[] alarmCondition = split[0].split(",");
        List<BsDeviceAlert> alertList = new ArrayList<>();
        
        for (int i = 0; i < alarmCondition.length; i++) {
            String condition = alarmCondition[i];
            boolean result = false;
            
            try {
                if (condition.startsWith(">=")) {
                    result = Double.parseDouble(value) >= Double.parseDouble(condition.substring(2));
                } else if (condition.startsWith("<=")) {
                    result = Double.parseDouble(value) <= Double.parseDouble(condition.substring(2));
                } else if (condition.startsWith("==")) {
                    result = Double.parseDouble(value) == Double.parseDouble(condition.substring(2));
                } else if (condition.startsWith(">")) {
                    result = Double.parseDouble(value) > Double.parseDouble(condition.substring(1));
                } else if (condition.startsWith("<")) {
                    result = Double.parseDouble(value) < Double.parseDouble(condition.substring(1));
                }
            } catch (NumberFormatException e) {
                LOGGER.error("告警条件解析错误: 条件={}, 值={}", condition, value, e);
                continue;
            }
            
            if (result) {
                BsDeviceAlert alert = new BsDeviceAlert();
                alert.setAlertTime(DateUtils.getNowDate());
                alert.setAlertLevel(String.valueOf(i));
                alert.setAlertDesc(alarmMsg);
                alert.setDeviceId(device.getId());
                alert.setDeviceName(device.getName());
                alertList.add(alert);
            }
        }
        
        if (!alertList.isEmpty()) {
            try {
                deviceAlertService.insertBsDeviceAlertBatch(alertList);
                return true;
            } catch (Exception e) {
                LOGGER.error("保存告警记录失败", e);
            }
        }
        
        return false;
    }

    /**
     * 检查告警条件（不创建告警记录）- 带追踪ID版本
     *
     * @param alarm 告警规则，格式: "条件|描述"，如 ">=10|压力过高" 或 "=1|故障"
     * @param value 当前值
     * @param traceId 追踪ID
     * @return 是否触发告警
     */
    private boolean checkAlarmCondition(String alarm, String value, String traceId) {
        try {
            String[] split = alarm.split("\\|");
            if (split.length < 1) {
                LOGGER.warn("{} [{}] 告警规则格式错误: alarm=[{}]", TRACE_PREFIX, traceId, alarm);
                return false;
            }

            String[] alarmCondition = split[0].split(",");
            LOGGER.debug("{} [{}] 解析告警条件: 条件数量=[{}], 条件列表=[{}]",
                TRACE_PREFIX, traceId, alarmCondition.length, split[0]);

            for (int i = 0; i < alarmCondition.length; i++) {
                String condition = alarmCondition[i].trim();
                boolean result = false;
                String operator = "";
                String threshold = "";

                try {
                    // 按照运算符长度从长到短检查，避免误判
                    if (condition.startsWith(">=")) {
                        operator = ">=";
                        threshold = condition.substring(2);
                        result = Double.parseDouble(value) >= Double.parseDouble(threshold);
                    } else if (condition.startsWith("<=")) {
                        operator = "<=";
                        threshold = condition.substring(2);
                        result = Double.parseDouble(value) <= Double.parseDouble(threshold);
                    } else if (condition.startsWith("==")) {
                        operator = "==";
                        threshold = condition.substring(2);
                        result = Double.parseDouble(value) == Double.parseDouble(threshold);
                    } else if (condition.startsWith("=")) {
                        operator = "=";
                        threshold = condition.substring(1);
                        result = Double.parseDouble(value) == Double.parseDouble(threshold);
                    } else if (condition.startsWith(">")) {
                        operator = ">";
                        threshold = condition.substring(1);
                        result = Double.parseDouble(value) > Double.parseDouble(threshold);
                    } else if (condition.startsWith("<")) {
                        operator = "<";
                        threshold = condition.substring(1);
                        result = Double.parseDouble(value) < Double.parseDouble(threshold);
                    } else {
                        LOGGER.warn("{} [{}] 不支持的告警条件运算符: condition=[{}]", TRACE_PREFIX, traceId, condition);
                        continue;
                    }

                    LOGGER.debug("{} [{}] 条件[{}]判断: {} {} {} = {}",
                        TRACE_PREFIX, traceId, i + 1, value, operator, threshold, result);

                } catch (NumberFormatException e) {
                    LOGGER.error("{} [{}] 告警条件解析错误: condition=[{}], value=[{}], error=[{}]",
                        TRACE_PREFIX, traceId, condition, value, e.getMessage());
                    continue;
                }

                if (result) {
                    LOGGER.info("{} [{}] 告警条件触发! condition=[{}], value=[{}]", TRACE_PREFIX, traceId, condition, value);
                    return true;
                }
            }

            LOGGER.debug("{} [{}] 所有条件均未触发", TRACE_PREFIX, traceId);
        } catch (Exception e) {
            LOGGER.error("{} [{}] 检查告警条件异常: alarm=[{}], value=[{}], error=[{}]",
                TRACE_PREFIX, traceId, alarm, value, e.getMessage(), e);
        }

        return false;
    }

    /**
     * 检查告警条件（不创建告警记录）- 无追踪ID版本（兼容旧代码）
     *
     * @param alarm 告警规则，格式: "条件|描述"，如 ">=10|压力过高" 或 "=1|故障"
     * @param value 当前值
     * @return 是否触发告警
     */
    private boolean checkAlarmCondition(String alarm, String value) {
        return checkAlarmCondition(alarm, value, "NO-TRACE");
    }

    /**
     * 创建故障管理单
     *
     * @param device 设备
     * @param property 属性
     * @param description 故障描述
     * @param startTime 开始时间
     * @param alertLevel 告警级别
     * @return 故障管理单
     */
    private BsFaultBill createFaultBill(BsDevice device, BsProductProperty property, String description, Date startTime, String alertLevel) {
        BsFaultBill faultBill = new BsFaultBill();

        // 设备基本信息
        faultBill.setDeviceId(device.getId());
        faultBill.setDeviceCode(device.getCode());
        faultBill.setDeviceName(device.getName());
        faultBill.setDescription(String.format("[%s]%s", property.getName(), description));
        faultBill.setStatus(FAULT_STATUS_ACTIVE);
        faultBill.setStartTime(startTime);
        faultBill.setType("告警故障");

        // 属性信息
        faultBill.setPropertyId(property.getId());
        faultBill.setPropertyName(property.getName());
        faultBill.setAlertLevel(alertLevel);

        // 从设备中获取代理商信息
        if (device.getAgentId() != null) {
            faultBill.setAgentId(device.getAgentId());
            faultBill.setAgentName(device.getAgentName());
        }

        // 从设备中获取客户信息
        if (device.getCustomerId() != null) {
            faultBill.setCustomerId(device.getCustomerId());
            faultBill.setCustomerName(device.getCustomerName());
        }

        // 从设备中获取项目信息
        if (device.getProjectId() != null) {
            faultBill.setProjectId(device.getProjectId());
            faultBill.setProjectName(device.getProjectName());
        }

        LOGGER.debug("创建故障单 - 设备ID: {}, 代理商: {}, 客户: {}, 项目: {}",
                    device.getId(), device.getAgentName(), device.getCustomerName(), device.getProjectName());

        return faultBill;
    }

    /**
     * 创建设备告警记录
     *
     * @param device 设备
     * @param property 属性
     * @param alertLevel 告警级别 (1/2/3)
     * @param alertDesc 告警描述
     * @param value 触发值
     * @param traceId 追踪ID
     */
    private void createDeviceAlert(BsDevice device, BsProductProperty property, String alertLevel, String alertDesc, String value, String traceId) {
        try {
            BsDeviceAlert alert = new BsDeviceAlert();

            // 基本信息
            alert.setDeviceId(device.getId());
            alert.setDeviceName(device.getName());
            alert.setName(property.getName());  // 属性名称

            // 告警信息
            alert.setAlertLevel(alertLevel);  // 告警级别: 1/2/3
            alert.setAlertType(property.getName());  // 告警类型使用属性名称
            alert.setAlertDesc(alertDesc + " (值: " + value + ")");  // 告警描述包含触发值
            alert.setAlertTime(new Date());

            // 生成告警编号 (格式: AL + 时间戳 + 设备ID后4位)
            String alertNo = "AL" + System.currentTimeMillis() +
                           String.format("%04d", device.getId() % 10000);
            alert.setAlertNo(alertNo);

            LOGGER.info("{} [{}] 准备创建设备告警记录: alertNo=[{}], 设备=[{}], 属性=[{}], 级别=[{}], 描述=[{}]",
                TRACE_PREFIX, traceId, alertNo, device.getName(), property.getName(), alertLevel, alertDesc);

            int result = deviceAlertService.insertBsDeviceAlert(alert);
            if (result > 0) {
                LOGGER.info("{} [{}] 设备告警记录创建成功! alertNo=[{}], insertResult=[{}]",
                    TRACE_PREFIX, traceId, alertNo, result);
            } else {
                LOGGER.warn("{} [{}] 设备告警记录创建失败! alertNo=[{}], insertResult=[{}]",
                    TRACE_PREFIX, traceId, alertNo, result);
            }
        } catch (Exception e) {
            LOGGER.error("{} [{}] 创建设备告警记录异常: 设备=[{}], 属性=[{}], error=[{}]",
                TRACE_PREFIX, traceId, device.getName(), property.getName(), e.getMessage(), e);
        }
    }

    /**
     * 创建设备告警记录（兼容旧代码）
     */
    private void createDeviceAlert(BsDevice device, BsProductProperty property, String alertLevel, String alertDesc, String value) {
        createDeviceAlert(device, property, alertLevel, alertDesc, value, "NO-TRACE");
    }

    /**
     * 告警任务内部类
     */
    public static class AlertTask {
        private BsDevice device;
        private BsProductProperty property;
        private String value;
        private int priority;
        /** 追踪ID，用于日志追踪 */
        private String traceId;

        public BsDevice getDevice() {
            return device;
        }

        public void setDevice(BsDevice device) {
            this.device = device;
        }

        public BsProductProperty getProperty() {
            return property;
        }

        public void setProperty(BsProductProperty property) {
            this.property = property;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }

        public int getPriority() {
            return priority;
        }

        public void setPriority(int priority) {
            this.priority = priority;
        }

        public String getTraceId() {
            return traceId;
        }

        public void setTraceId(String traceId) {
            this.traceId = traceId;
        }
    }
}