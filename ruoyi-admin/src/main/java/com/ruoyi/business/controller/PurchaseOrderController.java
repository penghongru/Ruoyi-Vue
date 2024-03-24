package com.ruoyi.business.controller;

import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.TypeReference;
import com.ruoyi.business.config.FeeTemplateConfig;
import com.ruoyi.business.domain.PurchaseOrder;
import com.ruoyi.business.domain.request.body.PurchaseOrderWrapper;
import com.ruoyi.business.service.IPurchaseOrderService;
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
import io.swagger.util.Json;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 采购单Controller
 *
 * @author hongru
 * @date 2024-03-14
 */
@Api(tags = "采购单")
@RestController
@RequestMapping("/business/purchase_order")
public class PurchaseOrderController extends BaseController {
    @Resource
    private IPurchaseOrderService purchaseOrderService;

    @ApiOperation("获取采购单费用模版")
    @GetMapping("/feeInfo/template")
    public AjaxResult getFeeInfoTemplate() {
        return AjaxResult.success(JSONObject.parseObject(FeeTemplateConfig.purchaseOrderTemplate(), new TypeReference<List<Map>>() {
        }));
    }

    @ApiOperation("获取采购单关联的融资协议列表")
    @GetMapping("/finance/agreement/{purchaseOrderId}")
    public AjaxResult getFinanceAgreementByPurchaseOrderId(@PathVariable("purchaseOrderId") Long purchaseOrderId) {
        return AjaxResult.success(purchaseOrderService.selectFinanceAgreementByPurchaseOrderId(purchaseOrderId));
    }

    @ApiOperation(value = "关联采购单相关融资协议")
    @PostMapping("/container/delete/{purchaseOrderId}/{financeIds}")
    public AjaxResult deleteFinance(@PathVariable("purchaseOrderId") Long purchaseOrderId, @PathVariable("financeIds") String financeIds) {
        return AjaxResult.success(purchaseOrderService.deleteFinance(purchaseOrderId, financeIds));
    }

    @ApiOperation(value = "解除采购单相关融资协议关联")
    @PostMapping("/container/add/{purchaseOrderId}/{financeIds}")
    public AjaxResult addFinance(@PathVariable("purchaseOrderId") Long purchaseOrderId, @PathVariable("financeIds") String financeIds) {
        return AjaxResult.success(purchaseOrderService.addFinance(purchaseOrderId, financeIds));
    }

    @ApiOperation(value = "关联采购单相关集装箱")
    @PostMapping("/container/delete/{purchaseOrderId}/{containerIds}")
    public AjaxResult deleteContainer(@PathVariable("purchaseOrderId") Long purchaseOrderId, @PathVariable("containerIds") String containerIds) {
        return AjaxResult.success(purchaseOrderService.deleteContainer(purchaseOrderId, containerIds));
    }

    @ApiOperation(value = "解除采购单相关集装箱关联")
    @PostMapping("/container/add/{purchaseOrderId}/{containerIds}")
    public AjaxResult addContainer(@PathVariable("purchaseOrderId") Long purchaseOrderId, @PathVariable("containerIds") String containerIds) {
        return AjaxResult.success(purchaseOrderService.addContainer(purchaseOrderId, containerIds));
    }

    /**
     * 查询采购单列表
     */
    @PreAuthorize("@ss.hasPermi('business:purchase_order:list')")
    @GetMapping("/list")
    public TableDataInfo list(PurchaseOrder purchaseOrder) {
        startPage();
        List<PurchaseOrder> list = purchaseOrderService.selectPurchaseOrderList(purchaseOrder);
        return getDataTable(list);
    }

    @ApiOperation("导出采购单列表")
    @PreAuthorize("@ss.hasPermi('business:purchase_order:export')")
    @Log(title = "采购单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PurchaseOrder purchaseOrder) {
        List<PurchaseOrder> list = purchaseOrderService.selectPurchaseOrderList(purchaseOrder);
        ExcelUtil<PurchaseOrder> util = new ExcelUtil<>(PurchaseOrder.class);
        util.exportExcel(response, list, "采购单数据");
    }

    @ApiOperation("获取采购单详细信息")
    @PreAuthorize("@ss.hasPermi('business:purchase_order:query')")
    @GetMapping(value = "/{purchaseOrderId}")
    public AjaxResult getInfo(@PathVariable("purchaseOrderId") Long purchaseOrderId) {
        return success(purchaseOrderService.selectPurchaseOrderByPurchaseOrderId(purchaseOrderId));
    }

    @ApiOperation("新增采购单")
    @PreAuthorize("@ss.hasPermi('business:purchase_order:add')")
    @Log(title = "采购单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PurchaseOrderWrapper purchaseOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        purchaseOrder.setCreateBy(username);
        purchaseOrder.setCreateTime(nowDate);
        purchaseOrder.setUpdateBy(username);
        purchaseOrder.setUpdateTime(nowDate);
        return toAjax(purchaseOrderService.insertPurchaseOrder(purchaseOrder));
    }

    @ApiOperation("批量新增采购单")
    @PreAuthorize("@ss.hasPermi('business:purchase_order:add')")
    @Log(title = "采购单", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<PurchaseOrderWrapper> purchaseOrderList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(purchaseOrderList).forEach(purchaseOrder -> {
            purchaseOrder.setCreateBy(username);
            purchaseOrder.setCreateTime(nowDate);
            purchaseOrder.setUpdateBy(username);
            purchaseOrder.setUpdateTime(nowDate);
        });
        return toAjax(purchaseOrderService.insertPurchaseOrderBatch(purchaseOrderList));
    }

    @ApiOperation("修改采购单")
    @PreAuthorize("@ss.hasPermi('business:purchase_order:edit')")
    @Log(title = "采购单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PurchaseOrderWrapper purchaseOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        purchaseOrder.setUpdateBy(username);
        purchaseOrder.setUpdateTime(nowDate);
        return toAjax(purchaseOrderService.updatePurchaseOrder(purchaseOrder));
    }

    @ApiOperation("批量修改采购单")
    @PreAuthorize("@ss.hasPermi('business:purchase_order:edit')")
    @Log(title = "采购单", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<PurchaseOrderWrapper> purchaseOrderList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(purchaseOrderList).forEach(purchaseOrder -> {
            purchaseOrder.setUpdateBy(username);
            purchaseOrder.setUpdateTime(nowDate);
        });
        return toAjax(purchaseOrderService.updatePurchaseOrderBatch(purchaseOrderList));
    }

    @ApiOperation("删除采购单")
    @PreAuthorize("@ss.hasPermi('business:purchase_order:remove')")
    @Log(title = "采购单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{purchaseOrderIds}")
    public AjaxResult remove(@PathVariable Long[] purchaseOrderIds) {
        return toAjax(purchaseOrderService.deletePurchaseOrderByPurchaseOrderIds(purchaseOrderIds));
    }
}
