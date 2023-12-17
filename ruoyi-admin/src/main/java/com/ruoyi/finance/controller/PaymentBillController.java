package com.ruoyi.finance.controller;

import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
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
import com.ruoyi.finance.domain.PaymentBill;
import com.ruoyi.finance.service.IPaymentBillService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 付款单Controller
 * 
 * @author hongru
 * @date 2023-12-18
 */
@RestController
@RequestMapping("/finance/payment_bill")
public class PaymentBillController extends BaseController {
    @Resource
    private IPaymentBillService paymentBillService;

    /**
     * 查询付款单列表
     */
    @PreAuthorize("@ss.hasPermi('finance:payment_bill:list')")
    @GetMapping("/list")
    public TableDataInfo list(PaymentBill paymentBill) {
        startPage();
        List<PaymentBill> list = paymentBillService.selectPaymentBillList(paymentBill);
        return getDataTableWrapper(list,v-> paymentBillService.wrapper(v));
    }

    /**
     * 导出付款单列表
     */
    @PreAuthorize("@ss.hasPermi('finance:payment_bill:export')")
    @Log(title = "付款单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PaymentBill paymentBill) {
        List<PaymentBill> list = paymentBillService.selectPaymentBillList(paymentBill);
        ExcelUtil<PaymentBill> util = new ExcelUtil<PaymentBill>(PaymentBill.class);
        util.exportExcel(response, list, "付款单数据");
    }

    /**
     * 获取付款单详细信息
     */
    @PreAuthorize("@ss.hasPermi('finance:payment_bill:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(paymentBillService.wrapper(paymentBillService.selectPaymentBillById(id)));
    }

    /**
     * 新增付款单
     */
    @PreAuthorize("@ss.hasPermi('finance:payment_bill:add')")
    @Log(title = "付款单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PaymentBill paymentBill) {
        return AjaxResult.success(paymentBillService.insertPaymentBill(paymentBill));
    }

    /**
     * 修改付款单
     */
    @PreAuthorize("@ss.hasPermi('finance:payment_bill:edit')")
    @Log(title = "付款单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PaymentBill paymentBill) {
        return AjaxResult.success(paymentBillService.updatePaymentBill(paymentBill));
    }

    /**
     * 删除付款单
     */
    @PreAuthorize("@ss.hasPermi('finance:payment_bill:remove')")
    @Log(title = "付款单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(paymentBillService.deletePaymentBillByIds(ids));
    }
}
