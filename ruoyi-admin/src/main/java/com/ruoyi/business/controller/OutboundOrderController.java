package com.ruoyi.business.controller;

import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.TypeReference;
import com.ruoyi.business.config.FeeTemplateConfig;
import com.ruoyi.business.domain.OutboundOrder;
import com.ruoyi.business.domain.request.body.OutboundOrderWrapper;
import com.ruoyi.business.domain.request.body.RelOutboundStorage;
import com.ruoyi.business.service.IOutboundOrderService;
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
import io.swagger.annotations.ApiParam;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 出库单Controller
 *
 * @author hongru
 * @date 2024-03-14
 */
@Api(tags = "出库单")
@RestController
@RequestMapping("/business/outbound_order")
public class OutboundOrderController extends BaseController {
    @Resource
    private IOutboundOrderService outboundOrderService;

    @ApiOperation("获出库单单费用模版")
    @GetMapping("/feeInfo/template")
    public AjaxResult getFeeInfoTemplate() {
        return AjaxResult.success(JSONObject.parseObject(FeeTemplateConfig.outboundOrderTemplate(), new TypeReference<List<Map>>() {
        }));
    }

    @ApiOperation("批量添加出库单关联的入库单")
    @PostMapping("/storage/add/batch")
    public AjaxResult addStorageBatch(@RequestBody List<RelOutboundStorage> relOutboundStorages) {
        return AjaxResult.success(outboundOrderService.addStorageBatch(relOutboundStorages));
    }

    @ApiOperation("删除出库单关联的入库单")
    @PostMapping("/storage/delete/{outboundOrderId}")
    public AjaxResult deleteStorage(@PathVariable("outboundOrderId") Long outboundOrderId) {
        return AjaxResult.success(outboundOrderService.deleteStorage(outboundOrderId));
    }

    @ApiOperation("添加出库单关联的入库单")
    @PostMapping("/storage/add/{outboundOrderId}/{storageOrderId}/{productCount}")
    public AjaxResult addStorage(@PathVariable("outboundOrderId") Long outboundOrderId, @PathVariable("storageOrderId") Long storageOrderId, @PathVariable("productCount") Double productCount) {
        return AjaxResult.success(outboundOrderService.addStorage(outboundOrderId, storageOrderId, productCount));
    }

    @ApiOperation("获取出库单商品推荐的入库单列表")
    @GetMapping("/suggest/storage/{companyId}/{suggestType}/{productId}/{productTotal}")
    public AjaxResult getSuggestStorageOrder(
            @ApiParam(name = "companyId", type = "Long", value = "仓库id")
            @PathVariable("companyId") Long companyId,
            @ApiParam(name = "suggestType", type = "String", value = "0-先进先出,1-采购价高有限")
            @PathVariable("suggestType") String suggestType,
            @PathVariable("productId") Long productId,
            @ApiParam(name = "productTotal",type = "Double", value = "商品总量")
            @PathVariable("productTotal") Double productTotal) {
        return AjaxResult.success(outboundOrderService.selectSuggestStorageOrderByProductId(companyId, suggestType, productId, productTotal));
    }

    @ApiOperation("获取入库单相关的采购单,该数据由入库单关联的集装箱信息中获取")
    @GetMapping("/purchase/{outboundOrderId}")
    public AjaxResult getPurchase(@PathVariable("outboundOrderId") Long outboundOrderId) {
        return AjaxResult.success(outboundOrderService.selectPurchaseOrderByOutboundOrderId(outboundOrderId));
    }

    @ApiOperation("添加入库单关联的集装箱")
    @PostMapping("/container/add/{outboundOrderId}/{containerIds}")
    public AjaxResult addContainer(@PathVariable("outboundOrderId") Long outboundOrderId, @PathVariable("containerIds") String containerIds) {
        return AjaxResult.success(outboundOrderService.addContainer(outboundOrderId, containerIds));
    }

