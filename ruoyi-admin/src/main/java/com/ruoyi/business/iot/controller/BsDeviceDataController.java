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
import com.ruoyi.business.iot.service.ConcurrentRealTimeDataService;
import com.ruoyi.business.iot.service.IBsDeviceDataService;
import com.ruoyi.business.iot.service.OfflineDeviceDataCacheService;
import com.ruoyi.business.iot.service.RealTimeDataCollectionService;
import com.ruoyi.business.iot.service.impl.TDEngineDeviceDataServiceImpl;
import com.ruoyi.business.iot.util.TDengineBizJdbcUtil;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.poi.ExcelUtil;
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
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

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
    private OfflineDeviceDataCacheService offlineDeviceDataCacheService;
    @Resource
    private TDEngineDeviceDataServiceImpl tdEngineDeviceDataServiceImpl;
    @Resource
    private ConcurrentRealTimeDataService concurrentRealTimeDataService;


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
        BsDevice device = deviceService.selectBsDeviceById(deviceId);
        if (device == null) {
            return AjaxResult.error("设备不存在");
        }
        if (!BaseHandler.gatewayChannelMap.containsKey(Long.parseLong(device.getGatewayId()))) {
            return AjaxResult.error("设备网关不在线");
        }

        try {
            // 检查设备是否可以进行实时采集
            String checkResult = realTimeDataCollectionService.checkDeviceForRealTimeCollection(deviceId);

            if ("设备可以进行实时采集".equals(checkResult)) {
                // 网关在线，使用高并发实时采集
                log.debug("设备{}网关在线，开始高并发实时采集", deviceId);

                CompletableFuture<List<PropertyHistory>> future = concurrentRealTimeDataService.collectRealTimeDataConcurrent(deviceId);

                try {
                    // 等待采集结果，设置合理的超时时间
                    List<PropertyHistory> realTimeData = future.get(8, TimeUnit.SECONDS);

                    if (realTimeData != null && !realTimeData.isEmpty()) {
                        log.info("设备{}高并发实时数据采集完成，数据条数: {}", deviceId, realTimeData.size());
                        return AjaxResult.success(realTimeData);
                    } else {
                        log.warn("设备{}高并发实时数据采集无数据", deviceId);
                        return AjaxResult.success(Collections.emptyList());
                    }

                } catch (TimeoutException e) {
                    log.warn("设备{}实时数据采集超时", deviceId);
                    return AjaxResult.error("设备数据采集超时，请稍后重试");
                } catch (Exception e) {
                    log.error("设备{}实时数据采集异常", deviceId, e);
                    return AjaxResult.error("设备数据采集失败: " + e.getMessage());
                }

            } else if (checkResult.startsWith("网关离线:")) {
                // 网关离线，尝试从缓存获取最后批次数据
                log.info("网关离线，尝试获取设备{}的缓存数据: {}", deviceId, checkResult);

                List<PropertyHistory> cachedData = offlineDeviceDataCacheService.getCachedOfflineData(deviceId);
                if (cachedData != null && !cachedData.isEmpty()) {
                    log.info("返回设备{}的缓存离线数据，数据条数: {}", deviceId, cachedData.size());
                    return AjaxResult.success(cachedData);
                }

                // 缓存中没有数据，从TDengine查询最后批次数据
                log.info("缓存中无数据，从TDengine查询设备{}的最后批次数据", deviceId);
                List<PropertyHistory> lastBatchData = tdEngineDeviceDataServiceImpl.getLastBatchDataAsPropertyHistory(deviceId);

                if (lastBatchData.isEmpty()) {
                    log.warn("设备{}没有找到最后批次数据", deviceId);
                    return AjaxResult.error("网关离线且没有历史数据: " + checkResult);
                }

                // 缓存数据并返回
                offlineDeviceDataCacheService.cacheOfflineData(deviceId, lastBatchData);
                log.info("设备{}最后批次数据查询完成并已缓存，数据条数: {}", deviceId, lastBatchData.size());
                return AjaxResult.success(lastBatchData);

            } else {
                // 其他错误情况
                log.warn("设备实时数据采集检查失败: deviceId={}, reason={}", deviceId, checkResult);
                return AjaxResult.error("设备无法进行实时采集: " + checkResult);
            }

        } catch (Exception e) {
            log.error("设备实时数据查询失败: deviceId={}", deviceId, e);
            return AjaxResult.error("实时数据查询失败: " + e.getMessage());
        }
    }

    @ApiOperation("获取参数的历史数据")
    @GetMapping("/history/{deviceId}/{propertyId}")
    public AjaxResult getPropertyHistory(
            @ApiParam(value = "设备ID", required = true)
            @PathVariable("deviceId") Long deviceId,
            @ApiParam(value = "属性ID", required = true)
            @PathVariable("propertyId") Long propertyId,
            @ApiParam(value = "开始时间", example = "2025-01-01 00:00:00")
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date startTime,
            @ApiParam(value = "结束时间", example = "2025-01-31 23:59:59")
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date endTime) {
        // 如果提供了时间范围，则根据范围获取聚合数据
        AjaxResult result = AjaxResult.success();
        // 计算时间范围天数
        long diffInMillies = (endTime != null ? endTime.getTime() : System.currentTimeMillis()) - (startTime != null ? startTime.getTime() : 0);
        long diffInDays = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);
        // 添加聚合类型信息
        String aggregationType;
        String interval;
        if (diffInDays <= 7) {
            aggregationType = "hourly"; // 按小时聚合
            interval = "1h";
        } else if (diffInDays <= 90) {
            aggregationType = "daily";  // 按天聚合
            interval = "1d";
        } else {
            aggregationType = "monthly"; // 按月聚合
            interval = "1n";
        }
        result.put("data", bsDeviceDataService.getPropertyHistoryWithTimeRange(deviceId, propertyId, startTime, endTime, interval));
        result.put("aggregationType", aggregationType);
        result.put("startTime", startTime);
        result.put("endTime", endTime);
        result.put("timeSpanDays", diffInDays);
        return result;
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
