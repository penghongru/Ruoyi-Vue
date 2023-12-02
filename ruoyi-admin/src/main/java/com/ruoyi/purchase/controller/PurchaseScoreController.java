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
import com.ruoyi.purchase.domain.PurchaseScore;
import com.ruoyi.purchase.service.IPurchaseScoreService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 采购评分Controller
 * 
 * @author hongru
 * @date 2023-12-02
 */
@RestController
@RequestMapping("/purchase/score")
public class PurchaseScoreController extends BaseController {
    @Resource
    private IPurchaseScoreService purchaseScoreService;

    /**
     * 查询采购评分列表
     */
    @PreAuthorize("@ss.hasPermi('purchase:score:list')")
    @GetMapping("/list")
    public TableDataInfo list(PurchaseScore purchaseScore) {
        startPage();
        List<PurchaseScore> list = purchaseScoreService.selectPurchaseScoreList(purchaseScore);
        return getDataTable(list);
    }

    /**
     * 导出采购评分列表
     */
    @PreAuthorize("@ss.hasPermi('purchase:score:export')")
    @Log(title = "采购评分", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PurchaseScore purchaseScore) {
        List<PurchaseScore> list = purchaseScoreService.selectPurchaseScoreList(purchaseScore);
        ExcelUtil<PurchaseScore> util = new ExcelUtil<PurchaseScore>(PurchaseScore.class);
        util.exportExcel(response, list, "采购评分数据");
    }

    /**
     * 获取采购评分详细信息
     */
    @PreAuthorize("@ss.hasPermi('purchase:score:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(purchaseScoreService.selectPurchaseScoreById(id));
    }

    /**
     * 新增采购评分
     */
    @PreAuthorize("@ss.hasPermi('purchase:score:add')")
    @Log(title = "采购评分", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PurchaseScore purchaseScore) {
        return toAjax(purchaseScoreService.insertPurchaseScore(purchaseScore));
    }

    /**
     * 修改采购评分
     */
    @PreAuthorize("@ss.hasPermi('purchase:score:edit')")
    @Log(title = "采购评分", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PurchaseScore purchaseScore) {
        return toAjax(purchaseScoreService.updatePurchaseScore(purchaseScore));
    }

    /**
     * 删除采购评分
     */
    @PreAuthorize("@ss.hasPermi('purchase:score:remove')")
    @Log(title = "采购评分", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(purchaseScoreService.deletePurchaseScoreByIds(ids));
    }
}
