package com.ruoyi.business.project.controller;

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
import com.ruoyi.business.project.domain.BsProductMonitor;
import com.ruoyi.business.project.service.IBsProductMonitorService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 生产管理Controller
 * 
 * @author hongru
 * @date 2025-02-18
 */
@Api(tags = "生产管理")
@RestController
@RequestMapping("/business/product_monitor")
public class BsProductMonitorController extends BaseController {
    @Resource
    private IBsProductMonitorService bsProductMonitorService;

    @ApiOperation("查询生产管理列表")
    @PreAuthorize("@ss.hasPermi('business:product_monitor:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsProductMonitor bsProductMonitor) {
        startPage();
        List<BsProductMonitor> list = bsProductMonitorService.selectBsProductMonitorList(bsProductMonitor);
        return getDataTable(list);
    }

    @ApiOperation("导出生产管理列表")
    @PreAuthorize("@ss.hasPermi('business:product_monitor:export')")
    @Log(title = "生产管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsProductMonitor bsProductMonitor) {
        List<BsProductMonitor> list = bsProductMonitorService.selectBsProductMonitorList(bsProductMonitor);
        ExcelUtil<BsProductMonitor> util = new ExcelUtil<BsProductMonitor>(BsProductMonitor.class);
        util.exportExcel(response, list, "生产管理数据");
    }

    @ApiOperation("获取生产管理详细信息")
    @PreAuthorize("@ss.hasPermi('business:product_monitor:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsProductMonitorService.selectBsProductMonitorById(id));
    }

    @ApiOperation("新增生产管理")
    @PreAuthorize("@ss.hasPermi('business:product_monitor:add')")
    @Log(title = "生产管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsProductMonitor bsProductMonitor) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsProductMonitor.setCreateBy(username);
        bsProductMonitor.setCreateTime(nowDate);
        bsProductMonitor.setUpdateBy(username);
        bsProductMonitor.setUpdateTime(nowDate);
        return toAjax(bsProductMonitorService.insertBsProductMonitor(bsProductMonitor));
    }

    @ApiOperation("批量新增生产管理")
    @PreAuthorize("@ss.hasPermi('business:product_monitor:add')")
    @Log(title = "生产管理", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsProductMonitor> bsProductMonitorList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsProductMonitorList).forEach(bsProductMonitor -> {
            bsProductMonitor.setCreateBy(username);
            bsProductMonitor.setCreateTime(nowDate);
            bsProductMonitor.setUpdateBy(username);
            bsProductMonitor.setUpdateTime(nowDate);
        });
        return toAjax(bsProductMonitorService.insertBsProductMonitorBatch(bsProductMonitorList));
    }

    @ApiOperation("修改生产管理")
    @PreAuthorize("@ss.hasPermi('business:product_monitor:edit')")
    @Log(title = "生产管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsProductMonitor bsProductMonitor) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsProductMonitor.setUpdateBy(username);
        bsProductMonitor.setUpdateTime(nowDate);
        return toAjax(bsProductMonitorService.updateBsProductMonitor(bsProductMonitor));
    }

    @ApiOperation("批量修改生产管理")
    @PreAuthorize("@ss.hasPermi('business:product_monitor:edit')")
    @Log(title = "生产管理", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsProductMonitor> bsProductMonitorList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsProductMonitorList).forEach(bsProductMonitor -> {
            bsProductMonitor.setUpdateBy(username);
            bsProductMonitor.setUpdateTime(nowDate);
        });
        return toAjax(bsProductMonitorService.updateBsProductMonitorBatch(bsProductMonitorList));
    }

    @ApiOperation("删除生产管理")
    @PreAuthorize("@ss.hasPermi('business:product_monitor:remove')")
    @Log(title = "生产管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsProductMonitorService.deleteBsProductMonitorByIds(ids));
    }
}
