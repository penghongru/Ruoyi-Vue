package com.ruoyi.doc.controller;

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
import com.ruoyi.doc.domain.ProductSpec;
import com.ruoyi.doc.domain.wrapper.ProductSpecWrapper;
import com.ruoyi.doc.service.IProductSpecService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 产品规格管理Controller
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-14
 */
@Api(tags = "产品规格管理")
@RestController
@RequestMapping("/doc/product_spec")
public class ProductSpecController extends BaseController {
    @Resource
    private IProductSpecService productSpecService;

    @ApiOperation("检查编码是否重复")
    @PreAuthorize("@ss.hasPermi('doc:product_spec:query')")
    @GetMapping("/code/check/{code}")
    public AjaxResult checkCodeUnique(@PathVariable("code") String code) {
        return AjaxResult.success(productSpecService.checkCodeUnique(code));
    }

    @ApiOperation("查询产品规格管理列表")
    @PreAuthorize("@ss.hasPermi('doc:product_spec:list')")
    @GetMapping("/list")
    public TableDataInfo list(ProductSpec productSpec) {
        startPage();
        List<ProductSpec> list = productSpecService.selectProductSpecList(productSpec);
        return getDataTable(list);
    }

    @ApiOperation("查询产品规格管理列表,含包装数据")
    @PreAuthorize("@ss.hasPermi('doc:product_spec:list')")
    @GetMapping("/list/wrapper")
    public TableDataInfo listWrapper(ProductSpec productSpec) {
        startPage();
        List<ProductSpec> list = productSpecService.selectProductSpecList(productSpec);
        return getDataTableWrapper(list, productSpecService::wrapper);
    }

    @ApiOperation("导出产品规格管理列表")
    @PreAuthorize("@ss.hasPermi('doc:product_spec:export')")
    @Log(title = "产品规格管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ProductSpec productSpec) {
        List<ProductSpec> list = productSpecService.selectProductSpecList(productSpec);
        ExcelUtil<ProductSpec> util = new ExcelUtil<ProductSpec>(ProductSpec.class);
        util.exportExcel(response, list, "产品规格管理数据");
    }

    @ApiOperation("获取产品规格管理详细信息")
    @PreAuthorize("@ss.hasPermi('doc:product_spec:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(productSpecService.selectProductSpecById(id));
    }

    @ApiOperation("新增产品规格管理")
    @PreAuthorize("@ss.hasPermi('doc:product_spec:add')")
    @Log(title = "产品规格管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ProductSpecWrapper productSpec) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        productSpec.setCreateBy(username);
        productSpec.setCreateTime(nowDate);
        productSpec.setUpdateBy(username);
        productSpec.setUpdateTime(nowDate);
        return toAjax(productSpecService.insertProductSpec(productSpec));
    }

    @ApiOperation("批量新增产品规格管理")
    @PreAuthorize("@ss.hasPermi('doc:product_spec:add')")
    @Log(title = "产品规格管理", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<ProductSpecWrapper> productSpecList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(productSpecList).forEach(productSpec -> {
            productSpec.setCreateBy(username);
            productSpec.setCreateTime(nowDate);
            productSpec.setUpdateBy(username);
            productSpec.setUpdateTime(nowDate);
        });
        return toAjax(productSpecService.insertProductSpecBatch(productSpecList));
    }

    @ApiOperation("修改产品规格管理")
    @PreAuthorize("@ss.hasPermi('doc:product_spec:edit')")
    @Log(title = "产品规格管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ProductSpecWrapper productSpec) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        productSpec.setUpdateBy(username);
        productSpec.setUpdateTime(nowDate);
        return toAjax(productSpecService.updateProductSpec(productSpec));
    }

    @ApiOperation("修改产品规格管理,不包含子表")
    @PreAuthorize("@ss.hasPermi('doc:product_spec:edit')")
    @Log(title = "产品规格管理", businessType = BusinessType.UPDATE)
    @PutMapping("/origin")
    public AjaxResult editOrigin(@RequestBody ProductSpecWrapper productSpec) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        productSpec.setUpdateBy(username);
        productSpec.setUpdateTime(nowDate);
        return toAjax(productSpecService.updateProductSpecOrigin(productSpec));
    }

    @ApiOperation("批量修改产品规格管理")
    @PreAuthorize("@ss.hasPermi('doc:product_spec:edit')")
    @Log(title = "产品规格管理", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<ProductSpecWrapper> productSpecList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(productSpecList).forEach(productSpec -> {
            productSpec.setUpdateBy(username);
            productSpec.setUpdateTime(nowDate);
        });
        return toAjax(productSpecService.updateProductSpecBatch(productSpecList));
    }

    @ApiOperation("删除产品规格管理 - (逻辑删除)")
    @PreAuthorize("@ss.hasPermi('doc:product_spec:remove')")
    @Log(title = "产品规格管理 - (逻辑删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(productSpecService.deleteProductSpecByIds(ids));
    }

    @ApiOperation("删除产品规格管理 - (物理删除)")
    @PreAuthorize("@ss.hasPermi('doc:product_spec:remove')")
    @Log(title = "产品规格管理 - (物理删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/real/{ids}")
    public AjaxResult removeReal(@PathVariable Long[] ids) {
        return toAjax(productSpecService.deleteProductSpecByIdsReal(ids));
    }
}