    @ApiOperation("删除入库单关联的集装箱")
    @PostMapping("/container/delete/{outboundOrderId}/{containerIds}")
    public AjaxResult deleteContainer(@PathVariable("outboundOrderId") Long outboundOrderId, @PathVariable("containerIds") String containerIds) {
        return AjaxResult.success(outboundOrderService.deleteContainer(outboundOrderId, containerIds));
    }

    /**
     * 查询出库单列表
     */
    @PreAuthorize("@ss.hasPermi('business:outbound_order:list')")
    @GetMapping("/list")
    public TableDataInfo list(OutboundOrder outboundOrder) {
        startPage();
        List<OutboundOrder> list = outboundOrderService.selectOutboundOrderList(outboundOrder);
        return getDataTable(list);
    }

    @ApiOperation("导出出库单列表")
    @PreAuthorize("@ss.hasPermi('business:outbound_order:export')")
    @Log(title = "出库单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OutboundOrder outboundOrder) {
        List<OutboundOrder> list = outboundOrderService.selectOutboundOrderList(outboundOrder);
        ExcelUtil<OutboundOrder> util = new ExcelUtil<>(OutboundOrder.class);
        util.exportExcel(response, list, "出库单数据");
    }

    @ApiOperation("获取出库单详细信息")
    @PreAuthorize("@ss.hasPermi('business:outbound_order:query')")
    @GetMapping(value = "/{outboundOrderId}")
    public AjaxResult getInfo(@PathVariable("outboundOrderId") Long outboundOrderId) {
        return success(outboundOrderService.selectOutboundOrderByOutboundOrderId(outboundOrderId));
    }

    @ApiOperation("新增出库单")
    @PreAuthorize("@ss.hasPermi('business:outbound_order:add')")
    @Log(title = "出库单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody OutboundOrderWrapper outboundOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        outboundOrder.setCreateBy(username);
        outboundOrder.setCreateTime(nowDate);
        outboundOrder.setUpdateBy(username);
        outboundOrder.setUpdateTime(nowDate);
        return toAjax(outboundOrderService.insertOutboundOrder(outboundOrder));
    }

    @ApiOperation("批量新增出库单")
    @PreAuthorize("@ss.hasPermi('business:outbound_order:add')")
    @Log(title = "出库单", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<OutboundOrderWrapper> outboundOrderList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(outboundOrderList).forEach(outboundOrder -> {
            outboundOrder.setCreateBy(username);
            outboundOrder.setCreateTime(nowDate);
            outboundOrder.setUpdateBy(username);
            outboundOrder.setUpdateTime(nowDate);
        });
        return toAjax(outboundOrderService.insertOutboundOrderBatch(outboundOrderList));
    }

    @ApiOperation("修改出库单")
    @PreAuthorize("@ss.hasPermi('business:outbound_order:edit')")
    @Log(title = "出库单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody OutboundOrderWrapper outboundOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        outboundOrder.setUpdateBy(username);
        outboundOrder.setUpdateTime(nowDate);
        return toAjax(outboundOrderService.updateOutboundOrder(outboundOrder));
    }

    @ApiOperation("批量修改出库单")
    @PreAuthorize("@ss.hasPermi('business:outbound_order:edit')")
    @Log(title = "出库单", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<OutboundOrderWrapper> outboundOrderList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(outboundOrderList).forEach(outboundOrder -> {
            outboundOrder.setUpdateBy(username);
            outboundOrder.setUpdateTime(nowDate);
        });
        return toAjax(outboundOrderService.updateOutboundOrderBatch(outboundOrderList));
    }

    @ApiOperation("删除出库单")
    @PreAuthorize("@ss.hasPermi('business:outbound_order:remove')")
    @Log(title = "出库单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{outboundOrderIds}")
    public AjaxResult remove(@PathVariable Long[] outboundOrderIds) {
        return toAjax(outboundOrderService.deleteOutboundOrderByOutboundOrderIds(outboundOrderIds));
    }
}
