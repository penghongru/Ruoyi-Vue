package com.ruoyi.production.controller;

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
import com.ruoyi.production.domain.ProductionProduct;
import com.ruoyi.production.domain.wrapper.ProductionProductWrapper;
import com.ruoyi.production.service.IProductionProductService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 生产单产品Controller
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@Api(tags = "生产单产品")
@RestController
@RequestMapping("/production/production_product")
public class ProductionProductController extends BaseController {
    @Resource
    private IProductionProductService productionProductService;

    @ApiOperation("检查编码是否重复")
    @PreAuthorize("@ss.hasPermi('production:production_product:query')")
    @GetMapping("/code/check/{code}")
    public AjaxResult checkCodeUnique(@PathVariable("code") String code) {
        return AjaxResult.success(productionProductService.checkCodeUnique(code));
    }

    @ApiOperation("查询生产单产品列表")
    @PreAuthorize("@ss.hasPermi('production:production_product:list')")
    @GetMapping("/list")
    public TableDataInfo list(ProductionProduct productionProduct) {
        startPage();
        List<ProductionProduct> list = productionProductService.selectProductionProductList(productionProduct);
        return getDataTable(list);
    }

    @ApiOperation("查询生产单产品列表,含包装数据")
    @PreAuthorize("@ss.hasPermi('production:production_product:list')")
    @GetMapping("/list/wrapper")
    public TableDataInfo listWrapper(ProductionProduct productionProduct) {
        startPage();
        List<ProductionProduct> list = productionProductService.selectProductionProductList(productionProduct);
        return getDataTableWrapper(list, productionProductService::wrapper);
    }

    @ApiOperation("导出生产单产品列表")
    @PreAuthorize("@ss.hasPermi('production:production_product:export')")
    @Log(title = "生产单产品", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ProductionProduct productionProduct) {
        List<ProductionProduct> list = productionProductService.selectProductionProductList(productionProduct);
        ExcelUtil<ProductionProduct> util = new ExcelUtil<ProductionProduct>(ProductionProduct.class);
        util.exportExcel(response, list, "生产单产品数据");
    }

    @ApiOperation("获取生产单产品详细信息")
    @PreAuthorize("@ss.hasPermi('production:production_product:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(productionProductService.selectProductionProductById(id));
    }

    @ApiOperation("新增生产单产品")
    @PreAuthorize("@ss.hasPermi('production:production_product:add')")
    @Log(title = "生产单产品", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ProductionProductWrapper productionProduct) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        productionProduct.setCreateBy(username);
        productionProduct.setCreateTime(nowDate);
        productionProduct.setUpdateBy(username);
        productionProduct.setUpdateTime(nowDate);
        return toAjax(productionProductService.insertProductionProduct(productionProduct));
    }

    @ApiOperation("批量新增生产单产品")
    @PreAuthorize("@ss.hasPermi('production:production_product:add')")
    @Log(title = "生产单产品", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<ProductionProductWrapper> productionProductList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(productionProductList).forEach(productionProduct -> {
            productionProduct.setCreateBy(username);
            productionProduct.setCreateTime(nowDate);
            productionProduct.setUpdateBy(username);
            productionProduct.setUpdateTime(nowDate);
        });
        return toAjax(productionProductService.insertProductionProductBatch(productionProductList));
    }

    @ApiOperation("修改生产单产品")
    @PreAuthorize("@ss.hasPermi('production:production_product:edit')")
    @Log(title = "生产单产品", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ProductionProductWrapper productionProduct) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        productionProduct.setUpdateBy(username);
        productionProduct.setUpdateTime(nowDate);
        return toAjax(productionProductService.updateProductionProduct(productionProduct));
    }

    @ApiOperation("修改生产单产品,不包含子表")
    @PreAuthorize("@ss.hasPermi('production:production_product:edit')")
    @Log(title = "生产单产品", businessType = BusinessType.UPDATE)
    @PutMapping("/origin")
    public AjaxResult editOrigin(@RequestBody ProductionProductWrapper productionProduct) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        productionProduct.setUpdateBy(username);
        productionProduct.setUpdateTime(nowDate);
        return toAjax(productionProductService.updateProductionProductOrigin(productionProduct));
    }

    @ApiOperation("批量修改生产单产品")
    @PreAuthorize("@ss.hasPermi('production:production_product:edit')")
    @Log(title = "生产单产品", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<ProductionProductWrapper> productionProductList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(productionProductList).forEach(productionProduct -> {
            productionProduct.setUpdateBy(username);
            productionProduct.setUpdateTime(nowDate);
        });
        return toAjax(productionProductService.updateProductionProductBatch(productionProductList));
    }

    @ApiOperation("删除生产单产品 - (逻辑删除)")
    @PreAuthorize("@ss.hasPermi('production:production_product:remove')")
    @Log(title = "生产单产品 - (逻辑删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(productionProductService.deleteProductionProductByIds(ids));
    }

    @ApiOperation("删除生产单产品 - (物理删除)")
    @PreAuthorize("@ss.hasPermi('production:production_product:remove')")
    @Log(title = "生产单产品 - (物理删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/real/{ids}")
    public AjaxResult removeReal(@PathVariable Long[] ids) {
        return toAjax(productionProductService.deleteProductionProductByIdsReal(ids));
    }
}
