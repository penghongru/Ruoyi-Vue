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
import com.ruoyi.purchase.domain.RelPurchaseFinance;
import com.ruoyi.purchase.service.IRelPurchaseFinanceService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 采购单融资协议关系Controller
 * 
 * @author hongru
 * @date 2023-12-19
 */
@RestController
@RequestMapping("/purchase/rel_purchase_finance")
public class RelPurchaseFinanceController extends BaseController {
    @Resource
    private IRelPurchaseFinanceService relPurchaseFinanceService;

    /**
     * 查询采购单融资协议关系列表
     */
    @PreAuthorize("@ss.hasPermi('purchase:rel_purchase_finance:list')")
    @GetMapping("/list")
    public TableDataInfo list(RelPurchaseFinance relPurchaseFinance) {
        startPage();
        List<RelPurchaseFinance> list = relPurchaseFinanceService.selectRelPurchaseFinanceList(relPurchaseFinance);
        return getDataTable(list);
    }

    /**
     * 导出采购单融资协议关系列表
     */
    @PreAuthorize("@ss.hasPermi('purchase:rel_purchase_finance:export')")
    @Log(title = "采购单融资协议关系", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, RelPurchaseFinance relPurchaseFinance) {
        List<RelPurchaseFinance> list = relPurchaseFinanceService.selectRelPurchaseFinanceList(relPurchaseFinance);
        ExcelUtil<RelPurchaseFinance> util = new ExcelUtil<RelPurchaseFinance>(RelPurchaseFinance.class);
        util.exportExcel(response, list, "采购单融资协议关系数据");
    }

    /**
     * 获取采购单融资协议关系详细信息
     */
    @PreAuthorize("@ss.hasPermi('purchase:rel_purchase_finance:query')")
    @GetMapping(value = "/{purchaseOrderId}")
    public AjaxResult getInfo(@PathVariable("purchaseOrderId") Long purchaseOrderId) {
        return success(relPurchaseFinanceService.selectRelPurchaseFinanceByPurchaseOrderId(purchaseOrderId));
    }

    /**
     * 新增采购单融资协议关系
     */
    @PreAuthorize("@ss.hasPermi('purchase:rel_purchase_finance:add')")
    @Log(title = "采购单融资协议关系", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody RelPurchaseFinance relPurchaseFinance) {
        return AjaxResult.success(relPurchaseFinanceService.insertRelPurchaseFinance(relPurchaseFinance));
    }

    /**
     * 修改采购单融资协议关系
     */
    @PreAuthorize("@ss.hasPermi('purchase:rel_purchase_finance:edit')")
    @Log(title = "采购单融资协议关系", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody RelPurchaseFinance relPurchaseFinance) {
        return AjaxResult.success(relPurchaseFinanceService.updateRelPurchaseFinance(relPurchaseFinance));
    }

    /**
     * 删除采购单融资协议关系
     */
    @PreAuthorize("@ss.hasPermi('purchase:rel_purchase_finance:remove')")
    @Log(title = "采购单融资协议关系", businessType = BusinessType.DELETE)
	@DeleteMapping("/{purchaseOrderIds}")
    public AjaxResult remove(@PathVariable Long[] purchaseOrderIds) {
        return toAjax(relPurchaseFinanceService.deleteRelPurchaseFinanceByPurchaseOrderIds(purchaseOrderIds));
    }
}
