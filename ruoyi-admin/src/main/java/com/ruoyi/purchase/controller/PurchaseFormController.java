package com.ruoyi.purchase.controller;

import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.purchase.domain.PurchaseFormWrapper;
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
import com.ruoyi.purchase.domain.PurchaseForm;
import com.ruoyi.purchase.service.IPurchaseFormService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 采购单Controller
 * 
 * @author hongru
 * @date 2023-12-01
 */
@RestController
@RequestMapping("/purchase/form")
public class PurchaseFormController extends BaseController {
    @Resource
    private IPurchaseFormService purchaseFormService;

    /**
     * 查询采购单列表
     */
    @PreAuthorize("@ss.hasPermi('purchase:form:list')")
    @GetMapping("/list")
    public TableDataInfo list(PurchaseForm purchaseForm) {
        startPage();
        List<PurchaseForm> list = purchaseFormService.selectPurchaseFormList(purchaseForm);
        return getDataTableWrapper(list, val -> purchaseFormService.wrapper(val));
    }

    /**
     * 导出采购单列表
     */
    @PreAuthorize("@ss.hasPermi('purchase:form:export')")
    @Log(title = "采购单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PurchaseForm purchaseForm) {
        List<PurchaseForm> list = purchaseFormService.selectPurchaseFormList(purchaseForm);
        ExcelUtil<PurchaseForm> util = new ExcelUtil<PurchaseForm>(PurchaseForm.class);
        util.exportExcel(response, list, "采购单数据");
    }

    /**
     * 获取采购单详细信息
     */
    @PreAuthorize("@ss.hasPermi('purchase:form:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(purchaseFormService.selectPurchaseFormById(id));
    }

    /**
     * 新增采购单
     */
    @PreAuthorize("@ss.hasPermi('purchase:form:add')")
    @Log(title = "采购单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PurchaseForm purchaseForm) {
        return toAjax(purchaseFormService.insertPurchaseForm(purchaseForm));
    }

    /**
     * 修改采购单
     */
    @PreAuthorize("@ss.hasPermi('purchase:form:edit')")
    @Log(title = "采购单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PurchaseForm purchaseForm) {
        return toAjax(purchaseFormService.updatePurchaseForm(purchaseForm));
    }

    /**
     * 删除采购单
     */
    @PreAuthorize("@ss.hasPermi('purchase:form:remove')")
    @Log(title = "采购单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(purchaseFormService.deletePurchaseFormByIds(ids));
    }
}
