package com.ruoyi.order.controller;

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
import com.ruoyi.order.domain.OrderProduct;
import com.ruoyi.order.domain.wrapper.OrderProductWrapper;
import com.ruoyi.order.service.IOrderProductService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 订单产品Controller
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-14
 */
@Api(tags = "订单产品")
@RestController
@RequestMapping("/order/order_product")
public class OrderProductController extends BaseController {
    @Resource
    private IOrderProductService orderProductService;

    @ApiOperation("检查编码是否重复")
    @PreAuthorize("@ss.hasPermi('order:order_product:query')")
    @GetMapping("/code/check/{code}")
    public AjaxResult checkCodeUnique(@PathVariable("code") String code) {
        return AjaxResult.success(orderProductService.checkCodeUnique(code));
    }

    @ApiOperation("查询订单产品列表")
    @PreAuthorize("@ss.hasPermi('order:order_product:list')")
    @GetMapping("/list")
    public TableDataInfo list(OrderProduct orderProduct) {
        startPage();
        List<OrderProduct> list = orderProductService.selectOrderProductList(orderProduct);
        return getDataTable(list);
    }

    @ApiOperation("查询订单产品列表,含包装数据")
    @PreAuthorize("@ss.hasPermi('order:order_product:list')")
    @GetMapping("/list/wrapper")
    public TableDataInfo listWrapper(OrderProduct orderProduct) {
        startPage();
        List<OrderProduct> list = orderProductService.selectOrderProductList(orderProduct);
        return getDataTableWrapper(list, orderProductService::wrapper);
    }

    @ApiOperation("导出订单产品列表")
    @PreAuthorize("@ss.hasPermi('order:order_product:export')")
    @Log(title = "订单产品", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OrderProduct orderProduct) {
        List<OrderProduct> list = orderProductService.selectOrderProductList(orderProduct);
        ExcelUtil<OrderProduct> util = new ExcelUtil<OrderProduct>(OrderProduct.class);
        util.exportExcel(response, list, "订单产品数据");
    }

    @ApiOperation("获取订单产品详细信息")
    @PreAuthorize("@ss.hasPermi('order:order_product:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(orderProductService.selectOrderProductById(id));
    }

    @ApiOperation("新增订单产品")
    @PreAuthorize("@ss.hasPermi('order:order_product:add')")
    @Log(title = "订单产品", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody OrderProductWrapper orderProduct) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        orderProduct.setCreateBy(username);
        orderProduct.setCreateTime(nowDate);
        orderProduct.setUpdateBy(username);
        orderProduct.setUpdateTime(nowDate);
        return toAjax(orderProductService.insertOrderProduct(orderProduct));
    }

    @ApiOperation("批量新增订单产品")
    @PreAuthorize("@ss.hasPermi('order:order_product:add')")
    @Log(title = "订单产品", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<OrderProductWrapper> orderProductList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(orderProductList).forEach(orderProduct -> {
            orderProduct.setCreateBy(username);
            orderProduct.setCreateTime(nowDate);
            orderProduct.setUpdateBy(username);
            orderProduct.setUpdateTime(nowDate);
        });
        return toAjax(orderProductService.insertOrderProductBatch(orderProductList));
    }

    @ApiOperation("修改订单产品")
    @PreAuthorize("@ss.hasPermi('order:order_product:edit')")
    @Log(title = "订单产品", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody OrderProductWrapper orderProduct) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        orderProduct.setUpdateBy(username);
        orderProduct.setUpdateTime(nowDate);
        return toAjax(orderProductService.updateOrderProduct(orderProduct));
    }

    @ApiOperation("修改订单产品,不包含子表")
    @PreAuthorize("@ss.hasPermi('order:order_product:edit')")
    @Log(title = "订单产品", businessType = BusinessType.UPDATE)
    @PutMapping("/origin")
    public AjaxResult editOrigin(@RequestBody OrderProductWrapper orderProduct) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        orderProduct.setUpdateBy(username);
        orderProduct.setUpdateTime(nowDate);
        return toAjax(orderProductService.updateOrderProductOrigin(orderProduct));
    }

    @ApiOperation("批量修改订单产品")
    @PreAuthorize("@ss.hasPermi('order:order_product:edit')")
    @Log(title = "订单产品", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<OrderProductWrapper> orderProductList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(orderProductList).forEach(orderProduct -> {
            orderProduct.setUpdateBy(username);
            orderProduct.setUpdateTime(nowDate);
        });
        return toAjax(orderProductService.updateOrderProductBatch(orderProductList));
    }

    @ApiOperation("删除订单产品 - (逻辑删除)")
    @PreAuthorize("@ss.hasPermi('order:order_product:remove')")
    @Log(title = "订单产品 - (逻辑删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(orderProductService.deleteOrderProductByIds(ids));
    }

    @ApiOperation("删除订单产品 - (物理删除)")
    @PreAuthorize("@ss.hasPermi('order:order_product:remove')")
    @Log(title = "订单产品 - (物理删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/real/{ids}")
    public AjaxResult removeReal(@PathVariable Long[] ids) {
        return toAjax(orderProductService.deleteOrderProductByIdsReal(ids));
    }
}
