package com.ruoyi.iot.alert;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.domain.BsDeviceAlarm;
import com.ruoyi.business.device.domain.BsDeviceAlert;
import com.ruoyi.business.device.domain.BsProductProperty;
import com.ruoyi.business.device.service.IBsDeviceAlertService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/**
 * 告警服务
 * 负责检查和处理设备告警
 */
@Component
public class AlertService {
    private static final Logger LOGGER = LoggerFactory.getLogger(AlertService.class);
    
    @Resource
    private IBsDeviceAlertService deviceAlertService;
    
    // 告警任务队列
    private final BlockingQueue<AlertTask> alertQueue = new LinkedBlockingQueue<>(1000);
    
    // 告警缓存，用于防止短时间内重复告警
    private final Cache<String, Long> alertCache = CacheBuilder.newBuilder()
            .expireAfterWrite(5, TimeUnit.MINUTES) // 5分钟过期
            .maximumSize(10000)
            .build();
    
    /**
     * 初始化告警处理线程
     */
    @PostConstruct
    public void init() {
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
     * 添加告警任务
     * 
     * @param device 设备
     * @param property 属性
     * @param value 值
     */
    public void addAlertTask(BsDevice device, BsProductProperty property, String value) {
        if (property == null || "0".equals(property.getIsAlarm())) {
            return; // 不需要告警
        }
        
        AlertTask task = new AlertTask();
        task.setDevice(device);
        task.setProperty(property);
        task.setValue(value);
        
        // 设置优先级，可以根据告警级别或设备重要性设置
        int priority = 3; // 默认优先级
        if (StringUtils.isNotEmpty(property.getAlarm3())) {
            priority = 1; // 高优先级
        } else if (StringUtils.isNotEmpty(property.getAlarm2())) {
            priority = 2; // 中优先级
        }
        task.setPriority(priority);
        
        boolean offered = alertQueue.offer(task);
        if (!offered) {
            LOGGER.warn("告警队列已满，告警任务可能丢失: 设备={}, 属性={}, 值={}", 
                      device.getName(), property.getName(), value);
        }
    }
    
    /**
     * 处理告警任务
     * 
     * @param task 告警任务
     */
    private void processAlert(AlertTask task) {
        try {
            BsDevice device = task.getDevice();
            BsProductProperty property = task.getProperty();
            String value = task.getValue();
            
            String cacheKey = device.getId() + "_" + property.getId();
            Long lastAlertTime = alertCache.getIfPresent(cacheKey);
            long currentTime = System.currentTimeMillis();
            
            // 检查是否是短时间内的重复告警
            if (lastAlertTime != null && currentTime - lastAlertTime < 300000) { // 5分钟内
                LOGGER.debug("设备[{}]属性[{}]5分钟内已告警，跳过", device.getName(), property.getName());
                return;
            }
            
            // 执行告警检查
            boolean hasAlerted = false;

            String alarm1 = property.getAlarm1();
            String alarm2 = property.getAlarm2();
            String alarm3 = property.getAlarm3();
            if ("1".equals(property.getAllowCustomerAlarm())) {
                Optional<BsDeviceAlarm> deviceAlarm = StreamUtil.of(device.getBsDeviceAlarmList())
                        .filter(alarm -> alarm.getProductPropertyId().equals(property.getId()))
                        .findFirst();
                if (deviceAlarm.isPresent()) {
                    BsDeviceAlarm alarm = deviceAlarm.get();
                    alarm1 = alarm.getAlarm1();
                    alarm2 = alarm.getAlarm2();
                    alarm3 = alarm.getAlarm3();
                }
            }

            // 按告警级别从高到低检查
            if (StringUtils.isNotEmpty(alarm3)) {
                if (checkAlarm(alarm3, value, device)) {
                    alertCache.put(cacheKey, currentTime);
                    hasAlerted = true;
                }
            }
            
            if (!hasAlerted) {
                if (StringUtils.isNotEmpty(alarm2)) {
                    if (checkAlarm(alarm2, value, device)) {
                        alertCache.put(cacheKey, currentTime);
                        hasAlerted = true;
                    }
                }
            }
            
            if (!hasAlerted) {
                if (StringUtils.isNotEmpty(alarm1)) {
                    if (checkAlarm(alarm1, value, device)) {
                        alertCache.put(cacheKey, currentTime);
                    }
                }
            }
        } catch (Exception e) {
            LOGGER.error("处理告警异常: {}", e.getMessage(), e);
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
     * 告警任务内部类
     */
    public static class AlertTask {
        private BsDevice device;
        private BsProductProperty property;
        private String value;
        private int priority;
        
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
    }
} 