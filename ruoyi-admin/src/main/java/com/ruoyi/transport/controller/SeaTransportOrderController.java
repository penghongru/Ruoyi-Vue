package com.ruoyi.transport.controller;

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
import com.ruoyi.transport.domain.SeaTransportOrder;
import com.ruoyi.transport.service.ISeaTransportOrderService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 海运单Controller
 * 
 * @author hongru
 * @date 2025-03-07
 */
@Api(tags = "海运单")
@RestController
@RequestMapping("/transport/sea_transport_order")
public class SeaTransportOrderController extends BaseController {
    @Resource
    private ISeaTransportOrderService seaTransportOrderService;

    @ApiOperation("查询海运单列表")
    @PreAuthorize("@ss.hasPermi('transport:sea_transport_order:list')")
    @GetMapping("/list")
    public TableDataInfo list(SeaTransportOrder seaTransportOrder) {
        startPage();
        List<SeaTransportOrder> list = seaTransportOrderService.selectSeaTransportOrderList(seaTransportOrder);
        return getDataTable(list);
    }

    @ApiOperation("导出海运单列表")
    @PreAuthorize("@ss.hasPermi('transport:sea_transport_order:export')")
    @Log(title = "海运单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SeaTransportOrder seaTransportOrder) {
        List<SeaTransportOrder> list = seaTransportOrderService.selectSeaTransportOrderList(seaTransportOrder);
        ExcelUtil<SeaTransportOrder> util = new ExcelUtil<SeaTransportOrder>(SeaTransportOrder.class);
        util.exportExcel(response, list, "海运单数据");
    }

    @ApiOperation("获取海运单详细信息")
    @PreAuthorize("@ss.hasPermi('transport:sea_transport_order:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(seaTransportOrderService.selectSeaTransportOrderById(id));
    }

    @ApiOperation("新增海运单")
    @PreAuthorize("@ss.hasPermi('transport:sea_transport_order:add')")
    @Log(title = "海运单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SeaTransportOrder seaTransportOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        seaTransportOrder.setCreateBy(username);
        seaTransportOrder.setCreateTime(nowDate);
        seaTransportOrder.setUpdateBy(username);
        seaTransportOrder.setUpdateTime(nowDate);
        return toAjax(seaTransportOrderService.insertSeaTransportOrder(seaTransportOrder));
    }

    @ApiOperation("批量新增海运单")
    @PreAuthorize("@ss.hasPermi('transport:sea_transport_order:add')")
    @Log(title = "海运单", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<SeaTransportOrder> seaTransportOrderList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(seaTransportOrderList).forEach(seaTransportOrder -> {
            seaTransportOrder.setCreateBy(username);
            seaTransportOrder.setCreateTime(nowDate);
            seaTransportOrder.setUpdateBy(username);
            seaTransportOrder.setUpdateTime(nowDate);
        });
        return toAjax(seaTransportOrderService.insertSeaTransportOrderBatch(seaTransportOrderList));
    }

    @ApiOperation("修改海运单")
    @PreAuthorize("@ss.hasPermi('transport:sea_transport_order:edit')")
    @Log(title = "海运单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SeaTransportOrder seaTransportOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        seaTransportOrder.setUpdateBy(username);
        seaTransportOrder.setUpdateTime(nowDate);
        return toAjax(seaTransportOrderService.updateSeaTransportOrder(seaTransportOrder));
    }

    @ApiOperation("批量修改海运单")
    @PreAuthorize("@ss.hasPermi('transport:sea_transport_order:edit')")
    @Log(title = "海运单", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<SeaTransportOrder> seaTransportOrderList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(seaTransportOrderList).forEach(seaTransportOrder -> {
            seaTransportOrder.setUpdateBy(username);
            seaTransportOrder.setUpdateTime(nowDate);
        });
        return toAjax(seaTransportOrderService.updateSeaTransportOrderBatch(seaTransportOrderList));
    }

    @ApiOperation("删除海运单")
    @PreAuthorize("@ss.hasPermi('transport:sea_transport_order:remove')")
    @Log(title = "海运单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(seaTransportOrderService.deleteSeaTransportOrderByIds(ids));
    }
}
