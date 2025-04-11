package com.ruoyi.business.basic.controller;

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
import com.ruoyi.business.basic.domain.BsMaterial;
import com.ruoyi.business.basic.service.IBsMaterialService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 组态素材管理Controller
 * 
 * @author hongru
 * @date 2025-04-10
 */
@Api(tags = "组态素材管理")
@RestController
@RequestMapping("/business/material")
public class BsMaterialController extends BaseController {
    @Resource
    private IBsMaterialService bsMaterialService;

    @ApiOperation("查询组态素材管理列表")
    @PreAuthorize("@ss.hasPermi('business:material:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsMaterial bsMaterial) {
        startPage();
        List<BsMaterial> list = bsMaterialService.selectBsMaterialList(bsMaterial);
        return getDataTable(list);
    }

    @ApiOperation("导出组态素材管理列表")
    @PreAuthorize("@ss.hasPermi('business:material:export')")
    @Log(title = "组态素材管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsMaterial bsMaterial) {
        List<BsMaterial> list = bsMaterialService.selectBsMaterialList(bsMaterial);
        ExcelUtil<BsMaterial> util = new ExcelUtil<BsMaterial>(BsMaterial.class);
        util.exportExcel(response, list, "组态素材管理数据");
    }

    @ApiOperation("获取组态素材管理详细信息")
    @PreAuthorize("@ss.hasPermi('business:material:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsMaterialService.selectBsMaterialById(id));
    }

    @ApiOperation("新增组态素材管理")
    @PreAuthorize("@ss.hasPermi('business:material:add')")
    @Log(title = "组态素材管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsMaterial bsMaterial) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsMaterial.setCreateBy(username);
        bsMaterial.setCreateTime(nowDate);
        bsMaterial.setUpdateBy(username);
        bsMaterial.setUpdateTime(nowDate);
        return toAjax(bsMaterialService.insertBsMaterial(bsMaterial));
    }

    @ApiOperation("批量新增组态素材管理")
    @PreAuthorize("@ss.hasPermi('business:material:add')")
    @Log(title = "组态素材管理", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsMaterial> bsMaterialList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsMaterialList).forEach(bsMaterial -> {
            bsMaterial.setCreateBy(username);
            bsMaterial.setCreateTime(nowDate);
            bsMaterial.setUpdateBy(username);
            bsMaterial.setUpdateTime(nowDate);
        });
        return toAjax(bsMaterialService.insertBsMaterialBatch(bsMaterialList));
    }

    @ApiOperation("修改组态素材管理")
    @PreAuthorize("@ss.hasPermi('business:material:edit')")
    @Log(title = "组态素材管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsMaterial bsMaterial) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsMaterial.setUpdateBy(username);
        bsMaterial.setUpdateTime(nowDate);
        return toAjax(bsMaterialService.updateBsMaterial(bsMaterial));
    }

    @ApiOperation("批量修改组态素材管理")
    @PreAuthorize("@ss.hasPermi('business:material:edit')")
    @Log(title = "组态素材管理", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsMaterial> bsMaterialList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsMaterialList).forEach(bsMaterial -> {
            bsMaterial.setUpdateBy(username);
            bsMaterial.setUpdateTime(nowDate);
        });
        return toAjax(bsMaterialService.updateBsMaterialBatch(bsMaterialList));
    }

    @ApiOperation("删除组态素材管理")
    @PreAuthorize("@ss.hasPermi('business:material:remove')")
    @Log(title = "组态素材管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsMaterialService.deleteBsMaterialByIds(ids));
    }
}
