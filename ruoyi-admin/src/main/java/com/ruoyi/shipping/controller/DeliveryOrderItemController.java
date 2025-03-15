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
import com.ruoyi.shipping.domain.DeliveryOrderItem;
import com.ruoyi.shipping.domain.wrapper.DeliveryOrderItemWrapper;
import com.ruoyi.shipping.service.IDeliveryOrderItemService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 送货单子Controller
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@Api(tags = "送货单子")
@RestController
@RequestMapping("/shipping/delivery_order_item")
public class DeliveryOrderItemController extends BaseController {
    @Resource
    private IDeliveryOrderItemService deliveryOrderItemService;

    @ApiOperation("检查编码是否重复")
    @PreAuthorize("@ss.hasPermi('shipping:delivery_order_item:query')")
    @GetMapping("/code/check/{code}")
    public AjaxResult checkCodeUnique(@PathVariable("code") String code) {
        return AjaxResult.success(deliveryOrderItemService.checkCodeUnique(code));
    }

    @ApiOperation("查询送货单子列表")
    @PreAuthorize("@ss.hasPermi('shipping:delivery_order_item:list')")
    @GetMapping("/list")
    public TableDataInfo list(DeliveryOrderItem deliveryOrderItem) {
        startPage();
        List<DeliveryOrderItem> list = deliveryOrderItemService.selectDeliveryOrderItemList(deliveryOrderItem);
        return getDataTable(list);
    }

    @ApiOperation("查询送货单子列表,含包装数据")
    @PreAuthorize("@ss.hasPermi('shipping:delivery_order_item:list')")
    @GetMapping("/list/wrapper")
    public TableDataInfo listWrapper(DeliveryOrderItem deliveryOrderItem) {
        startPage();
        List<DeliveryOrderItem> list = deliveryOrderItemService.selectDeliveryOrderItemList(deliveryOrderItem);
        return getDataTableWrapper(list, deliveryOrderItemService::wrapper);
    }

    @ApiOperation("导出送货单子列表")
    @PreAuthorize("@ss.hasPermi('shipping:delivery_order_item:export')")
    @Log(title = "送货单子", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, DeliveryOrderItem deliveryOrderItem) {
        List<DeliveryOrderItem> list = deliveryOrderItemService.selectDeliveryOrderItemList(deliveryOrderItem);
        ExcelUtil<DeliveryOrderItem> util = new ExcelUtil<DeliveryOrderItem>(DeliveryOrderItem.class);
        util.exportExcel(response, list, "送货单子数据");
    }

    @ApiOperation("获取送货单子详细信息")
    @PreAuthorize("@ss.hasPermi('shipping:delivery_order_item:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(deliveryOrderItemService.selectDeliveryOrderItemById(id));
    }

    @ApiOperation("新增送货单子")
    @PreAuthorize("@ss.hasPermi('shipping:delivery_order_item:add')")
    @Log(title = "送货单子", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody DeliveryOrderItemWrapper deliveryOrderItem) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        deliveryOrderItem.setCreateBy(username);
        deliveryOrderItem.setCreateTime(nowDate);
        deliveryOrderItem.setUpdateBy(username);
        deliveryOrderItem.setUpdateTime(nowDate);
        return toAjax(deliveryOrderItemService.insertDeliveryOrderItem(deliveryOrderItem));
    }

    @ApiOperation("批量新增送货单子")
    @PreAuthorize("@ss.hasPermi('shipping:delivery_order_item:add')")
    @Log(title = "送货单子", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<DeliveryOrderItemWrapper> deliveryOrderItemList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(deliveryOrderItemList).forEach(deliveryOrderItem -> {
            deliveryOrderItem.setCreateBy(username);
            deliveryOrderItem.setCreateTime(nowDate);
            deliveryOrderItem.setUpdateBy(username);
            deliveryOrderItem.setUpdateTime(nowDate);
        });
        return toAjax(deliveryOrderItemService.insertDeliveryOrderItemBatch(deliveryOrderItemList));
    }

    @ApiOperation("修改送货单子")
    @PreAuthorize("@ss.hasPermi('shipping:delivery_order_item:edit')")
    @Log(title = "送货单子", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody DeliveryOrderItemWrapper deliveryOrderItem) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        deliveryOrderItem.setUpdateBy(username);
        deliveryOrderItem.setUpdateTime(nowDate);
        return toAjax(deliveryOrderItemService.updateDeliveryOrderItem(deliveryOrderItem));
    }

    @ApiOperation("修改送货单子,不包含子表")
    @PreAuthorize("@ss.hasPermi('shipping:delivery_order_item:edit')")
    @Log(title = "送货单子", businessType = BusinessType.UPDATE)
    @PutMapping("/origin")
    public AjaxResult editOrigin(@RequestBody DeliveryOrderItemWrapper deliveryOrderItem) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        deliveryOrderItem.setUpdateBy(username);
        deliveryOrderItem.setUpdateTime(nowDate);
        return toAjax(deliveryOrderItemService.updateDeliveryOrderItemOrigin(deliveryOrderItem));
    }

    @ApiOperation("批量修改送货单子")
    @PreAuthorize("@ss.hasPermi('shipping:delivery_order_item:edit')")
    @Log(title = "送货单子", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<DeliveryOrderItemWrapper> deliveryOrderItemList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(deliveryOrderItemList).forEach(deliveryOrderItem -> {
            deliveryOrderItem.setUpdateBy(username);
            deliveryOrderItem.setUpdateTime(nowDate);
        });
        return toAjax(deliveryOrderItemService.updateDeliveryOrderItemBatch(deliveryOrderItemList));
    }

    @ApiOperation("删除送货单子 - (逻辑删除)")
    @PreAuthorize("@ss.hasPermi('shipping:delivery_order_item:remove')")
    @Log(title = "送货单子 - (逻辑删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(deliveryOrderItemService.deleteDeliveryOrderItemByIds(ids));
    }

    @ApiOperation("删除送货单子 - (物理删除)")
    @PreAuthorize("@ss.hasPermi('shipping:delivery_order_item:remove')")
    @Log(title = "送货单子 - (物理删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/real/{ids}")
    public AjaxResult removeReal(@PathVariable Long[] ids) {
        return toAjax(deliveryOrderItemService.deleteDeliveryOrderItemByIdsReal(ids));
    }
}
