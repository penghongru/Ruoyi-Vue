package com.ruoyi.transport.controller;

import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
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
import com.ruoyi.transport.domain.ShipOrder;
import com.ruoyi.transport.service.IShipOrderService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 商船预定Controller
 *
 * @author hongru
 * @date 2023-12-13
 */
@RestController
@RequestMapping("/transport/ship_order")
public class ShipOrderController extends BaseController {
    @Resource
    private IShipOrderService shipOrderService;

    /**
     * 查询商船预定列表
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_order:list')")
    @GetMapping("/list")
    public TableDataInfo list(ShipOrder shipOrder) {
        startPage();
        List<ShipOrder> list = shipOrderService.selectShipOrderList(shipOrder);
        return getDataTableWrapper(list, v -> shipOrderService.wrapper(v));
    }

    /**
     * 导出商船预定列表
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_order:export')")
    @Log(title = "商船预定", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ShipOrder shipOrder) {
        List<ShipOrder> list = shipOrderService.selectShipOrderList(shipOrder);
        ExcelUtil<ShipOrder> util = new ExcelUtil<ShipOrder>(ShipOrder.class);
        util.exportExcel(response, list, "商船预定数据");
    }

    /**
     * 获取商船预定详细信息
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_order:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(shipOrderService.wrapper(shipOrderService.selectShipOrderById(id)));
    }

    /**
     * 新增商船预定
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_order:add')")
    @Log(title = "商船预定", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ShipOrder shipOrder) {
        return AjaxResult.success(shipOrderService.insertShipOrder(shipOrder));
    }

    /**
     * 修改商船预定
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_order:edit')")
    @Log(title = "商船预定", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ShipOrder shipOrder) {
        return AjaxResult.success(shipOrderService.updateShipOrder(shipOrder));
    }

    /**
     * 删除商船预定
     */
    @PreAuthorize("@ss.hasPermi('transport:ship_order:remove')")
    @Log(title = "商船预定", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(shipOrderService.deleteShipOrderByIds(ids));
    }
}
