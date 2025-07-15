package com.ruoyi.business.controller;

import com.ruoyi.business.domain.*;
import com.ruoyi.business.service.IndexService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.stream.Collectors;

@Api(tags = "首页")
@RestController
@RequestMapping("/index")
public class IndexController extends BaseController {
    @Resource
    private IndexService indexService;


    @GetMapping("/statistics")
    public AjaxResult getStatistics() {
        return AjaxResult.success(indexService.statistics());
    }

    /**
     * 分页查询库存
     */
    @ApiOperation("分页查询库存")
    @PostMapping("/stock/statistics")
    public AjaxResult getStockStatistics(@RequestBody StockQuery query) {
        return AjaxResult.success(indexService.pageProductStock(query));
    }

    @ApiOperation("导出库存统计列表")
    @PostMapping("/stock/statistics/export")
    public void exportStockInfo(HttpServletResponse response) {
        List<StockSum> list = indexService.sumProductStock();
        List<StockSumExport> stockSumExportList = StreamUtil.of(list)
                .map(StockSumExport::new)
                .collect(Collectors.toList());
        ExcelUtil<StockSumExport> util = new ExcelUtil<>(StockSumExport.class);
        util.exportExcel(response, stockSumExportList, "库存统计数据");
    }

    @PostMapping("/business/statistics")
    public TableDataInfo getBusinessStatistics(@RequestBody(required = false) ProductBusinessQuery query) {
        if (query == null) {
            query = new ProductBusinessQuery();
        }
        startPage();
        List<ProductBusinessStatistic> list = indexService.businessStatistics(query);
        return getDataTable(list);
    }

    @PostMapping("/distribution/statistics")
    public AjaxResult getDistributionStatistics(@RequestBody OrderStatisticsQuery query) {
        return AjaxResult.success(indexService.distributionStatistics(query));
    }

    @PostMapping("/order/statistics")
    public AjaxResult getOrderStatistics(@RequestBody OrderStatisticsQuery query) {
        return AjaxResult.success(indexService.orderStatistics(query));
    }

    @ApiOperation("导出订单统计列表")
    @PostMapping("/order/statistics/export")
    public void orderStatisticsExport(HttpServletResponse response, OrderStatisticsQuery query) {
        List<OrderStatisticsRes> list = indexService.orderStatistics(query);
        ExcelUtil<OrderStatisticsRes> util = new ExcelUtil<>(OrderStatisticsRes.class);
        util.exportExcel(response, list, "订单统计数据");
    }

    @PostMapping("/purchase/statistics")
    public AjaxResult getPurchaseStatistics(@RequestBody PurchaseStatisticsQuery query) {
        return AjaxResult.success(indexService.purchaseStatistics(query));
    }

    @ApiOperation("导出采购单统计列表")
    @PostMapping("/purchase/statistics/export")
    public void purchaseStatisticsExport(HttpServletResponse response, PurchaseStatisticsQuery query) {
        List<PurchaseStatisticsRes> list = indexService.purchaseStatistics(query);
        StreamUtil.of(list)
                .forEach(res -> {
                    res.setTotalPrice(res.getCount() * res.getUnitPrice());
                    res.setActualCount(res.getCount() - res.getWriteOffCount());
                });
        ExcelUtil<PurchaseStatisticsRes> util = new ExcelUtil<PurchaseStatisticsRes>(PurchaseStatisticsRes.class);
        util.exportExcel(response, list, "采购单统计数据");
    }

    @PostMapping("/storage/statistics")
    public AjaxResult getStorageStatistics(@RequestBody StorageStatisticsQuery query) {
        return AjaxResult.success(indexService.storageStatistics(query));
    }

    @ApiOperation("导出入库单统计列表")
    @PostMapping("/storage/statistics/export")
    public void storageStatisticsExport(HttpServletResponse response, StorageStatisticsQuery query) {
        List<StorageStatisticsRes> list = indexService.storageStatistics(query);
        ExcelUtil<StorageStatisticsRes> util = new ExcelUtil<StorageStatisticsRes>(StorageStatisticsRes.class);
        util.exportExcel(response, list, "入库单统计数据");
    }

    @PostMapping("/outbound/statistics")
    public AjaxResult getOutboundStatistics(@RequestBody OutboundStatisticsQuery query) {
        return AjaxResult.success(indexService.outboundStatistics(query));
    }

    @PostMapping("/packing/statistics")
    public AjaxResult getPackingStatistics(@RequestBody OutboundStatisticsQuery query) {
        return AjaxResult.success(indexService.packingStatistics(query));
    }

    @ApiOperation("导出入库单统计列表")
    @PostMapping("/outbound/statistics/export")
    public void outboundStatisticsExport(HttpServletResponse response, OutboundStatisticsQuery query) {
        List<OutboundStatisticsRes> list = indexService.outboundStatistics(query);
        ExcelUtil<OutboundStatisticsRes> util = new ExcelUtil<OutboundStatisticsRes>(OutboundStatisticsRes.class);
        util.exportExcel(response, list, "出库单统计数据");
    }

