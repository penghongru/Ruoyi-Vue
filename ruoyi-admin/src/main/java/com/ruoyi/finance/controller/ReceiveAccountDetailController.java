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
import com.ruoyi.finance.domain.ReceiveAccountDetail;
import com.ruoyi.finance.service.IReceiveAccountDetailService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 账户明细Controller
 *
 * @author hongru
 * @date 2023-12-18
 */
@RestController
@RequestMapping("/finance/account_detail")
public class ReceiveAccountDetailController extends BaseController {
    @Resource
    private IReceiveAccountDetailService receiveAccountDetailService;

    /**
     * 查询账户明细列表
     */
    @PreAuthorize("@ss.hasPermi('finance:account_detail:list')")
    @GetMapping("/list")
    public TableDataInfo list(ReceiveAccountDetail receiveAccountDetail) {
        startPage();
        List<ReceiveAccountDetail> list = receiveAccountDetailService.selectReceiveAccountDetailList(receiveAccountDetail);
        return getDataTableWrapper(list, v -> receiveAccountDetailService.wrapper(v));
    }

    /**
     * 导出账户明细列表
     */
    @PreAuthorize("@ss.hasPermi('finance:account_detail:export')")
    @Log(title = "账户明细", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ReceiveAccountDetail receiveAccountDetail) {
        List<ReceiveAccountDetail> list = receiveAccountDetailService.selectReceiveAccountDetailList(receiveAccountDetail);
        ExcelUtil<ReceiveAccountDetail> util = new ExcelUtil<ReceiveAccountDetail>(ReceiveAccountDetail.class);
        util.exportExcel(response, list, "账户明细数据");
    }

    /**
     * 获取账户明细详细信息
     */
    @PreAuthorize("@ss.hasPermi('finance:account_detail:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(receiveAccountDetailService.wrapper(receiveAccountDetailService.selectReceiveAccountDetailById(id)));
    }

    /**
     * 新增账户明细
     */
    @PreAuthorize("@ss.hasPermi('finance:account_detail:add')")
    @Log(title = "账户明细", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ReceiveAccountDetail receiveAccountDetail) {
        return AjaxResult.success(receiveAccountDetailService.insertReceiveAccountDetail(receiveAccountDetail));
    }

    /**
     * 修改账户明细
     */
    @PreAuthorize("@ss.hasPermi('finance:account_detail:edit')")
    @Log(title = "账户明细", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ReceiveAccountDetail receiveAccountDetail) {
        return AjaxResult.success(receiveAccountDetailService.updateReceiveAccountDetail(receiveAccountDetail));
    }

    /**
     * 删除账户明细
     */
    @PreAuthorize("@ss.hasPermi('finance:account_detail:remove')")
    @Log(title = "账户明细", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(receiveAccountDetailService.deleteReceiveAccountDetailByIds(ids));
    }
}
