package com.ruoyi.shipping.controller;

import java.util.Date;
import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.order.domain.Order;
import com.ruoyi.order.domain.wrapper.OrderWrapper;
import com.ruoyi.order.service.IOrderService;
import com.ruoyi.shipping.domain.dto.ShippingOrderStatisticsDTO;
import com.ruoyi.stock.service.IInventoryStockService;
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
import com.ruoyi.shipping.domain.ShippingOrder;
import com.ruoyi.shipping.domain.wrapper.ShippingOrderWrapper;
import com.ruoyi.shipping.service.IShippingOrderService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 出货单Controller
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@Api(tags = "出货单")
@RestController
@RequestMapping("/shipping/shipping_order")
public class ShippingOrderController extends BaseController {
    @Resource
    private IShippingOrderService shippingOrderService;

    @Resource
    private IOrderService orderService;

    @Resource
    private IInventoryStockService inventoryStockService;

    @ApiOperation("检查编码是否重复")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_order:query')")
    @GetMapping("/code/check/{code}")
    public AjaxResult checkCodeUnique(@PathVariable("code") String code) {
        return AjaxResult.success(shippingOrderService.checkCodeUnique(code));
    }

    @ApiOperation("查询出货单列表")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_order:list')")
    @GetMapping("/list")
    public TableDataInfo list(ShippingOrder shippingOrder) {
        startPage();
        List<ShippingOrder> list = shippingOrderService.selectShippingOrderList(shippingOrder);
        TableDataInfo dataTable = getDataTable(list);
        // 获取统计数据
        ShippingOrderStatisticsDTO statistics = shippingOrderService.selectShippingOrderStatistics(shippingOrder);
        dataTable.setStatistics(statistics);
        return dataTable;
    }

    @ApiOperation("查询出货单列表,含包装数据")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_order:list')")
    @GetMapping("/list/wrapper")
    public TableDataInfo listWrapper(ShippingOrder shippingOrder) {
        startPage();
        List<ShippingOrder> list = shippingOrderService.selectShippingOrderList(shippingOrder);
        TableDataInfo dataTable = getDataTableWrapper(list, shippingOrderService::wrapper);
        // 获取统计数据
        ShippingOrderStatisticsDTO statistics = shippingOrderService.selectShippingOrderStatistics(shippingOrder);
        dataTable.setStatistics(statistics);
        return dataTable;
    }

    @ApiOperation("导出出货单列表")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_order:export')")
    @Log(title = "出货单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ShippingOrder shippingOrder) {
        List<ShippingOrder> list = shippingOrderService.selectShippingOrderList(shippingOrder);
        ExcelUtil<ShippingOrder> util = new ExcelUtil<ShippingOrder>(ShippingOrder.class);
        util.exportExcel(response, list, "出货单数据");
    }

    @ApiOperation("获取出货单详细信息")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_order:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(shippingOrderService.selectShippingOrderById(id));
    }

    @ApiOperation("新增出货单")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_order:add')")
    @Log(title = "出货单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ShippingOrderWrapper shippingOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        shippingOrder.setCreateBy(username);
        shippingOrder.setCreateTime(nowDate);
        shippingOrder.setUpdateBy(username);
        shippingOrder.setUpdateTime(nowDate);
        return toAjax(shippingOrderService.insertShippingOrder(shippingOrder));
    }

    @ApiOperation("批量新增出货单")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_order:add')")
    @Log(title = "出货单", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<ShippingOrderWrapper> shippingOrderList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(shippingOrderList).forEach(shippingOrder -> {
            shippingOrder.setCreateBy(username);
            shippingOrder.setCreateTime(nowDate);
            shippingOrder.setUpdateBy(username);
            shippingOrder.setUpdateTime(nowDate);
        });
        return toAjax(shippingOrderService.insertShippingOrderBatch(shippingOrderList));
    }

    @ApiOperation("修改出货单")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_order:edit')")
    @Log(title = "出货单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ShippingOrderWrapper shippingOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        shippingOrder.setUpdateBy(username);
        shippingOrder.setUpdateTime(nowDate);
        return toAjax(shippingOrderService.updateShippingOrder(shippingOrder));
    }

    @ApiOperation("修改出货单,不包含子表")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_order:edit')")
    @Log(title = "出货单", businessType = BusinessType.UPDATE)
    @PutMapping("/origin")
    public AjaxResult editOrigin(@RequestBody ShippingOrderWrapper shippingOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        shippingOrder.setUpdateBy(username);
        shippingOrder.setUpdateTime(nowDate);
        return toAjax(shippingOrderService.updateShippingOrderOrigin(shippingOrder));
    }

    @ApiOperation("批量修改出货单")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_order:edit')")
    @Log(title = "出货单", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<ShippingOrderWrapper> shippingOrderList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(shippingOrderList).forEach(shippingOrder -> {
            shippingOrder.setUpdateBy(username);
            shippingOrder.setUpdateTime(nowDate);
        });
        return toAjax(shippingOrderService.updateShippingOrderBatch(shippingOrderList));
    }

    @ApiOperation("删除出货单 - (逻辑删除)")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_order:remove')")
    @Log(title = "出货单 - (逻辑删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(shippingOrderService.deleteShippingOrderByIds(ids));
    }

    @ApiOperation("删除出货单 - (物理删除)")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_order:remove')")
    @Log(title = "出货单 - (物理删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/real/{ids}")
    public AjaxResult removeReal(@PathVariable Long[] ids) {
        return toAjax(shippingOrderService.deleteShippingOrderByIdsReal(ids));
    }

    @ApiOperation("从订单创建出货单")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_order:add')")
    @Log(title = "从订单创建出货单", businessType = BusinessType.INSERT)
    @PostMapping("/createFromOrder/{orderId}")
    public AjaxResult createFromOrder(@PathVariable("orderId") Long orderId) {
        try {
            // 1. 检查库存是否充足
            boolean isStockSufficient = shippingOrderService.checkStockSufficient(orderId);
            if (!isStockSufficient) {
                return AjaxResult.error("库存不足，无法创建出货单");
            }

            // 2. 创建出货单
            ShippingOrderWrapper shippingOrder = shippingOrderService.createFromOrder(orderId);

            // 3. 先获取完整的订单信息，再修改订单状态为"已出货"
            OrderWrapper existingOrder = orderService.selectOrderById(orderId);
            if (existingOrder != null) {
                existingOrder.setStatus("已出货");
                orderService.updateOrderOrigin(existingOrder);
            }

            return AjaxResult.success("创建出货单成功", shippingOrder);
        } catch (Exception e) {
            logger.error("创建出货单失败", e);
            return AjaxResult.error("创建出货单失败：" + e.getMessage());
        }
    }
}
