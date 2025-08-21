package com.ruoyi.business.iot.controller;

import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.business.device.domain.BsHardware;
import com.ruoyi.business.device.domain.BsHardwareProperty;
import com.ruoyi.business.device.domain.wrapper.PropertyHistory;
import com.ruoyi.business.device.service.IBsDeviceService;
import com.ruoyi.business.device.service.IBsGatewayService;
import com.ruoyi.business.device.service.IBsHardwareService;
import com.ruoyi.business.device.service.IBsProductService;
import com.ruoyi.business.iot.domain.BsDeviceData;
import com.ruoyi.business.iot.domain.PropertyHistoryResponse;
import com.ruoyi.business.iot.service.IBsDeviceDataService;
import com.ruoyi.business.iot.service.RealTimeDataCollectionService;
import com.ruoyi.business.iot.util.TDengineBizJdbcUtil;
import com.alibaba.fastjson2.JSON;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.constant.CacheConstants;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.utils.redis.RedisDistributedLock;
import com.ruoyi.iot.gateway.GatewayCacheManager;
import com.ruoyi.iot.handler.BaseHandler;
import io.swagger.annotations.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.*;
import java.util.concurrent.TimeUnit;

/**
 * 设备上报数据Controller
 *
 * @author hongru
 * @date 2025-03-12
 */
@Api(tags = "设备上报数据")
@RestController
@RequestMapping("/business/device_data")
public class BsDeviceDataController extends BaseController {
    private static final Logger log = LoggerFactory.getLogger(BsDeviceDataController.class);

    @Resource(name = "bsDeviceDataServiceImpl")
    private IBsDeviceDataService bsDeviceDataService;

    @Resource(name = "tdengineDeviceDataService")
    private IBsDeviceDataService tdEngineDeviceDataService;

    @Resource
    private IBsDeviceService deviceService;
    @Resource
    private IBsGatewayService gatewayService;
    @Resource
    private IBsHardwareService hardwareService;
    @Resource
    private IBsProductService productService;

    @Resource
    private TDengineBizJdbcUtil tdengineJdbcUtil;
    @Resource
    private GatewayCacheManager gatewayCacheManager;
    @Resource
    private RealTimeDataCollectionService realTimeDataCollectionService;
    @Resource
    private RedisCache redisCache;
    @Resource
    private RedisDistributedLock distributedLock;


    @ApiOperation("手动录入设备数据")
    @PostMapping("/manual/entry/{deviceId}/{propertyId}/{value}")
    public AjaxResult addDeviceData(@PathVariable("deviceId") Long deviceId, @PathVariable("propertyId") Long propertyId, @PathVariable("value") String value) {
        BsDeviceData data = new BsDeviceData();
        data.setLoadDate(new Date());
        data.setValue(value);
        data.setOriginValue("手动录入");
        BsDevice device = deviceService.selectBsDeviceById(deviceId);
        if (device == null) {
            throw new ServiceException("未能查询到deviceId 对应的设备数据");
        }
        data.setDeviceId(deviceId);
        data.setDeviceCode(device.getCode());
        data.setDeviceName(device.getName());
        BsGateway gateway = gatewayService.selectBsGatewayByDeviceId(deviceId);
        data.setGatewayId(Long.parseLong(gateway.getId()));
        data.setGatewayCode(gateway.getCode());
        data.setGatewayName(gateway.getName());
        BsHardware hardware = hardwareService.selectBsHardwareById(device.getHardwareId());
        data.setHardwareId(hardware.getId());
        data.setHardwareCode(hardware.getCode());
        data.setHardwareName(hardware.getName());
        BsHardwareProperty hardwareProperty = Optional.of(hardware)
                .map(BsHardware::getBsHardwarePropertyList)
                .orElse(Collections.emptyList())
                .stream()
                .filter(property -> property.getId().equals(propertyId))
                .findFirst()
                .orElse(null);
        if (hardwareProperty == null) {
            throw new ServiceException("未能查询到设备对应硬件的参数ID");
        }
        data.setPropertyId(hardwareProperty.getId());
        data.setPropertyCode(hardwareProperty.getCode());
        data.setPropertyName(hardwareProperty.getName());
        data.setPropertyUnit(hardwareProperty.getUnit());
        return AjaxResult.success(tdEngineDeviceDataService.insertBsDeviceData(data));
    }

