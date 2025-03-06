package com.ruoyi.sales.controller;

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
import com.ruoyi.sales.domain.SalesOrderExecuteFee;
import com.ruoyi.sales.service.ISalesOrderExecuteFeeService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 销售执行费用Controller
 * 
 * @author hongru
 * @date 2025-03-07
 */
@Api(tags = "销售执行费用")
@RestController
@RequestMapping("/sales/sales_execute_fee")
public class SalesOrderExecuteFeeController extends BaseController {
    @Resource
    private ISalesOrderExecuteFeeService salesOrderExecuteFeeService;

    @ApiOperation("查询销售执行费用列表")
    @PreAuthorize("@ss.hasPermi('sales:sales_execute_fee:list')")
    @GetMapping("/list")
    public TableDataInfo list(SalesOrderExecuteFee salesOrderExecuteFee) {
        startPage();
        List<SalesOrderExecuteFee> list = salesOrderExecuteFeeService.selectSalesOrderExecuteFeeList(salesOrderExecuteFee);
        return getDataTable(list);
    }

    @ApiOperation("导出销售执行费用列表")
    @PreAuthorize("@ss.hasPermi('sales:sales_execute_fee:export')")
    @Log(title = "销售执行费用", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SalesOrderExecuteFee salesOrderExecuteFee) {
        List<SalesOrderExecuteFee> list = salesOrderExecuteFeeService.selectSalesOrderExecuteFeeList(salesOrderExecuteFee);
        ExcelUtil<SalesOrderExecuteFee> util = new ExcelUtil<SalesOrderExecuteFee>(SalesOrderExecuteFee.class);
        util.exportExcel(response, list, "销售执行费用数据");
    }

    @ApiOperation("获取销售执行费用详细信息")
    @PreAuthorize("@ss.hasPermi('sales:sales_execute_fee:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(salesOrderExecuteFeeService.selectSalesOrderExecuteFeeById(id));
    }

    @ApiOperation("新增销售执行费用")
    @PreAuthorize("@ss.hasPermi('sales:sales_execute_fee:add')")
    @Log(title = "销售执行费用", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SalesOrderExecuteFee salesOrderExecuteFee) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        salesOrderExecuteFee.setCreateBy(username);
        salesOrderExecuteFee.setCreateTime(nowDate);
        salesOrderExecuteFee.setUpdateBy(username);
        salesOrderExecuteFee.setUpdateTime(nowDate);
        return toAjax(salesOrderExecuteFeeService.insertSalesOrderExecuteFee(salesOrderExecuteFee));
    }

    @ApiOperation("批量新增销售执行费用")
    @PreAuthorize("@ss.hasPermi('sales:sales_execute_fee:add')")
    @Log(title = "销售执行费用", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<SalesOrderExecuteFee> salesOrderExecuteFeeList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(salesOrderExecuteFeeList).forEach(salesOrderExecuteFee -> {
            salesOrderExecuteFee.setCreateBy(username);
            salesOrderExecuteFee.setCreateTime(nowDate);
            salesOrderExecuteFee.setUpdateBy(username);
            salesOrderExecuteFee.setUpdateTime(nowDate);
        });
        return toAjax(salesOrderExecuteFeeService.insertSalesOrderExecuteFeeBatch(salesOrderExecuteFeeList));
    }

    @ApiOperation("修改销售执行费用")
    @PreAuthorize("@ss.hasPermi('sales:sales_execute_fee:edit')")
    @Log(title = "销售执行费用", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SalesOrderExecuteFee salesOrderExecuteFee) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        salesOrderExecuteFee.setUpdateBy(username);
        salesOrderExecuteFee.setUpdateTime(nowDate);
        return toAjax(salesOrderExecuteFeeService.updateSalesOrderExecuteFee(salesOrderExecuteFee));
    }

    @ApiOperation("批量修改销售执行费用")
    @PreAuthorize("@ss.hasPermi('sales:sales_execute_fee:edit')")
    @Log(title = "销售执行费用", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<SalesOrderExecuteFee> salesOrderExecuteFeeList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(salesOrderExecuteFeeList).forEach(salesOrderExecuteFee -> {
            salesOrderExecuteFee.setUpdateBy(username);
            salesOrderExecuteFee.setUpdateTime(nowDate);
        });
        return toAjax(salesOrderExecuteFeeService.updateSalesOrderExecuteFeeBatch(salesOrderExecuteFeeList));
    }

    @ApiOperation("删除销售执行费用")
    @PreAuthorize("@ss.hasPermi('sales:sales_execute_fee:remove')")
    @Log(title = "销售执行费用", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(salesOrderExecuteFeeService.deleteSalesOrderExecuteFeeByIds(ids));
    }
}
