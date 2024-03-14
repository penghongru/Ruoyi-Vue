package com.ruoyi.business.controller;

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
import com.ruoyi.business.domain.ReceiveAccount;
import com.ruoyi.business.service.IReceiveAccountService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 我司收款账户Controller
 * 
 * @author hongru
 * @date 2024-03-14
 */
@Api(tags = "我司收款账户")
@RestController
@RequestMapping("/business/receive_account")
public class ReceiveAccountController extends BaseController {
    @Resource
    private IReceiveAccountService receiveAccountService;

    @ApiOperation("查询我司收款账户列表")
    @PreAuthorize("@ss.hasPermi('business:receive_account:list')")
    @GetMapping("/list")
    public TableDataInfo list(ReceiveAccount receiveAccount) {
        startPage();
        List<ReceiveAccount> list = receiveAccountService.selectReceiveAccountList(receiveAccount);
        return getDataTable(list);
    }

    @ApiOperation("导出我司收款账户列表")
    @PreAuthorize("@ss.hasPermi('business:receive_account:export')")
    @Log(title = "我司收款账户", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ReceiveAccount receiveAccount) {
        List<ReceiveAccount> list = receiveAccountService.selectReceiveAccountList(receiveAccount);
        ExcelUtil<ReceiveAccount> util = new ExcelUtil<ReceiveAccount>(ReceiveAccount.class);
        util.exportExcel(response, list, "我司收款账户数据");
    }

    @ApiOperation("获取我司收款账户详细信息")
    @PreAuthorize("@ss.hasPermi('business:receive_account:query')")
    @GetMapping(value = "/{receiveAccountId}")
    public AjaxResult getInfo(@PathVariable("receiveAccountId") Long receiveAccountId) {
        return success(receiveAccountService.selectReceiveAccountByReceiveAccountId(receiveAccountId));
    }

    @ApiOperation("新增我司收款账户")
    @PreAuthorize("@ss.hasPermi('business:receive_account:add')")
    @Log(title = "我司收款账户", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ReceiveAccount receiveAccount) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        receiveAccount.setCreateBy(username);
        receiveAccount.setCreateTime(nowDate);
        receiveAccount.setUpdateBy(username);
        receiveAccount.setUpdateTime(nowDate);
        return toAjax(receiveAccountService.insertReceiveAccount(receiveAccount));
    }

    @ApiOperation("批量新增我司收款账户")
    @PreAuthorize("@ss.hasPermi('business:receive_account:add')")
    @Log(title = "我司收款账户", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<ReceiveAccount> receiveAccountList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(receiveAccountList).forEach(receiveAccount -> {
            receiveAccount.setCreateBy(username);
            receiveAccount.setCreateTime(nowDate);
            receiveAccount.setUpdateBy(username);
            receiveAccount.setUpdateTime(nowDate);
        });
        return toAjax(receiveAccountService.insertReceiveAccountBatch(receiveAccountList));
    }

    @ApiOperation("修改我司收款账户")
    @PreAuthorize("@ss.hasPermi('business:receive_account:edit')")
    @Log(title = "我司收款账户", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ReceiveAccount receiveAccount) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        receiveAccount.setUpdateBy(username);
        receiveAccount.setUpdateTime(nowDate);
        return toAjax(receiveAccountService.updateReceiveAccount(receiveAccount));
    }

    @ApiOperation("批量修改我司收款账户")
    @PreAuthorize("@ss.hasPermi('business:receive_account:edit')")
    @Log(title = "我司收款账户", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<ReceiveAccount> receiveAccountList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(receiveAccountList).forEach(receiveAccount -> {
            receiveAccount.setUpdateBy(username);
            receiveAccount.setUpdateTime(nowDate);
        });
        return toAjax(receiveAccountService.updateReceiveAccountBatch(receiveAccountList));
    }

    @ApiOperation("删除我司收款账户")
    @PreAuthorize("@ss.hasPermi('business:receive_account:remove')")
    @Log(title = "我司收款账户", businessType = BusinessType.DELETE)
	@DeleteMapping("/{receiveAccountIds}")
    public AjaxResult remove(@PathVariable Long[] receiveAccountIds) {
        return toAjax(receiveAccountService.deleteReceiveAccountByReceiveAccountIds(receiveAccountIds));
    }
}
