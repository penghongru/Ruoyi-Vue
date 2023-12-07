package com.ruoyi.purchase.controller;

import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.purchase.domain.FinanceUnitWrapper;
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
import com.ruoyi.purchase.domain.FinanceUnit;
import com.ruoyi.purchase.service.IFinanceUnitService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 融资单位Controller
 * 
 * @author hongru
 * @date 2023-12-07
 */
@RestController
@RequestMapping("/purchase/finance_unit")
public class FinanceUnitController extends BaseController {
    @Resource
    private IFinanceUnitService financeUnitService;

    /**
     * 查询融资单位列表
     */
    @PreAuthorize("@ss.hasPermi('purchase:finance_unit:list')")
    @GetMapping("/list")
    public TableDataInfo list(FinanceUnit financeUnit) {
        startPage();
        List<FinanceUnit> list = financeUnitService.selectFinanceUnitList(financeUnit);
        return getDataTableWrapper(list,v -> financeUnitService.wrapper(v));
    }

    /**
     * 导出融资单位列表
     */
    @PreAuthorize("@ss.hasPermi('purchase:finance_unit:export')")
    @Log(title = "融资单位", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, FinanceUnit financeUnit) {
        List<FinanceUnit> list = financeUnitService.selectFinanceUnitList(financeUnit);
        ExcelUtil<FinanceUnit> util = new ExcelUtil<FinanceUnit>(FinanceUnit.class);
        util.exportExcel(response, list, "融资单位数据");
    }

    /**
     * 获取融资单位详细信息
     */
    @PreAuthorize("@ss.hasPermi('purchase:finance_unit:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(financeUnitService.wrapper(financeUnitService.selectFinanceUnitById(id)));
    }

    /**
     * 新增融资单位
     */
    @PreAuthorize("@ss.hasPermi('purchase:finance_unit:add')")
    @Log(title = "融资单位", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody FinanceUnitWrapper financeUnit) {
        return AjaxResult.success(financeUnitService.insertFinanceUnit(financeUnit));
    }

    /**
     * 修改融资单位
     */
    @PreAuthorize("@ss.hasPermi('purchase:finance_unit:edit')")
    @Log(title = "融资单位", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody FinanceUnitWrapper financeUnit) {
        return AjaxResult.success(financeUnitService.updateFinanceUnit(financeUnit));
    }

    /**
     * 删除融资单位
     */
    @PreAuthorize("@ss.hasPermi('purchase:finance_unit:remove')")
    @Log(title = "融资单位", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(financeUnitService.deleteFinanceUnitByIds(ids));
    }
}
