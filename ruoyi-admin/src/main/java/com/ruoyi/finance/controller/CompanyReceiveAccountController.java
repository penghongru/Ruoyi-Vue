package com.ruoyi.finance.controller;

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
import com.ruoyi.finance.domain.CompanyReceiveAccount;
import com.ruoyi.finance.service.ICompanyReceiveAccountService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 我司收款账户Controller
 * 
 * @author hongru
 * @date 2023-12-18
 */
@RestController
@RequestMapping("/finance/company_receive_account")
public class CompanyReceiveAccountController extends BaseController {
    @Resource
    private ICompanyReceiveAccountService companyReceiveAccountService;

    /**
     * 查询我司收款账户列表
     */
    @PreAuthorize("@ss.hasPermi('finance:company_receive_account:list')")
    @GetMapping("/list")
    public TableDataInfo list(CompanyReceiveAccount companyReceiveAccount) {
        startPage();
        List<CompanyReceiveAccount> list = companyReceiveAccountService.selectCompanyReceiveAccountList(companyReceiveAccount);
        return getDataTableWrapper(list,v -> companyReceiveAccountService.wrapper(v));
    }

    /**
     * 导出我司收款账户列表
     */
    @PreAuthorize("@ss.hasPermi('finance:company_receive_account:export')")
    @Log(title = "我司收款账户", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CompanyReceiveAccount companyReceiveAccount) {
        List<CompanyReceiveAccount> list = companyReceiveAccountService.selectCompanyReceiveAccountList(companyReceiveAccount);
        ExcelUtil<CompanyReceiveAccount> util = new ExcelUtil<CompanyReceiveAccount>(CompanyReceiveAccount.class);
        util.exportExcel(response, list, "我司收款账户数据");
    }

    /**
     * 获取我司收款账户详细信息
     */
    @PreAuthorize("@ss.hasPermi('finance:company_receive_account:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(companyReceiveAccountService.wrapper(companyReceiveAccountService.selectCompanyReceiveAccountById(id)));
    }

    /**
     * 新增我司收款账户
     */
    @PreAuthorize("@ss.hasPermi('finance:company_receive_account:add')")
    @Log(title = "我司收款账户", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CompanyReceiveAccount companyReceiveAccount) {
        return AjaxResult.success(companyReceiveAccountService.insertCompanyReceiveAccount(companyReceiveAccount));
    }

    /**
     * 修改我司收款账户
     */
    @PreAuthorize("@ss.hasPermi('finance:company_receive_account:edit')")
    @Log(title = "我司收款账户", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CompanyReceiveAccount companyReceiveAccount) {
        return AjaxResult.success(companyReceiveAccountService.updateCompanyReceiveAccount(companyReceiveAccount));
    }

    /**
     * 删除我司收款账户
     */
    @PreAuthorize("@ss.hasPermi('finance:company_receive_account:remove')")
    @Log(title = "我司收款账户", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(companyReceiveAccountService.deleteCompanyReceiveAccountByIds(ids));
    }
}
