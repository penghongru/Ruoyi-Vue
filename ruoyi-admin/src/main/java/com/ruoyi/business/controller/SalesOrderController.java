package com.ruoyi.business.controller;

import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.TypeReference;
import com.ruoyi.business.utils.FeeTemplateLoader;
import com.ruoyi.business.domain.SalesOrder;
import com.ruoyi.business.domain.request.body.SalesOrderWrapper;
import com.ruoyi.business.service.ISalesOrderService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 销售订单Controller
 *
 * @author hongru
 * @date 2024-03-14
 */
@Api(tags = "销售订单")
@RestController
@RequestMapping("/business/sales_order")
public class SalesOrderController extends BaseController {
    @Resource
    private ISalesOrderService salesOrderService;

    @ApiOperation("获取销售费用模版")
    @GetMapping("/feeInfo/template")
    public AjaxResult getFeeInfoTemplate() {
        return AjaxResult.success(JSONObject.parseObject(FeeTemplateLoader.salesOrderTemplate(), new TypeReference<Map>() {
        }));
    }

    @ApiOperation("获取销售收入模版")
    @GetMapping("/salesInfo/template")
    public AjaxResult getSalesInfoTemplate() {
        return AjaxResult.success(JSONObject.parseObject(FeeTemplateLoader.salesFeeTemplate(), new TypeReference<Map>() {
        }));
    }

    @ApiOperation("删除销售单关联的集装箱")
    @PostMapping("/container/delete/{salesOrderId}/{containerIds}")
    public AjaxResult deleteContainer(@PathVariable("salesOrderId") Long salesOrderId, @PathVariable("containerIds") String containerIds) {
        return AjaxResult.success(salesOrderService.deleteContainer(salesOrderId, containerIds));
    }

    @ApiOperation("添加销售单关联的集装箱")
    @PostMapping("/container/add/{salesOrderId}/{containerIds}")
    public AjaxResult addContainer(@PathVariable("salesOrderId") Long salesOrderId, @PathVariable("containerIds") String containerIds) {
        return AjaxResult.success(salesOrderService.addContainer(salesOrderId, containerIds));
    }

    /**
     * 查询销售订单列表
     */
    @PreAuthorize("@ss.hasPermi('business:sales_order:list')")
    @GetMapping("/list")
    public TableDataInfo list(SalesOrder salesOrder) {
        startPage();
        List<SalesOrder> list = salesOrderService.selectSalesOrderList(salesOrder);
        return getDataTable(list);
    }

    @ApiOperation("导出销售订单列表")
    @PreAuthorize("@ss.hasPermi('business:sales_order:export')")
    @Log(title = "销售订单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SalesOrder salesOrder) {
        List<SalesOrder> list = salesOrderService.selectSalesOrderList(salesOrder);
        ExcelUtil<SalesOrder> util = new ExcelUtil<>(SalesOrder.class);
        util.exportExcel(response, list, "销售订单数据");
    }

    @ApiOperation("获取销售订单详细信息")
    @PreAuthorize("@ss.hasPermi('business:sales_order:query')")
    @GetMapping(value = "/{salesOrderId}")
    public AjaxResult getInfo(@PathVariable("salesOrderId") Long salesOrderId) {
        return success(salesOrderService.selectSalesOrderBySalesOrderId(salesOrderId));
    }

    @ApiOperation("新增销售订单")
    @PreAuthorize("@ss.hasPermi('business:sales_order:add')")
    @Log(title = "销售订单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SalesOrderWrapper salesOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        salesOrder.setCreateBy(username);
        salesOrder.setCreateTime(nowDate);
        salesOrder.setUpdateBy(username);
        salesOrder.setUpdateTime(nowDate);
        return toAjax(salesOrderService.insertSalesOrder(salesOrder));
    }

    @ApiOperation("批量新增销售订单")
    @PreAuthorize("@ss.hasPermi('business:sales_order:add')")
    @Log(title = "销售订单", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<SalesOrderWrapper> salesOrderList) {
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

    @ApiOperation("修改销售订单")
    @PreAuthorize("@ss.hasPermi('business:sales_order:edit')")
    @Log(title = "销售订单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SalesOrderWrapper salesOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        salesOrder.setUpdateBy(username);
        salesOrder.setUpdateTime(nowDate);
        return toAjax(salesOrderService.updateSalesOrder(salesOrder));
    }

    @ApiOperation("批量修改销售订单")
    @PreAuthorize("@ss.hasPermi('business:sales_order:edit')")
    @Log(title = "销售订单", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<SalesOrderWrapper> salesOrderList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(salesOrderList).forEach(salesOrder -> {
            salesOrder.setUpdateBy(username);
            salesOrder.setUpdateTime(nowDate);
        });
        return toAjax(salesOrderService.updateSalesOrderBatch(salesOrderList));
    }

    @ApiOperation("删除销售订单")
    @PreAuthorize("@ss.hasPermi('business:sales_order:remove')")
    @Log(title = "销售订单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{salesOrderIds}")
    public AjaxResult remove(@PathVariable Long[] salesOrderIds) {
        return toAjax(salesOrderService.deleteSalesOrderBySalesOrderIds(salesOrderIds));
    }
}
