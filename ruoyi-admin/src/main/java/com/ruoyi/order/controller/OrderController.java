package com.ruoyi.order.controller;

import com.ruoyi.business.domain.OrderAnalyzeQuery;
import com.ruoyi.business.domain.OrderStatisticsQuery;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.order.domain.Order;
import com.ruoyi.order.domain.OrderImport;
import com.ruoyi.order.domain.OrderProductImport;
import com.ruoyi.order.service.IOrderService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 订单Controller
 *
 * @author hongru
 * @date 2024-07-10
 */
@Api(tags = "订单")
@RestController
@RequestMapping("/order/order")
public class OrderController extends BaseController {
    @Resource
    private IOrderService orderService;

    @ApiOperation("清空待出库")
    @PostMapping("/clear/pre/out/{orderId}")
    public AjaxResult clearPreOut(@PathVariable("orderId") Long orderId) {
        return AjaxResult.success(orderService.clearPreOut(orderId));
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

    @ApiOperation("导入订单列表")
    @PostMapping("/import")
    public AjaxResult importProduct(@RequestParam String filePath) throws IOException {
        String fileUrl = RuoYiConfig.getProfile() + filePath.replace("/profile", "");
        File file = new File(fileUrl);
        ExcelUtil<OrderImport> util = new ExcelUtil<>(OrderImport.class);
        List<OrderImport> importList = util.importExcel(Files.newInputStream(file.toPath()));
        return AjaxResult.success(orderService.insertOrderBatch(orderService.reactImportData(importList)));
    }

    @ApiOperation("导入订单列表模版")
    @PostMapping("/import/template")
    public void importProductTemplate(HttpServletResponse response) {
        ExcelUtil<OrderImport> util = new ExcelUtil<OrderImport>(OrderImport.class);
        util.exportExcel(response, new ArrayList<>(), "订单导入模版");
    }

    @ApiOperation("导入订单产品列表")
    @PostMapping("/product/import")
    public AjaxResult importOrderProduct(@RequestParam String filePath) throws IOException {
        String fileUrl = RuoYiConfig.getProfile() + filePath.replace("/profile", "");
        File file = new File(fileUrl);
        ExcelUtil<OrderProductImport> util = new ExcelUtil<>(OrderProductImport.class);
        List<OrderProductImport> importList = util.importExcel(Files.newInputStream(file.toPath()));
        return AjaxResult.success(orderService.reactProductImportData(importList));
    }

    @ApiOperation("导入商品订单产品列表模版")
    @PostMapping("/product/import/template")
    public void importOrderProductTemplate(HttpServletResponse response) {
        ExcelUtil<OrderProductImport> util = new ExcelUtil<OrderProductImport>(OrderProductImport.class);
        util.exportExcel(response, new ArrayList<>(), "订单商品导入模版");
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

    @ApiOperation("完成订单")
    @PreAuthorize("@ss.hasPermi('order:order:complete')")
    @Log(title = "订单", businessType = BusinessType.UPDATE)
    @PutMapping("/complete/{id}")
    public AjaxResult complete(@PathVariable Long id) {
        return toAjax(orderService.completeOrder(id));
    }

    @ApiOperation("取消完成订单")
    @PreAuthorize("@ss.hasPermi('order:order:uncomplete')")
    @Log(title = "订单", businessType = BusinessType.UPDATE)
    @PutMapping("/uncomplete/{id}")
    public AjaxResult uncomplete(@PathVariable Long id) {
        return toAjax(orderService.uncompleteOrder(id));
    }

    @ApiOperation("根据订单统计条件查询订单列表")
    @PreAuthorize("@ss.hasPermi('order:order:list')")
    @PostMapping("/listByStatisticsCondition")
    public TableDataInfo listByStatisticsCondition(@RequestBody OrderStatisticsQuery query) {
        startPage();
        List<Order> list = orderService.selectOrderListByStatisticsCondition(query);
        return getDataTable(list);
    }

    @ApiOperation("根据订单分析条件查询订单列表")
    @PreAuthorize("@ss.hasPermi('order:order:list')")
    @PostMapping("/listByAnalyzeCondition")
    public TableDataInfo listByAnalyzeCondition(@RequestBody OrderAnalyzeQuery query) {
        startPage();
        List<Order> list = orderService.selectOrderListByAnalyzeCondition(query);
        return getDataTable(list);
    }
}
