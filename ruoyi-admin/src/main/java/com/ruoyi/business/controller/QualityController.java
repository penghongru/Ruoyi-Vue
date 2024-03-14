package com.ruoyi.business.controller;

import com.ruoyi.business.domain.Quality;
import com.ruoyi.business.service.IQualityService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.Date;
import java.util.List;

/**
 * 质量Controller
 *
 * @author hongru
 * @date 2024-03-14
 */
@Api(tags = "质量")
@RestController
@RequestMapping("/business/quality")
public class QualityController extends BaseController {
    @Resource
    private IQualityService qualityService;

    @ApiOperation("查询质量列表")
    @PreAuthorize("@ss.hasPermi('business:quality:list')")
    @GetMapping("/list")
    public TableDataInfo list(Quality quality) {
        startPage();
        List<Quality> list = qualityService.selectQualityList(quality);
        return getDataTable(list);
    }

    @ApiOperation("导出质量列表")
    @PreAuthorize("@ss.hasPermi('business:quality:export')")
    @Log(title = "质量", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Quality quality) {
        List<Quality> list = qualityService.selectQualityList(quality);
        ExcelUtil<Quality> util = new ExcelUtil<Quality>(Quality.class);
        util.exportExcel(response, list, "质量数据");
    }

    @ApiOperation("获取质量详细信息")
    @PreAuthorize("@ss.hasPermi('business:quality:query')")
    @GetMapping(value = "/{qualityId}")
    public AjaxResult getInfo(@PathVariable("qualityId") Long qualityId) {
        return success(qualityService.selectQualityByQualityId(qualityId));
    }

    @ApiOperation("新增质量")
    @PreAuthorize("@ss.hasPermi('business:quality:add')")
    @Log(title = "质量", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Quality quality) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        quality.setCreateBy(username);
        quality.setCreateTime(nowDate);
        quality.setUpdateBy(username);
        quality.setUpdateTime(nowDate);
        return toAjax(qualityService.insertQuality(quality));
    }

    @ApiOperation("批量新增质量")
    @PreAuthorize("@ss.hasPermi('business:quality:add')")
    @Log(title = "质量", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<Quality> qualityList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(qualityList).forEach(quality -> {
            quality.setCreateBy(username);
            quality.setCreateTime(nowDate);
            quality.setUpdateBy(username);
            quality.setUpdateTime(nowDate);
        });
        return toAjax(qualityService.insertQualityBatch(qualityList));
    }

    @ApiOperation("修改质量")
    @PreAuthorize("@ss.hasPermi('business:quality:edit')")
    @Log(title = "质量", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Quality quality) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        quality.setUpdateBy(username);
        quality.setUpdateTime(nowDate);
        return toAjax(qualityService.updateQuality(quality));
    }

    @ApiOperation("批量修改质量")
    @PreAuthorize("@ss.hasPermi('business:quality:edit')")
    @Log(title = "质量", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<Quality> qualityList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(qualityList).forEach(quality -> {
            quality.setUpdateBy(username);
            quality.setUpdateTime(nowDate);
        });
        return toAjax(qualityService.updateQualityBatch(qualityList));
    }

    @ApiOperation("删除质量")
    @PreAuthorize("@ss.hasPermi('business:quality:remove')")
    @Log(title = "质量", businessType = BusinessType.DELETE)
    @DeleteMapping("/{qualityIds}")
    public AjaxResult remove(@PathVariable Long[] qualityIds) {
        return toAjax(qualityService.deleteQualityByQualityIds(qualityIds));
    }
}
