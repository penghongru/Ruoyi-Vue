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
import com.ruoyi.transport.domain.LandTransportOrder;
import com.ruoyi.transport.service.ILandTransportOrderService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 陆运单Controller
 * 
 * @author hongru
 * @date 2025-03-07
 */
@Api(tags = "陆运单")
@RestController
@RequestMapping("/transport/land_transport_order")
public class LandTransportOrderController extends BaseController {
    @Resource
    private ILandTransportOrderService landTransportOrderService;

    @ApiOperation("查询陆运单列表")
    @PreAuthorize("@ss.hasPermi('transport:land_transport_order:list')")
    @GetMapping("/list")
    public TableDataInfo list(LandTransportOrder landTransportOrder) {
        startPage();
        List<LandTransportOrder> list = landTransportOrderService.selectLandTransportOrderList(landTransportOrder);
        return getDataTable(list);
    }

    @ApiOperation("导出陆运单列表")
    @PreAuthorize("@ss.hasPermi('transport:land_transport_order:export')")
    @Log(title = "陆运单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, LandTransportOrder landTransportOrder) {
        List<LandTransportOrder> list = landTransportOrderService.selectLandTransportOrderList(landTransportOrder);
        ExcelUtil<LandTransportOrder> util = new ExcelUtil<LandTransportOrder>(LandTransportOrder.class);
        util.exportExcel(response, list, "陆运单数据");
    }

    @ApiOperation("获取陆运单详细信息")
    @PreAuthorize("@ss.hasPermi('transport:land_transport_order:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(landTransportOrderService.selectLandTransportOrderById(id));
    }

    @ApiOperation("新增陆运单")
    @PreAuthorize("@ss.hasPermi('transport:land_transport_order:add')")
    @Log(title = "陆运单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody LandTransportOrder landTransportOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        landTransportOrder.setCreateBy(username);
        landTransportOrder.setCreateTime(nowDate);
        landTransportOrder.setUpdateBy(username);
        landTransportOrder.setUpdateTime(nowDate);
        return toAjax(landTransportOrderService.insertLandTransportOrder(landTransportOrder));
    }

    @ApiOperation("批量新增陆运单")
    @PreAuthorize("@ss.hasPermi('transport:land_transport_order:add')")
    @Log(title = "陆运单", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<LandTransportOrder> landTransportOrderList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(landTransportOrderList).forEach(landTransportOrder -> {
            landTransportOrder.setCreateBy(username);
            landTransportOrder.setCreateTime(nowDate);
            landTransportOrder.setUpdateBy(username);
            landTransportOrder.setUpdateTime(nowDate);
        });
        return toAjax(landTransportOrderService.insertLandTransportOrderBatch(landTransportOrderList));
    }

    @ApiOperation("修改陆运单")
    @PreAuthorize("@ss.hasPermi('transport:land_transport_order:edit')")
    @Log(title = "陆运单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody LandTransportOrder landTransportOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        landTransportOrder.setUpdateBy(username);
        landTransportOrder.setUpdateTime(nowDate);
        return toAjax(landTransportOrderService.updateLandTransportOrder(landTransportOrder));
    }

    @ApiOperation("批量修改陆运单")
    @PreAuthorize("@ss.hasPermi('transport:land_transport_order:edit')")
    @Log(title = "陆运单", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<LandTransportOrder> landTransportOrderList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(landTransportOrderList).forEach(landTransportOrder -> {
            landTransportOrder.setUpdateBy(username);
            landTransportOrder.setUpdateTime(nowDate);
        });
        return toAjax(landTransportOrderService.updateLandTransportOrderBatch(landTransportOrderList));
    }

    @ApiOperation("删除陆运单")
    @PreAuthorize("@ss.hasPermi('transport:land_transport_order:remove')")
    @Log(title = "陆运单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(landTransportOrderService.deleteLandTransportOrderByIds(ids));
    }
}