    @PostMapping("/returned/statistics")
    public AjaxResult getReturnedStatistics(@RequestBody ReturnedStatisticsQuery query) {
        return AjaxResult.success(indexService.returnedStatistics(query));
    }

    @ApiOperation("导出入库单统计列表")
    @PostMapping("/returned/statistics/export")
    public void returnedStatisticsExport(HttpServletResponse response, ReturnedStatisticsQuery query) {
        List<ReturnedStatisticsRes> list = indexService.returnedStatistics(query);
        ExcelUtil<ReturnedStatisticsRes> util = new ExcelUtil<ReturnedStatisticsRes>(ReturnedStatisticsRes.class);
        util.exportExcel(response, list, "退货单统计数据");
    }

    @PostMapping("/order/analyze")
    public AjaxResult getOrderAnalyze(@RequestBody OrderAnalyzeQuery query) {
        return AjaxResult.success(indexService.orderAnalyze(query));
    }

    @ApiOperation("导出入库单统计列表")
    @PostMapping("/order/analyze/export")
    public void orderAnalyzeExport(HttpServletResponse response, OrderAnalyzeQuery query) {
        List<OrderAnalyzeRes> list = indexService.orderAnalyze(query);
        StreamUtil.of(list)
                .forEach(res -> {
                    res.setUnFinishCount(res.getOrderCount() - res.getPreOutCount());
                    res.setDeliveryDate(res.getDeliveryDate().split(" ")[0]);
                });
        ExcelUtil<OrderAnalyzeRes> util = new ExcelUtil<OrderAnalyzeRes>(OrderAnalyzeRes.class);
        util.exportExcel(response, list, "订单分析数据");
    }

    @PostMapping("/purchase/analyze")
    public AjaxResult getPurchaseAnalyze(@RequestBody PurchaseAnalyzeQuery query) {
        return AjaxResult.success(indexService.purchaseAnalyze(query));
    }

    @ApiOperation("导出入库单统计列表")
    @PostMapping("/purchase/analyze/export")
    public void purchaseAnalyzeExport(HttpServletResponse response, PurchaseAnalyzeQuery query) {
        List<PurchaseAnalyzeRes> list = indexService.purchaseAnalyze(query);
        StreamUtil.of(list)
                .forEach(res -> {
                    res.setUnFinishCount(res.getPreInCount());
                });
        ExcelUtil<PurchaseAnalyzeRes> util = new ExcelUtil<PurchaseAnalyzeRes>(PurchaseAnalyzeRes.class);
        util.exportExcel(response, list, "采购单分析数据");
    }

    @ApiOperation("查询店铺待出库商品明细")
    @PostMapping("/store/pending-outbound")
    public TableDataInfo getStorePendingOutbound(@RequestBody StorePendingOutboundQuery query) {
        // 手动设置分页参数
        com.github.pagehelper.PageHelper.startPage(query.getPageNum(), query.getPageSize());
        List<StorePendingOutboundRes> list = indexService.storePendingOutbound(query);
        return getDataTable(list);
    }

    @ApiOperation("导出店铺待出库商品明细")
    @PostMapping("/store/pending-outbound/export")
    public void exportStorePendingOutbound(HttpServletResponse response, StorePendingOutboundQuery query) {
        // 导出时清除分页参数，获取所有数据
        query.setPageNum(null);
        query.setPageSize(null);
        List<StorePendingOutboundRes> list = indexService.storePendingOutbound(query);
        ExcelUtil<StorePendingOutboundRes> util = new ExcelUtil<>(StorePendingOutboundRes.class);
        util.exportExcel(response, list, "店铺待出库商品明细");
    }

    @ApiOperation("查询供应商待入库商品明细")
    @PostMapping("/supplier/pending-inbound")
    public TableDataInfo getSupplierPendingInbound(@RequestBody SupplierPendingInboundQuery query) {
        // 手动设置分页参数
        com.github.pagehelper.PageHelper.startPage(query.getPageNum(), query.getPageSize());
        List<SupplierPendingInboundRes> list = indexService.supplierPendingInbound(query);
        return getDataTable(list);
    }

    @ApiOperation("导出供应商待入库商品明细")
    @PostMapping("/supplier/pending-inbound/export")
    public void exportSupplierPendingInbound(HttpServletResponse response, SupplierPendingInboundQuery query) {
        // 导出时清除分页参数，获取所有数据
        query.setPageNum(null);
        query.setPageSize(null);
        List<SupplierPendingInboundRes> list = indexService.supplierPendingInbound(query);
        ExcelUtil<SupplierPendingInboundRes> util = new ExcelUtil<>(SupplierPendingInboundRes.class);
        util.exportExcel(response, list, "供应商待入库商品明细");
    }


}
