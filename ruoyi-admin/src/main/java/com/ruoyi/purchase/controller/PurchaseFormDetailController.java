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
import com.ruoyi.purchase.domain.PurchaseFormDetail;
import com.ruoyi.purchase.service.IPurchaseFormDetailService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 采购单详情Controller
 * 
 * @author hongru
 * @date 2023-12-02
 */
@RestController
@RequestMapping("/purchase/form_detail")
public class PurchaseFormDetailController extends BaseController {
    @Resource
    private IPurchaseFormDetailService purchaseFormDetailService;

    /**
     * 查询采购单详情列表
     */
    @PreAuthorize("@ss.hasPermi('purchase:form_detail:list')")
    @GetMapping("/list")
    public TableDataInfo list(PurchaseFormDetail purchaseFormDetail) {
        startPage();
        List<PurchaseFormDetail> list = purchaseFormDetailService.selectPurchaseFormDetailList(purchaseFormDetail);
        return getDataTable(list);
    }

    /**
     * 导出采购单详情列表
     */
    @PreAuthorize("@ss.hasPermi('purchase:form_detail:export')")
    @Log(title = "采购单详情", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PurchaseFormDetail purchaseFormDetail) {
        List<PurchaseFormDetail> list = purchaseFormDetailService.selectPurchaseFormDetailList(purchaseFormDetail);
        ExcelUtil<PurchaseFormDetail> util = new ExcelUtil<PurchaseFormDetail>(PurchaseFormDetail.class);
        util.exportExcel(response, list, "采购单详情数据");
    }

    /**
     * 获取采购单详情详细信息
     */
    @PreAuthorize("@ss.hasPermi('purchase:form_detail:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(purchaseFormDetailService.selectPurchaseFormDetailById(id));
    }

    /**
     * 新增采购单详情
     */
    @PreAuthorize("@ss.hasPermi('purchase:form_detail:add')")
    @Log(title = "采购单详情", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PurchaseFormDetail purchaseFormDetail) {
        return toAjax(purchaseFormDetailService.insertPurchaseFormDetail(purchaseFormDetail));
    }

    /**
     * 修改采购单详情
     */
    @PreAuthorize("@ss.hasPermi('purchase:form_detail:edit')")
    @Log(title = "采购单详情", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PurchaseFormDetail purchaseFormDetail) {
        return toAjax(purchaseFormDetailService.updatePurchaseFormDetail(purchaseFormDetail));
    }

    /**
     * 删除采购单详情
     */
    @PreAuthorize("@ss.hasPermi('purchase:form_detail:remove')")
    @Log(title = "采购单详情", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(purchaseFormDetailService.deletePurchaseFormDetailByIds(ids));
    }
}
