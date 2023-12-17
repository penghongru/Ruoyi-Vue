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
import com.ruoyi.finance.domain.FinanceFee;
import com.ruoyi.finance.service.IFinanceFeeService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 财务费用Controller
 *
 * @author hongru
 * @date 2023-12-18
 */
@RestController
@RequestMapping("/finance/finance_fee")
public class FinanceFeeController extends BaseController {
    @Resource
    private IFinanceFeeService financeFeeService;

    /**
     * 查询财务费用列表
     */
    @PreAuthorize("@ss.hasPermi('finance:finance_fee:list')")
    @GetMapping("/list")
    public TableDataInfo list(FinanceFee financeFee) {
        startPage();
        List<FinanceFee> list = financeFeeService.selectFinanceFeeList(financeFee);
        return getDataTableWrapper(list, v -> financeFeeService.wrapper(v));
    }

    /**
     * 导出财务费用列表
     */
    @PreAuthorize("@ss.hasPermi('finance:finance_fee:export')")
    @Log(title = "财务费用", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, FinanceFee financeFee) {
        List<FinanceFee> list = financeFeeService.selectFinanceFeeList(financeFee);
        ExcelUtil<FinanceFee> util = new ExcelUtil<FinanceFee>(FinanceFee.class);
        util.exportExcel(response, list, "财务费用数据");
    }

    /**
     * 获取财务费用详细信息
     */
    @PreAuthorize("@ss.hasPermi('finance:finance_fee:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(financeFeeService.wrapper(financeFeeService.selectFinanceFeeById(id)));
    }

    /**
     * 新增财务费用
     */
    @PreAuthorize("@ss.hasPermi('finance:finance_fee:add')")
    @Log(title = "财务费用", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody FinanceFee financeFee) {
        return AjaxResult.success(financeFeeService.insertFinanceFee(financeFee));
    }

    /**
     * 修改财务费用
     */
    @PreAuthorize("@ss.hasPermi('finance:finance_fee:edit')")
    @Log(title = "财务费用", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody FinanceFee financeFee) {
        return AjaxResult.success(financeFeeService.updateFinanceFee(financeFee));
    }

    /**
     * 删除财务费用
     */
    @PreAuthorize("@ss.hasPermi('finance:finance_fee:remove')")
    @Log(title = "财务费用", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(financeFeeService.deleteFinanceFeeByIds(ids));
    }
}
