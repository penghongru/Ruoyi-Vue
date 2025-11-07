package com.ruoyi.business.device.controller;

import java.util.Date;
import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.business.device.domain.BsDeviceOperationLog;
import com.ruoyi.business.device.service.IBsDeviceOperationLogService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.utils.BelongUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 设备启停操作日志Controller
 * 
 * @author system
 * @date 2025-01-20
 */
@Api(tags = "设备启停操作日志")
@RestController
@RequestMapping("/device/operation_log")
public class BsDeviceOperationLogController extends BaseController {
    @Resource
    private IBsDeviceOperationLogService bsDeviceOperationLogService;
    
    @Resource
    private BelongUtil belongUtil;

    /**
     * 查询设备启停操作日志列表
     */
    @ApiOperation("查询设备启停操作日志列表")
    @PreAuthorize("@ss.hasPermi('device:operation_log:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsDeviceOperationLog bsDeviceOperationLog) {
        // 设置数据归属过滤
        BelongUtil.belongSet(bsDeviceOperationLog, belongUtil.getBelong());
        startPage();
        List<BsDeviceOperationLog> list = bsDeviceOperationLogService.selectBsDeviceOperationLogList(bsDeviceOperationLog);
        return getDataTable(list);
    }

    /**
     * 根据设备ID查询操作日志列表
     */
    @ApiOperation("根据设备ID查询操作日志列表")
    @PreAuthorize("@ss.hasPermi('device:operation_log:list')")
    @GetMapping("/device/{deviceId}")
    public AjaxResult listByDeviceId(@PathVariable("deviceId") Long deviceId) {
        List<BsDeviceOperationLog> list = bsDeviceOperationLogService.selectBsDeviceOperationLogByDeviceId(deviceId);
        return success(list);
    }

    /**
     * 导出设备启停操作日志列表
     */
    @ApiOperation("导出设备启停操作日志列表")
    @PreAuthorize("@ss.hasPermi('device:operation_log:export')")
    @Log(title = "设备启停操作日志", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsDeviceOperationLog bsDeviceOperationLog) {
        // 设置数据归属过滤
        BelongUtil.belongSet(bsDeviceOperationLog, belongUtil.getBelong());
        List<BsDeviceOperationLog> list = bsDeviceOperationLogService.selectBsDeviceOperationLogList(bsDeviceOperationLog);
        ExcelUtil<BsDeviceOperationLog> util = new ExcelUtil<BsDeviceOperationLog>(BsDeviceOperationLog.class);
        util.exportExcel(response, list, "设备启停操作日志数据");
    }

    /**
     * 获取设备启停操作日志详细信息
     */
    @ApiOperation("获取设备启停操作日志详细信息")
    @PreAuthorize("@ss.hasPermi('device:operation_log:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsDeviceOperationLogService.selectBsDeviceOperationLogById(id));
    }

    /**
     * 新增设备启停操作日志
     */
    @ApiOperation("新增设备启停操作日志")
    @PreAuthorize("@ss.hasPermi('device:operation_log:add')")
    @Log(title = "设备启停操作日志", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsDeviceOperationLog bsDeviceOperationLog) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsDeviceOperationLog.setCreateBy(username);
        bsDeviceOperationLog.setCreateTime(nowDate);
        bsDeviceOperationLog.setUpdateBy(username);
        bsDeviceOperationLog.setUpdateTime(nowDate);
        
        // 设置数据归属
        BelongUtil.belongSet(bsDeviceOperationLog, belongUtil.getBelong());
        
        return toAjax(bsDeviceOperationLogService.insertBsDeviceOperationLog(bsDeviceOperationLog));
    }

    /**
     * 修改设备启停操作日志
     */
    @ApiOperation("修改设备启停操作日志")
    @PreAuthorize("@ss.hasPermi('device:operation_log:edit')")
    @Log(title = "设备启停操作日志", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsDeviceOperationLog bsDeviceOperationLog) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsDeviceOperationLog.setUpdateBy(username);
        bsDeviceOperationLog.setUpdateTime(nowDate);
        
        // 设置数据归属
        BelongUtil.belongSet(bsDeviceOperationLog, belongUtil.getBelong());
        
        return toAjax(bsDeviceOperationLogService.updateBsDeviceOperationLog(bsDeviceOperationLog));
    }

    /**
     * 删除设备启停操作日志
     */
    @ApiOperation("删除设备启停操作日志")
    @PreAuthorize("@ss.hasPermi('device:operation_log:remove')")
    @Log(title = "设备启停操作日志", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsDeviceOperationLogService.deleteBsDeviceOperationLogByIds(ids));
    }
}

