package com.ruoyi.sell.controller;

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
import com.ruoyi.sell.domain.SalesOrderDetail;
import com.ruoyi.sell.service.ISalesOrderDetailService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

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
