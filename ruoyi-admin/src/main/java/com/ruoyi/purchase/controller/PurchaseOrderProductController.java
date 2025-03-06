package com.ruoyi.purchase.controller;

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
import com.ruoyi.purchase.domain.PurchaseOrderProduct;
import com.ruoyi.purchase.service.IPurchaseOrderProductService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 采购单商品Controller
 * 
 * @author hongru
 * @date 2025-03-07
 */
@Api(tags = "采购单商品")
@RestController
@RequestMapping("/purchase/purchase_order_product")
public class PurchaseOrderProductController extends BaseController {
    @Resource
    private IPurchaseOrderProductService purchaseOrderProductService;

    @ApiOperation("查询采购单商品列表")
    @PreAuthorize("@ss.hasPermi('purchase:purchase_order_product:list')")
    @GetMapping("/list")
    public TableDataInfo list(PurchaseOrderProduct purchaseOrderProduct) {
        startPage();
        List<PurchaseOrderProduct> list = purchaseOrderProductService.selectPurchaseOrderProductList(purchaseOrderProduct);
        return getDataTable(list);
    }

    @ApiOperation("导出采购单商品列表")
    @PreAuthorize("@ss.hasPermi('purchase:purchase_order_product:export')")
    @Log(title = "采购单商品", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PurchaseOrderProduct purchaseOrderProduct) {
        List<PurchaseOrderProduct> list = purchaseOrderProductService.selectPurchaseOrderProductList(purchaseOrderProduct);
        ExcelUtil<PurchaseOrderProduct> util = new ExcelUtil<PurchaseOrderProduct>(PurchaseOrderProduct.class);
        util.exportExcel(response, list, "采购单商品数据");
    }

    @ApiOperation("获取采购单商品详细信息")
    @PreAuthorize("@ss.hasPermi('purchase:purchase_order_product:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(purchaseOrderProductService.selectPurchaseOrderProductById(id));
    }

    @ApiOperation("新增采购单商品")
    @PreAuthorize("@ss.hasPermi('purchase:purchase_order_product:add')")
    @Log(title = "采购单商品", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PurchaseOrderProduct purchaseOrderProduct) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        purchaseOrderProduct.setCreateBy(username);
        purchaseOrderProduct.setCreateTime(nowDate);
        purchaseOrderProduct.setUpdateBy(username);
        purchaseOrderProduct.setUpdateTime(nowDate);
        return toAjax(purchaseOrderProductService.insertPurchaseOrderProduct(purchaseOrderProduct));
    }

    @ApiOperation("批量新增采购单商品")
    @PreAuthorize("@ss.hasPermi('purchase:purchase_order_product:add')")
    @Log(title = "采购单商品", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<PurchaseOrderProduct> purchaseOrderProductList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(purchaseOrderProductList).forEach(purchaseOrderProduct -> {
            purchaseOrderProduct.setCreateBy(username);
            purchaseOrderProduct.setCreateTime(nowDate);
            purchaseOrderProduct.setUpdateBy(username);
            purchaseOrderProduct.setUpdateTime(nowDate);
        });
        return toAjax(purchaseOrderProductService.insertPurchaseOrderProductBatch(purchaseOrderProductList));
    }

    @ApiOperation("修改采购单商品")
    @PreAuthorize("@ss.hasPermi('purchase:purchase_order_product:edit')")
    @Log(title = "采购单商品", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PurchaseOrderProduct purchaseOrderProduct) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        purchaseOrderProduct.setUpdateBy(username);
        purchaseOrderProduct.setUpdateTime(nowDate);
        return toAjax(purchaseOrderProductService.updatePurchaseOrderProduct(purchaseOrderProduct));
    }

    @ApiOperation("批量修改采购单商品")
    @PreAuthorize("@ss.hasPermi('purchase:purchase_order_product:edit')")
    @Log(title = "采购单商品", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<PurchaseOrderProduct> purchaseOrderProductList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(purchaseOrderProductList).forEach(purchaseOrderProduct -> {
            purchaseOrderProduct.setUpdateBy(username);
            purchaseOrderProduct.setUpdateTime(nowDate);
        });
        return toAjax(purchaseOrderProductService.updatePurchaseOrderProductBatch(purchaseOrderProductList));
    }

    @ApiOperation("删除采购单商品")
    @PreAuthorize("@ss.hasPermi('purchase:purchase_order_product:remove')")
    @Log(title = "采购单商品", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(purchaseOrderProductService.deletePurchaseOrderProductByIds(ids));
    }
}
