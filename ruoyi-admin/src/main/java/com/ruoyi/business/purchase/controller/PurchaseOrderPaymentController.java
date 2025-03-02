package com.ruoyi.business.purchase.controller;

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
import com.ruoyi.business.purchase.domain.PurchaseOrderPayment;
import com.ruoyi.business.purchase.service.IPurchaseOrderPaymentService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 采购订单付款明细Controller
 * 
 * @author hongru
 * @date 2025-03-02
 */
@Api(tags = "采购订单付款明细")
@RestController
@RequestMapping("/business/purchase_order_payment")
public class PurchaseOrderPaymentController extends BaseController {
    @Resource
    private IPurchaseOrderPaymentService purchaseOrderPaymentService;

    @ApiOperation("查询采购订单付款明细列表")
    @PreAuthorize("@ss.hasPermi('business:purchase_order_payment:list')")
    @GetMapping("/list")
    public TableDataInfo list(PurchaseOrderPayment purchaseOrderPayment) {
        startPage();
        List<PurchaseOrderPayment> list = purchaseOrderPaymentService.selectPurchaseOrderPaymentList(purchaseOrderPayment);
        return getDataTable(list);
    }

    @ApiOperation("导出采购订单付款明细列表")
    @PreAuthorize("@ss.hasPermi('business:purchase_order_payment:export')")
    @Log(title = "采购订单付款明细", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PurchaseOrderPayment purchaseOrderPayment) {
        List<PurchaseOrderPayment> list = purchaseOrderPaymentService.selectPurchaseOrderPaymentList(purchaseOrderPayment);
        ExcelUtil<PurchaseOrderPayment> util = new ExcelUtil<PurchaseOrderPayment>(PurchaseOrderPayment.class);
        util.exportExcel(response, list, "采购订单付款明细数据");
    }

    @ApiOperation("获取采购订单付款明细详细信息")
    @PreAuthorize("@ss.hasPermi('business:purchase_order_payment:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(purchaseOrderPaymentService.selectPurchaseOrderPaymentById(id));
    }

    @ApiOperation("新增采购订单付款明细")
    @PreAuthorize("@ss.hasPermi('business:purchase_order_payment:add')")
    @Log(title = "采购订单付款明细", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PurchaseOrderPayment purchaseOrderPayment) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        purchaseOrderPayment.setCreateBy(username);
        purchaseOrderPayment.setCreateTime(nowDate);
        purchaseOrderPayment.setUpdateBy(username);
        purchaseOrderPayment.setUpdateTime(nowDate);
        return toAjax(purchaseOrderPaymentService.insertPurchaseOrderPayment(purchaseOrderPayment));
    }

    @ApiOperation("批量新增采购订单付款明细")
    @PreAuthorize("@ss.hasPermi('business:purchase_order_payment:add')")
    @Log(title = "采购订单付款明细", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<PurchaseOrderPayment> purchaseOrderPaymentList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(purchaseOrderPaymentList).forEach(purchaseOrderPayment -> {
            purchaseOrderPayment.setCreateBy(username);
            purchaseOrderPayment.setCreateTime(nowDate);
            purchaseOrderPayment.setUpdateBy(username);
            purchaseOrderPayment.setUpdateTime(nowDate);
        });
        return toAjax(purchaseOrderPaymentService.insertPurchaseOrderPaymentBatch(purchaseOrderPaymentList));
    }

    @ApiOperation("修改采购订单付款明细")
    @PreAuthorize("@ss.hasPermi('business:purchase_order_payment:edit')")
    @Log(title = "采购订单付款明细", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PurchaseOrderPayment purchaseOrderPayment) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        purchaseOrderPayment.setUpdateBy(username);
        purchaseOrderPayment.setUpdateTime(nowDate);
        return toAjax(purchaseOrderPaymentService.updatePurchaseOrderPayment(purchaseOrderPayment));
    }

    @ApiOperation("批量修改采购订单付款明细")
    @PreAuthorize("@ss.hasPermi('business:purchase_order_payment:edit')")
    @Log(title = "采购订单付款明细", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<PurchaseOrderPayment> purchaseOrderPaymentList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(purchaseOrderPaymentList).forEach(purchaseOrderPayment -> {
            purchaseOrderPayment.setUpdateBy(username);
            purchaseOrderPayment.setUpdateTime(nowDate);
        });
        return toAjax(purchaseOrderPaymentService.updatePurchaseOrderPaymentBatch(purchaseOrderPaymentList));
    }

    @ApiOperation("删除采购订单付款明细")
    @PreAuthorize("@ss.hasPermi('business:purchase_order_payment:remove')")
    @Log(title = "采购订单付款明细", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(purchaseOrderPaymentService.deletePurchaseOrderPaymentByIds(ids));
    }
}
