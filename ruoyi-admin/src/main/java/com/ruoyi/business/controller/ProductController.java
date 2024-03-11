package com.ruoyi.business.controller;

import com.ruoyi.business.domain.Product;
import com.ruoyi.business.service.IProductService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.poi.ExcelUtil;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.Date;
import java.util.List;

/**
 * 商品Controller
 *
 * @author hongru
 * @date 2024-03-01
 */
@RestController
@RequestMapping("/business/product")
public class ProductController extends BaseController {
    @Resource
    private IProductService productService;

    /**
     * 查询商品列表
     */
    @PreAuthorize("@ss.hasPermi('business:product:list')")
    @GetMapping("/list")
    public TableDataInfo list(Product product) {
        startPage();
        List<Product> list = productService.selectProductList(product);
        return getDataTable(list);
    }

    /**
     * 导出商品列表
     */
    @PreAuthorize("@ss.hasPermi('business:product:export')")
    @Log(title = "商品", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Product product) {
        List<Product> list = productService.selectProductList(product);
        ExcelUtil<Product> util = new ExcelUtil<Product>(Product.class);
        util.exportExcel(response, list, "商品数据");
    }

    /**
     * 获取商品详细信息
     */
    @PreAuthorize("@ss.hasPermi('business:product:query')")
    @GetMapping(value = "/{productId}")
    public AjaxResult getInfo(@PathVariable("productId") Long productId) {
        return success(productService.selectProductByProductId(productId));
    }

    /**
     * 新增商品
     */
    @PreAuthorize("@ss.hasPermi('business:product:add')")
    @Log(title = "商品", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Product product) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        product.setCreateBy(username);
        product.setCreateTime(nowDate);
        product.setUpdateBy(username);
        product.setUpdateTime(nowDate);
        return toAjax(productService.insertProduct(product));
    }

    /**
     * 批量新增商品
     */
    @PreAuthorize("@ss.hasPermi('business:product:add')")
    @Log(title = "商品", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<Product> productList) {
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

    /**
     * 修改商品
     */
    @PreAuthorize("@ss.hasPermi('business:product:edit')")
    @Log(title = "商品", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Product product) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        product.setUpdateBy(username);
        product.setUpdateTime(nowDate);
        return toAjax(productService.updateProduct(product));
    }

    /**
     * 批量修改商品
     */
    @PreAuthorize("@ss.hasPermi('business:product:edit')")
    @Log(title = "商品", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<Product> productList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(productList).forEach(product -> {
            product.setUpdateBy(username);
            product.setUpdateTime(nowDate);
        });
        return toAjax(productService.updateProductBatch(productList));
    }

    /**
     * 删除商品
     */
    @PreAuthorize("@ss.hasPermi('business:product:remove')")
    @Log(title = "商品", businessType = BusinessType.DELETE)
    @DeleteMapping("/{productIds}")
    public AjaxResult remove(@PathVariable Long[] productIds) {
        return toAjax(productService.deleteProductByProductIds(productIds));
    }
}
