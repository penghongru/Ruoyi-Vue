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
import com.ruoyi.business.purchase.domain.PurchaseOrderContainer;
import com.ruoyi.business.purchase.service.IPurchaseOrderContainerService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 采购订单集装箱Controller
 * 
 * @author hongru
 * @date 2025-03-02
 */
@Api(tags = "采购订单集装箱")
@RestController
@RequestMapping("/business/purchase_order_container")
public class PurchaseOrderContainerController extends BaseController {
    @Resource
    private IPurchaseOrderContainerService purchaseOrderContainerService;

    @ApiOperation("查询采购订单集装箱列表")
    @PreAuthorize("@ss.hasPermi('business:purchase_order_container:list')")
    @GetMapping("/list")
    public TableDataInfo list(PurchaseOrderContainer purchaseOrderContainer) {
        startPage();
        List<PurchaseOrderContainer> list = purchaseOrderContainerService.selectPurchaseOrderContainerList(purchaseOrderContainer);
        return getDataTable(list);
    }

    @ApiOperation("导出采购订单集装箱列表")
    @PreAuthorize("@ss.hasPermi('business:purchase_order_container:export')")
    @Log(title = "采购订单集装箱", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PurchaseOrderContainer purchaseOrderContainer) {
        List<PurchaseOrderContainer> list = purchaseOrderContainerService.selectPurchaseOrderContainerList(purchaseOrderContainer);
        ExcelUtil<PurchaseOrderContainer> util = new ExcelUtil<PurchaseOrderContainer>(PurchaseOrderContainer.class);
        util.exportExcel(response, list, "采购订单集装箱数据");
    }

    @ApiOperation("获取采购订单集装箱详细信息")
    @PreAuthorize("@ss.hasPermi('business:purchase_order_container:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(purchaseOrderContainerService.selectPurchaseOrderContainerById(id));
    }

    @ApiOperation("新增采购订单集装箱")
    @PreAuthorize("@ss.hasPermi('business:purchase_order_container:add')")
    @Log(title = "采购订单集装箱", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PurchaseOrderContainer purchaseOrderContainer) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        purchaseOrderContainer.setCreateBy(username);
        purchaseOrderContainer.setCreateTime(nowDate);
        purchaseOrderContainer.setUpdateBy(username);
        purchaseOrderContainer.setUpdateTime(nowDate);
        return toAjax(purchaseOrderContainerService.insertPurchaseOrderContainer(purchaseOrderContainer));
    }

    @ApiOperation("批量新增采购订单集装箱")
    @PreAuthorize("@ss.hasPermi('business:purchase_order_container:add')")
    @Log(title = "采购订单集装箱", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<PurchaseOrderContainer> purchaseOrderContainerList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(purchaseOrderContainerList).forEach(purchaseOrderContainer -> {
            purchaseOrderContainer.setCreateBy(username);
            purchaseOrderContainer.setCreateTime(nowDate);
            purchaseOrderContainer.setUpdateBy(username);
            purchaseOrderContainer.setUpdateTime(nowDate);
        });
        return toAjax(purchaseOrderContainerService.insertPurchaseOrderContainerBatch(purchaseOrderContainerList));
    }

    @ApiOperation("修改采购订单集装箱")
    @PreAuthorize("@ss.hasPermi('business:purchase_order_container:edit')")
    @Log(title = "采购订单集装箱", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PurchaseOrderContainer purchaseOrderContainer) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        purchaseOrderContainer.setUpdateBy(username);
        purchaseOrderContainer.setUpdateTime(nowDate);
        return toAjax(purchaseOrderContainerService.updatePurchaseOrderContainer(purchaseOrderContainer));
    }

    @ApiOperation("批量修改采购订单集装箱")
    @PreAuthorize("@ss.hasPermi('business:purchase_order_container:edit')")
    @Log(title = "采购订单集装箱", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<PurchaseOrderContainer> purchaseOrderContainerList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(purchaseOrderContainerList).forEach(purchaseOrderContainer -> {
            purchaseOrderContainer.setUpdateBy(username);
            purchaseOrderContainer.setUpdateTime(nowDate);
        });
        return toAjax(purchaseOrderContainerService.updatePurchaseOrderContainerBatch(purchaseOrderContainerList));
    }

    @ApiOperation("删除采购订单集装箱")
    @PreAuthorize("@ss.hasPermi('business:purchase_order_container:remove')")
    @Log(title = "采购订单集装箱", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(purchaseOrderContainerService.deletePurchaseOrderContainerByIds(ids));
    }
}
