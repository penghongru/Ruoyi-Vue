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
import com.ruoyi.storage.domain.OutboundProduct;
import com.ruoyi.storage.service.IOutboundProductService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 出库商品Controller
 * 
 * @author hongru
 * @date 2025-03-04
 */
@Api(tags = "出库商品")
@RestController
@RequestMapping("/business/outbound_product")
public class OutboundProductController extends BaseController {
    @Resource
    private IOutboundProductService outboundProductService;

    @ApiOperation("查询出库商品列表")
    @PreAuthorize("@ss.hasPermi('business:outbound_product:list')")
    @GetMapping("/list")
    public TableDataInfo list(OutboundProduct outboundProduct) {
        startPage();
        List<OutboundProduct> list = outboundProductService.selectOutboundProductList(outboundProduct);
        return getDataTable(list);
    }

    @ApiOperation("导出出库商品列表")
    @PreAuthorize("@ss.hasPermi('business:outbound_product:export')")
    @Log(title = "出库商品", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OutboundProduct outboundProduct) {
        List<OutboundProduct> list = outboundProductService.selectOutboundProductList(outboundProduct);
        ExcelUtil<OutboundProduct> util = new ExcelUtil<OutboundProduct>(OutboundProduct.class);
        util.exportExcel(response, list, "出库商品数据");
    }

    @ApiOperation("获取出库商品详细信息")
    @PreAuthorize("@ss.hasPermi('business:outbound_product:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(outboundProductService.selectOutboundProductById(id));
    }

    @ApiOperation("新增出库商品")
    @PreAuthorize("@ss.hasPermi('business:outbound_product:add')")
    @Log(title = "出库商品", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody OutboundProduct outboundProduct) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        outboundProduct.setCreateBy(username);
        outboundProduct.setCreateTime(nowDate);
        outboundProduct.setUpdateBy(username);
        outboundProduct.setUpdateTime(nowDate);
        return toAjax(outboundProductService.insertOutboundProduct(outboundProduct));
    }

    @ApiOperation("批量新增出库商品")
    @PreAuthorize("@ss.hasPermi('business:outbound_product:add')")
    @Log(title = "出库商品", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<OutboundProduct> outboundProductList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(outboundProductList).forEach(outboundProduct -> {
            outboundProduct.setCreateBy(username);
            outboundProduct.setCreateTime(nowDate);
            outboundProduct.setUpdateBy(username);
            outboundProduct.setUpdateTime(nowDate);
        });
        return toAjax(outboundProductService.insertOutboundProductBatch(outboundProductList));
    }

    @ApiOperation("修改出库商品")
    @PreAuthorize("@ss.hasPermi('business:outbound_product:edit')")
    @Log(title = "出库商品", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody OutboundProduct outboundProduct) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        outboundProduct.setUpdateBy(username);
        outboundProduct.setUpdateTime(nowDate);
        return toAjax(outboundProductService.updateOutboundProduct(outboundProduct));
    }

    @ApiOperation("批量修改出库商品")
    @PreAuthorize("@ss.hasPermi('business:outbound_product:edit')")
    @Log(title = "出库商品", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<OutboundProduct> outboundProductList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(outboundProductList).forEach(outboundProduct -> {
            outboundProduct.setUpdateBy(username);
            outboundProduct.setUpdateTime(nowDate);
        });
        return toAjax(outboundProductService.updateOutboundProductBatch(outboundProductList));
    }

    @ApiOperation("删除出库商品")
    @PreAuthorize("@ss.hasPermi('business:outbound_product:remove')")
    @Log(title = "出库商品", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(outboundProductService.deleteOutboundProductByIds(ids));
    }
}
