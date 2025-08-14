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
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.constants.SpecialUser;
import com.ruoyi.utils.BelongUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import com.ruoyi.business.device.domain.BsDeviceAlert;
import com.ruoyi.business.device.service.IBsDeviceAlertService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 设备报警记录Controller
 * 
 * @author hongru
 * @date 2025-04-11
 */
@Api(tags = "设备报警记录")
@RestController
@RequestMapping("/device/alert")
public class BsDeviceAlertController extends BaseController {
    @Resource
    private IBsDeviceAlertService bsDeviceAlertService;
    @Resource
    private BelongUtil belongUtil;

    @ApiOperation("获取当前告警列表")
    @GetMapping("/list/current")
    public AjaxResult getCurrentAlertList() {
        // 获取用户有权限访问的设备ID列表
        List<Long> deviceIds = null;
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            deviceIds = belongUtil.getBelongDeviceIds();
        }
        return AjaxResult.success(bsDeviceAlertService.getCurrentAlertList(deviceIds));
    }

    @ApiOperation("查询设备报警记录列表")
    @PreAuthorize("@ss.hasPermi('device:alert:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsDeviceAlert bsDeviceAlert) {
        // 获取用户有权限访问的设备ID列表
        List<Long> deviceIds = null;
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            deviceIds = belongUtil.getBelongDeviceIds();
        }
        startPage();
        List<BsDeviceAlert> list = bsDeviceAlertService.selectBsDeviceAlertList(bsDeviceAlert, deviceIds);
        return getDataTable(list);
    }

    @ApiOperation("导出设备报警记录列表")
    @PreAuthorize("@ss.hasPermi('device:alert:export')")
    @Log(title = "设备报警记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsDeviceAlert bsDeviceAlert) {
        // 获取用户有权限访问的设备ID列表
        List<Long> deviceIds = null;
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            deviceIds = belongUtil.getBelongDeviceIds();
        }
        List<BsDeviceAlert> list = bsDeviceAlertService.selectBsDeviceAlertList(bsDeviceAlert, deviceIds);
        ExcelUtil<BsDeviceAlert> util = new ExcelUtil<BsDeviceAlert>(BsDeviceAlert.class);
        util.exportExcel(response, list, "设备报警记录数据");
    }

    @ApiOperation("获取设备报警记录详细信息")
    @PreAuthorize("@ss.hasPermi('device:alert:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsDeviceAlertService.selectBsDeviceAlertById(id));
    }

    @ApiOperation("新增设备报警记录")
    @PreAuthorize("@ss.hasPermi('device:alert:add')")
    @Log(title = "设备报警记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsDeviceAlert bsDeviceAlert) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsDeviceAlert.setCreateBy(username);
        bsDeviceAlert.setCreateTime(nowDate);
        bsDeviceAlert.setUpdateBy(username);
        bsDeviceAlert.setUpdateTime(nowDate);
        return toAjax(bsDeviceAlertService.insertBsDeviceAlert(bsDeviceAlert));
    }

    @ApiOperation("批量新增设备报警记录")
    @PreAuthorize("@ss.hasPermi('device:alert:add')")
    @Log(title = "设备报警记录", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsDeviceAlert> bsDeviceAlertList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsDeviceAlertList).forEach(bsDeviceAlert -> {
            bsDeviceAlert.setCreateBy(username);
            bsDeviceAlert.setCreateTime(nowDate);
            bsDeviceAlert.setUpdateBy(username);
            bsDeviceAlert.setUpdateTime(nowDate);
        });
        return toAjax(bsDeviceAlertService.insertBsDeviceAlertBatch(bsDeviceAlertList));
    }

    @ApiOperation("修改设备报警记录")
    @PreAuthorize("@ss.hasPermi('device:alert:edit')")
    @Log(title = "设备报警记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsDeviceAlert bsDeviceAlert) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsDeviceAlert.setUpdateBy(username);
        bsDeviceAlert.setUpdateTime(nowDate);
        return toAjax(bsDeviceAlertService.updateBsDeviceAlert(bsDeviceAlert));
    }

    @ApiOperation("批量修改设备报警记录")
    @PreAuthorize("@ss.hasPermi('device:alert:edit')")
    @Log(title = "设备报警记录", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsDeviceAlert> bsDeviceAlertList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsDeviceAlertList).forEach(bsDeviceAlert -> {
            bsDeviceAlert.setUpdateBy(username);
            bsDeviceAlert.setUpdateTime(nowDate);
        });
        return toAjax(bsDeviceAlertService.updateBsDeviceAlertBatch(bsDeviceAlertList));
    }

    @ApiOperation("删除设备报警记录")
    @PreAuthorize("@ss.hasPermi('device:alert:remove')")
    @Log(title = "设备报警记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsDeviceAlertService.deleteBsDeviceAlertByIds(ids));
    }
}
