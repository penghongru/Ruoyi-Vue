package com.ruoyi.shipping.controller;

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
import com.ruoyi.shipping.domain.DeliveryOrder;
import com.ruoyi.shipping.domain.dto.DeliveryOrderStatisticsDTO;
import com.ruoyi.shipping.domain.wrapper.DeliveryOrderWrapper;
import com.ruoyi.shipping.service.IDeliveryOrderService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 送货单Controller
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@Api(tags = "送货单")
@RestController
@RequestMapping("/shipping/delivery_order")
public class DeliveryOrderController extends BaseController {
    @Resource
    private IDeliveryOrderService deliveryOrderService;

    @ApiOperation("确认送达")
    @PreAuthorize("@ss.hasPermi('shipping:delivery_order:edit')")
    @GetMapping("/deliver/{id}")
    public AjaxResult deliver(@PathVariable("id") Long id) {
        return AjaxResult.success(deliveryOrderService.deliver(id));
    }

    @ApiOperation("取消送货单")
    @PreAuthorize("@ss.hasPermi('shipping:delivery_order:edit')")
    @GetMapping("/cancel/{id}")
    public AjaxResult cancel(@PathVariable("id") Long id) {
        return AjaxResult.success(deliveryOrderService.cancel(id));
    }

    @ApiOperation("检查编码是否重复")
    @PreAuthorize("@ss.hasPermi('shipping:delivery_order:query')")
    @GetMapping("/code/check/{code}")
    public AjaxResult checkCodeUnique(@PathVariable("code") String code) {
        return AjaxResult.success(deliveryOrderService.checkCodeUnique(code));
    }

    @ApiOperation("查询送货单列表")
    @PreAuthorize("@ss.hasPermi('shipping:delivery_order:list')")
    @GetMapping("/list")
    public TableDataInfo list(DeliveryOrder deliveryOrder) {
        startPage();
        List<DeliveryOrder> list = deliveryOrderService.selectDeliveryOrderList(deliveryOrder);
        TableDataInfo dataTable = getDataTable(list);
        // 获取统计数据
        DeliveryOrderStatisticsDTO statistics = deliveryOrderService.selectDeliveryOrderStatistics(deliveryOrder);
        dataTable.setStatistics(statistics);
        return dataTable;
    }

    @ApiOperation("查询送货单列表,含包装数据")
    @PreAuthorize("@ss.hasPermi('shipping:delivery_order:list')")
    @GetMapping("/list/wrapper")
    public TableDataInfo listWrapper(DeliveryOrder deliveryOrder) {
        startPage();
        List<DeliveryOrder> list = deliveryOrderService.selectDeliveryOrderList(deliveryOrder);
        TableDataInfo dataTable = getDataTableWrapper(list, deliveryOrderService::wrapper);
        // 获取统计数据
        DeliveryOrderStatisticsDTO statistics = deliveryOrderService.selectDeliveryOrderStatistics(deliveryOrder);
        dataTable.setStatistics(statistics);
        return dataTable;
    }

    @ApiOperation("导出送货单列表")
    @PreAuthorize("@ss.hasPermi('shipping:delivery_order:export')")
    @Log(title = "送货单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, DeliveryOrder deliveryOrder) {
        List<DeliveryOrder> list = deliveryOrderService.selectDeliveryOrderList(deliveryOrder);
        ExcelUtil<DeliveryOrder> util = new ExcelUtil<DeliveryOrder>(DeliveryOrder.class);
        util.exportExcel(response, list, "送货单数据");
    }

    @ApiOperation("获取送货单详细信息")
    @PreAuthorize("@ss.hasPermi('shipping:delivery_order:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(deliveryOrderService.selectDeliveryOrderById(id));
    }

    @ApiOperation("新增送货单")
    @PreAuthorize("@ss.hasPermi('shipping:delivery_order:add')")
    @Log(title = "送货单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody DeliveryOrderWrapper deliveryOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        deliveryOrder.setCreateBy(username);
        deliveryOrder.setCreateTime(nowDate);
        deliveryOrder.setUpdateBy(username);
        deliveryOrder.setUpdateTime(nowDate);
        return toAjax(deliveryOrderService.insertDeliveryOrder(deliveryOrder));
    }

    @ApiOperation("批量新增送货单")
    @PreAuthorize("@ss.hasPermi('shipping:delivery_order:add')")
    @Log(title = "送货单", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<DeliveryOrderWrapper> deliveryOrderList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(deliveryOrderList).forEach(deliveryOrder -> {
            deliveryOrder.setCreateBy(username);
            deliveryOrder.setCreateTime(nowDate);
            deliveryOrder.setUpdateBy(username);
            deliveryOrder.setUpdateTime(nowDate);
        });
        return toAjax(deliveryOrderService.insertDeliveryOrderBatch(deliveryOrderList));
    }

    @ApiOperation("修改送货单")
    @PreAuthorize("@ss.hasPermi('shipping:delivery_order:edit')")
    @Log(title = "送货单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody DeliveryOrderWrapper deliveryOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        deliveryOrder.setUpdateBy(username);
        deliveryOrder.setUpdateTime(nowDate);
        return toAjax(deliveryOrderService.updateDeliveryOrder(deliveryOrder));
    }

    @ApiOperation("修改送货单,不包含子表")
    @PreAuthorize("@ss.hasPermi('shipping:delivery_order:edit')")
    @Log(title = "送货单", businessType = BusinessType.UPDATE)
    @PutMapping("/origin")
    public AjaxResult editOrigin(@RequestBody DeliveryOrderWrapper deliveryOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        deliveryOrder.setUpdateBy(username);
        deliveryOrder.setUpdateTime(nowDate);
        return toAjax(deliveryOrderService.updateDeliveryOrderOrigin(deliveryOrder));
    }

    @ApiOperation("批量修改送货单")
    @PreAuthorize("@ss.hasPermi('shipping:delivery_order:edit')")
    @Log(title = "送货单", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<DeliveryOrderWrapper> deliveryOrderList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(deliveryOrderList).forEach(deliveryOrder -> {
            deliveryOrder.setUpdateBy(username);
            deliveryOrder.setUpdateTime(nowDate);
        });
        return toAjax(deliveryOrderService.updateDeliveryOrderBatch(deliveryOrderList));
    }

    @ApiOperation("删除送货单 - (逻辑删除)")
    @PreAuthorize("@ss.hasPermi('shipping:delivery_order:remove')")
    @Log(title = "送货单 - (逻辑删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(deliveryOrderService.deleteDeliveryOrderByIds(ids));
    }

    @ApiOperation("删除送货单 - (物理删除)")
    @PreAuthorize("@ss.hasPermi('shipping:delivery_order:remove')")
    @Log(title = "送货单 - (物理删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/real/{ids}")
    public AjaxResult removeReal(@PathVariable Long[] ids) {
        return toAjax(deliveryOrderService.deleteDeliveryOrderByIdsReal(ids));
    }

    @ApiOperation("根据出货单创建送货单")
    @PreAuthorize("@ss.hasPermi('shipping:delivery_order:add')")
    @Log(title = "根据出货单创建送货单", businessType = BusinessType.INSERT)
    @PostMapping("/createFromShippingOrder/{id}")
    public AjaxResult createFromShippingOrder(@PathVariable("id") Long id) {
        return toAjax(deliveryOrderService.createFromShippingOrder(id));
    }
}
