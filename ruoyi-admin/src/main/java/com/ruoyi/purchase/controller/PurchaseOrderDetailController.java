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
import com.ruoyi.purchase.domain.PurchaseOrderDetail;
import com.ruoyi.purchase.service.IPurchaseOrderDetailService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 采购单详情Controller
 * 
 * @author hongru
 * @date 2023-12-08
 */
@RestController
@RequestMapping("/purchase/order_detail")
public class PurchaseOrderDetailController extends BaseController {
    @Resource
    private IPurchaseOrderDetailService purchaseOrderDetailService;

    /**
     * 查询采购单详情列表
     */
    @PreAuthorize("@ss.hasPermi('purchase:order_detail:list')")
    @GetMapping("/list")
    public TableDataInfo list(PurchaseOrderDetail purchaseOrderDetail) {
        startPage();
        List<PurchaseOrderDetail> list = purchaseOrderDetailService.selectPurchaseOrderDetailList(purchaseOrderDetail);
        return getDataTableWrapper(list,v-> purchaseOrderDetailService.wrapper(v));
    }

    /**
     * 导出采购单详情列表
     */
    @PreAuthorize("@ss.hasPermi('purchase:order_detail:export')")
    @Log(title = "采购单详情", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PurchaseOrderDetail purchaseOrderDetail) {
        List<PurchaseOrderDetail> list = purchaseOrderDetailService.selectPurchaseOrderDetailList(purchaseOrderDetail);
        ExcelUtil<PurchaseOrderDetail> util = new ExcelUtil<PurchaseOrderDetail>(PurchaseOrderDetail.class);
        util.exportExcel(response, list, "采购单详情数据");
    }

    /**
     * 获取采购单详情详细信息
     */
    @PreAuthorize("@ss.hasPermi('purchase:order_detail:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(purchaseOrderDetailService.wrapper(purchaseOrderDetailService.selectPurchaseOrderDetailById(id)));
    }

    /**
     * 新增采购单详情
     */
    @PreAuthorize("@ss.hasPermi('purchase:order_detail:add')")
    @Log(title = "采购单详情", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PurchaseOrderDetail purchaseOrderDetail) {
        return AjaxResult.success(purchaseOrderDetailService.insertPurchaseOrderDetail(purchaseOrderDetail));
    }

    /**
     * 修改采购单详情
     */
    @PreAuthorize("@ss.hasPermi('purchase:order_detail:edit')")
    @Log(title = "采购单详情", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PurchaseOrderDetail purchaseOrderDetail) {
        return AjaxResult.success(purchaseOrderDetailService.updatePurchaseOrderDetail(purchaseOrderDetail));
    }

    /**
     * 删除采购单详情
     */
    @PreAuthorize("@ss.hasPermi('purchase:order_detail:remove')")
    @Log(title = "采购单详情", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(purchaseOrderDetailService.deletePurchaseOrderDetailByIds(ids));
    }
}
