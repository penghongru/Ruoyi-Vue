package com.ruoyi.business.controller;

import com.ruoyi.business.domain.Policy;
import com.ruoyi.business.domain.PolicyPdfImport;
import com.ruoyi.business.service.IPolicyService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 保单Controller
 * 
 * @author hongru
 * @date 2024-01-04
 */
@RestController
@RequestMapping("/business/policy")
public class PolicyController extends BaseController {
    @Resource
    private IPolicyService policyService;

    /**
     * pdf 导入
     */
    @PreAuthorize("@ss.hasPermi('business:policy:add')")
    @PostMapping("/pdf/import")
    public AjaxResult importPdf(@RequestBody PolicyPdfImport pdfImport) {
        return AjaxResult.success(policyService.importPdf(pdfImport));
    }


    /**
     * 查询保单列表
     */
    @PreAuthorize("@ss.hasPermi('business:policy:list')")
    @GetMapping("/list")
    public TableDataInfo list(Policy policy) {
        startPage();
        List<Policy> list = policyService.selectPolicyList(policy);
        return getDataTable(list);
    }

    /**
     * 导出保单列表
     */
    @PreAuthorize("@ss.hasPermi('business:policy:export')")
    @Log(title = "保单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Policy policy) {
        List<Policy> list = policyService.selectPolicyList(policy);
        ExcelUtil<Policy> util = new ExcelUtil<Policy>(Policy.class);
        util.exportExcel(response, list, "保单数据");
    }

    /**
     * 获取保单详细信息
     */
    @PreAuthorize("@ss.hasPermi('business:policy:query')")
    @GetMapping(value = "/{policyId}")
    public AjaxResult getInfo(@PathVariable("policyId") Long policyId) {
        return success(policyService.selectPolicyByPolicyId(policyId));
    }

    /**
     * 新增保单
     */
    @PreAuthorize("@ss.hasPermi('business:policy:add')")
    @Log(title = "保单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Policy policy) {
        return AjaxResult.success(policyService.insertPolicy(policy));
    }

    /**
     * 修改保单
     */
    @PreAuthorize("@ss.hasPermi('business:policy:edit')")
    @Log(title = "保单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Policy policy) {
        return AjaxResult.success(policyService.updatePolicy(policy));
    }

    /**
     * 删除保单
     */
    @PreAuthorize("@ss.hasPermi('business:policy:remove')")
    @Log(title = "保单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{policyIds}")
    public AjaxResult remove(@PathVariable Long[] policyIds) {
        return toAjax(policyService.deletePolicyByPolicyIds(policyIds));
    }
}
