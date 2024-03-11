package com.ruoyi.business.controller;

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
import com.ruoyi.business.domain.PurchaseOrder;
import com.ruoyi.business.service.IPurchaseOrderService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 采购单Controller
 * 
 * @author hongru
 * @date 2024-03-12
 */
@RestController
@RequestMapping("/business/purchase_order")
public class PurchaseOrderController extends BaseController {
    @Resource
    private IPurchaseOrderService purchaseOrderService;

    /**
     * 查询采购单列表
     */
    @PreAuthorize("@ss.hasPermi('business:purchase_order:list')")
    @GetMapping("/list")
    public TableDataInfo list(PurchaseOrder purchaseOrder) {
        startPage();
        List<PurchaseOrder> list = purchaseOrderService.selectPurchaseOrderList(purchaseOrder);
        return getDataTable(list);
    }

    /**
     * 导出采购单列表
     */
    @PreAuthorize("@ss.hasPermi('business:purchase_order:export')")
    @Log(title = "采购单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PurchaseOrder purchaseOrder) {
        List<PurchaseOrder> list = purchaseOrderService.selectPurchaseOrderList(purchaseOrder);
        ExcelUtil<PurchaseOrder> util = new ExcelUtil<PurchaseOrder>(PurchaseOrder.class);
        util.exportExcel(response, list, "采购单数据");
    }

    /**
     * 获取采购单详细信息
     */
    @PreAuthorize("@ss.hasPermi('business:purchase_order:query')")
    @GetMapping(value = "/{purchaseOrderId}")
    public AjaxResult getInfo(@PathVariable("purchaseOrderId") Long purchaseOrderId) {
        return success(purchaseOrderService.selectPurchaseOrderByPurchaseOrderId(purchaseOrderId));
    }

    /**
     * 新增采购单
     */
    @PreAuthorize("@ss.hasPermi('business:purchase_order:add')")
    @Log(title = "采购单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PurchaseOrder purchaseOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        purchaseOrder.setCreateBy(username);
        purchaseOrder.setCreateTime(nowDate);
        purchaseOrder.setUpdateBy(username);
        purchaseOrder.setUpdateTime(nowDate);
        return toAjax(purchaseOrderService.insertPurchaseOrder(purchaseOrder));
    }

    /**
     * 批量新增采购单
     */
    @PreAuthorize("@ss.hasPermi('business:purchase_order:add')")
    @Log(title = "采购单", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<PurchaseOrder> purchaseOrderList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(purchaseOrderList).forEach(purchaseOrder -> {
            purchaseOrder.setCreateBy(username);
            purchaseOrder.setCreateTime(nowDate);
            purchaseOrder.setUpdateBy(username);
            purchaseOrder.setUpdateTime(nowDate);
        });
        return toAjax(purchaseOrderService.insertPurchaseOrderBatch(purchaseOrderList));
    }

    /**
     * 修改采购单
     */
    @PreAuthorize("@ss.hasPermi('business:purchase_order:edit')")
    @Log(title = "采购单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PurchaseOrder purchaseOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        purchaseOrder.setUpdateBy(username);
        purchaseOrder.setUpdateTime(nowDate);
        return toAjax(purchaseOrderService.updatePurchaseOrder(purchaseOrder));
    }

    /**
     * 批量修改采购单
     */
    @PreAuthorize("@ss.hasPermi('business:purchase_order:edit')")
    @Log(title = "采购单", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<PurchaseOrder> purchaseOrderList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(purchaseOrderList).forEach(purchaseOrder -> {
            purchaseOrder.setUpdateBy(username);
            purchaseOrder.setUpdateTime(nowDate);
        });
        return toAjax(purchaseOrderService.updatePurchaseOrderBatch(purchaseOrderList));
    }

    /**
     * 删除采购单
     */
    @PreAuthorize("@ss.hasPermi('business:purchase_order:remove')")
    @Log(title = "采购单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{purchaseOrderIds}")
    public AjaxResult remove(@PathVariable Long[] purchaseOrderIds) {
        return toAjax(purchaseOrderService.deletePurchaseOrderByPurchaseOrderIds(purchaseOrderIds));
    }
}
