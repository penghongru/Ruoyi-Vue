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
import com.ruoyi.business.domain.OutboundOrder;
import com.ruoyi.business.service.IOutboundOrderService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 出库单Controller
 * 
 * @author hongru
 * @date 2024-03-12
 */
@RestController
@RequestMapping("/business/outbound_order")
public class OutboundOrderController extends BaseController {
    @Resource
    private IOutboundOrderService outboundOrderService;

    /**
     * 查询出库单列表
     */
    @PreAuthorize("@ss.hasPermi('business:outbound_order:list')")
    @GetMapping("/list")
    public TableDataInfo list(OutboundOrder outboundOrder) {
        startPage();
        List<OutboundOrder> list = outboundOrderService.selectOutboundOrderList(outboundOrder);
        return getDataTable(list);
    }

    /**
     * 导出出库单列表
     */
    @PreAuthorize("@ss.hasPermi('business:outbound_order:export')")
    @Log(title = "出库单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OutboundOrder outboundOrder) {
        List<OutboundOrder> list = outboundOrderService.selectOutboundOrderList(outboundOrder);
        ExcelUtil<OutboundOrder> util = new ExcelUtil<OutboundOrder>(OutboundOrder.class);
        util.exportExcel(response, list, "出库单数据");
    }

    /**
     * 获取出库单详细信息
     */
    @PreAuthorize("@ss.hasPermi('business:outbound_order:query')")
    @GetMapping(value = "/{outboundOrderId}")
    public AjaxResult getInfo(@PathVariable("outboundOrderId") Long outboundOrderId) {
        return success(outboundOrderService.selectOutboundOrderByOutboundOrderId(outboundOrderId));
    }

    /**
     * 新增出库单
     */
    @PreAuthorize("@ss.hasPermi('business:outbound_order:add')")
    @Log(title = "出库单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody OutboundOrder outboundOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        outboundOrder.setCreateBy(username);
        outboundOrder.setCreateTime(nowDate);
        outboundOrder.setUpdateBy(username);
        outboundOrder.setUpdateTime(nowDate);
        return toAjax(outboundOrderService.insertOutboundOrder(outboundOrder));
    }

    /**
     * 批量新增出库单
     */
    @PreAuthorize("@ss.hasPermi('business:outbound_order:add')")
    @Log(title = "出库单", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<OutboundOrder> outboundOrderList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(outboundOrderList).forEach(outboundOrder -> {
            outboundOrder.setCreateBy(username);
            outboundOrder.setCreateTime(nowDate);
            outboundOrder.setUpdateBy(username);
            outboundOrder.setUpdateTime(nowDate);
        });
        return toAjax(outboundOrderService.insertOutboundOrderBatch(outboundOrderList));
    }

    /**
     * 修改出库单
     */
    @PreAuthorize("@ss.hasPermi('business:outbound_order:edit')")
    @Log(title = "出库单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody OutboundOrder outboundOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        outboundOrder.setUpdateBy(username);
        outboundOrder.setUpdateTime(nowDate);
        return toAjax(outboundOrderService.updateOutboundOrder(outboundOrder));
    }

    /**
     * 批量修改出库单
     */
    @PreAuthorize("@ss.hasPermi('business:outbound_order:edit')")
    @Log(title = "出库单", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<OutboundOrder> outboundOrderList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(outboundOrderList).forEach(outboundOrder -> {
            outboundOrder.setUpdateBy(username);
            outboundOrder.setUpdateTime(nowDate);
        });
        return toAjax(outboundOrderService.updateOutboundOrderBatch(outboundOrderList));
    }

    /**
     * 删除出库单
     */
    @PreAuthorize("@ss.hasPermi('business:outbound_order:remove')")
    @Log(title = "出库单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{outboundOrderIds}")
    public AjaxResult remove(@PathVariable Long[] outboundOrderIds) {
        return toAjax(outboundOrderService.deleteOutboundOrderByOutboundOrderIds(outboundOrderIds));
    }
}
