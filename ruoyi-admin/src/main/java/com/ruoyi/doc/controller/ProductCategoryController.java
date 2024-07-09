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
import com.ruoyi.doc.domain.ProductCategory;
import com.ruoyi.doc.service.IProductCategoryService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 商品分类Controller
 *
 * @author hongru
 * @date 2024-07-10
 */
@Api(tags = "商品分类")
@RestController
@RequestMapping("/doc/product_category")
public class ProductCategoryController extends BaseController {
    @Resource
    private IProductCategoryService productCategoryService;

    @ApiOperation("查询商品分类列表")
    @PreAuthorize("@ss.hasPermi('doc:product_category:list')")
    @GetMapping("/list")
    public TableDataInfo list(ProductCategory productCategory) {
        startPage();
        List<ProductCategory> list = productCategoryService.selectProductCategoryList(productCategory);
        return getDataTable(list);
    }

    @ApiOperation("导出商品分类列表")
    @PreAuthorize("@ss.hasPermi('doc:product_category:export')")
    @Log(title = "商品分类", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ProductCategory productCategory) {
        List<ProductCategory> list = productCategoryService.selectProductCategoryList(productCategory);
        ExcelUtil<ProductCategory> util = new ExcelUtil<ProductCategory>(ProductCategory.class);
        util.exportExcel(response, list, "商品分类数据");
    }

    @ApiOperation("获取商品分类详细信息")
    @PreAuthorize("@ss.hasPermi('doc:product_category:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(productCategoryService.selectProductCategoryById(id));
    }

    @ApiOperation("新增商品分类")
    @PreAuthorize("@ss.hasPermi('doc:product_category:add')")
    @Log(title = "商品分类", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ProductCategory productCategory) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        productCategory.setCreateBy(username);
        productCategory.setCreateTime(nowDate);
        productCategory.setUpdateBy(username);
        productCategory.setUpdateTime(nowDate);
        return toAjax(productCategoryService.insertProductCategory(productCategory));
    }

    @ApiOperation("批量新增商品分类")
    @PreAuthorize("@ss.hasPermi('doc:product_category:add')")
    @Log(title = "商品分类", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<ProductCategory> productCategoryList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(productCategoryList).forEach(productCategory -> {
            productCategory.setCreateBy(username);
            productCategory.setCreateTime(nowDate);
            productCategory.setUpdateBy(username);
            productCategory.setUpdateTime(nowDate);
        });
        return toAjax(productCategoryService.insertProductCategoryBatch(productCategoryList));
    }

    @ApiOperation("修改商品分类")
    @PreAuthorize("@ss.hasPermi('doc:product_category:edit')")
    @Log(title = "商品分类", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ProductCategory productCategory) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        productCategory.setUpdateBy(username);
        productCategory.setUpdateTime(nowDate);
        return toAjax(productCategoryService.updateProductCategory(productCategory));
    }

    @ApiOperation("批量修改商品分类")
    @PreAuthorize("@ss.hasPermi('doc:product_category:edit')")
    @Log(title = "商品分类", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<ProductCategory> productCategoryList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(productCategoryList).forEach(productCategory -> {
            productCategory.setUpdateBy(username);
            productCategory.setUpdateTime(nowDate);
        });
        return toAjax(productCategoryService.updateProductCategoryBatch(productCategoryList));
    }

    @ApiOperation("删除商品分类")
    @PreAuthorize("@ss.hasPermi('doc:product_category:remove')")
    @Log(title = "商品分类", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(productCategoryService.deleteProductCategoryByIds(ids));
    }
}
