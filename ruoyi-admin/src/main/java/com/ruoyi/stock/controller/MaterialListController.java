package com.ruoyi.stock.controller;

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
import com.ruoyi.stock.domain.MaterialList;
import com.ruoyi.stock.domain.wrapper.MaterialListWrapper;
import com.ruoyi.stock.service.IMaterialListService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 材料清单Controller
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@Api(tags = "材料清单")
@RestController
@RequestMapping("/stock/material_list")
public class MaterialListController extends BaseController {
    @Resource
    private IMaterialListService materialListService;

    @ApiOperation("检查编码是否重复")
    @PreAuthorize("@ss.hasPermi('stock:material_list:query')")
    @GetMapping("/code/check/{code}")
    public AjaxResult checkCodeUnique(@PathVariable("code") String code) {
        return AjaxResult.success(materialListService.checkCodeUnique(code));
    }

    @ApiOperation("查询材料清单列表")
    @PreAuthorize("@ss.hasPermi('stock:material_list:list')")
    @GetMapping("/list")
    public TableDataInfo list(MaterialList materialList) {
        startPage();
        List<MaterialList> list = materialListService.selectMaterialListList(materialList);
        return getDataTable(list);
    }

    @ApiOperation("查询材料清单列表,含包装数据")
    @PreAuthorize("@ss.hasPermi('stock:material_list:list')")
    @GetMapping("/list/wrapper")
    public TableDataInfo listWrapper(MaterialList materialList) {
        startPage();
        List<MaterialList> list = materialListService.selectMaterialListList(materialList);
        return getDataTableWrapper(list, materialListService::wrapper);
    }

    @ApiOperation("导出材料清单列表")
    @PreAuthorize("@ss.hasPermi('stock:material_list:export')")
    @Log(title = "材料清单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MaterialList materialList) {
        List<MaterialList> list = materialListService.selectMaterialListList(materialList);
        ExcelUtil<MaterialList> util = new ExcelUtil<MaterialList>(MaterialList.class);
        util.exportExcel(response, list, "材料清单数据");
    }

    @ApiOperation("获取材料清单详细信息")
    @PreAuthorize("@ss.hasPermi('stock:material_list:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(materialListService.selectMaterialListById(id));
    }

    @ApiOperation("新增材料清单")
    @PreAuthorize("@ss.hasPermi('stock:material_list:add')")
    @Log(title = "材料清单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MaterialListWrapper materialList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        materialList.setCreateBy(username);
        materialList.setCreateTime(nowDate);
        materialList.setUpdateBy(username);
        materialList.setUpdateTime(nowDate);
        return toAjax(materialListService.insertMaterialList(materialList));
    }

    @ApiOperation("批量新增材料清单")
    @PreAuthorize("@ss.hasPermi('stock:material_list:add')")
    @Log(title = "材料清单", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<MaterialListWrapper> materialListList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(materialListList).forEach(materialList -> {
            materialList.setCreateBy(username);
            materialList.setCreateTime(nowDate);
            materialList.setUpdateBy(username);
            materialList.setUpdateTime(nowDate);
        });
        return toAjax(materialListService.insertMaterialListBatch(materialListList));
    }

    @ApiOperation("修改材料清单")
    @PreAuthorize("@ss.hasPermi('stock:material_list:edit')")
    @Log(title = "材料清单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MaterialListWrapper materialList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        materialList.setUpdateBy(username);
        materialList.setUpdateTime(nowDate);
        return toAjax(materialListService.updateMaterialList(materialList));
    }

    @ApiOperation("修改材料清单,不包含子表")
    @PreAuthorize("@ss.hasPermi('stock:material_list:edit')")
    @Log(title = "材料清单", businessType = BusinessType.UPDATE)
    @PutMapping("/origin")
    public AjaxResult editOrigin(@RequestBody MaterialListWrapper materialList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        materialList.setUpdateBy(username);
        materialList.setUpdateTime(nowDate);
        return toAjax(materialListService.updateMaterialListOrigin(materialList));
    }

    @ApiOperation("批量修改材料清单")
    @PreAuthorize("@ss.hasPermi('stock:material_list:edit')")
    @Log(title = "材料清单", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<MaterialListWrapper> materialListList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(materialListList).forEach(materialList -> {
            materialList.setUpdateBy(username);
            materialList.setUpdateTime(nowDate);
        });
        return toAjax(materialListService.updateMaterialListBatch(materialListList));
    }

    @ApiOperation("删除材料清单 - (逻辑删除)")
    @PreAuthorize("@ss.hasPermi('stock:material_list:remove')")
    @Log(title = "材料清单 - (逻辑删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(materialListService.deleteMaterialListByIds(ids));
    }

    @ApiOperation("删除材料清单 - (物理删除)")
    @PreAuthorize("@ss.hasPermi('stock:material_list:remove')")
    @Log(title = "材料清单 - (物理删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/real/{ids}")
    public AjaxResult removeReal(@PathVariable Long[] ids) {
        return toAjax(materialListService.deleteMaterialListByIdsReal(ids));
    }
}
