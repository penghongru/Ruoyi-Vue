package com.ruoyi.business.controller;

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
import com.ruoyi.business.domain.Waste;
import com.ruoyi.business.service.IWasteService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 危废Controller
 * 
 * @author hongru
 * @date 2024-10-01
 */
@Api(tags = "危废")
@RestController
@RequestMapping("/business/waste")
public class WasteController extends BaseController {
    @Resource
    private IWasteService wasteService;

    @ApiOperation("查询危废列表")
    @PreAuthorize("@ss.hasPermi('business:waste:list')")
    @GetMapping("/list")
    public TableDataInfo list(Waste waste) {
        startPage();
        List<Waste> list = wasteService.selectWasteList(waste);
        return getDataTable(list);
    }

    @ApiOperation("导出危废列表")
    @PreAuthorize("@ss.hasPermi('business:waste:export')")
    @Log(title = "危废", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Waste waste) {
        List<Waste> list = wasteService.selectWasteList(waste);
        ExcelUtil<Waste> util = new ExcelUtil<Waste>(Waste.class);
        util.exportExcel(response, list, "危废数据");
    }

    @ApiOperation("获取危废详细信息")
    @PreAuthorize("@ss.hasPermi('business:waste:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(wasteService.selectWasteById(id));
    }

    @ApiOperation("新增危废")
    @PreAuthorize("@ss.hasPermi('business:waste:add')")
    @Log(title = "危废", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Waste waste) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        waste.setCreateBy(username);
        waste.setCreateTime(nowDate);
        waste.setUpdateBy(username);
        waste.setUpdateTime(nowDate);
        return toAjax(wasteService.insertWaste(waste));
    }

    @ApiOperation("批量新增危废")
    @PreAuthorize("@ss.hasPermi('business:waste:add')")
    @Log(title = "危废", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<Waste> wasteList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(wasteList).forEach(waste -> {
            waste.setCreateBy(username);
            waste.setCreateTime(nowDate);
            waste.setUpdateBy(username);
            waste.setUpdateTime(nowDate);
        });
        return toAjax(wasteService.insertWasteBatch(wasteList));
    }

    @ApiOperation("修改危废")
    @PreAuthorize("@ss.hasPermi('business:waste:edit')")
    @Log(title = "危废", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Waste waste) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        waste.setUpdateBy(username);
        waste.setUpdateTime(nowDate);
        return toAjax(wasteService.updateWaste(waste));
    }

    @ApiOperation("批量修改危废")
    @PreAuthorize("@ss.hasPermi('business:waste:edit')")
    @Log(title = "危废", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<Waste> wasteList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(wasteList).forEach(waste -> {
            waste.setUpdateBy(username);
            waste.setUpdateTime(nowDate);
        });
        return toAjax(wasteService.updateWasteBatch(wasteList));
    }

    @ApiOperation("删除危废")
    @PreAuthorize("@ss.hasPermi('business:waste:remove')")
    @Log(title = "危废", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(wasteService.deleteWasteByIds(ids));
    }
}
