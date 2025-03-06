package com.ruoyi.storage.controller;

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
import com.ruoyi.storage.domain.OutboundOrderProduct;
import com.ruoyi.storage.service.IOutboundOrderProductService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 出库商品Controller
 * 
 * @author hongru
 * @date 2025-03-07
 */
@Api(tags = "出库商品")
@RestController
@RequestMapping("/storage/outbound_order_product")
public class OutboundOrderProductController extends BaseController {
    @Resource
    private IOutboundOrderProductService outboundOrderProductService;

    @ApiOperation("查询出库商品列表")
    @PreAuthorize("@ss.hasPermi('storage:outbound_order_product:list')")
    @GetMapping("/list")
    public TableDataInfo list(OutboundOrderProduct outboundOrderProduct) {
        startPage();
        List<OutboundOrderProduct> list = outboundOrderProductService.selectOutboundOrderProductList(outboundOrderProduct);
        return getDataTable(list);
    }

    @ApiOperation("导出出库商品列表")
    @PreAuthorize("@ss.hasPermi('storage:outbound_order_product:export')")
    @Log(title = "出库商品", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OutboundOrderProduct outboundOrderProduct) {
        List<OutboundOrderProduct> list = outboundOrderProductService.selectOutboundOrderProductList(outboundOrderProduct);
        ExcelUtil<OutboundOrderProduct> util = new ExcelUtil<OutboundOrderProduct>(OutboundOrderProduct.class);
        util.exportExcel(response, list, "出库商品数据");
    }

    @ApiOperation("获取出库商品详细信息")
    @PreAuthorize("@ss.hasPermi('storage:outbound_order_product:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(outboundOrderProductService.selectOutboundOrderProductById(id));
    }

    @ApiOperation("新增出库商品")
    @PreAuthorize("@ss.hasPermi('storage:outbound_order_product:add')")
    @Log(title = "出库商品", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody OutboundOrderProduct outboundOrderProduct) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        outboundOrderProduct.setCreateBy(username);
        outboundOrderProduct.setCreateTime(nowDate);
        outboundOrderProduct.setUpdateBy(username);
        outboundOrderProduct.setUpdateTime(nowDate);
        return toAjax(outboundOrderProductService.insertOutboundOrderProduct(outboundOrderProduct));
    }

    @ApiOperation("批量新增出库商品")
    @PreAuthorize("@ss.hasPermi('storage:outbound_order_product:add')")
    @Log(title = "出库商品", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<OutboundOrderProduct> outboundOrderProductList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(outboundOrderProductList).forEach(outboundOrderProduct -> {
            outboundOrderProduct.setCreateBy(username);
            outboundOrderProduct.setCreateTime(nowDate);
            outboundOrderProduct.setUpdateBy(username);
            outboundOrderProduct.setUpdateTime(nowDate);
        });
        return toAjax(outboundOrderProductService.insertOutboundOrderProductBatch(outboundOrderProductList));
    }

    @ApiOperation("修改出库商品")
    @PreAuthorize("@ss.hasPermi('storage:outbound_order_product:edit')")
    @Log(title = "出库商品", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody OutboundOrderProduct outboundOrderProduct) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        outboundOrderProduct.setUpdateBy(username);
        outboundOrderProduct.setUpdateTime(nowDate);
        return toAjax(outboundOrderProductService.updateOutboundOrderProduct(outboundOrderProduct));
    }

    @ApiOperation("批量修改出库商品")
    @PreAuthorize("@ss.hasPermi('storage:outbound_order_product:edit')")
    @Log(title = "出库商品", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<OutboundOrderProduct> outboundOrderProductList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(outboundOrderProductList).forEach(outboundOrderProduct -> {
            outboundOrderProduct.setUpdateBy(username);
            outboundOrderProduct.setUpdateTime(nowDate);
        });
        return toAjax(outboundOrderProductService.updateOutboundOrderProductBatch(outboundOrderProductList));
    }

    @ApiOperation("删除出库商品")
    @PreAuthorize("@ss.hasPermi('storage:outbound_order_product:remove')")
    @Log(title = "出库商品", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(outboundOrderProductService.deleteOutboundOrderProductByIds(ids));
    }
}
