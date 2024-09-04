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
import com.ruoyi.business.doc.domain.HwWaste;
import com.ruoyi.business.doc.service.IHwWasteService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 危废Controller
 * 
 * @author hongru
 * @date 2024-09-05
 */
@Api(tags = "危废")
@RestController
@RequestMapping("/doc/waste")
public class HwWasteController extends BaseController {
    @Resource
    private IHwWasteService hwWasteService;

    @ApiOperation("查询危废列表")
    @PreAuthorize("@ss.hasPermi('doc:waste:list')")
    @GetMapping("/list")
    public TableDataInfo list(HwWaste hwWaste) {
        startPage();
        List<HwWaste> list = hwWasteService.selectHwWasteList(hwWaste);
        return getDataTable(list);
    }

    @ApiOperation("导出危废列表")
    @PreAuthorize("@ss.hasPermi('doc:waste:export')")
    @Log(title = "危废", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, HwWaste hwWaste) {
        List<HwWaste> list = hwWasteService.selectHwWasteList(hwWaste);
        ExcelUtil<HwWaste> util = new ExcelUtil<HwWaste>(HwWaste.class);
        util.exportExcel(response, list, "危废数据");
    }

    @ApiOperation("获取危废详细信息")
    @PreAuthorize("@ss.hasPermi('doc:waste:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(hwWasteService.selectHwWasteById(id));
    }

    @ApiOperation("新增危废")
    @PreAuthorize("@ss.hasPermi('doc:waste:add')")
    @Log(title = "危废", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody HwWaste hwWaste) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        hwWaste.setCreateBy(username);
        hwWaste.setCreateTime(nowDate);
        hwWaste.setUpdateBy(username);
        hwWaste.setUpdateTime(nowDate);
        return toAjax(hwWasteService.insertHwWaste(hwWaste));
    }

    @ApiOperation("批量新增危废")
    @PreAuthorize("@ss.hasPermi('doc:waste:add')")
    @Log(title = "危废", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<HwWaste> hwWasteList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(hwWasteList).forEach(hwWaste -> {
            hwWaste.setCreateBy(username);
            hwWaste.setCreateTime(nowDate);
            hwWaste.setUpdateBy(username);
            hwWaste.setUpdateTime(nowDate);
        });
        return toAjax(hwWasteService.insertHwWasteBatch(hwWasteList));
    }

    @ApiOperation("修改危废")
    @PreAuthorize("@ss.hasPermi('doc:waste:edit')")
    @Log(title = "危废", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody HwWaste hwWaste) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        hwWaste.setUpdateBy(username);
        hwWaste.setUpdateTime(nowDate);
        return toAjax(hwWasteService.updateHwWaste(hwWaste));
    }

    @ApiOperation("批量修改危废")
    @PreAuthorize("@ss.hasPermi('doc:waste:edit')")
    @Log(title = "危废", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<HwWaste> hwWasteList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(hwWasteList).forEach(hwWaste -> {
            hwWaste.setUpdateBy(username);
            hwWaste.setUpdateTime(nowDate);
        });
        return toAjax(hwWasteService.updateHwWasteBatch(hwWasteList));
    }

    @ApiOperation("删除危废")
    @PreAuthorize("@ss.hasPermi('doc:waste:remove')")
    @Log(title = "危废", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(hwWasteService.deleteHwWasteByIds(ids));
    }
}
