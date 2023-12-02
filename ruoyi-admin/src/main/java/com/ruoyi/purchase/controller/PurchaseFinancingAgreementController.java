package com.ruoyi.purchase.controller;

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
import com.ruoyi.purchase.domain.PurchaseFinancingAgreement;
import com.ruoyi.purchase.service.IPurchaseFinancingAgreementService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 采购融资协议Controller
 * 
 * @author hongru
 * @date 2023-12-02
 */
@RestController
@RequestMapping("/purchase/purchase_financing_agreement")
public class PurchaseFinancingAgreementController extends BaseController {
    @Resource
    private IPurchaseFinancingAgreementService purchaseFinancingAgreementService;

    /**
     * 查询采购融资协议列表
     */
    @PreAuthorize("@ss.hasPermi('purchase:purchase_financing_agreement:list')")
    @GetMapping("/list")
    public TableDataInfo list(PurchaseFinancingAgreement purchaseFinancingAgreement) {
        startPage();
        List<PurchaseFinancingAgreement> list = purchaseFinancingAgreementService.selectPurchaseFinancingAgreementList(purchaseFinancingAgreement);
        return getDataTable(list);
    }

    /**
     * 导出采购融资协议列表
     */
    @PreAuthorize("@ss.hasPermi('purchase:purchase_financing_agreement:export')")
    @Log(title = "采购融资协议", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PurchaseFinancingAgreement purchaseFinancingAgreement) {
        List<PurchaseFinancingAgreement> list = purchaseFinancingAgreementService.selectPurchaseFinancingAgreementList(purchaseFinancingAgreement);
        ExcelUtil<PurchaseFinancingAgreement> util = new ExcelUtil<PurchaseFinancingAgreement>(PurchaseFinancingAgreement.class);
        util.exportExcel(response, list, "采购融资协议数据");
    }

    /**
     * 获取采购融资协议详细信息
     */
    @PreAuthorize("@ss.hasPermi('purchase:purchase_financing_agreement:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(purchaseFinancingAgreementService.selectPurchaseFinancingAgreementById(id));
    }

    /**
     * 新增采购融资协议
     */
    @PreAuthorize("@ss.hasPermi('purchase:purchase_financing_agreement:add')")
    @Log(title = "采购融资协议", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PurchaseFinancingAgreement purchaseFinancingAgreement) {
        return toAjax(purchaseFinancingAgreementService.insertPurchaseFinancingAgreement(purchaseFinancingAgreement));
    }

    /**
     * 修改采购融资协议
     */
    @PreAuthorize("@ss.hasPermi('purchase:purchase_financing_agreement:edit')")
    @Log(title = "采购融资协议", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PurchaseFinancingAgreement purchaseFinancingAgreement) {
        return toAjax(purchaseFinancingAgreementService.updatePurchaseFinancingAgreement(purchaseFinancingAgreement));
    }

    /**
     * 删除采购融资协议
     */
    @PreAuthorize("@ss.hasPermi('purchase:purchase_financing_agreement:remove')")
    @Log(title = "采购融资协议", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(purchaseFinancingAgreementService.deletePurchaseFinancingAgreementByIds(ids));
    }
}
