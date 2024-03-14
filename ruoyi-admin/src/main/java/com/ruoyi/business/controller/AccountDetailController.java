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
import com.ruoyi.business.domain.AccountDetail;
import com.ruoyi.business.service.IAccountDetailService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 账户明细Controller
 * 
 * @author hongru
 * @date 2024-03-14
 */
@Api(tags = "账户明细")
@RestController
@RequestMapping("/business/account_detail")
public class AccountDetailController extends BaseController {
    @Resource
    private IAccountDetailService accountDetailService;

    @ApiOperation("查询账户明细列表")
    @PreAuthorize("@ss.hasPermi('business:account_detail:list')")
    @GetMapping("/list")
    public TableDataInfo list(AccountDetail accountDetail) {
        startPage();
        List<AccountDetail> list = accountDetailService.selectAccountDetailList(accountDetail);
        return getDataTable(list);
    }

    @ApiOperation("导出账户明细列表")
    @PreAuthorize("@ss.hasPermi('business:account_detail:export')")
    @Log(title = "账户明细", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AccountDetail accountDetail) {
        List<AccountDetail> list = accountDetailService.selectAccountDetailList(accountDetail);
        ExcelUtil<AccountDetail> util = new ExcelUtil<AccountDetail>(AccountDetail.class);
        util.exportExcel(response, list, "账户明细数据");
    }

    @ApiOperation("获取账户明细详细信息")
    @PreAuthorize("@ss.hasPermi('business:account_detail:query')")
    @GetMapping(value = "/{accountDetailId}")
    public AjaxResult getInfo(@PathVariable("accountDetailId") Long accountDetailId) {
        return success(accountDetailService.selectAccountDetailByAccountDetailId(accountDetailId));
    }

    @ApiOperation("新增账户明细")
    @PreAuthorize("@ss.hasPermi('business:account_detail:add')")
    @Log(title = "账户明细", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AccountDetail accountDetail) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        accountDetail.setCreateBy(username);
        accountDetail.setCreateTime(nowDate);
        accountDetail.setUpdateBy(username);
        accountDetail.setUpdateTime(nowDate);
        return toAjax(accountDetailService.insertAccountDetail(accountDetail));
    }

    @ApiOperation("批量新增账户明细")
    @PreAuthorize("@ss.hasPermi('business:account_detail:add')")
    @Log(title = "账户明细", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<AccountDetail> accountDetailList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(accountDetailList).forEach(accountDetail -> {
            accountDetail.setCreateBy(username);
            accountDetail.setCreateTime(nowDate);
            accountDetail.setUpdateBy(username);
            accountDetail.setUpdateTime(nowDate);
        });
        return toAjax(accountDetailService.insertAccountDetailBatch(accountDetailList));
    }

    @ApiOperation("修改账户明细")
    @PreAuthorize("@ss.hasPermi('business:account_detail:edit')")
    @Log(title = "账户明细", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AccountDetail accountDetail) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        accountDetail.setUpdateBy(username);
        accountDetail.setUpdateTime(nowDate);
        return toAjax(accountDetailService.updateAccountDetail(accountDetail));
    }

    @ApiOperation("批量修改账户明细")
    @PreAuthorize("@ss.hasPermi('business:account_detail:edit')")
    @Log(title = "账户明细", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<AccountDetail> accountDetailList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(accountDetailList).forEach(accountDetail -> {
            accountDetail.setUpdateBy(username);
            accountDetail.setUpdateTime(nowDate);
        });
        return toAjax(accountDetailService.updateAccountDetailBatch(accountDetailList));
    }

    @ApiOperation("删除账户明细")
    @PreAuthorize("@ss.hasPermi('business:account_detail:remove')")
    @Log(title = "账户明细", businessType = BusinessType.DELETE)
	@DeleteMapping("/{accountDetailIds}")
    public AjaxResult remove(@PathVariable Long[] accountDetailIds) {
        return toAjax(accountDetailService.deleteAccountDetailByAccountDetailIds(accountDetailIds));
    }
}
