package com.ruoyi.business.device.controller;

import java.util.Date;
import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.business.device.domain.wrapper.ProductWrapper;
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
import com.ruoyi.business.device.domain.BsProduct;
import com.ruoyi.business.device.service.IBsProductService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 产品Controller
 * 
 * @author hongru
 * @date 2025-02-18
 */
@Api(tags = "产品")
@RestController
@RequestMapping("/business/product")
public class BsProductController extends BaseController {
    @Resource
    private IBsProductService bsProductService;

    @ApiOperation("查询产品列表")
    @PreAuthorize("@ss.hasPermi('business:product:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsProduct bsProduct) {
        startPage();
        List<BsProduct> list = bsProductService.selectBsProductList(bsProduct);
        return getDataTable(list);
    }

    @ApiOperation("导出产品列表")
    @PreAuthorize("@ss.hasPermi('business:product:export')")
    @Log(title = "产品", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsProduct bsProduct) {
        List<BsProduct> list = bsProductService.selectBsProductList(bsProduct);
        ExcelUtil<BsProduct> util = new ExcelUtil<BsProduct>(BsProduct.class);
        util.exportExcel(response, list, "产品数据");
    }

    @ApiOperation("获取产品详细信息")
    @PreAuthorize("@ss.hasPermi('business:product:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsProductService.selectBsProductById(id));
    }

    @ApiOperation("新增产品")
    @PreAuthorize("@ss.hasPermi('business:product:add')")
    @Log(title = "产品", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ProductWrapper bsProduct) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsProduct.setCreateBy(username);
        bsProduct.setCreateTime(nowDate);
        bsProduct.setUpdateBy(username);
        bsProduct.setUpdateTime(nowDate);
        return toAjax(bsProductService.insertBsProduct(bsProduct));
    }

    @ApiOperation("批量新增产品")
    @PreAuthorize("@ss.hasPermi('business:product:add')")
    @Log(title = "产品", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<ProductWrapper> bsProductList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsProductList).forEach(bsProduct -> {
            bsProduct.setCreateBy(username);
            bsProduct.setCreateTime(nowDate);
            bsProduct.setUpdateBy(username);
            bsProduct.setUpdateTime(nowDate);
        });
        return toAjax(bsProductService.insertBsProductBatch(bsProductList));
    }

    @ApiOperation("修改产品")
    @PreAuthorize("@ss.hasPermi('business:product:edit')")
    @Log(title = "产品", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ProductWrapper bsProduct) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsProduct.setUpdateBy(username);
        bsProduct.setUpdateTime(nowDate);
        return toAjax(bsProductService.updateBsProduct(bsProduct));
    }

    @ApiOperation("批量修改产品")
    @PreAuthorize("@ss.hasPermi('business:product:edit')")
    @Log(title = "产品", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<ProductWrapper> bsProductList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsProductList).forEach(bsProduct -> {
            bsProduct.setUpdateBy(username);
            bsProduct.setUpdateTime(nowDate);
        });
        return toAjax(bsProductService.updateBsProductBatch(bsProductList));
    }

    @ApiOperation("删除产品")
    @PreAuthorize("@ss.hasPermi('business:product:remove')")
    @Log(title = "产品", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsProductService.deleteBsProductByIds(ids));
    }
}
