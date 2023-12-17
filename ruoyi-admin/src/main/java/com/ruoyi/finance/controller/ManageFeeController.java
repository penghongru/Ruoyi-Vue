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
import com.ruoyi.finance.domain.ManageFee;
import com.ruoyi.finance.service.IManageFeeService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 管理费用Controller
 * 
 * @author hongru
 * @date 2023-12-18
 */
@RestController
@RequestMapping("/finance/manage_fee")
public class ManageFeeController extends BaseController {
    @Resource
    private IManageFeeService manageFeeService;

    /**
     * 查询管理费用列表
     */
    @PreAuthorize("@ss.hasPermi('finance:manage_fee:list')")
    @GetMapping("/list")
    public TableDataInfo list(ManageFee manageFee) {
        startPage();
        List<ManageFee> list = manageFeeService.selectManageFeeList(manageFee);
        return getDataTable(list);
    }

    /**
     * 导出管理费用列表
     */
    @PreAuthorize("@ss.hasPermi('finance:manage_fee:export')")
    @Log(title = "管理费用", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ManageFee manageFee) {
        List<ManageFee> list = manageFeeService.selectManageFeeList(manageFee);
        ExcelUtil<ManageFee> util = new ExcelUtil<ManageFee>(ManageFee.class);
        util.exportExcel(response, list, "管理费用数据");
    }

    /**
     * 获取管理费用详细信息
     */
    @PreAuthorize("@ss.hasPermi('finance:manage_fee:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(manageFeeService.selectManageFeeById(id));
    }

    /**
     * 新增管理费用
     */
    @PreAuthorize("@ss.hasPermi('finance:manage_fee:add')")
    @Log(title = "管理费用", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ManageFee manageFee) {
        return AjaxResult.success(manageFeeService.insertManageFee(manageFee));
    }

    /**
     * 修改管理费用
     */
    @PreAuthorize("@ss.hasPermi('finance:manage_fee:edit')")
    @Log(title = "管理费用", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ManageFee manageFee) {
        return AjaxResult.success(manageFeeService.updateManageFee(manageFee));
    }

    /**
     * 删除管理费用
     */
    @PreAuthorize("@ss.hasPermi('finance:manage_fee:remove')")
    @Log(title = "管理费用", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(manageFeeService.deleteManageFeeByIds(ids));
    }
}
