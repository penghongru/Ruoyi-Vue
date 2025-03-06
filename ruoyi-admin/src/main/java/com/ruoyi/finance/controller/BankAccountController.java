package com.ruoyi.finance.controller;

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
import com.ruoyi.finance.domain.BankAccount;
import com.ruoyi.finance.service.IBankAccountService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 账户信息Controller
 * 
 * @author hongru
 * @date 2025-03-06
 */
@Api(tags = "账户信息")
@RestController
@RequestMapping("/finance/back_account")
public class BankAccountController extends BaseController {
    @Resource
    private IBankAccountService bankAccountService;

    @ApiOperation("查询账户信息列表")
    @PreAuthorize("@ss.hasPermi('finance:back_account:list')")
    @GetMapping("/list")
    public TableDataInfo list(BankAccount bankAccount) {
        startPage();
        List<BankAccount> list = bankAccountService.selectBankAccountList(bankAccount);
        return getDataTable(list);
    }

    @ApiOperation("导出账户信息列表")
    @PreAuthorize("@ss.hasPermi('finance:back_account:export')")
    @Log(title = "账户信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BankAccount bankAccount) {
        List<BankAccount> list = bankAccountService.selectBankAccountList(bankAccount);
        ExcelUtil<BankAccount> util = new ExcelUtil<BankAccount>(BankAccount.class);
        util.exportExcel(response, list, "账户信息数据");
    }

    @ApiOperation("获取账户信息详细信息")
    @PreAuthorize("@ss.hasPermi('finance:back_account:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bankAccountService.selectBankAccountById(id));
    }

    @ApiOperation("新增账户信息")
    @PreAuthorize("@ss.hasPermi('finance:back_account:add')")
    @Log(title = "账户信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BankAccount bankAccount) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bankAccount.setCreateBy(username);
        bankAccount.setCreateTime(nowDate);
        bankAccount.setUpdateBy(username);
        bankAccount.setUpdateTime(nowDate);
        return toAjax(bankAccountService.insertBankAccount(bankAccount));
    }

    @ApiOperation("批量新增账户信息")
    @PreAuthorize("@ss.hasPermi('finance:back_account:add')")
    @Log(title = "账户信息", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BankAccount> bankAccountList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bankAccountList).forEach(bankAccount -> {
            bankAccount.setCreateBy(username);
            bankAccount.setCreateTime(nowDate);
            bankAccount.setUpdateBy(username);
            bankAccount.setUpdateTime(nowDate);
        });
        return toAjax(bankAccountService.insertBankAccountBatch(bankAccountList));
    }

    @ApiOperation("修改账户信息")
    @PreAuthorize("@ss.hasPermi('finance:back_account:edit')")
    @Log(title = "账户信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BankAccount bankAccount) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bankAccount.setUpdateBy(username);
        bankAccount.setUpdateTime(nowDate);
        return toAjax(bankAccountService.updateBankAccount(bankAccount));
    }

    @ApiOperation("批量修改账户信息")
    @PreAuthorize("@ss.hasPermi('finance:back_account:edit')")
    @Log(title = "账户信息", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BankAccount> bankAccountList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bankAccountList).forEach(bankAccount -> {
            bankAccount.setUpdateBy(username);
            bankAccount.setUpdateTime(nowDate);
        });
        return toAjax(bankAccountService.updateBankAccountBatch(bankAccountList));
    }

    @ApiOperation("删除账户信息")
    @PreAuthorize("@ss.hasPermi('finance:back_account:remove')")
    @Log(title = "账户信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bankAccountService.deleteBankAccountByIds(ids));
    }
}
