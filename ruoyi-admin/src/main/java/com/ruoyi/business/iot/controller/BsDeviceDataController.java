package com.ruoyi.business.iot.controller;

import com.ruoyi.business.device.domain.*;
import com.ruoyi.business.device.domain.wrapper.ProductWrapper;
import com.ruoyi.business.device.domain.wrapper.PropertyHistory;
import com.ruoyi.business.device.service.IBsDeviceService;
import com.ruoyi.business.device.service.IBsGatewayService;
import com.ruoyi.business.device.service.IBsHardwareService;
import com.ruoyi.business.device.service.IBsProductService;
import com.ruoyi.business.iot.cache.DeviceDataCache;
import com.ruoyi.business.iot.cache.DeviceDataCacheManager;
import com.ruoyi.business.iot.domain.BsDeviceData;
import com.ruoyi.business.iot.domain.DeviceRealtimeCache;
import com.ruoyi.business.iot.domain.PropertyHistoryResponse;
import com.ruoyi.business.iot.service.AsyncRefreshRealTimeDataService;
import com.ruoyi.business.iot.service.IBsDeviceDataService;
import com.ruoyi.business.iot.service.RealTimeDataCollectionService;
import com.ruoyi.business.iot.util.TDengineBizJdbcUtil;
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
import com.ruoyi.statistic.service.impl.IndexBasicService;
import io.swagger.annotations.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.TimeoutException;
import javax.servlet.http.HttpServletResponse;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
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
    private static final Map<String, CompletableFuture<?>> computationCache = new ConcurrentHashMap<>();

    /**
     * UTC时区的日期格式化器
     * 重要：TDengine REST API (TAOS-RS) 将时间字符串解释为UTC时间，
     * 因此必须使用UTC时区格式化时间，否则会出现时区偏移问题。
     */
    private static final DateTimeFormatter UTC_DATE_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS").withZone(ZoneOffset.UTC);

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
    @Resource
    private AsyncRefreshRealTimeDataService asyncRefreshRealTimeDataService;
    @Resource
    private DeviceDataCacheManager deviceDataCacheManager;


    @ApiOperation("手动录入设备数据")
    @PostMapping("/manual/entry/{deviceId}/{propertyId}/{value}")
    public AjaxResult addDeviceData(@PathVariable("deviceId") Long deviceId, @PathVariable("propertyId") Long propertyId, @PathVariable("value") String value) {
        BsDeviceData data = new BsDeviceData();
        Date now = new Date();
        data.setLoadDate(now);
        data.setValue(value);
        data.setOriginValue("手动录入");

        // 修复：设置formattedDate，避免TDengine插入时出现'null'错误
        // 重要：使用UTC时区格式化，因为TDengine REST API将时间字符串解释为UTC时间
        data.setFormattedDate(UTC_DATE_FORMATTER.format(Instant.now()));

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
            @ApiImplicitParam(name = "deviceId", value = "设备ID", required = true, dataType = "Long", dataTypeClass = Long.class, paramType = "path"),
            @ApiImplicitParam(name = "propertyId", value = "属性ID", required = true, dataType = "Long", dataTypeClass = Long.class, paramType = "path"),
            @ApiImplicitParam(name = "startTime", value = "开始时间(yyyy-MM-dd HH:mm:ss)", required = false, dataType = "String", dataTypeClass = String.class, paramType = "query"),
            @ApiImplicitParam(name = "endTime", value = "结束时间(yyyy-MM-dd HH:mm:ss)", required = false, dataType = "String", dataTypeClass = String.class, paramType = "query"),
            @ApiImplicitParam(name = "interval", value = "聚合间隔(hourly, daily, monthly, custom)", required = false, dataType = "String", dataTypeClass = String.class, paramType = "query", defaultValue = "auto"),
            @ApiImplicitParam(name = "customInterval", value = "自定义间隔，例如'1h'(小时),'15m'(分钟),'1d'(天),'1n'(月)", required = false, dataType = "String", dataTypeClass = String.class, paramType = "query")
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


    public List<PropertyHistory> sumRealTimeData(Long deviceId) {
        return realTimeDataCollectionService.collectRealTimeData(deviceId);
    }

    public List<PropertyHistory> concurrentSum(String cacheKey, Long deviceId, IndexBasicService.HandleStatistic<List<PropertyHistory>> handleStatistic) {
        // 在主线程中获取安全上下文
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CompletableFuture<?> future = computationCache.get(cacheKey);
        if (future != null) {
            try {
                // 优化：添加8秒超时控制，避免无限等待
                return (List<PropertyHistory>) future.get(8, TimeUnit.SECONDS);
            } catch (TimeoutException e) {
                log.warn("获取缓存结果超时: deviceId={}, timeout=8s", deviceId);
                computationCache.remove(cacheKey);
                throw new ServiceException("获取设备数据超时，请稍后重试");
            } catch (InterruptedException e) {
                // 如果计算过程中出现异常，移除缓存并继续执行
                Thread.currentThread().interrupt(); // 重置中断状态
                throw new RuntimeException("获取运算结果时出错", e);
            } catch (ExecutionException e) {
                // 提取原始异常并重新抛出
                Throwable cause = e.getCause();
                if (cause instanceof ServiceException) {
                    throw (ServiceException) cause;
                } else if (cause instanceof RuntimeException) {
                    throw (RuntimeException) cause;
                } else {
                    throw new RuntimeException("获取运算结果时出错", e);
                }
            } finally {
                computationCache.remove(cacheKey);
            }
        }
        CompletableFuture<?> newFuture = CompletableFuture.supplyAsync(() -> {
            // 在异步线程中设置安全上下文
            SecurityContextHolder.getContext().setAuthentication(authentication);
            try {
                return handleStatistic.handle(String.valueOf(deviceId));
            } catch (Exception e) {
                SecurityContextHolder.clearContext();
                // 如果是ServiceException，直接抛出
                if (e instanceof ServiceException) {
                    throw (ServiceException) e;
                }
                // 其他异常包装后抛出
                throw new RuntimeException("执行计算时出错", e);
            } finally {
                computationCache.remove(cacheKey);
            }
        });
        CompletableFuture<?> existingFuture = computationCache.putIfAbsent(cacheKey, newFuture);
        if (existingFuture != null) {
            // 如果其他线程已经创建了任务，使用已有任务
            try {
                // 优化：添加8秒超时控制，避免无限等待
                return (List<PropertyHistory>) existingFuture.get(8, TimeUnit.SECONDS);
            } catch (TimeoutException e) {
                log.warn("获取已有任务结果超时: deviceId={}, timeout=8s", deviceId);
                computationCache.remove(cacheKey);
                throw new ServiceException("获取设备数据超时，请稍后重试");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException("获取缓存结果时出错", e);
            } catch (ExecutionException e) {
                // 提取原始异常并重新抛出
                Throwable cause = e.getCause();
                if (cause instanceof ServiceException) {
                    throw (ServiceException) cause;
                } else if (cause instanceof RuntimeException) {
                    throw (RuntimeException) cause;
                } else {
                    throw new RuntimeException("获取缓存结果时出错", e);
                }
            } finally {
                computationCache.remove(cacheKey);
            }
        }

        // 使用新创建的任务并等待结果
        try {
            // 优化：添加8秒超时控制，避免无限等待
            return (List<PropertyHistory>) newFuture.get(8, TimeUnit.SECONDS);
        } catch (TimeoutException e) {
            log.warn("执行新任务超时: deviceId={}, timeout=8s", deviceId);
            computationCache.remove(cacheKey);
            throw new ServiceException("获取设备数据超时，请稍后重试");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("计算日期序列时出错", e);
        } catch (ExecutionException e) {
            // 提取原始异常并重新抛出
            Throwable cause = e.getCause();
            if (cause instanceof ServiceException) {
                throw (ServiceException) cause;
            } else if (cause instanceof RuntimeException) {
                throw (RuntimeException) cause;
            } else {
                throw new RuntimeException("计算日期序列时出错", e);
            }
        } finally {
            computationCache.remove(cacheKey);
            // 可选：计算完成后保留结果一段时间，然后移除Future
            // 但保留缓存键和实际结果可以提高后续访问性能
        }
    }

    @ApiOperation("查询设备实时数据（旧版，已废弃）")
    @Deprecated
    @GetMapping("/realtime/old/{deviceId}")
    public AjaxResult getRealTimeDataOld(@PathVariable("deviceId") Long deviceId) {
        if (deviceId == null) {
            return AjaxResult.error("设备ID不能为空");
        }
        // 构建缓存key
        String cacheKey = CacheConstants.DEVICE_REALTIME_DATA_KEY + deviceId;

        List<PropertyHistory> propertyHistories = concurrentSum(cacheKey, deviceId, id -> sumRealTimeData(Long.parseLong(id)));
        return AjaxResult.success(propertyHistories);
    }

    @ApiOperation("查询设备实时数据（统一缓存管理）")
    @GetMapping("/realtime/{deviceId}")
    public AjaxResult getRealTimeData(@PathVariable("deviceId") Long deviceId) {
        // 使用统一的缓存管理器获取设备数据
        List<PropertyHistory> data = deviceDataCacheManager.getDeviceData(deviceId);

        // 获取缓存信息，附加到返回结果中
        DeviceDataCache cacheInfo = deviceDataCacheManager.getCacheInfo(deviceId);

        // 获取设备当前状态
        String deviceStatus = deviceService.getDeviceCurrentStatus(deviceId);

        AjaxResult result = AjaxResult.success(data);
        if (cacheInfo != null) {
            result.put("collectTime", cacheInfo.getCollectDate());
            result.put("dataAge", cacheInfo.getAgeInSeconds());
        }
        result.put("deviceStatus", deviceStatus);

        return result;
    }

    @ApiOperation("清除设备缓存")
    @DeleteMapping("/cache/{deviceId}")
    @PreAuthorize("@ss.hasPermi('business:device:cache:clear')")
    public AjaxResult clearCache(@PathVariable("deviceId") Long deviceId) {
        deviceDataCacheManager.invalidateCache(deviceId);
        return AjaxResult.success("缓存已清除");
    }

    @ApiOperation("获取缓存统计信息")
    @GetMapping("/cache/stats")
    @PreAuthorize("@ss.hasPermi('business:device:cache:stats')")
    public AjaxResult getCacheStats() {
        DeviceDataCacheManager.CacheStatistics stats = deviceDataCacheManager.getStatistics();
        return AjaxResult.success(stats);
    }

    @ApiOperation("获取设备缓存详情")
    @GetMapping("/cache/info/{deviceId}")
    @PreAuthorize("@ss.hasPermi('business:device:cache:query')")
    public AjaxResult getCacheInfo(@PathVariable("deviceId") Long deviceId) {
        DeviceDataCache cacheInfo = deviceDataCacheManager.getCacheInfo(deviceId);

        if (cacheInfo == null) {
            return AjaxResult.error("该设备无缓存数据");
        }

        Map<String, Object> result = new HashMap<>();
        result.put("deviceId", cacheInfo.getDeviceId());
        result.put("collectTime", cacheInfo.getCollectDate());
        result.put("dataAge", cacheInfo.getAgeInSeconds());
        result.put("dataCount", cacheInfo.getData() != null ? cacheInfo.getData().size() : 0);

        return AjaxResult.success(result);
    }

    @ApiOperation("获取参数的历史数据（支持日/周模式）")
    @GetMapping("/history/{deviceId}/{propertyId}")
    public AjaxResult getPropertyHistory(
            @ApiParam(value = "设备ID", required = true)
            @PathVariable("deviceId") Long deviceId,
            @ApiParam(value = "属性ID", required = true)
            @PathVariable("propertyId") Long propertyId,
            @ApiParam(value = "查询日期（YYYY-MM-DD格式）", example = "2025-08-20", required = true)
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date startTime,
            @ApiParam(value = "日期类型：day=日（按20分钟采样），week=周（按天采样）", allowableValues = "day,week", example = "day")
            @RequestParam(defaultValue = "day") String dateType) {

        try {
            PropertyHistoryResponse response;
            if ("week".equals(dateType)) {
                // 获取最近7天的数据（按天采样）
                response = bsDeviceDataService.getPropertyHistoryByWeek(deviceId, propertyId, startTime);
            } else {
                // 默认获取指定日期的数据（按20分钟采样）
                response = bsDeviceDataService.getPropertyHistoryByDate(deviceId, propertyId, startTime);
            }
            return AjaxResult.success(response);
        } catch (Exception e) {
            log.error("获取设备参数历史数据失败: deviceId={}, propertyId={}, date={}, dateType={}",
                     deviceId, propertyId, startTime, dateType, e);
            return AjaxResult.error("获取历史数据失败: " + e.getMessage());
        }
    }

    @ApiOperation("获取设备所有参数历史数据, 取当月数据每日聚合")
    @GetMapping("/total/history/{deviceId}")
    public AjaxResult getDeviceTotalHistory(@PathVariable("deviceId") Long deviceId) {
        return AjaxResult.success(bsDeviceDataService.getTotalPropertyHistory(deviceId));
    }

    @ApiOperation("导出设备图表历史数据（横向格式）")
    @Log(title = "设备历史数据", businessType = BusinessType.EXPORT)
    @PostMapping("/chart/history/export")
    public void exportDeviceChartHistory(
            HttpServletResponse response,
            @RequestParam("deviceId") Long deviceId,
            @RequestParam(value = "date", required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date date,
            @RequestParam(value = "dateType", defaultValue = "day") String dateType) {

        try {
            // 1. 查询设备信息
            BsDevice device = deviceService.selectBsDeviceById(deviceId);
            if (device == null) {
                throw new ServiceException("设备不存在");
            }

            // 2. 查询硬件配置
            BsHardware hardware = hardwareService.selectBsHardwareById(device.getHardwareId());
            if (hardware == null || hardware.getBsHardwarePropertyList() == null) {
                throw new ServiceException("设备硬件配置不存在");
            }

            // 3. 查询产品配置
            ProductWrapper product = productService.selectBsProductById(hardware.getProductId());
            if (product == null || product.getProperties() == null) {
                throw new ServiceException("产品配置不存在");
            }

            // 4. 确定查询日期
            Date queryDate = date != null ? date : new Date();

            // 5. 收集需要导出的参数及其历史数据
            List<PropertyDataForExport> propertyDataList = new ArrayList<>();

            for (BsHardwareProperty property : hardware.getBsHardwarePropertyList()) {
                // 获取产品属性配置
                BsProductProperty config = product.getProperties().stream()
                        .filter(p -> p.getCode().equals(property.getCode()))
                        .findFirst()
                        .orElse(null);

                // 只处理配置了isChart='1'的参数
                if (config == null || !"1".equals(config.getIsChart())) {
                    continue;
                }

                // 查询该参数的历史数据
                PropertyHistoryResponse historyResponse;
                if ("week".equals(dateType)) {
                    historyResponse = bsDeviceDataService.getPropertyHistoryByWeek(
                            deviceId, property.getId(), queryDate);
                } else {
                    historyResponse = bsDeviceDataService.getPropertyHistoryByDate(
                            deviceId, property.getId(), queryDate);
                }

                PropertyDataForExport propertyData = new PropertyDataForExport();
                propertyData.setPropertyName(property.getName());
                propertyData.setPropertyUnit(property.getUnit());
                propertyData.setHistoryData(historyResponse.getData());

                propertyDataList.add(propertyData);
            }

            if (propertyDataList.isEmpty()) {
                throw new ServiceException("没有可导出的图表数据");
            }

            // 6. 构建横向数据结构
            exportChartDataToExcel(response, device, propertyDataList, queryDate, dateType);

        } catch (Exception e) {
            log.error("导出设备图表历史数据失败: deviceId={}, date={}, dateType={}",
                    deviceId, date, dateType, e);
            throw new ServiceException("导出失败: " + e.getMessage());
        }
    }

    /**
     * 导出图表数据到Excel(横向格式)
     */
    private void exportChartDataToExcel(HttpServletResponse response, BsDevice device,
                                       List<PropertyDataForExport> propertyDataList,
                                       Date queryDate, String dateType) throws IOException {

        // 使用Apache POI手动构建Excel
        org.apache.poi.ss.usermodel.Workbook workbook = new org.apache.poi.xssf.usermodel.XSSFWorkbook();
        org.apache.poi.ss.usermodel.Sheet sheet = workbook.createSheet("设备历史数据");

        // 创建表头样式
        org.apache.poi.ss.usermodel.CellStyle headerStyle = workbook.createCellStyle();
        headerStyle.setFillForegroundColor(org.apache.poi.ss.usermodel.IndexedColors.GREY_25_PERCENT.getIndex());
        headerStyle.setFillPattern(org.apache.poi.ss.usermodel.FillPatternType.SOLID_FOREGROUND);
        headerStyle.setBorderBottom(org.apache.poi.ss.usermodel.BorderStyle.THIN);
        headerStyle.setBorderTop(org.apache.poi.ss.usermodel.BorderStyle.THIN);
        headerStyle.setBorderLeft(org.apache.poi.ss.usermodel.BorderStyle.THIN);
        headerStyle.setBorderRight(org.apache.poi.ss.usermodel.BorderStyle.THIN);
        org.apache.poi.ss.usermodel.Font headerFont = workbook.createFont();
        headerFont.setBold(true);
        headerStyle.setFont(headerFont);

        // 创建数据样式
        org.apache.poi.ss.usermodel.CellStyle dataStyle = workbook.createCellStyle();
        dataStyle.setBorderBottom(org.apache.poi.ss.usermodel.BorderStyle.THIN);
        dataStyle.setBorderTop(org.apache.poi.ss.usermodel.BorderStyle.THIN);
        dataStyle.setBorderLeft(org.apache.poi.ss.usermodel.BorderStyle.THIN);
        dataStyle.setBorderRight(org.apache.poi.ss.usermodel.BorderStyle.THIN);

        // 1. 创建表头行
        org.apache.poi.ss.usermodel.Row headerRow = sheet.createRow(0);
        org.apache.poi.ss.usermodel.Cell timeHeaderCell = headerRow.createCell(0);
        timeHeaderCell.setCellValue("时间");
        timeHeaderCell.setCellStyle(headerStyle);

        for (int i = 0; i < propertyDataList.size(); i++) {
            PropertyDataForExport propertyData = propertyDataList.get(i);
            org.apache.poi.ss.usermodel.Cell cell = headerRow.createCell(i + 1);
            String headerText = propertyData.getPropertyName();
            if (propertyData.getPropertyUnit() != null && !propertyData.getPropertyUnit().isEmpty()) {
                headerText += "(" + propertyData.getPropertyUnit() + ")";
            }
            cell.setCellValue(headerText);
            cell.setCellStyle(headerStyle);
        }

        // 2. 收集所有唯一的时间点
        Set<String> allTimePoints = new LinkedHashSet<>();
        for (PropertyDataForExport propertyData : propertyDataList) {
            if (propertyData.getHistoryData() != null) {
                for (PropertyHistoryResponse.PropertyHistoryData data : propertyData.getHistoryData()) {
                    allTimePoints.add(data.getTime());
                }
            }
        }

        // 3. 填充数据行
        int rowIndex = 1;
        for (String timePoint : allTimePoints) {
            org.apache.poi.ss.usermodel.Row dataRow = sheet.createRow(rowIndex++);

            // 时间列
            org.apache.poi.ss.usermodel.Cell timeCell = dataRow.createCell(0);
            timeCell.setCellValue(timePoint);
            timeCell.setCellStyle(dataStyle);

            // 各参数值列
            for (int i = 0; i < propertyDataList.size(); i++) {
                PropertyDataForExport propertyData = propertyDataList.get(i);
                org.apache.poi.ss.usermodel.Cell cell = dataRow.createCell(i + 1);
                cell.setCellStyle(dataStyle);

                // 查找该时间点的数据
                if (propertyData.getHistoryData() != null) {
                    PropertyHistoryResponse.PropertyHistoryData matchedData = propertyData.getHistoryData().stream()
                            .filter(d -> timePoint.equals(d.getTime()))
                            .findFirst()
                            .orElse(null);

                    if (matchedData != null && matchedData.getValue() != null) {
                        cell.setCellValue(matchedData.getValue().doubleValue());
                    } else {
                        cell.setCellValue("");
                    }
                } else {
                    cell.setCellValue("");
                }
            }
        }

        // 4. 自动调整列宽
        for (int i = 0; i <= propertyDataList.size(); i++) {
            sheet.autoSizeColumn(i);
        }

        // 5. 设置响应头
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
        String fileName = String.format("设备历史数据_%s_%s.xlsx", device.getCode(), sdf.format(queryDate));
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");
        response.setHeader("Content-disposition", "attachment;filename*=utf-8''" +
                java.net.URLEncoder.encode(fileName, "UTF-8"));

        // 6. 写入响应流
        workbook.write(response.getOutputStream());
        workbook.close();
    }

    /**
     * 参数数据导出辅助类
     */
    private static class PropertyDataForExport {
        private String propertyName;
        private String propertyUnit;
        private List<PropertyHistoryResponse.PropertyHistoryData> historyData;

        public String getPropertyName() {
            return propertyName;
        }

        public void setPropertyName(String propertyName) {
            this.propertyName = propertyName;
        }

        public String getPropertyUnit() {
            return propertyUnit;
        }

        public void setPropertyUnit(String propertyUnit) {
            this.propertyUnit = propertyUnit;
        }

        public List<PropertyHistoryResponse.PropertyHistoryData> getHistoryData() {
            return historyData;
        }

        public void setHistoryData(List<PropertyHistoryResponse.PropertyHistoryData> historyData) {
            this.historyData = historyData;
        }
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
