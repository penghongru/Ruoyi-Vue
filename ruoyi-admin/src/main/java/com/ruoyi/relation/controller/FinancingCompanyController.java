package com.ruoyi.relation.controller;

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
import com.ruoyi.relation.domain.FinancingCompany;
import com.ruoyi.relation.service.IFinancingCompanyService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 融资公司Controller
 * 
 * @author hongru
 * @date 2023-12-01
 */
@RestController
@RequestMapping("/relation/financing_company")
public class FinancingCompanyController extends BaseController {
    @Resource
    private IFinancingCompanyService financingCompanyService;

    /**
     * 查询融资公司列表
     */
    @PreAuthorize("@ss.hasPermi('relation:financing_company:list')")
    @GetMapping("/list")
    public TableDataInfo list(FinancingCompany financingCompany) {
        startPage();
        List<FinancingCompany> list = financingCompanyService.selectFinancingCompanyList(financingCompany);
        return getDataTable(list);
    }

    /**
     * 导出融资公司列表
     */
    @PreAuthorize("@ss.hasPermi('relation:financing_company:export')")
    @Log(title = "融资公司", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, FinancingCompany financingCompany) {
        List<FinancingCompany> list = financingCompanyService.selectFinancingCompanyList(financingCompany);
        ExcelUtil<FinancingCompany> util = new ExcelUtil<FinancingCompany>(FinancingCompany.class);
        util.exportExcel(response, list, "融资公司数据");
    }

    /**
     * 获取融资公司详细信息
     */
    @PreAuthorize("@ss.hasPermi('relation:financing_company:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(financingCompanyService.selectFinancingCompanyById(id));
    }

    /**
     * 新增融资公司
     */
    @PreAuthorize("@ss.hasPermi('relation:financing_company:add')")
    @Log(title = "融资公司", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody FinancingCompany financingCompany) {
        return toAjax(financingCompanyService.insertFinancingCompany(financingCompany));
    }

    /**
     * 修改融资公司
     */
    @PreAuthorize("@ss.hasPermi('relation:financing_company:edit')")
    @Log(title = "融资公司", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody FinancingCompany financingCompany) {
        return toAjax(financingCompanyService.updateFinancingCompany(financingCompany));
    }

    /**
     * 删除融资公司
     */
    @PreAuthorize("@ss.hasPermi('relation:financing_company:remove')")
    @Log(title = "融资公司", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(financingCompanyService.deleteFinancingCompanyByIds(ids));
    }
}
