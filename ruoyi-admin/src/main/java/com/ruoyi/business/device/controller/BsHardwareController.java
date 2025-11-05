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
import com.ruoyi.iot.collector.DeviceDataCollector;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import com.ruoyi.business.device.domain.BsHardware;
import com.ruoyi.business.device.service.IBsHardwareService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 硬件管理Controller
 * 
 * @author hongru
 * @date 2025-02-18
 */
@Api(tags = "硬件管理")
@RestController
@RequestMapping("/business/hardware")
public class BsHardwareController extends BaseController {
    @Resource
    private IBsHardwareService bsHardwareService;

    @Resource
    private DeviceDataCollector deviceDataCollector;

    @ApiOperation("检查设备编码是否存在")
    @GetMapping("/code/check/{code}")
    public AjaxResult checkCodeExist(@PathVariable("code") String code) {
        return AjaxResult.success(bsHardwareService.checkCodeExist(code));
    }

    @ApiOperation("查询硬件管理列表")
    @PreAuthorize("@ss.hasPermi('business:hardware:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsHardware bsHardware) {
        startPage();
        List<BsHardware> list = bsHardwareService.selectBsHardwareList(bsHardware);
        return getDataTable(list);
    }

    @ApiOperation("导出硬件管理列表")
    @PreAuthorize("@ss.hasPermi('business:hardware:export')")
    @Log(title = "硬件管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsHardware bsHardware) {
        List<BsHardware> list = bsHardwareService.selectBsHardwareList(bsHardware);
        ExcelUtil<BsHardware> util = new ExcelUtil<BsHardware>(BsHardware.class);
        util.exportExcel(response, list, "硬件管理数据");
    }

    @ApiOperation("获取硬件管理详细信息")
    @PreAuthorize("@ss.hasPermi('business:hardware:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsHardwareService.selectBsHardwareById(id));
    }

    @ApiOperation("新增硬件管理")
    @PreAuthorize("@ss.hasPermi('business:hardware:add')")
    @Log(title = "硬件管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsHardware bsHardware) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsHardware.setCreateBy(username);
        bsHardware.setCreateTime(nowDate);
        bsHardware.setUpdateBy(username);
        bsHardware.setUpdateTime(nowDate);
        return toAjax(bsHardwareService.insertBsHardware(bsHardware));
    }

    @ApiOperation("批量新增硬件管理")
    @PreAuthorize("@ss.hasPermi('business:hardware:add')")
    @Log(title = "硬件管理", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsHardware> bsHardwareList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsHardwareList).forEach(bsHardware -> {
            bsHardware.setCreateBy(username);
            bsHardware.setCreateTime(nowDate);
            bsHardware.setUpdateBy(username);
            bsHardware.setUpdateTime(nowDate);
        });
        return toAjax(bsHardwareService.insertBsHardwareBatch(bsHardwareList));
    }

    @ApiOperation("修改硬件管理")
    @PreAuthorize("@ss.hasPermi('business:hardware:edit')")
    @Log(title = "硬件管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsHardware bsHardware) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsHardware.setUpdateBy(username);
        bsHardware.setUpdateTime(nowDate);
        int result = bsHardwareService.updateBsHardware(bsHardware);

        // 修改成功后刷新缓存
        if (result > 0) {
            deviceDataCollector.refreshHardwareCache(bsHardware.getId());
        }

        return toAjax(result);
    }

    @ApiOperation("批量修改硬件管理")
    @PreAuthorize("@ss.hasPermi('business:hardware:edit')")
    @Log(title = "硬件管理", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsHardware> bsHardwareList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsHardwareList).forEach(bsHardware -> {
            bsHardware.setUpdateBy(username);
            bsHardware.setUpdateTime(nowDate);
        });
        int result = bsHardwareService.updateBsHardwareBatch(bsHardwareList);

        // 批量修改成功后刷新所有缓存
        if (result > 0) {
            deviceDataCollector.refreshHardwareCache(null);
        }

        return toAjax(result);
    }

    @ApiOperation("刷新硬件缓存")
    @PreAuthorize("@ss.hasPermi('business:hardware:edit')")
    @PostMapping("/refreshCache")
    public AjaxResult refreshCache(Long id) {
        deviceDataCollector.refreshHardwareCache(id);
        if (id == null) {
            return AjaxResult.success("已刷新所有硬件缓存");
        } else {
            return AjaxResult.success("已刷新硬件缓存: " + id);
        }
    }

    @ApiOperation("获取硬件缓存统计信息")
    @PreAuthorize("@ss.hasPermi('business:hardware:list')")
    @GetMapping("/cacheStats")
    public AjaxResult getCacheStats() {
        String stats = deviceDataCollector.getHardwareCacheStats();
        return AjaxResult.success(stats);
    }

    @ApiOperation("删除硬件管理")
    @PreAuthorize("@ss.hasPermi('business:hardware:remove')")
    @Log(title = "硬件管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsHardwareService.deleteBsHardwareByIds(ids));
    }
}
