package com.ruoyi.business.statistic.controller;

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
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import com.ruoyi.business.statistic.domain.BsStatisticDeviceStatus;
import com.ruoyi.business.statistic.service.IBsStatisticDeviceStatusService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 设备状态统计报表Controller
 * 
 * @author hongru
 * @date 2025-02-19
 */
@Api(tags = "设备状态统计报表")
@RestController
@RequestMapping("/business/statistic_device_status")
public class BsStatisticDeviceStatusController extends BaseController {
    @Resource
    private IBsStatisticDeviceStatusService bsStatisticDeviceStatusService;

    @ApiOperation("查询设备状态统计报表列表")
    @PreAuthorize("@ss.hasPermi('business:statistic_device_status:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsStatisticDeviceStatus bsStatisticDeviceStatus) {
        startPage();
        List<BsStatisticDeviceStatus> list = bsStatisticDeviceStatusService.selectBsStatisticDeviceStatusList(bsStatisticDeviceStatus);
        return getDataTable(list);
    }

    @ApiOperation("导出设备状态统计报表列表")
    @PreAuthorize("@ss.hasPermi('business:statistic_device_status:export')")
    @Log(title = "设备状态统计报表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsStatisticDeviceStatus bsStatisticDeviceStatus) {
        List<BsStatisticDeviceStatus> list = bsStatisticDeviceStatusService.selectBsStatisticDeviceStatusList(bsStatisticDeviceStatus);
        ExcelUtil<BsStatisticDeviceStatus> util = new ExcelUtil<BsStatisticDeviceStatus>(BsStatisticDeviceStatus.class);
        util.exportExcel(response, list, "设备状态统计报表数据");
    }

    @ApiOperation("获取设备状态统计报表详细信息")
    @PreAuthorize("@ss.hasPermi('business:statistic_device_status:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsStatisticDeviceStatusService.selectBsStatisticDeviceStatusById(id));
    }

    @ApiOperation("新增设备状态统计报表")
    @PreAuthorize("@ss.hasPermi('business:statistic_device_status:add')")
    @Log(title = "设备状态统计报表", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsStatisticDeviceStatus bsStatisticDeviceStatus) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsStatisticDeviceStatus.setCreateBy(username);
        bsStatisticDeviceStatus.setCreateTime(nowDate);
        bsStatisticDeviceStatus.setUpdateBy(username);
        bsStatisticDeviceStatus.setUpdateTime(nowDate);
        return toAjax(bsStatisticDeviceStatusService.insertBsStatisticDeviceStatus(bsStatisticDeviceStatus));
    }

    @ApiOperation("批量新增设备状态统计报表")
    @PreAuthorize("@ss.hasPermi('business:statistic_device_status:add')")
    @Log(title = "设备状态统计报表", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsStatisticDeviceStatus> bsStatisticDeviceStatusList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsStatisticDeviceStatusList).forEach(bsStatisticDeviceStatus -> {
            bsStatisticDeviceStatus.setCreateBy(username);
            bsStatisticDeviceStatus.setCreateTime(nowDate);
            bsStatisticDeviceStatus.setUpdateBy(username);
            bsStatisticDeviceStatus.setUpdateTime(nowDate);
        });
        return toAjax(bsStatisticDeviceStatusService.insertBsStatisticDeviceStatusBatch(bsStatisticDeviceStatusList));
    }

    @ApiOperation("修改设备状态统计报表")
    @PreAuthorize("@ss.hasPermi('business:statistic_device_status:edit')")
    @Log(title = "设备状态统计报表", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsStatisticDeviceStatus bsStatisticDeviceStatus) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsStatisticDeviceStatus.setUpdateBy(username);
        bsStatisticDeviceStatus.setUpdateTime(nowDate);
        return toAjax(bsStatisticDeviceStatusService.updateBsStatisticDeviceStatus(bsStatisticDeviceStatus));
    }

    @ApiOperation("批量修改设备状态统计报表")
    @PreAuthorize("@ss.hasPermi('business:statistic_device_status:edit')")
    @Log(title = "设备状态统计报表", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsStatisticDeviceStatus> bsStatisticDeviceStatusList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsStatisticDeviceStatusList).forEach(bsStatisticDeviceStatus -> {
            bsStatisticDeviceStatus.setUpdateBy(username);
            bsStatisticDeviceStatus.setUpdateTime(nowDate);
        });
        return toAjax(bsStatisticDeviceStatusService.updateBsStatisticDeviceStatusBatch(bsStatisticDeviceStatusList));
    }

    @ApiOperation("删除设备状态统计报表")
    @PreAuthorize("@ss.hasPermi('business:statistic_device_status:remove')")
    @Log(title = "设备状态统计报表", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsStatisticDeviceStatusService.deleteBsStatisticDeviceStatusByIds(ids));
    }
}
