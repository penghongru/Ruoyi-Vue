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
import com.ruoyi.sales.domain.SalesOrderExecute;
import com.ruoyi.sales.service.ISalesOrderExecuteService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 销售单执行Controller
 * 
 * @author hongru
 * @date 2025-03-07
 */
@Api(tags = "销售单执行")
@RestController
@RequestMapping("/sales/sales_execute")
public class SalesOrderExecuteController extends BaseController {
    @Resource
    private ISalesOrderExecuteService salesOrderExecuteService;

    @ApiOperation("查询销售单执行列表")
    @PreAuthorize("@ss.hasPermi('sales:sales_execute:list')")
    @GetMapping("/list")
    public TableDataInfo list(SalesOrderExecute salesOrderExecute) {
        startPage();
        List<SalesOrderExecute> list = salesOrderExecuteService.selectSalesOrderExecuteList(salesOrderExecute);
        return getDataTable(list);
    }

    @ApiOperation("导出销售单执行列表")
    @PreAuthorize("@ss.hasPermi('sales:sales_execute:export')")
    @Log(title = "销售单执行", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SalesOrderExecute salesOrderExecute) {
        List<SalesOrderExecute> list = salesOrderExecuteService.selectSalesOrderExecuteList(salesOrderExecute);
        ExcelUtil<SalesOrderExecute> util = new ExcelUtil<SalesOrderExecute>(SalesOrderExecute.class);
        util.exportExcel(response, list, "销售单执行数据");
    }

    @ApiOperation("获取销售单执行详细信息")
    @PreAuthorize("@ss.hasPermi('sales:sales_execute:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(salesOrderExecuteService.selectSalesOrderExecuteById(id));
    }

    @ApiOperation("新增销售单执行")
    @PreAuthorize("@ss.hasPermi('sales:sales_execute:add')")
    @Log(title = "销售单执行", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SalesOrderExecute salesOrderExecute) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        salesOrderExecute.setCreateBy(username);
        salesOrderExecute.setCreateTime(nowDate);
        salesOrderExecute.setUpdateBy(username);
        salesOrderExecute.setUpdateTime(nowDate);
        return toAjax(salesOrderExecuteService.insertSalesOrderExecute(salesOrderExecute));
    }

    @ApiOperation("批量新增销售单执行")
    @PreAuthorize("@ss.hasPermi('sales:sales_execute:add')")
    @Log(title = "销售单执行", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<SalesOrderExecute> salesOrderExecuteList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(salesOrderExecuteList).forEach(salesOrderExecute -> {
            salesOrderExecute.setCreateBy(username);
            salesOrderExecute.setCreateTime(nowDate);
            salesOrderExecute.setUpdateBy(username);
            salesOrderExecute.setUpdateTime(nowDate);
        });
        return toAjax(salesOrderExecuteService.insertSalesOrderExecuteBatch(salesOrderExecuteList));
    }

    @ApiOperation("修改销售单执行")
    @PreAuthorize("@ss.hasPermi('sales:sales_execute:edit')")
    @Log(title = "销售单执行", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SalesOrderExecute salesOrderExecute) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        salesOrderExecute.setUpdateBy(username);
        salesOrderExecute.setUpdateTime(nowDate);
        return toAjax(salesOrderExecuteService.updateSalesOrderExecute(salesOrderExecute));
    }

    @ApiOperation("批量修改销售单执行")
    @PreAuthorize("@ss.hasPermi('sales:sales_execute:edit')")
    @Log(title = "销售单执行", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<SalesOrderExecute> salesOrderExecuteList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(salesOrderExecuteList).forEach(salesOrderExecute -> {
            salesOrderExecute.setUpdateBy(username);
            salesOrderExecute.setUpdateTime(nowDate);
        });
        return toAjax(salesOrderExecuteService.updateSalesOrderExecuteBatch(salesOrderExecuteList));
    }

    @ApiOperation("删除销售单执行")
    @PreAuthorize("@ss.hasPermi('sales:sales_execute:remove')")
    @Log(title = "销售单执行", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(salesOrderExecuteService.deleteSalesOrderExecuteByIds(ids));
    }
}
