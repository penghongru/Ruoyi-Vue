package com.ruoyi.business.after.controller;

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
import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.domain.BsHardware;
import com.ruoyi.business.device.domain.BsProductFit;
import com.ruoyi.business.device.service.IBsDeviceService;
import com.ruoyi.business.device.service.IBsHardwareService;
import com.ruoyi.business.device.service.IBsProductFitService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.constants.SpecialUser;
import com.ruoyi.utils.BelongUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import com.ruoyi.business.after.domain.BsMaintenanceConsume;
import com.ruoyi.business.after.service.IBsMaintenanceConsumeService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 维保耗材Controller
 * 
 * @author hongru
 * @date 2025-04-15
 */
@Api(tags = "维保耗材")
@RestController
@RequestMapping("/after/maintenance_consume")
public class BsMaintenanceConsumeController extends BaseController {
    @Resource
    private IBsMaintenanceConsumeService bsMaintenanceConsumeService;

    @Resource
    private BelongUtil belongUtil;

    @Resource
    private IBsDeviceService deviceService;

    @Resource
    private IBsHardwareService hardwareService;

    @Resource
    private IBsProductFitService productFitService;

    @ApiOperation("查询维保耗材列表")
    @PreAuthorize("@ss.hasPermi('after:maintenance_consume:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsMaintenanceConsume bsMaintenanceConsume) {
        // 非管理员用户只能查看归属当前用户的设备的维保耗材
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            BelongUtil.belongSet(bsMaintenanceConsume, belongUtil.getBelong());
        }
        startPage();
        List<BsMaintenanceConsume> list = bsMaintenanceConsumeService.selectBsMaintenanceConsumeList(bsMaintenanceConsume);
        return getDataTable(list);
    }

    @ApiOperation("导出维保耗材列表")
    @PreAuthorize("@ss.hasPermi('after:maintenance_consume:export')")
    @Log(title = "维保耗材", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsMaintenanceConsume bsMaintenanceConsume) {
        // 非管理员用户只能导出归属当前用户的设备的维保耗材
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            BelongUtil.belongSet(bsMaintenanceConsume, belongUtil.getBelong());
        }
        List<BsMaintenanceConsume> list = bsMaintenanceConsumeService.selectBsMaintenanceConsumeList(bsMaintenanceConsume);
        ExcelUtil<BsMaintenanceConsume> util = new ExcelUtil<BsMaintenanceConsume>(BsMaintenanceConsume.class);
        util.exportExcel(response, list, "维保耗材数据");
    }

    @ApiOperation("获取维保耗材详细信息")
    @PreAuthorize("@ss.hasPermi('after:maintenance_consume:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsMaintenanceConsumeService.selectBsMaintenanceConsumeById(id));
    }

    @ApiOperation("根据设备ID获取可选产品配件列表")
    @PreAuthorize("@ss.hasPermi('after:maintenance_consume:query')")
    @GetMapping("/available-parts/{deviceId}")
    public AjaxResult getAvailablePartsByDeviceId(@PathVariable("deviceId") Long deviceId) {
        // 1. 查询设备信息
        BsDevice device = deviceService.selectBsDeviceById(deviceId);
        if (device == null) {
            return error("设备不存在");
        }

        // 2. 查询硬件信息
        BsHardware hardware = hardwareService.selectBsHardwareById(device.getHardwareId());
        if (hardware == null) {
            return error("设备硬件信息不存在");
        }

        // 3. 查询产品配件列表
        BsProductFit query = new BsProductFit();
        query.setProductId(hardware.getProductId());
        List<BsProductFit> productFitList = productFitService.selectBsProductFitList(query);

        return success(productFitList);
    }

    @ApiOperation("新增维保耗材")
    @PreAuthorize("@ss.hasPermi('after:maintenance_consume:add')")
    @Log(title = "维保耗材", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsMaintenanceConsume bsMaintenanceConsume) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsMaintenanceConsume.setCreateBy(username);
        bsMaintenanceConsume.setCreateTime(nowDate);
        bsMaintenanceConsume.setUpdateBy(username);
        bsMaintenanceConsume.setUpdateTime(nowDate);
        return toAjax(bsMaintenanceConsumeService.insertBsMaintenanceConsume(bsMaintenanceConsume));
    }

    @ApiOperation("批量新增维保耗材")
    @PreAuthorize("@ss.hasPermi('after:maintenance_consume:add')")
    @Log(title = "维保耗材", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsMaintenanceConsume> bsMaintenanceConsumeList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsMaintenanceConsumeList).forEach(bsMaintenanceConsume -> {
            bsMaintenanceConsume.setCreateBy(username);
            bsMaintenanceConsume.setCreateTime(nowDate);
            bsMaintenanceConsume.setUpdateBy(username);
            bsMaintenanceConsume.setUpdateTime(nowDate);
        });
        return toAjax(bsMaintenanceConsumeService.insertBsMaintenanceConsumeBatch(bsMaintenanceConsumeList));
    }

    @ApiOperation("修改维保耗材")
    @PreAuthorize("@ss.hasPermi('after:maintenance_consume:edit')")
    @Log(title = "维保耗材", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsMaintenanceConsume bsMaintenanceConsume) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsMaintenanceConsume.setUpdateBy(username);
        bsMaintenanceConsume.setUpdateTime(nowDate);
        return toAjax(bsMaintenanceConsumeService.updateBsMaintenanceConsume(bsMaintenanceConsume));
    }

    @ApiOperation("批量修改维保耗材")
    @PreAuthorize("@ss.hasPermi('after:maintenance_consume:edit')")
    @Log(title = "维保耗材", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsMaintenanceConsume> bsMaintenanceConsumeList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsMaintenanceConsumeList).forEach(bsMaintenanceConsume -> {
            bsMaintenanceConsume.setUpdateBy(username);
            bsMaintenanceConsume.setUpdateTime(nowDate);
        });
        return toAjax(bsMaintenanceConsumeService.updateBsMaintenanceConsumeBatch(bsMaintenanceConsumeList));
    }

    @ApiOperation("删除维保耗材")
    @PreAuthorize("@ss.hasPermi('after:maintenance_consume:remove')")
    @Log(title = "维保耗材", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsMaintenanceConsumeService.deleteBsMaintenanceConsumeByIds(ids));
    }
}