    @ApiOperation("获取参数的聚合历史数据，支持指定聚合粒度")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "deviceId", value = "设备ID", required = true, dataType = "Long", paramType = "path"),
            @ApiImplicitParam(name = "propertyId", value = "属性ID", required = true, dataType = "Long", paramType = "path"),
            @ApiImplicitParam(name = "startTime", value = "开始时间(yyyy-MM-dd HH:mm:ss)", required = false, dataType = "String", paramType = "query"),
            @ApiImplicitParam(name = "endTime", value = "结束时间(yyyy-MM-dd HH:mm:ss)", required = false, dataType = "String", paramType = "query"),
            @ApiImplicitParam(name = "interval", value = "聚合间隔(hourly, daily, monthly, custom)", required = false, dataType = "String", paramType = "query", defaultValue = "auto"),
            @ApiImplicitParam(name = "customInterval", value = "自定义间隔，例如'1h'(小时),'15m'(分钟),'1d'(天),'1n'(月)", required = false, dataType = "String", paramType = "query")
    })
    @GetMapping("/history/{deviceId}/{propertyId}/aggregated")
    public AjaxResult getAggregatedPropertyHistory(
            @PathVariable("deviceId") Long deviceId,
            @PathVariable("propertyId") Long propertyId,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date startTime,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date endTime,
            @RequestParam(defaultValue = "auto") String interval,
            @RequestParam(required = false) String customInterval) {

        // 默认结束时间为当前时间
        if (endTime == null) {
            endTime = new Date();
        }

        // 默认开始时间为结束时间前30天
        if (startTime == null) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(endTime);
            calendar.add(Calendar.DAY_OF_MONTH, -30);
            startTime = calendar.getTime();
        }

        // 确保开始时间在结束时间之前
        if (startTime.after(endTime)) {
            Date temp = startTime;
            startTime = endTime;
            endTime = temp;
        }

        // 计算时间范围天数
        long diffInMillies = endTime.getTime() - startTime.getTime();
        long diffInDays = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);

        // 确定聚合间隔
        String tdengineInterval;

        if ("auto".equals(interval)) {
            // 自动确定聚合粒度
            if (diffInDays <= 7) {
                interval = "hourly";
                tdengineInterval = "1h";
            } else if (diffInDays <= 90) {
                interval = "daily";
                tdengineInterval = "1d";
            } else {
                interval = "monthly";
                tdengineInterval = "1n";
            }
        } else if ("hourly".equals(interval)) {
            tdengineInterval = "1h";
        } else if ("daily".equals(interval)) {
            tdengineInterval = "1d";
        } else if ("monthly".equals(interval)) {
            tdengineInterval = "1n";
        } else if ("custom".equals(interval) && customInterval != null && !customInterval.trim().isEmpty()) {
            tdengineInterval = customInterval.trim();
        } else {
            // 默认按小时聚合
            interval = "hourly";
            tdengineInterval = "1h";
        }

        // 记录日志
        log.info("查询设备{}属性{}的聚合历史数据，时间范围：{} 至 {}，聚合粒度：{}",
                deviceId, propertyId, startTime, endTime, tdengineInterval);

        // 执行聚合查询，直接调用TDengineJdbcUtil
        List<BsDeviceData> data = tdengineJdbcUtil.getPropertyHistoryWithTimeRange(
                deviceId, propertyId, startTime, endTime, tdengineInterval);

        // 构建结果
        AjaxResult result = AjaxResult.success();
        result.put("data", data);
        result.put("aggregationType", interval);
        result.put("tdengineInterval", tdengineInterval);
        result.put("startTime", startTime);
        result.put("endTime", endTime);
        result.put("timeSpanDays", diffInDays);

        return result;
    }

    @ApiOperation("查询设备实时数据")
    @GetMapping("/realtime/{deviceId}")
    public AjaxResult getRealTimeData(@PathVariable("deviceId") Long deviceId) {
        if (deviceId == null) {
            return AjaxResult.error("设备ID不能为空");
        }

        // 构建缓存key和锁key
        String cacheKey = CacheConstants.DEVICE_REALTIME_DATA_KEY + deviceId;
        String lockKey = CacheConstants.DEVICE_DATA_COLLECTION_LOCK_KEY + deviceId;

        try {
            // 第一步：先从Redis缓存中获取数据（JSON字符串形式）
            String cachedJsonData = redisCache.getCacheObject(cacheKey);
            if (cachedJsonData != null) {
                try {
                    // 将JSON字符串反序列化为List<PropertyHistory>
                    List<PropertyHistory> cachedData = JSON.parseArray(cachedJsonData, PropertyHistory.class);
                    log.debug("设备{}实时数据缓存命中，数据条数: {}", deviceId, cachedData.size());
                    return AjaxResult.success(cachedData);
                } catch (Exception e) {
                    log.warn("设备{}缓存数据反序列化失败，将重新采集: {}", deviceId, e.getMessage());
                    // 反序列化失败，删除无效缓存
                    redisCache.deleteObject(cacheKey);
                }
            }

            // 第二步：尝试获取分布式锁
            String lockValue = distributedLock.tryLock(lockKey, 10);

            if (lockValue != null) {
                // 获取锁成功，执行数据采集
                try {
                    log.debug("设备{}获取数据采集锁成功，开始执行数据采集", deviceId);

                    // 双重检查：再次检查缓存，防止在等待锁期间其他线程已更新缓存
                    String doubleCheckJsonData = redisCache.getCacheObject(cacheKey);
                    if (doubleCheckJsonData != null) {
                        try {
                            List<PropertyHistory> doubleCheckData = JSON.parseArray(doubleCheckJsonData, PropertyHistory.class);
                            log.debug("设备{}双重检查缓存命中，数据条数: {}", deviceId, doubleCheckData.size());
                            return AjaxResult.success(doubleCheckData);
                        } catch (Exception e) {
                            log.warn("设备{}双重检查缓存数据反序列化失败: {}", deviceId, e.getMessage());
                            // 反序列化失败，删除无效缓存
                            redisCache.deleteObject(cacheKey);
                        }
                    }

                    // 执行实际的数据采集
                    List<PropertyHistory> realTimeData = realTimeDataCollectionService.collectRealTimeData(deviceId);

                    if (realTimeData != null && !realTimeData.isEmpty()) {
                        // 将数据序列化为JSON字符串后存入Redis缓存，缓存3秒
                        String jsonData = JSON.toJSONString(realTimeData);
                        redisCache.setCacheObject(cacheKey, jsonData, 3, TimeUnit.SECONDS);
                        log.debug("设备{}实时数据采集成功，数据条数: {}，已缓存3秒", deviceId, realTimeData.size());
                        return AjaxResult.success(realTimeData);
                    } else {
                        // 即使是空数据也缓存，避免频繁查询
                        String emptyJsonData = JSON.toJSONString(Collections.emptyList());
                        redisCache.setCacheObject(cacheKey, emptyJsonData, 3, TimeUnit.SECONDS);
                        log.debug("设备{}实时数据为空，已缓存空结果3秒", deviceId);
                        return AjaxResult.success(Collections.emptyList());
                    }

                } finally {
                    // 释放锁
                    distributedLock.unlock(lockKey, lockValue);
                    log.debug("设备{}释放数据采集锁", deviceId);
                }

            } else {
                // 获取锁失败，等待其他请求完成并检查缓存
                log.debug("设备{}获取数据采集锁失败，等待其他请求完成", deviceId);
                return waitForCacheUpdate(deviceId, cacheKey);
            }

        } catch (Exception e) {
            log.error("获取设备{}实时数据异常", deviceId, e);
            return AjaxResult.error("获取实时数据失败: " + e.getMessage());
        }
    }

    /**
     * 等待缓存更新
     * 当获取分布式锁失败时，等待其他请求完成数据采集并更新缓存
     *
     * @param deviceId 设备ID
     * @param cacheKey 缓存key
     * @return 响应结果
     */
    private AjaxResult waitForCacheUpdate(Long deviceId, String cacheKey) {
        int maxRetries = 10; // 最大重试次数
        int retryInterval = 200; // 重试间隔（毫秒）

        for (int i = 0; i < maxRetries; i++) {
            try {
                // 等待一段时间
                Thread.sleep(retryInterval);

                // 检查缓存是否已更新（JSON字符串形式）
                String cachedJsonData = redisCache.getCacheObject(cacheKey);
                if (cachedJsonData != null) {
                    try {
                        List<PropertyHistory> cachedData = JSON.parseArray(cachedJsonData, PropertyHistory.class);
                        log.debug("设备{}等待期间缓存更新，第{}次检查成功，数据条数: {}",
                                deviceId, i + 1, cachedData.size());
                        return AjaxResult.success(cachedData);
                    } catch (Exception e) {
                        log.warn("设备{}等待期间缓存数据反序列化失败: {}", deviceId, e.getMessage());
                        // 反序列化失败，删除无效缓存并继续等待
                        redisCache.deleteObject(cacheKey);
                    }
                }

                log.debug("设备{}等待期间第{}次检查缓存未命中，继续等待", deviceId, i + 1);

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                log.warn("设备{}等待缓存更新被中断", deviceId);
                break;
            }
        }

        // 等待超时，返回错误
        log.warn("设备{}等待缓存更新超时，{}次检查均未获取到数据", deviceId, maxRetries);
        return AjaxResult.error("获取实时数据超时，请稍后重试");
    }

    @ApiOperation("获取参数的历史数据（按20分钟间隔采样）")
    @GetMapping("/history/{deviceId}/{propertyId}")
    public AjaxResult getPropertyHistory(
            @ApiParam(value = "设备ID", required = true)
            @PathVariable("deviceId") Long deviceId,
            @ApiParam(value = "属性ID", required = true)
            @PathVariable("propertyId") Long propertyId,
            @ApiParam(value = "查询日期（YYYY-MM-DD格式）", example = "2025-08-20", required = true)
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date startTime) {

        try {
            // 调用Service获取20分钟间隔的历史数据
            PropertyHistoryResponse response = bsDeviceDataService.getPropertyHistoryByDate(deviceId, propertyId, startTime);
            return AjaxResult.success(response);
        } catch (Exception e) {
            log.error("获取设备参数历史数据失败: deviceId={}, propertyId={}, date={}", deviceId, propertyId, startTime, e);
            return AjaxResult.error("获取历史数据失败: " + e.getMessage());
        }
    }

    @ApiOperation("获取设备所有参数历史数据, 取当月数据每日聚合")
    @GetMapping("/total/history/{deviceId}")
    public AjaxResult getDeviceTotalHistory(@PathVariable("deviceId") Long deviceId) {
        return AjaxResult.success(bsDeviceDataService.getTotalPropertyHistory(deviceId));
    }

    @ApiOperation("查询设备上报数据列表")
    @PreAuthorize("@ss.hasPermi('business:device_data:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsDeviceData bsDeviceData) {
        startPage();
        List<BsDeviceData> list = bsDeviceDataService.selectBsDeviceDataList(bsDeviceData);
        return getDataTable(list);
    }

    @ApiOperation("导出设备上报数据列表")
    @PreAuthorize("@ss.hasPermi('business:device_data:export')")
    @Log(title = "设备上报数据", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsDeviceData bsDeviceData) {
        List<BsDeviceData> list = bsDeviceDataService.selectBsDeviceDataList(bsDeviceData);
        ExcelUtil<BsDeviceData> util = new ExcelUtil<BsDeviceData>(BsDeviceData.class);
        util.exportExcel(response, list, "设备上报数据数据");
    }

    @ApiOperation("获取设备上报数据详细信息")
    @PreAuthorize("@ss.hasPermi('business:device_data:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsDeviceDataService.selectBsDeviceDataById(id));
    }

    @ApiOperation("新增设备上报数据")
    @PreAuthorize("@ss.hasPermi('business:device_data:add')")
    @Log(title = "设备上报数据", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsDeviceData bsDeviceData) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsDeviceData.setCreateBy(username);
        bsDeviceData.setCreateTime(nowDate);
        bsDeviceData.setUpdateBy(username);
        bsDeviceData.setUpdateTime(nowDate);
        return toAjax(bsDeviceDataService.insertBsDeviceData(bsDeviceData));
    }

    @ApiOperation("批量新增设备上报数据")
    @PreAuthorize("@ss.hasPermi('business:device_data:add')")
    @Log(title = "设备上报数据", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsDeviceData> bsDeviceDataList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsDeviceDataList).forEach(bsDeviceData -> {
            bsDeviceData.setCreateBy(username);
            bsDeviceData.setCreateTime(nowDate);
            bsDeviceData.setUpdateBy(username);
            bsDeviceData.setUpdateTime(nowDate);
        });
        return toAjax(bsDeviceDataService.insertBsDeviceDataBatch(bsDeviceDataList));
    }

    @ApiOperation("修改设备上报数据")
    @PreAuthorize("@ss.hasPermi('business:device_data:edit')")
    @Log(title = "设备上报数据", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsDeviceData bsDeviceData) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsDeviceData.setUpdateBy(username);
        bsDeviceData.setUpdateTime(nowDate);
        return toAjax(bsDeviceDataService.updateBsDeviceData(bsDeviceData));
    }

    @ApiOperation("批量修改设备上报数据")
    @PreAuthorize("@ss.hasPermi('business:device_data:edit')")
    @Log(title = "设备上报数据", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsDeviceData> bsDeviceDataList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsDeviceDataList).forEach(bsDeviceData -> {
            bsDeviceData.setUpdateBy(username);
            bsDeviceData.setUpdateTime(nowDate);
        });
        return toAjax(bsDeviceDataService.updateBsDeviceDataBatch(bsDeviceDataList));
    }

    @ApiOperation("删除设备上报数据")
    @PreAuthorize("@ss.hasPermi('business:device_data:remove')")
    @Log(title = "设备上报数据", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsDeviceDataService.deleteBsDeviceDataByIds(ids));
    }
}
