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
import com.ruoyi.sales.domain.SalesOrder;
import com.ruoyi.sales.service.ISalesOrderService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 销售单Controller
 * 
 * @author hongru
 * @date 2025-03-07
 */
@Api(tags = "销售单")
@RestController
@RequestMapping("/sales/sales_order")
public class SalesOrderController extends BaseController {
    @Resource
    private ISalesOrderService salesOrderService;

    @ApiOperation("查询销售单列表")
    @PreAuthorize("@ss.hasPermi('sales:sales_order:list')")
    @GetMapping("/list")
    public TableDataInfo list(SalesOrder salesOrder) {
        startPage();
        List<SalesOrder> list = salesOrderService.selectSalesOrderList(salesOrder);
        return getDataTable(list);
    }

    @ApiOperation("导出销售单列表")
    @PreAuthorize("@ss.hasPermi('sales:sales_order:export')")
    @Log(title = "销售单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SalesOrder salesOrder) {
        List<SalesOrder> list = salesOrderService.selectSalesOrderList(salesOrder);
        ExcelUtil<SalesOrder> util = new ExcelUtil<SalesOrder>(SalesOrder.class);
        util.exportExcel(response, list, "销售单数据");
    }

    @ApiOperation("获取销售单详细信息")
    @PreAuthorize("@ss.hasPermi('sales:sales_order:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(salesOrderService.selectSalesOrderById(id));
    }

    @ApiOperation("新增销售单")
    @PreAuthorize("@ss.hasPermi('sales:sales_order:add')")
    @Log(title = "销售单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SalesOrder salesOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        salesOrder.setCreateBy(username);
        salesOrder.setCreateTime(nowDate);
        salesOrder.setUpdateBy(username);
        salesOrder.setUpdateTime(nowDate);
        return toAjax(salesOrderService.insertSalesOrder(salesOrder));
    }

    @ApiOperation("批量新增销售单")
    @PreAuthorize("@ss.hasPermi('sales:sales_order:add')")
    @Log(title = "销售单", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<SalesOrder> salesOrderList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(salesOrderList).forEach(salesOrder -> {
            salesOrder.setCreateBy(username);
            salesOrder.setCreateTime(nowDate);
            salesOrder.setUpdateBy(username);
            salesOrder.setUpdateTime(nowDate);
        });
        return toAjax(salesOrderService.insertSalesOrderBatch(salesOrderList));
    }

    @ApiOperation("修改销售单")
    @PreAuthorize("@ss.hasPermi('sales:sales_order:edit')")
    @Log(title = "销售单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SalesOrder salesOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        salesOrder.setUpdateBy(username);
        salesOrder.setUpdateTime(nowDate);
        return toAjax(salesOrderService.updateSalesOrder(salesOrder));
    }

    @ApiOperation("批量修改销售单")
    @PreAuthorize("@ss.hasPermi('sales:sales_order:edit')")
    @Log(title = "销售单", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<SalesOrder> salesOrderList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(salesOrderList).forEach(salesOrder -> {
            salesOrder.setUpdateBy(username);
            salesOrder.setUpdateTime(nowDate);
        });
        return toAjax(salesOrderService.updateSalesOrderBatch(salesOrderList));
    }

    @ApiOperation("删除销售单")
    @PreAuthorize("@ss.hasPermi('sales:sales_order:remove')")
    @Log(title = "销售单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(salesOrderService.deleteSalesOrderByIds(ids));
    }
}
