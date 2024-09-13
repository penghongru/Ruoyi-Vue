package com.ruoyi.business.order.controller;

import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.business.order.domain.body.Calculate;
import com.ruoyi.common.utils.CalculateUtils;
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
import com.ruoyi.business.order.domain.Order;
import com.ruoyi.business.order.service.IOrderService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 订单Controller
 *
 * @author hongru
 * @date 2024-09-10
 */
@Api(tags = "订单")
@RestController
@RequestMapping("/order/order")
public class OrderController extends BaseController {
    @Resource
    private IOrderService orderService;

    @ApiOperation("计算订单产品价格")
    @PostMapping("/product/price/calculate")
    public AjaxResult calculateOrderProductPrice(@RequestBody Calculate calculate) {
        return AjaxResult.success(CalculateUtils.calculate(calculate.getFormula(), calculate.getParams()));
    }

    @ApiOperation("查询订单列表")
    @PreAuthorize("@ss.hasPermi('order:order:list')")
    @GetMapping("/list")
    public TableDataInfo list(Order order) {
        startPage();
        List<Order> list = orderService.selectOrderList(order);
        return getDataTable(list);
    }

    @ApiOperation("导出订单列表")
    @PreAuthorize("@ss.hasPermi('order:order:export')")
    @Log(title = "订单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Order order) {
        List<Order> list = orderService.selectOrderList(order);
        ExcelUtil<Order> util = new ExcelUtil<Order>(Order.class);
        util.exportExcel(response, list, "订单数据");
    }

    @ApiOperation("获取订单详细信息")
    @PreAuthorize("@ss.hasPermi('order:order:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(orderService.selectOrderById(id));
    }

    @ApiOperation("新增订单")
    @PreAuthorize("@ss.hasPermi('order:order:add')")
    @Log(title = "订单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Order order) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        order.setCreateBy(username);
        order.setCreateTime(nowDate);
        order.setUpdateBy(username);
        order.setUpdateTime(nowDate);
        return toAjax(orderService.insertOrder(order));
    }

    @ApiOperation("批量新增订单")
    @PreAuthorize("@ss.hasPermi('order:order:add')")
    @Log(title = "订单", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<Order> orderList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(orderList).forEach(order -> {
            order.setCreateBy(username);
            order.setCreateTime(nowDate);
            order.setUpdateBy(username);
            order.setUpdateTime(nowDate);
        });
        return toAjax(orderService.insertOrderBatch(orderList));
    }

    @ApiOperation("修改订单")
    @PreAuthorize("@ss.hasPermi('order:order:edit')")
    @Log(title = "订单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Order order) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        order.setUpdateBy(username);
        order.setUpdateTime(nowDate);
        return toAjax(orderService.updateOrder(order));
    }

    @ApiOperation("批量修改订单")
    @PreAuthorize("@ss.hasPermi('order:order:edit')")
    @Log(title = "订单", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<Order> orderList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(orderList).forEach(order -> {
            order.setUpdateBy(username);
            order.setUpdateTime(nowDate);
        });
        return toAjax(orderService.updateOrderBatch(orderList));
    }

    @ApiOperation("删除订单")
    @PreAuthorize("@ss.hasPermi('order:order:remove')")
    @Log(title = "订单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(orderService.deleteOrderByIds(ids));
    }
}
