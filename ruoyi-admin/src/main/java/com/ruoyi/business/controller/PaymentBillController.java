package com.ruoyi.business.controller;

import com.ruoyi.business.domain.PaymentBill;
import com.ruoyi.business.service.IPaymentBillService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.Date;
import java.util.List;

/**
 * 付款单Controller
 *
 * @author hongru
 * @date 2024-03-14
 */
@Api(tags = "付款单")
@RestController
@RequestMapping("/business/payment_bill")
public class PaymentBillController extends BaseController {
    @Resource
    private IPaymentBillService paymentBillService;

    @ApiOperation("根据单创建付款单")
    @PostMapping("/from/order/{paymentType}/{originId}")
    public AjaxResult createPaymentByOrder(
            @ApiParam("来源类型: 0-采购单;1-入库单;2-出库单;3-运输;4-销售;")
            @PathVariable("paymentType") String paymentType,
            @ApiParam("来源单id")
            @PathVariable("originId") Long originId) {
        return AjaxResult.success(paymentBillService.createPaymentBillByOrder(paymentType,originId));
    }

    @ApiOperation("刷新付款单费用信息")
    @GetMapping(value = "/refresh/{paymentBillId}")
    public AjaxResult refreshBillFee(@PathVariable("paymentBillId") Long paymentBillId) {
        return success(paymentBillService.refreshBillFee(paymentBillId));
    }

    @ApiOperation("查询付款单列表")
    @PreAuthorize("@ss.hasPermi('business:payment_bill:list')")
    @GetMapping("/list")
    public TableDataInfo list(PaymentBill paymentBill) {
        startPage();
        List<PaymentBill> list = paymentBillService.selectPaymentBillList(paymentBill);
        return getDataTable(list);
    }

    @ApiOperation("导出付款单列表")
    @PreAuthorize("@ss.hasPermi('business:payment_bill:export')")
    @Log(title = "付款单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PaymentBill paymentBill) {
        List<PaymentBill> list = paymentBillService.selectPaymentBillList(paymentBill);
        ExcelUtil<PaymentBill> util = new ExcelUtil<>(PaymentBill.class);
        util.exportExcel(response, list, "付款单数据");
    }

    @ApiOperation("获取付款单详细信息")
    @PreAuthorize("@ss.hasPermi('business:payment_bill:query')")
    @GetMapping(value = "/{paymentBillId}")
    public AjaxResult getInfo(@PathVariable("paymentBillId") Long paymentBillId) {
        return success(paymentBillService.selectPaymentBillByPaymentBillId(paymentBillId));
    }

    @ApiOperation("新增付款单")
    @PreAuthorize("@ss.hasPermi('business:payment_bill:add')")
    @Log(title = "付款单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PaymentBill paymentBill) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        paymentBill.setCreateBy(username);
        paymentBill.setCreateTime(nowDate);
        paymentBill.setUpdateBy(username);
        paymentBill.setUpdateTime(nowDate);
        return toAjax(paymentBillService.insertPaymentBill(paymentBill));
    }

    @ApiOperation("批量新增付款单")
    @PreAuthorize("@ss.hasPermi('business:payment_bill:add')")
    @Log(title = "付款单", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<PaymentBill> paymentBillList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(paymentBillList).forEach(paymentBill -> {
            paymentBill.setCreateBy(username);
            paymentBill.setCreateTime(nowDate);
            paymentBill.setUpdateBy(username);
            paymentBill.setUpdateTime(nowDate);
        });
        return toAjax(paymentBillService.insertPaymentBillBatch(paymentBillList));
    }

    @ApiOperation("修改付款单")
    @PreAuthorize("@ss.hasPermi('business:payment_bill:edit')")
    @Log(title = "付款单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PaymentBill paymentBill) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        paymentBill.setUpdateBy(username);
        paymentBill.setUpdateTime(nowDate);
        return toAjax(paymentBillService.updatePaymentBill(paymentBill));
    }

    @ApiOperation("批量修改付款单")
    @PreAuthorize("@ss.hasPermi('business:payment_bill:edit')")
    @Log(title = "付款单", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<PaymentBill> paymentBillList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(paymentBillList).forEach(paymentBill -> {
            paymentBill.setUpdateBy(username);
            paymentBill.setUpdateTime(nowDate);
        });
        return toAjax(paymentBillService.updatePaymentBillBatch(paymentBillList));
    }

    @ApiOperation("删除付款单")
    @PreAuthorize("@ss.hasPermi('business:payment_bill:remove')")
    @Log(title = "付款单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{paymentBillIds}")
    public AjaxResult remove(@PathVariable Long[] paymentBillIds) {
        return toAjax(paymentBillService.deletePaymentBillByPaymentBillIds(paymentBillIds));
    }
}
