package com.ruoyi.business.purchase.controller;

import com.ruoyi.business.purchase.domain.PurchaseOrder;
import com.ruoyi.business.purchase.domain.wrapper.PurchaseOrderWrapper;
import com.ruoyi.business.purchase.service.IPurchaseOrderService;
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
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.Date;
import java.util.List;

/**
 * 采购订单Controller
 *
 * @author hongru
 * @date 2025-03-02
 */
@Api(tags = "采购订单")
@RestController
@RequestMapping("/business/purchase_order")
public class PurchaseOrderController extends BaseController {
    @Resource
    private IPurchaseOrderService purchaseOrderService;

    @ApiOperation("查询采购订单列表")
    @PreAuthorize("@ss.hasPermi('business:purchase_order:list')")
    @GetMapping("/list")
    public TableDataInfo list(PurchaseOrder purchaseOrder) {
        startPage();
        List<PurchaseOrder> list = purchaseOrderService.selectPurchaseOrderList(purchaseOrder);
        return getDataTable(list);
    }

    @ApiOperation("查询采购订单列表(包装子表数据)")
    @PreAuthorize("@ss.hasPermi('business:purchase_order:list')")
    @GetMapping("/list/wrapper")
    public TableDataInfo listWrapper(PurchaseOrder purchaseOrder) {
        startPage();
        List<PurchaseOrder> list = purchaseOrderService.selectPurchaseOrderList(purchaseOrder);
        return getDataTableWrapper(list,purchaseOrderService::wrapper);
    }

    @ApiOperation("导出采购订单列表")
    @PreAuthorize("@ss.hasPermi('business:purchase_order:export')")
    @Log(title = "采购订单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PurchaseOrder purchaseOrder) {
        List<PurchaseOrder> list = purchaseOrderService.selectPurchaseOrderList(purchaseOrder);
        ExcelUtil<PurchaseOrder> util = new ExcelUtil<PurchaseOrder>(PurchaseOrder.class);
        util.exportExcel(response, list, "采购订单数据");
    }

    @ApiOperation("获取采购订单详细信息")
    @PreAuthorize("@ss.hasPermi('business:purchase_order:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(purchaseOrderService.selectPurchaseOrderById(id));
    }

    @ApiOperation("新增采购订单")
    @PreAuthorize("@ss.hasPermi('business:purchase_order:add')")
    @Log(title = "采购订单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PurchaseOrderWrapper purchaseOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        purchaseOrder.setCreateBy(username);
        purchaseOrder.setCreateTime(nowDate);
        purchaseOrder.setUpdateBy(username);
        purchaseOrder.setUpdateTime(nowDate);
        return toAjax(purchaseOrderService.insertPurchaseOrder(purchaseOrder));
    }

    @ApiOperation("批量新增采购订单")
    @PreAuthorize("@ss.hasPermi('business:purchase_order:add')")
    @Log(title = "采购订单", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<PurchaseOrderWrapper> purchaseOrderList) {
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

    @ApiOperation("修改采购订单")
    @PreAuthorize("@ss.hasPermi('business:purchase_order:edit')")
    @Log(title = "采购订单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PurchaseOrderWrapper purchaseOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        purchaseOrder.setUpdateBy(username);
        purchaseOrder.setUpdateTime(nowDate);
        return toAjax(purchaseOrderService.updatePurchaseOrder(purchaseOrder));
    }

    @ApiOperation("修改采购订单(不包含子表)")
    @PreAuthorize("@ss.hasPermi('business:purchase_order:edit')")
    @Log(title = "采购订单", businessType = BusinessType.UPDATE)
    @PutMapping("/origin")
    public AjaxResult editOrigin(@RequestBody PurchaseOrderWrapper purchaseOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        purchaseOrder.setUpdateBy(username);
        purchaseOrder.setUpdateTime(nowDate);
        return toAjax(purchaseOrderService.updatePurchaseOrderOrigin(purchaseOrder));
    }

    @ApiOperation("批量修改采购订单")
    @PreAuthorize("@ss.hasPermi('business:purchase_order:edit')")
    @Log(title = "采购订单", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<PurchaseOrderWrapper> purchaseOrderList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(purchaseOrderList).forEach(purchaseOrder -> {
            purchaseOrder.setUpdateBy(username);
            purchaseOrder.setUpdateTime(nowDate);
        });
        return toAjax(purchaseOrderService.updatePurchaseOrderBatch(purchaseOrderList));
    }

    @ApiOperation("删除采购订单")
    @PreAuthorize("@ss.hasPermi('business:purchase_order:remove')")
    @Log(title = "采购订单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(purchaseOrderService.deletePurchaseOrderByIds(ids));
    }
}
