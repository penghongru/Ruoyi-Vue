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
import com.ruoyi.business.domain.WasteSource;
import com.ruoyi.business.service.IWasteSourceService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 产废源Controller
 * 
 * @author hongru
 * @date 2024-10-01
 */
@Api(tags = "产废源")
@RestController
@RequestMapping("/business/waste_source")
public class WasteSourceController extends BaseController {
    @Resource
    private IWasteSourceService wasteSourceService;

    @ApiOperation("查询产废源列表")
    @PreAuthorize("@ss.hasPermi('business:waste_source:list')")
    @GetMapping("/list")
    public TableDataInfo list(WasteSource wasteSource) {
        startPage();
        List<WasteSource> list = wasteSourceService.selectWasteSourceList(wasteSource);
        return getDataTable(list);
    }

    @ApiOperation("导出产废源列表")
    @PreAuthorize("@ss.hasPermi('business:waste_source:export')")
    @Log(title = "产废源", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, WasteSource wasteSource) {
        List<WasteSource> list = wasteSourceService.selectWasteSourceList(wasteSource);
        ExcelUtil<WasteSource> util = new ExcelUtil<WasteSource>(WasteSource.class);
        util.exportExcel(response, list, "产废源数据");
    }

    @ApiOperation("获取产废源详细信息")
    @PreAuthorize("@ss.hasPermi('business:waste_source:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(wasteSourceService.selectWasteSourceById(id));
    }

    @ApiOperation("新增产废源")
    @PreAuthorize("@ss.hasPermi('business:waste_source:add')")
    @Log(title = "产废源", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody WasteSource wasteSource) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        wasteSource.setCreateBy(username);
        wasteSource.setCreateTime(nowDate);
        wasteSource.setUpdateBy(username);
        wasteSource.setUpdateTime(nowDate);
        return toAjax(wasteSourceService.insertWasteSource(wasteSource));
    }

    @ApiOperation("批量新增产废源")
    @PreAuthorize("@ss.hasPermi('business:waste_source:add')")
    @Log(title = "产废源", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<WasteSource> wasteSourceList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(wasteSourceList).forEach(wasteSource -> {
            wasteSource.setCreateBy(username);
            wasteSource.setCreateTime(nowDate);
            wasteSource.setUpdateBy(username);
            wasteSource.setUpdateTime(nowDate);
        });
        return toAjax(wasteSourceService.insertWasteSourceBatch(wasteSourceList));
    }

    @ApiOperation("修改产废源")
    @PreAuthorize("@ss.hasPermi('business:waste_source:edit')")
    @Log(title = "产废源", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody WasteSource wasteSource) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        wasteSource.setUpdateBy(username);
        wasteSource.setUpdateTime(nowDate);
        return toAjax(wasteSourceService.updateWasteSource(wasteSource));
    }

    @ApiOperation("批量修改产废源")
    @PreAuthorize("@ss.hasPermi('business:waste_source:edit')")
    @Log(title = "产废源", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<WasteSource> wasteSourceList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(wasteSourceList).forEach(wasteSource -> {
            wasteSource.setUpdateBy(username);
            wasteSource.setUpdateTime(nowDate);
        });
        return toAjax(wasteSourceService.updateWasteSourceBatch(wasteSourceList));
    }

    @ApiOperation("删除产废源")
    @PreAuthorize("@ss.hasPermi('business:waste_source:remove')")
    @Log(title = "产废源", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(wasteSourceService.deleteWasteSourceByIds(ids));
    }
}
