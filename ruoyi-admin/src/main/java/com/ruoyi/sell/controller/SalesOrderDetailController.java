package com.ruoyi.sell.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.sell.domain.SalesOrderDetail;
import com.ruoyi.sell.service.ISalesOrderDetailService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Map;

/**
 * 销售订单详情Controller
 * 
 * @author hongru
 * @date 2023-12-22
 */
@RestController
@RequestMapping("/sell/sales_order_detail")
public class SalesOrderDetailController extends BaseController {
    @Resource
    private ISalesOrderDetailService salesOrderDetailService;

    /**
     * 查询销售订单详情列表
     */
    @PreAuthorize("@ss.hasPermi('sell:sales_order_detail:list')")
    @GetMapping("/list")
    public TableDataInfo list(SalesOrderDetail salesOrderDetail) {
        startPage();
        List<SalesOrderDetail> list = salesOrderDetailService.selectSalesOrderDetailList(salesOrderDetail);
        return getDataTableWrapper(list,v-> salesOrderDetailService.wrapper(v));
    }

    /**
     * 导出销售订单详情列表
     */
    @PreAuthorize("@ss.hasPermi('sell:sales_order_detail:export')")
    @Log(title = "销售订单详情", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SalesOrderDetail salesOrderDetail) {
        List<SalesOrderDetail> list = salesOrderDetailService.selectSalesOrderDetailList(salesOrderDetail);
        ExcelUtil<SalesOrderDetail> util = new ExcelUtil<SalesOrderDetail>(SalesOrderDetail.class);
        util.exportExcel(response, list, "销售订单详情数据");
    }

    /**
     * 获取销售订单详情详细信息
     */
    @PreAuthorize("@ss.hasPermi('sell:sales_order_detail:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(salesOrderDetailService.wrapper(salesOrderDetailService.selectSalesOrderDetailById(id)));
    }

    /**
     * 获取销售订单详情详细账本
     */
    @PreAuthorize("@ss.hasPermi('sell:sales_order_detail:query')")
    @GetMapping(value = "/ledger/{id}")
    public AjaxResult getLedger(@PathVariable("id") Long id) {
        return success(salesOrderDetailService.ledger(salesOrderDetailService.selectSalesOrderDetailById(id)));
    }

    /**
     * 导入
     */
    @PreAuthorize("@ss.hasPermi('store:storage:add')")
    @Log(title = "导入", businessType = BusinessType.INSERT)
    @PostMapping("/import")
    public AjaxResult importInfo(@RequestBody List<Map<String,String>> importInfo) {
        return AjaxResult.success(salesOrderDetailService.importSalesOrderDetail(importInfo));
    }

    /**
     * 新增销售订单详情
     */
    @PreAuthorize("@ss.hasPermi('sell:sales_order_detail:add')")
    @Log(title = "销售订单详情", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SalesOrderDetail salesOrderDetail) {
        return AjaxResult.success(salesOrderDetailService.insertSalesOrderDetail(salesOrderDetail));
    }

    /**
     * 修改销售订单详情
     */
    @PreAuthorize("@ss.hasPermi('sell:sales_order_detail:edit')")
    @Log(title = "销售订单详情", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SalesOrderDetail salesOrderDetail) {
        return AjaxResult.success(salesOrderDetailService.updateSalesOrderDetail(salesOrderDetail));
    }

    /**
     * 删除销售订单详情
     */
    @PreAuthorize("@ss.hasPermi('sell:sales_order_detail:remove')")
    @Log(title = "销售订单详情", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(salesOrderDetailService.deleteSalesOrderDetailByIds(ids));
    }
}
