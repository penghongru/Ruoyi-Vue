package com.ruoyi.doc.controller;

import com.google.common.collect.ImmutableMap;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.file.FileUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.doc.domain.Product;
import com.ruoyi.doc.domain.ProductImport;
import com.ruoyi.doc.domain.ProductQuery;
import com.ruoyi.doc.service.IProductService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 商品Controller
 *
 * @author hongru
 * @date 2024-07-10
 */
@Api(tags = "商品")
@RestController
@RequestMapping("/doc/product")
public class ProductController extends BaseController {
    @Resource
    private IProductService productService;

    @ApiOperation("查询商品列表")
    @PreAuthorize("@ss.hasPermi('doc:product:list')")
    @GetMapping("/list")
    public TableDataInfo list(ProductQuery product) {
        startPage();
        List<Product> list = productService.selectProductList(product);
        return getDataTable(list);
    }

    @ApiOperation("导出商品列表")
    @PreAuthorize("@ss.hasPermi('doc:product:export')")
    @Log(title = "商品", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ProductQuery product) {
        List<Product> list = productService.selectProductList(product);
        ExcelUtil<Product> util = new ExcelUtil<Product>(Product.class);
        util.exportExcel(response, list, "商品数据");
    }

    @ApiOperation("导入商品列表")
    @PostMapping("/import")
    public AjaxResult importProduct(@RequestParam String filePath) throws IOException {
        String fileUrl = RuoYiConfig.getProfile() + filePath.replace("/profile", "");
        File file = new File(fileUrl);
        ExcelUtil<ProductImport> util = new ExcelUtil<>(ProductImport.class);
        List<ProductImport> importList = util.importExcel(Files.newInputStream(file.toPath()));
        return AjaxResult.success(productService.insertProductBatch(StreamUtil.of(importList)
                .map(Product::new)
                .collect(Collectors.toList())
        ));
    }

    @ApiOperation("导入商品列表模版")
    @PostMapping("/import/template")
    public void importProductTemplate(HttpServletResponse response) {
        ExcelUtil<ProductImport> util = new ExcelUtil<ProductImport>(ProductImport.class);
        util.exportExcel(response, new ArrayList<>(), "商品导入模版");
    }

    @ApiOperation("获取商品详细信息")
    @PreAuthorize("@ss.hasPermi('doc:product:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(productService.selectProductById(id));
    }

    @ApiOperation("新增商品")
    @PreAuthorize("@ss.hasPermi('doc:product:add')")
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

    @ApiOperation("批量新增商品")
    @PreAuthorize("@ss.hasPermi('doc:product:add')")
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

    @ApiOperation("修改商品")
    @PreAuthorize("@ss.hasPermi('doc:product:edit')")
    @Log(title = "商品", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Product product) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        product.setUpdateBy(username);
        product.setUpdateTime(nowDate);
        return toAjax(productService.updateProduct(product));
    }

    @ApiOperation("批量修改商品")
    @PreAuthorize("@ss.hasPermi('doc:product:edit')")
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

    @ApiOperation("删除商品")
    @PreAuthorize("@ss.hasPermi('doc:product:remove')")
    @Log(title = "商品", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(productService.deleteProductByIds(ids));
    }
}
