package com.ruoyi.order.controller;

import com.ruoyi.business.domain.PurchaseAnalyzeQuery;
import com.ruoyi.business.domain.PurchaseStatisticsQuery;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.order.domain.Purchase;
import com.ruoyi.order.domain.PurchaseImport;
import com.ruoyi.order.domain.PurchaseProductImport;
import com.ruoyi.order.service.IPurchaseService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 采购单Controller
 *
 * @author hongru
 * @date 2024-07-10
 */
@Api(tags = "采购单")
@RestController
@RequestMapping("/order/purchase")
public class PurchaseController extends BaseController {
    @Resource
    private IPurchaseService purchaseService;

    @ApiOperation("清空待入库")
    @PostMapping("/clear/pre/in/{purchaseId}")
    public AjaxResult clearPreIn(@PathVariable("purchaseId") Long purchaseId) {
        return AjaxResult.success(purchaseService.clearPreIn(purchaseId));
    }

    @ApiOperation("查询采购单列表")
    @PreAuthorize("@ss.hasPermi('order:purchase:list')")
    @GetMapping("/list")
    public TableDataInfo list(Purchase purchase) {
        startPage();
        List<Purchase> list = purchaseService.selectPurchaseList(purchase);
        return getDataTable(list);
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

    @ApiOperation("导入采购单列表")
    @PostMapping("/import")
    public AjaxResult importProduct(@RequestParam String filePath) throws IOException {
        String fileUrl = RuoYiConfig.getProfile() + filePath.replace("/profile", "");
        File file = new File(fileUrl);
        ExcelUtil<PurchaseImport> util = new ExcelUtil<>(PurchaseImport.class);
        List<PurchaseImport> importList = util.importExcel(Files.newInputStream(file.toPath()));
        return AjaxResult.success(purchaseService.insertPurchaseBatch(purchaseService.reactImportData(importList)));
    }

    @ApiOperation("导入采购单列表模版")
    @PostMapping("/import/template")
    public void importProductTemplate(HttpServletResponse response) {
        ExcelUtil<PurchaseImport> util = new ExcelUtil<PurchaseImport>(PurchaseImport.class);
        util.exportExcel(response, new ArrayList<>(), "采购单导入模版");
    }

    @ApiOperation("导入采购单产品列表")
    @PostMapping("/product/import")
    public AjaxResult importPurchaseProduct(@RequestParam String filePath) throws IOException {
        String fileUrl = RuoYiConfig.getProfile() + filePath.replace("/profile", "");
        File file = new File(fileUrl);
        ExcelUtil<PurchaseProductImport> util = new ExcelUtil<>(PurchaseProductImport.class);
        List<PurchaseProductImport> importList = util.importExcel(Files.newInputStream(file.toPath()));
        return AjaxResult.success(purchaseService.reactProductImportData(importList));
    }

    @ApiOperation("导入采购单产品列表模版")
    @PostMapping("/product/import/template")
    public void importPurchaseProductTemplate(HttpServletResponse response) {
        ExcelUtil<PurchaseProductImport> util = new ExcelUtil<PurchaseProductImport>(PurchaseProductImport.class);
        util.exportExcel(response, new ArrayList<>(), "采购单产品导入模版");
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
    public AjaxResult add(@RequestBody Purchase purchase) {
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
    public AjaxResult addBatch(@RequestBody List<Purchase> purchaseList) {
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
    public AjaxResult edit(@RequestBody Purchase purchase) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        purchase.setUpdateBy(username);
        purchase.setUpdateTime(nowDate);
        return toAjax(purchaseService.updatePurchase(purchase));
    }

    @ApiOperation("批量修改采购单")
    @PreAuthorize("@ss.hasPermi('order:purchase:edit')")
    @Log(title = "采购单", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<Purchase> purchaseList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(purchaseList).forEach(purchase -> {
            purchase.setUpdateBy(username);
            purchase.setUpdateTime(nowDate);
        });
        return toAjax(purchaseService.updatePurchaseBatch(purchaseList));
    }

    @ApiOperation("删除采购单")
    @PreAuthorize("@ss.hasPermi('order:purchase:remove')")
    @Log(title = "采购单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(purchaseService.deletePurchaseByIds(ids));
    }

    @ApiOperation("完成采购单")
    @PreAuthorize("@ss.hasPermi('order:purchase:complete')")
    @Log(title = "采购单", businessType = BusinessType.UPDATE)
    @PutMapping("/complete/{id}")
    public AjaxResult complete(@PathVariable Long id) {
        return toAjax(purchaseService.completePurchase(id));
    }

    @ApiOperation("取消完成采购单")
    @PreAuthorize("@ss.hasPermi('order:purchase:uncomplete')")
    @Log(title = "采购单", businessType = BusinessType.UPDATE)
    @PutMapping("/uncomplete/{id}")
    public AjaxResult uncomplete(@PathVariable Long id) {
        return toAjax(purchaseService.uncompletePurchase(id));
    }

    @ApiOperation("根据采购单统计条件查询采购单列表")
    @PreAuthorize("@ss.hasPermi('order:purchase:list')")
    @PostMapping("/listByStatisticsCondition")
    public TableDataInfo listByStatisticsCondition(@RequestBody PurchaseStatisticsQuery query) {
        startPage();
        List<Purchase> list = purchaseService.selectPurchaseListByStatisticsCondition(query);
        return getDataTable(list);
    }

    @ApiOperation("根据采购单分析条件查询采购单列表")
    @PreAuthorize("@ss.hasPermi('order:purchase:list')")
    @PostMapping("/listByAnalyzeCondition")
    public TableDataInfo listByAnalyzeCondition(@RequestBody PurchaseAnalyzeQuery query) {
        startPage();
        List<Purchase> list = purchaseService.selectPurchaseListByAnalyzeCondition(query);
        return getDataTable(list);
    }
}
