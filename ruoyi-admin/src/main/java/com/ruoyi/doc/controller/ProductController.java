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
import com.ruoyi.doc.domain.Product;
import com.ruoyi.doc.domain.wrapper.ProductWrapper;
import com.ruoyi.doc.service.IProductService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 产品管理Controller
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-14
 */
@Api(tags = "产品管理")
@RestController
@RequestMapping("/doc/product")
public class ProductController extends BaseController {
    @Resource
    private IProductService productService;

    @ApiOperation("检查编码是否重复")
    @PreAuthorize("@ss.hasPermi('doc:product:query')")
    @GetMapping("/code/check/{code}")
    public AjaxResult checkCodeUnique(@PathVariable("code") String code) {
        return AjaxResult.success(productService.checkCodeUnique(code));
    }

    @ApiOperation("查询产品管理列表")
    @PreAuthorize("@ss.hasPermi('doc:product:list')")
    @GetMapping("/list")
    public TableDataInfo list(Product product) {
        startPage();
        List<Product> list = productService.selectProductList(product);
        return getDataTable(list);
    }

    @ApiOperation("查询产品管理列表,含包装数据")
    @PreAuthorize("@ss.hasPermi('doc:product:list')")
    @GetMapping("/list/wrapper")
    public TableDataInfo listWrapper(Product product) {
        startPage();
        List<Product> list = productService.selectProductList(product);
        return getDataTableWrapper(list, productService::wrapper);
    }

    @ApiOperation("导出产品管理列表")
    @PreAuthorize("@ss.hasPermi('doc:product:export')")
    @Log(title = "产品管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Product product) {
        List<Product> list = productService.selectProductList(product);
        ExcelUtil<Product> util = new ExcelUtil<Product>(Product.class);
        util.exportExcel(response, list, "产品管理数据");
    }

    @ApiOperation("获取产品管理详细信息")
    @PreAuthorize("@ss.hasPermi('doc:product:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(productService.selectProductById(id));
    }

    @ApiOperation("新增产品管理")
    @PreAuthorize("@ss.hasPermi('doc:product:add')")
    @Log(title = "产品管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ProductWrapper product) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        product.setCreateBy(username);
        product.setCreateTime(nowDate);
        product.setUpdateBy(username);
        product.setUpdateTime(nowDate);
        return toAjax(productService.insertProduct(product));
    }

    @ApiOperation("批量新增产品管理")
    @PreAuthorize("@ss.hasPermi('doc:product:add')")
    @Log(title = "产品管理", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<ProductWrapper> productList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(productList).forEach(product -> {
            product.setCreateBy(username);
            product.setCreateTime(nowDate);
            product.setUpdateBy(username);
            product.setUpdateTime(nowDate);
        });
        return toAjax(productService.insertProductBatch(productList));
    }

    @ApiOperation("修改产品管理")
    @PreAuthorize("@ss.hasPermi('doc:product:edit')")
    @Log(title = "产品管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ProductWrapper product) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        product.setUpdateBy(username);
        product.setUpdateTime(nowDate);
        return toAjax(productService.updateProduct(product));
    }

    @ApiOperation("修改产品管理,不包含子表")
    @PreAuthorize("@ss.hasPermi('doc:product:edit')")
    @Log(title = "产品管理", businessType = BusinessType.UPDATE)
    @PutMapping("/origin")
    public AjaxResult editOrigin(@RequestBody ProductWrapper product) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        product.setUpdateBy(username);
        product.setUpdateTime(nowDate);
        return toAjax(productService.updateProductOrigin(product));
    }

    @ApiOperation("批量修改产品管理")
    @PreAuthorize("@ss.hasPermi('doc:product:edit')")
    @Log(title = "产品管理", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<ProductWrapper> productList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(productList).forEach(product -> {
            product.setUpdateBy(username);
            product.setUpdateTime(nowDate);
        });
        return toAjax(productService.updateProductBatch(productList));
    }

    @ApiOperation("删除产品管理 - (逻辑删除)")
    @PreAuthorize("@ss.hasPermi('doc:product:remove')")
    @Log(title = "产品管理 - (逻辑删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(productService.deleteProductByIds(ids));
    }

    @ApiOperation("删除产品管理 - (物理删除)")
    @PreAuthorize("@ss.hasPermi('doc:product:remove')")
    @Log(title = "产品管理 - (物理删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/real/{ids}")
    public AjaxResult removeReal(@PathVariable Long[] ids) {
        return toAjax(productService.deleteProductByIdsReal(ids));
    }
}
