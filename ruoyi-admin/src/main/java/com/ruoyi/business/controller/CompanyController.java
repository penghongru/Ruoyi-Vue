package com.ruoyi.business.controller;

import com.ruoyi.business.domain.Company;
import com.ruoyi.business.service.ICompanyService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.poi.ExcelUtil;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.Date;
import java.util.List;

/**
 * 公司Controller
 *
 * @author hongru
 * @date 2024-03-01
 */
@RestController
@RequestMapping("/business/company")
public class CompanyController extends BaseController {
    @Resource
    private ICompanyService companyService;

    /**
     * 查询公司列表
     */
    @PreAuthorize("@ss.hasPermi('business:company:list')")
    @GetMapping("/list")
    public TableDataInfo list(Company company) {
        startPage();
        List<Company> list = companyService.selectCompanyList(company);
        return getDataTable(list);
    }

    /**
     * 导出公司列表
     */
    @PreAuthorize("@ss.hasPermi('business:company:export')")
    @Log(title = "公司", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Company company) {
        List<Company> list = companyService.selectCompanyList(company);
        ExcelUtil<Company> util = new ExcelUtil<Company>(Company.class);
        util.exportExcel(response, list, "公司数据");
    }

    /**
     * 获取公司详细信息
     */
    @PreAuthorize("@ss.hasPermi('business:company:query')")
    @GetMapping(value = "/{companyId}")
    public AjaxResult getInfo(@PathVariable("companyId") Long companyId) {
        return success(companyService.selectCompanyByCompanyId(companyId));
    }

    /**
     * 新增公司
     */
    @PreAuthorize("@ss.hasPermi('business:company:add')")
    @Log(title = "公司", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Company company) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        company.setCreateBy(username);
        company.setCreateTime(nowDate);
        company.setUpdateBy(username);
        company.setUpdateTime(nowDate);
        return toAjax(companyService.insertCompany(company));
    }

    /**
     * 批量新增公司
     */
    @PreAuthorize("@ss.hasPermi('business:company:add')")
    @Log(title = "公司", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<Company> companyList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(companyList).forEach(company -> {
            company.setCreateBy(username);
            company.setCreateTime(nowDate);
            company.setUpdateBy(username);
            company.setUpdateTime(nowDate);
        });
        return toAjax(companyService.insertCompanyBatch(companyList));
    }

    /**
     * 修改公司
     */
    @PreAuthorize("@ss.hasPermi('business:company:edit')")
    @Log(title = "公司", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Company company) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        company.setUpdateBy(username);
        company.setUpdateTime(nowDate);
        return toAjax(companyService.updateCompany(company));
    }

    /**
     * 批量修改公司
     */
    @PreAuthorize("@ss.hasPermi('business:company:edit')")
    @Log(title = "公司", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<Company> companyList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(companyList).forEach(company -> {
            company.setUpdateBy(username);
            company.setUpdateTime(nowDate);
        });
        return toAjax(companyService.updateCompanyBatch(companyList));
    }

    /**
     * 删除公司
     */
    @PreAuthorize("@ss.hasPermi('business:company:remove')")
    @Log(title = "公司", businessType = BusinessType.DELETE)
    @DeleteMapping("/{companyIds}")
    public AjaxResult remove(@PathVariable Long[] companyIds) {
        return toAjax(companyService.deleteCompanyByCompanyIds(companyIds));
    }
}
