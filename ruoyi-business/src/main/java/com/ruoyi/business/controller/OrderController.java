package com.ruoyi.business.controller;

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
import com.ruoyi.business.domain.Order;
import com.ruoyi.business.service.IOrderService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 订单Controller
 *
 * @author hongru.super@gmail.com
 * @date 2025-04-03
 */
@Api(tags = "订单")
@RestController
@RequestMapping("/business/order")
public class OrderController extends BaseController {
    @Resource
    private IOrderService orderService;

    @ApiOperation("检查编码是否重复")
    @PreAuthorize("@ss.hasPermi('business:order:query')")
    @GetMapping("/code/check/{code}")
    public AjaxResult checkCodeUnique(@PathVariable("code") String code) {
        return AjaxResult.success(orderService.checkCodeUnique(code));
    }

    @ApiOperation("查询订单列表")
    @PreAuthorize("@ss.hasPermi('business:order:list')")
    @GetMapping("/list")
    public TableDataInfo list(Order order) {
        startPage();
        List<Order> list = orderService.selectOrderList(order);
        return getDataTable(list);
    }

    @ApiOperation("导出订单列表")
    @PreAuthorize("@ss.hasPermi('business:order:export')")
    @Log(title = "订单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Order order) {
        List<Order> list = orderService.selectOrderList(order);
        ExcelUtil<Order> util = new ExcelUtil<Order>(Order. class);
        util.exportExcel(response, list, "订单数据");
    }

    @ApiOperation("获取订单详细信息")
    @PreAuthorize("@ss.hasPermi('business:order:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(orderService.selectOrderById(id));
    }

    @ApiOperation("新增订单")
    @PreAuthorize("@ss.hasPermi('business:order:add')")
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
    @PreAuthorize("@ss.hasPermi('business:order:add')")
    @Log(title = "订单", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<Order> orderList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(orderList).forEach(order ->{
            order.setCreateBy(username);
            order.setCreateTime(nowDate);
            order.setUpdateBy(username);
            order.setUpdateTime(nowDate);
        });
        return toAjax(orderService.insertOrderBatch(orderList));
    }

    @ApiOperation("修改订单")
    @PreAuthorize("@ss.hasPermi('business:order:edit')")
    @Log(title = "订单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Order order) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        order.setUpdateBy(username);
        order.setUpdateTime(nowDate);
        return toAjax(orderService.updateOrder(order));
    }

    @ApiOperation("修改订单,不包含子表")
    @PreAuthorize("@ss.hasPermi('business:order:edit')")
    @Log(title = "订单", businessType = BusinessType.UPDATE)
    @PutMapping("/origin")
    public AjaxResult editOrigin(@RequestBody Order order) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        order.setUpdateBy(username);
        order.setUpdateTime(nowDate);
        return toAjax(orderService.updateOrderOrigin(order));
    }

    @ApiOperation("批量修改订单")
    @PreAuthorize("@ss.hasPermi('business:order:edit')")
    @Log(title = "订单", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<Order> orderList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(orderList).forEach(order ->{
            order.setUpdateBy(username);
            order.setUpdateTime(nowDate);
        });
        return toAjax(orderService.updateOrderBatch(orderList));
    }

    @ApiOperation("删除订单 - (逻辑删除)")
    @PreAuthorize("@ss.hasPermi('business:order:remove')")
    @Log(title = "订单 - (逻辑删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(orderService.deleteOrderByIds(ids));
    }

    @ApiOperation("删除订单 - (物理删除)")
    @PreAuthorize("@ss.hasPermi('business:order:remove')")
    @Log(title = "订单 - (物理删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/real/{ids}")
    public AjaxResult removeReal(@PathVariable Long[] ids) {
        return toAjax(orderService.deleteOrderByIdsReal(ids));
    }
}
