package com.ruoyi.order.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.order.domain.Purchase;
import com.ruoyi.order.domain.wrapper.PurchaseWrapper;
import com.ruoyi.order.service.IPurchaseService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * 采购单Controller
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@Api(tags = "采购单")
@RestController
@RequestMapping("/order/purchase")
public class PurchaseController extends BaseController {
    @Resource
    private IPurchaseService purchaseService;

    @ApiOperation("采购完成")
    @PreAuthorize("@ss.hasPermi('order:purchase:edit')")
    @GetMapping("/finish/{id}")
    public AjaxResult finishPurchase(@PathVariable("id") Long id) {
        return AjaxResult.success(purchaseService.purchaseFinish(id));
    }

    @ApiOperation("驳回采购")
    @PreAuthorize("@ss.hasPermi('order:purchase:approval')")
    @GetMapping("/reject/{id}")
    public AjaxResult rejectPurchase(@PathVariable("id") Long id) {
        return AjaxResult.success(
                Optional.of(id)
                        .map(purchaseService::selectPurchaseById)
                        .map(purchase -> {
                            purchase.setStatus("已撤销");
                            return purchaseService.updatePurchase(purchase);
                        }).orElse(0));
    }

    @ApiOperation("同意采购")
    @PreAuthorize("@ss.hasPermi('order:purchase:approval')")
    @GetMapping("/agree/{id}")
    public AjaxResult agreePurchase(@PathVariable("id") Long id) {
        return AjaxResult.success(
                Optional.of(id)
                        .map(purchaseService::selectPurchaseById)
                        .map(purchase -> {
                            purchase.setStatus("采购中");
                            return purchaseService.updatePurchase(purchase);
                        }).orElse(0));
    }

    @ApiOperation("制单完成")
    @PreAuthorize("@ss.hasPermi('order:purchase:edit')")
    @GetMapping("/bill/finish/{id}")
    public AjaxResult billFinish(@PathVariable("id") Long id) {
        return AjaxResult.success(
                Optional.of(id)
                        .map(purchaseService::selectPurchaseById)
                        .map(purchase -> {
                            purchase.setStatus("待审核");
                            return purchaseService.updatePurchase(purchase);
                        }).orElse(0));
    }

    @ApiOperation("检查编码是否重复")
    @PreAuthorize("@ss.hasPermi('order:purchase:query')")
    @GetMapping("/code/check/{code}")
    public AjaxResult checkCodeUnique(@PathVariable("code") String code) {
        return AjaxResult.success(purchaseService.checkCodeUnique(code));
    }

    @ApiOperation("查询采购单列表")
    @PreAuthorize("@ss.hasPermi('order:purchase:list')")
    @GetMapping("/list")
    public TableDataInfo list(Purchase purchase) {
        startPage();
        List<Purchase> list = purchaseService.selectPurchaseList(purchase);
        return getDataTable(list);
    }

    @ApiOperation("查询采购单列表,含包装数据")
    @PreAuthorize("@ss.hasPermi('order:purchase:list')")
    @GetMapping("/list/wrapper")
    public TableDataInfo listWrapper(Purchase purchase) {
        startPage();
        List<Purchase> list = purchaseService.selectPurchaseList(purchase);
        return getDataTableWrapper(list, purchaseService::wrapper);
    }

    @ApiOperation("导出采购单列表")
    @PreAuthorize("@ss.hasPermi('order:purchase:export')")
    @Log(title = "采购单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Purchase purchase) {
        List<Purchase> list = purchaseService.selectPurchaseList(purchase);
        ExcelUtil<Purchase> util = new ExcelUtil<Purchase>(Purchase.class);
        util.exportExcel(response, list, "采购单数据");
    }

    @ApiOperation("获取采购单详细信息")
    @PreAuthorize("@ss.hasPermi('order:purchase:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(purchaseService.selectPurchaseById(id));
    }

    @ApiOperation("新增采购单")
    @PreAuthorize("@ss.hasPermi('order:purchase:add')")
    @Log(title = "采购单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PurchaseWrapper purchase) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        purchase.setCreateBy(username);
        purchase.setCreateTime(nowDate);
        purchase.setUpdateBy(username);
        purchase.setUpdateTime(nowDate);
        return toAjax(purchaseService.insertPurchase(purchase));
    }

    @ApiOperation("批量新增采购单")
    @PreAuthorize("@ss.hasPermi('order:purchase:add')")
    @Log(title = "采购单", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<PurchaseWrapper> purchaseList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(purchaseList).forEach(purchase -> {
            purchase.setCreateBy(username);
            purchase.setCreateTime(nowDate);
            purchase.setUpdateBy(username);
            purchase.setUpdateTime(nowDate);
        });
        return toAjax(purchaseService.insertPurchaseBatch(purchaseList));
    }

    @ApiOperation("修改采购单")
    @PreAuthorize("@ss.hasPermi('order:purchase:edit')")
    @Log(title = "采购单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PurchaseWrapper purchase) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        purchase.setUpdateBy(username);
        purchase.setUpdateTime(nowDate);
        return toAjax(purchaseService.updatePurchase(purchase));
    }

    @ApiOperation("修改采购单,不包含子表")
    @PreAuthorize("@ss.hasPermi('order:purchase:edit')")
    @Log(title = "采购单", businessType = BusinessType.UPDATE)
    @PutMapping("/origin")
    public AjaxResult editOrigin(@RequestBody PurchaseWrapper purchase) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        purchase.setUpdateBy(username);
        purchase.setUpdateTime(nowDate);
        return toAjax(purchaseService.updatePurchaseOrigin(purchase));
    }

    @ApiOperation("批量修改采购单")
    @PreAuthorize("@ss.hasPermi('order:purchase:edit')")
    @Log(title = "采购单", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<PurchaseWrapper> purchaseList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(purchaseList).forEach(purchase -> {
            purchase.setUpdateBy(username);
            purchase.setUpdateTime(nowDate);
        });
        return toAjax(purchaseService.updatePurchaseBatch(purchaseList));
    }

    @ApiOperation("删除采购单 - (逻辑删除)")
    @PreAuthorize("@ss.hasPermi('order:purchase:remove')")
    @Log(title = "采购单 - (逻辑删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(purchaseService.deletePurchaseByIds(ids));
    }

    @ApiOperation("删除采购单 - (物理删除)")
    @PreAuthorize("@ss.hasPermi('order:purchase:remove')")
    @Log(title = "采购单 - (物理删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/real/{ids}")
    public AjaxResult removeReal(@PathVariable Long[] ids) {
        return toAjax(purchaseService.deletePurchaseByIdsReal(ids));
    }
}
