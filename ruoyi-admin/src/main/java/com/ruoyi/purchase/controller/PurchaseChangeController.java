package com.ruoyi.purchase.controller;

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
import com.ruoyi.purchase.domain.PurchaseChange;
import com.ruoyi.purchase.service.IPurchaseChangeService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 采购单变更记录Controller
 * 
 * @author hongru
 * @date 2025-03-07
 */
@Api(tags = "采购单变更记录")
@RestController
@RequestMapping("/purchase/purchase_order_change")
public class PurchaseChangeController extends BaseController {
    @Resource
    private IPurchaseChangeService purchaseChangeService;

    @ApiOperation("查询采购单变更记录列表")
    @PreAuthorize("@ss.hasPermi('purchase:purchase_order_change:list')")
    @GetMapping("/list")
    public TableDataInfo list(PurchaseChange purchaseChange) {
        startPage();
        List<PurchaseChange> list = purchaseChangeService.selectPurchaseChangeList(purchaseChange);
        return getDataTable(list);
    }

    @ApiOperation("导出采购单变更记录列表")
    @PreAuthorize("@ss.hasPermi('purchase:purchase_order_change:export')")
    @Log(title = "采购单变更记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PurchaseChange purchaseChange) {
        List<PurchaseChange> list = purchaseChangeService.selectPurchaseChangeList(purchaseChange);
        ExcelUtil<PurchaseChange> util = new ExcelUtil<PurchaseChange>(PurchaseChange.class);
        util.exportExcel(response, list, "采购单变更记录数据");
    }

    @ApiOperation("获取采购单变更记录详细信息")
    @PreAuthorize("@ss.hasPermi('purchase:purchase_order_change:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(purchaseChangeService.selectPurchaseChangeById(id));
    }

    @ApiOperation("新增采购单变更记录")
    @PreAuthorize("@ss.hasPermi('purchase:purchase_order_change:add')")
    @Log(title = "采购单变更记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PurchaseChange purchaseChange) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        purchaseChange.setCreateBy(username);
        purchaseChange.setCreateTime(nowDate);
        purchaseChange.setUpdateBy(username);
        purchaseChange.setUpdateTime(nowDate);
        return toAjax(purchaseChangeService.insertPurchaseChange(purchaseChange));
    }

    @ApiOperation("批量新增采购单变更记录")
    @PreAuthorize("@ss.hasPermi('purchase:purchase_order_change:add')")
    @Log(title = "采购单变更记录", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<PurchaseChange> purchaseChangeList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(purchaseChangeList).forEach(purchaseChange -> {
            purchaseChange.setCreateBy(username);
            purchaseChange.setCreateTime(nowDate);
            purchaseChange.setUpdateBy(username);
            purchaseChange.setUpdateTime(nowDate);
        });
        return toAjax(purchaseChangeService.insertPurchaseChangeBatch(purchaseChangeList));
    }

    @ApiOperation("修改采购单变更记录")
    @PreAuthorize("@ss.hasPermi('purchase:purchase_order_change:edit')")
    @Log(title = "采购单变更记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PurchaseChange purchaseChange) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        purchaseChange.setUpdateBy(username);
        purchaseChange.setUpdateTime(nowDate);
        return toAjax(purchaseChangeService.updatePurchaseChange(purchaseChange));
    }

    @ApiOperation("批量修改采购单变更记录")
    @PreAuthorize("@ss.hasPermi('purchase:purchase_order_change:edit')")
    @Log(title = "采购单变更记录", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<PurchaseChange> purchaseChangeList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(purchaseChangeList).forEach(purchaseChange -> {
            purchaseChange.setUpdateBy(username);
            purchaseChange.setUpdateTime(nowDate);
        });
        return toAjax(purchaseChangeService.updatePurchaseChangeBatch(purchaseChangeList));
    }

    @ApiOperation("删除采购单变更记录")
    @PreAuthorize("@ss.hasPermi('purchase:purchase_order_change:remove')")
    @Log(title = "采购单变更记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(purchaseChangeService.deletePurchaseChangeByIds(ids));
    }
}
