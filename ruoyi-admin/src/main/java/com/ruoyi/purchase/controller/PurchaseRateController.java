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
import com.ruoyi.purchase.domain.PurchaseRate;
import com.ruoyi.purchase.service.IPurchaseRateService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 采购评分Controller
 * 
 * @author hongru
 * @date 2023-12-10
 */
@RestController
@RequestMapping("/purchase/rate")
public class PurchaseRateController extends BaseController {
    @Resource
    private IPurchaseRateService purchaseRateService;

    /**
     * 查询采购评分列表
     */
    @PreAuthorize("@ss.hasPermi('purchase:rate:list')")
    @GetMapping("/list")
    public TableDataInfo list(PurchaseRate purchaseRate) {
        startPage();
        List<PurchaseRate> list = purchaseRateService.selectPurchaseRateList(purchaseRate);
        return getDataTableWrapper(list,v-> purchaseRateService.wrapper(v));
    }

    /**
     * 导出采购评分列表
     */
    @PreAuthorize("@ss.hasPermi('purchase:rate:export')")
    @Log(title = "采购评分", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PurchaseRate purchaseRate) {
        List<PurchaseRate> list = purchaseRateService.selectPurchaseRateList(purchaseRate);
        ExcelUtil<PurchaseRate> util = new ExcelUtil<PurchaseRate>(PurchaseRate.class);
        util.exportExcel(response, list, "采购评分数据");
    }

    /**
     * 获取采购评分详细信息
     */
    @PreAuthorize("@ss.hasPermi('purchase:rate:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(purchaseRateService.wrapper(purchaseRateService.selectPurchaseRateById(id)));
    }

    /**
     * 新增采购评分
     */
    @PreAuthorize("@ss.hasPermi('purchase:rate:add')")
    @Log(title = "采购评分", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PurchaseRate purchaseRate) {
        return AjaxResult.success(purchaseRateService.insertPurchaseRate(purchaseRate));
    }

    /**
     * 修改采购评分
     */
    @PreAuthorize("@ss.hasPermi('purchase:rate:edit')")
    @Log(title = "采购评分", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PurchaseRate purchaseRate) {
        return AjaxResult.success(purchaseRateService.updatePurchaseRate(purchaseRate));
    }

    /**
     * 删除采购评分
     */
    @PreAuthorize("@ss.hasPermi('purchase:rate:remove')")
    @Log(title = "采购评分", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(purchaseRateService.deletePurchaseRateByIds(ids));
    }
}
