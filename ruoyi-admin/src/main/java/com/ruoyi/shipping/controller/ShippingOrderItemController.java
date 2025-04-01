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
import com.ruoyi.shipping.domain.ShippingOrderItem;
import com.ruoyi.shipping.domain.wrapper.ShippingOrderItemWrapper;
import com.ruoyi.shipping.service.IShippingOrderItemService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 出货单明细Controller
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@Api(tags = "出货单明细")
@RestController
@RequestMapping("/shipping/shipping_order_item")
public class ShippingOrderItemController extends BaseController {
    @Resource
    private IShippingOrderItemService shippingOrderItemService;

    @ApiOperation("检查编码是否重复")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_order_item:query')")
    @GetMapping("/code/check/{code}")
    public AjaxResult checkCodeUnique(@PathVariable("code") String code) {
        return AjaxResult.success(shippingOrderItemService.checkCodeUnique(code));
    }

    @ApiOperation("查询出货单明细列表")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_order_item:list')")
    @GetMapping("/list")
    public TableDataInfo list(ShippingOrderItem shippingOrderItem) {
        startPage();
        List<ShippingOrderItem> list = shippingOrderItemService.selectShippingOrderItemList(shippingOrderItem);
        return getDataTable(list);
    }

    @ApiOperation("查询出货单明细列表,含包装数据")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_order_item:list')")
    @GetMapping("/list/wrapper")
    public TableDataInfo listWrapper(ShippingOrderItem shippingOrderItem) {
        startPage();
        List<ShippingOrderItem> list = shippingOrderItemService.selectShippingOrderItemList(shippingOrderItem);
        return getDataTableWrapper(list, shippingOrderItemService::wrapper);
    }

    @ApiOperation("导出出货单明细列表")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_order_item:export')")
    @Log(title = "出货单明细", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ShippingOrderItem shippingOrderItem) {
        List<ShippingOrderItem> list = shippingOrderItemService.selectShippingOrderItemList(shippingOrderItem);
        ExcelUtil<ShippingOrderItem> util = new ExcelUtil<ShippingOrderItem>(ShippingOrderItem.class);
        util.exportExcel(response, list, "出货单明细数据");
    }

    @ApiOperation("获取出货单明细详细信息")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_order_item:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(shippingOrderItemService.selectShippingOrderItemById(id));
    }

    @ApiOperation("新增出货单明细")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_order_item:add')")
    @Log(title = "出货单明细", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ShippingOrderItemWrapper shippingOrderItem) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        shippingOrderItem.setCreateBy(username);
        shippingOrderItem.setCreateTime(nowDate);
        shippingOrderItem.setUpdateBy(username);
        shippingOrderItem.setUpdateTime(nowDate);
        return toAjax(shippingOrderItemService.insertShippingOrderItem(shippingOrderItem));
    }

    @ApiOperation("批量新增出货单明细")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_order_item:add')")
    @Log(title = "出货单明细", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<ShippingOrderItemWrapper> shippingOrderItemList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(shippingOrderItemList).forEach(shippingOrderItem -> {
            shippingOrderItem.setCreateBy(username);
            shippingOrderItem.setCreateTime(nowDate);
            shippingOrderItem.setUpdateBy(username);
            shippingOrderItem.setUpdateTime(nowDate);
        });
        return toAjax(shippingOrderItemService.insertShippingOrderItemBatch(shippingOrderItemList));
    }

    @ApiOperation("修改出货单明细")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_order_item:edit')")
    @Log(title = "出货单明细", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ShippingOrderItemWrapper shippingOrderItem) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        shippingOrderItem.setUpdateBy(username);
        shippingOrderItem.setUpdateTime(nowDate);
        return toAjax(shippingOrderItemService.updateShippingOrderItem(shippingOrderItem));
    }

    @ApiOperation("修改出货单明细,不包含子表")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_order_item:edit')")
    @Log(title = "出货单明细", businessType = BusinessType.UPDATE)
    @PutMapping("/origin")
    public AjaxResult editOrigin(@RequestBody ShippingOrderItemWrapper shippingOrderItem) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        shippingOrderItem.setUpdateBy(username);
        shippingOrderItem.setUpdateTime(nowDate);
        return toAjax(shippingOrderItemService.updateShippingOrderItemOrigin(shippingOrderItem));
    }

    @ApiOperation("批量修改出货单明细")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_order_item:edit')")
    @Log(title = "出货单明细", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<ShippingOrderItemWrapper> shippingOrderItemList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(shippingOrderItemList).forEach(shippingOrderItem -> {
            shippingOrderItem.setUpdateBy(username);
            shippingOrderItem.setUpdateTime(nowDate);
        });
        return toAjax(shippingOrderItemService.updateShippingOrderItemBatch(shippingOrderItemList));
    }

    @ApiOperation("删除出货单明细 - (逻辑删除)")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_order_item:remove')")
    @Log(title = "出货单明细 - (逻辑删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(shippingOrderItemService.deleteShippingOrderItemByIds(ids));
    }

    @ApiOperation("删除出货单明细 - (物理删除)")
    @PreAuthorize("@ss.hasPermi('shipping:shipping_order_item:remove')")
    @Log(title = "出货单明细 - (物理删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/real/{ids}")
    public AjaxResult removeReal(@PathVariable Long[] ids) {
        return toAjax(shippingOrderItemService.deleteShippingOrderItemByIdsReal(ids));
    }
}
