package com.ruoyi.business.iot.controller;

import java.util.Date;
import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import com.ruoyi.business.iot.domain.BsDeviceData;
import com.ruoyi.business.iot.service.IBsDeviceDataService;
import com.ruoyi.business.iot.util.TDengineJdbcUtil;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import java.util.concurrent.TimeUnit;
import java.util.Calendar;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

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
    
    @Resource
    private TDengineJdbcUtil tdengineJdbcUtil;

    @ApiOperation("查询设备实时数据")
    @GetMapping("/realtime/{deviceId}")
    public AjaxResult getRealTimeData(@PathVariable("deviceId") Long deviceId) {
        return AjaxResult.success(bsDeviceDataService.getRealTimeData(deviceId));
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
        
        // 如果没有提供时间范围，则保持原有逻辑，取最新30条
        if (startTime == null && endTime == null) {
            return AjaxResult.success(bsDeviceDataService.getPropertyHistory(deviceId, propertyId));
        }
        
        // 如果提供了时间范围，则根据范围获取聚合数据
        AjaxResult result = AjaxResult.success();
        
        // 计算时间范围天数
        long diffInMillies = (endTime != null ? endTime.getTime() : System.currentTimeMillis()) - 
                             (startTime != null ? startTime.getTime() : 0);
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

    @ApiOperation("获取设备所有参数历史数据, 取最新30条")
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
}
