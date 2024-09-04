package com.ruoyi.business.doc.controller;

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
import com.ruoyi.business.doc.domain.HwGenerateSource;
import com.ruoyi.business.doc.service.IHwGenerateSourceService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 产生源Controller
 * 
 * @author hongru
 * @date 2024-09-05
 */
@Api(tags = "产生源")
@RestController
@RequestMapping("/doc/genearate_source")
public class HwGenerateSourceController extends BaseController {
    @Resource
    private IHwGenerateSourceService hwGenerateSourceService;

    @ApiOperation("查询产生源列表")
    @PreAuthorize("@ss.hasPermi('doc:genearate_source:list')")
    @GetMapping("/list")
    public TableDataInfo list(HwGenerateSource hwGenerateSource) {
        startPage();
        List<HwGenerateSource> list = hwGenerateSourceService.selectHwGenerateSourceList(hwGenerateSource);
        return getDataTable(list);
    }

    @ApiOperation("导出产生源列表")
    @PreAuthorize("@ss.hasPermi('doc:genearate_source:export')")
    @Log(title = "产生源", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, HwGenerateSource hwGenerateSource) {
        List<HwGenerateSource> list = hwGenerateSourceService.selectHwGenerateSourceList(hwGenerateSource);
        ExcelUtil<HwGenerateSource> util = new ExcelUtil<HwGenerateSource>(HwGenerateSource.class);
        util.exportExcel(response, list, "产生源数据");
    }

    @ApiOperation("获取产生源详细信息")
    @PreAuthorize("@ss.hasPermi('doc:genearate_source:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(hwGenerateSourceService.selectHwGenerateSourceById(id));
    }

    @ApiOperation("新增产生源")
    @PreAuthorize("@ss.hasPermi('doc:genearate_source:add')")
    @Log(title = "产生源", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody HwGenerateSource hwGenerateSource) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        hwGenerateSource.setCreateBy(username);
        hwGenerateSource.setCreateTime(nowDate);
        hwGenerateSource.setUpdateBy(username);
        hwGenerateSource.setUpdateTime(nowDate);
        return toAjax(hwGenerateSourceService.insertHwGenerateSource(hwGenerateSource));
    }

    @ApiOperation("批量新增产生源")
    @PreAuthorize("@ss.hasPermi('doc:genearate_source:add')")
    @Log(title = "产生源", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<HwGenerateSource> hwGenerateSourceList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(hwGenerateSourceList).forEach(hwGenerateSource -> {
            hwGenerateSource.setCreateBy(username);
            hwGenerateSource.setCreateTime(nowDate);
            hwGenerateSource.setUpdateBy(username);
            hwGenerateSource.setUpdateTime(nowDate);
        });
        return toAjax(hwGenerateSourceService.insertHwGenerateSourceBatch(hwGenerateSourceList));
    }

    @ApiOperation("修改产生源")
    @PreAuthorize("@ss.hasPermi('doc:genearate_source:edit')")
    @Log(title = "产生源", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody HwGenerateSource hwGenerateSource) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        hwGenerateSource.setUpdateBy(username);
        hwGenerateSource.setUpdateTime(nowDate);
        return toAjax(hwGenerateSourceService.updateHwGenerateSource(hwGenerateSource));
    }

    @ApiOperation("批量修改产生源")
    @PreAuthorize("@ss.hasPermi('doc:genearate_source:edit')")
    @Log(title = "产生源", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<HwGenerateSource> hwGenerateSourceList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(hwGenerateSourceList).forEach(hwGenerateSource -> {
            hwGenerateSource.setUpdateBy(username);
            hwGenerateSource.setUpdateTime(nowDate);
        });
        return toAjax(hwGenerateSourceService.updateHwGenerateSourceBatch(hwGenerateSourceList));
    }

    @ApiOperation("删除产生源")
    @PreAuthorize("@ss.hasPermi('doc:genearate_source:remove')")
    @Log(title = "产生源", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(hwGenerateSourceService.deleteHwGenerateSourceByIds(ids));
    }
}
