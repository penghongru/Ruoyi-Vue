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
import com.ruoyi.purchase.domain.FinanceAgreement;
import com.ruoyi.purchase.service.IFinanceAgreementService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 融资协议Controller
 * 
 * @author hongru
 * @date 2023-12-08
 */
@RestController
@RequestMapping("/purchase/finance_agreement")
public class FinanceAgreementController extends BaseController {
    @Resource
    private IFinanceAgreementService financeAgreementService;

    /**
     * 查询融资协议列表
     */
    @PreAuthorize("@ss.hasPermi('purchase:finance_agreement:list')")
    @GetMapping("/list")
    public TableDataInfo list(FinanceAgreement financeAgreement) {
        startPage();
        List<FinanceAgreement> list = financeAgreementService.selectFinanceAgreementList(financeAgreement);
        return getDataTableWrapper(list,v->financeAgreementService.wrapper(v));
    }

    /**
     * 导出融资协议列表
     */
    @PreAuthorize("@ss.hasPermi('purchase:finance_agreement:export')")
    @Log(title = "融资协议", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, FinanceAgreement financeAgreement) {
        List<FinanceAgreement> list = financeAgreementService.selectFinanceAgreementList(financeAgreement);
        ExcelUtil<FinanceAgreement> util = new ExcelUtil<FinanceAgreement>(FinanceAgreement.class);
        util.exportExcel(response, list, "融资协议数据");
    }

    /**
     * 获取融资协议详细信息
     */
    @PreAuthorize("@ss.hasPermi('purchase:finance_agreement:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(financeAgreementService.wrapper(financeAgreementService.selectFinanceAgreementById(id)));
    }

    /**
     * 新增融资协议
     */
    @PreAuthorize("@ss.hasPermi('purchase:finance_agreement:add')")
    @Log(title = "融资协议", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody FinanceAgreement financeAgreement) {
        return AjaxResult.success(financeAgreementService.insertFinanceAgreement(financeAgreement));
    }

    /**
     * 修改融资协议
     */
    @PreAuthorize("@ss.hasPermi('purchase:finance_agreement:edit')")
    @Log(title = "融资协议", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody FinanceAgreement financeAgreement) {
        return AjaxResult.success(financeAgreementService.updateFinanceAgreement(financeAgreement));
    }

    /**
     * 删除融资协议
     */
    @PreAuthorize("@ss.hasPermi('purchase:finance_agreement:remove')")
    @Log(title = "融资协议", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(financeAgreementService.deleteFinanceAgreementByIds(ids));
    }
}
