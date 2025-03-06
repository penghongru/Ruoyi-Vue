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
import com.ruoyi.transport.domain.LandTransportProduct;
import com.ruoyi.transport.service.ILandTransportProductService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 陆运单商品Controller
 * 
 * @author hongru
 * @date 2025-03-07
 */
@Api(tags = "陆运单商品")
@RestController
@RequestMapping("/transport/land_transport_product")
public class LandTransportProductController extends BaseController {
    @Resource
    private ILandTransportProductService landTransportProductService;

    @ApiOperation("查询陆运单商品列表")
    @PreAuthorize("@ss.hasPermi('transport:land_transport_product:list')")
    @GetMapping("/list")
    public TableDataInfo list(LandTransportProduct landTransportProduct) {
        startPage();
        List<LandTransportProduct> list = landTransportProductService.selectLandTransportProductList(landTransportProduct);
        return getDataTable(list);
    }

    @ApiOperation("导出陆运单商品列表")
    @PreAuthorize("@ss.hasPermi('transport:land_transport_product:export')")
    @Log(title = "陆运单商品", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, LandTransportProduct landTransportProduct) {
        List<LandTransportProduct> list = landTransportProductService.selectLandTransportProductList(landTransportProduct);
        ExcelUtil<LandTransportProduct> util = new ExcelUtil<LandTransportProduct>(LandTransportProduct.class);
        util.exportExcel(response, list, "陆运单商品数据");
    }

    @ApiOperation("获取陆运单商品详细信息")
    @PreAuthorize("@ss.hasPermi('transport:land_transport_product:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(landTransportProductService.selectLandTransportProductById(id));
    }

    @ApiOperation("新增陆运单商品")
    @PreAuthorize("@ss.hasPermi('transport:land_transport_product:add')")
    @Log(title = "陆运单商品", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody LandTransportProduct landTransportProduct) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        landTransportProduct.setCreateBy(username);
        landTransportProduct.setCreateTime(nowDate);
        landTransportProduct.setUpdateBy(username);
        landTransportProduct.setUpdateTime(nowDate);
        return toAjax(landTransportProductService.insertLandTransportProduct(landTransportProduct));
    }

    @ApiOperation("批量新增陆运单商品")
    @PreAuthorize("@ss.hasPermi('transport:land_transport_product:add')")
    @Log(title = "陆运单商品", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<LandTransportProduct> landTransportProductList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(landTransportProductList).forEach(landTransportProduct -> {
            landTransportProduct.setCreateBy(username);
            landTransportProduct.setCreateTime(nowDate);
            landTransportProduct.setUpdateBy(username);
            landTransportProduct.setUpdateTime(nowDate);
        });
        return toAjax(landTransportProductService.insertLandTransportProductBatch(landTransportProductList));
    }

    @ApiOperation("修改陆运单商品")
    @PreAuthorize("@ss.hasPermi('transport:land_transport_product:edit')")
    @Log(title = "陆运单商品", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody LandTransportProduct landTransportProduct) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        landTransportProduct.setUpdateBy(username);
        landTransportProduct.setUpdateTime(nowDate);
        return toAjax(landTransportProductService.updateLandTransportProduct(landTransportProduct));
    }

    @ApiOperation("批量修改陆运单商品")
    @PreAuthorize("@ss.hasPermi('transport:land_transport_product:edit')")
    @Log(title = "陆运单商品", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<LandTransportProduct> landTransportProductList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(landTransportProductList).forEach(landTransportProduct -> {
            landTransportProduct.setUpdateBy(username);
            landTransportProduct.setUpdateTime(nowDate);
        });
        return toAjax(landTransportProductService.updateLandTransportProductBatch(landTransportProductList));
    }

    @ApiOperation("删除陆运单商品")
    @PreAuthorize("@ss.hasPermi('transport:land_transport_product:remove')")
    @Log(title = "陆运单商品", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(landTransportProductService.deleteLandTransportProductByIds(ids));
    }
}
