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
import com.ruoyi.order.domain.OrderWriteOff;
import com.ruoyi.order.service.IOrderWriteOffService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 订单冲销Controller
 *
 * @author hongru
 * @date 2024-07-10
 */
@Api(tags = "订单冲销")
@RestController
@RequestMapping("/order/order_write_off")
public class OrderWriteOffController extends BaseController {
    @Resource
    private IOrderWriteOffService orderWriteOffService;

    @ApiOperation("查询订单冲销列表")
    @PreAuthorize("@ss.hasPermi('order:order_write_off:list')")
    @GetMapping("/list")
    public TableDataInfo list(OrderWriteOff orderWriteOff) {
        startPage();
        List<OrderWriteOff> list = orderWriteOffService.selectOrderWriteOffList(orderWriteOff);
        return getDataTable(list);
    }

    @ApiOperation("导出订单冲销列表")
    @PreAuthorize("@ss.hasPermi('order:order_write_off:export')")
    @Log(title = "订单冲销", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OrderWriteOff orderWriteOff) {
        List<OrderWriteOff> list = orderWriteOffService.selectOrderWriteOffList(orderWriteOff);
        ExcelUtil<OrderWriteOff> util = new ExcelUtil<OrderWriteOff>(OrderWriteOff.class);
        util.exportExcel(response, list, "订单冲销数据");
    }

    @ApiOperation("获取订单冲销详细信息")
    @PreAuthorize("@ss.hasPermi('order:order_write_off:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(orderWriteOffService.selectOrderWriteOffById(id));
    }

    @ApiOperation("新增订单冲销")
    @PreAuthorize("@ss.hasPermi('order:order_write_off:add')")
    @Log(title = "订单冲销", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody OrderWriteOff orderWriteOff) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        orderWriteOff.setCreateBy(username);
        orderWriteOff.setCreateTime(nowDate);
        orderWriteOff.setUpdateBy(username);
        orderWriteOff.setUpdateTime(nowDate);
        return toAjax(orderWriteOffService.insertOrderWriteOff(orderWriteOff));
    }

    @ApiOperation("批量新增订单冲销")
    @PreAuthorize("@ss.hasPermi('order:order_write_off:add')")
    @Log(title = "订单冲销", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<OrderWriteOff> orderWriteOffList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(orderWriteOffList).forEach(orderWriteOff -> {
            orderWriteOff.setCreateBy(username);
            orderWriteOff.setCreateTime(nowDate);
            orderWriteOff.setUpdateBy(username);
            orderWriteOff.setUpdateTime(nowDate);
        });
        return toAjax(orderWriteOffService.insertOrderWriteOffBatch(orderWriteOffList));
    }

    @ApiOperation("修改订单冲销")
    @PreAuthorize("@ss.hasPermi('order:order_write_off:edit')")
    @Log(title = "订单冲销", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody OrderWriteOff orderWriteOff) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        orderWriteOff.setUpdateBy(username);
        orderWriteOff.setUpdateTime(nowDate);
        return toAjax(orderWriteOffService.updateOrderWriteOff(orderWriteOff));
    }

    @ApiOperation("批量修改订单冲销")
    @PreAuthorize("@ss.hasPermi('order:order_write_off:edit')")
    @Log(title = "订单冲销", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<OrderWriteOff> orderWriteOffList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(orderWriteOffList).forEach(orderWriteOff -> {
            orderWriteOff.setUpdateBy(username);
            orderWriteOff.setUpdateTime(nowDate);
        });
        return toAjax(orderWriteOffService.updateOrderWriteOffBatch(orderWriteOffList));
    }

    @ApiOperation("删除订单冲销")
    @PreAuthorize("@ss.hasPermi('order:order_write_off:remove')")
    @Log(title = "订单冲销", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(orderWriteOffService.deleteOrderWriteOffByIds(ids));
    }
}
