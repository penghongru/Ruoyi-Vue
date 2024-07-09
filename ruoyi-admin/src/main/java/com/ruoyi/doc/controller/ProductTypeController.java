package com.ruoyi.doc.controller;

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
import com.ruoyi.doc.domain.ProductType;
import com.ruoyi.doc.service.IProductTypeService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 商品类别Controller
 *
 * @author hongru
 * @date 2024-07-10
 */
@Api(tags = "商品类别")
@RestController
@RequestMapping("/doc/product_type")
public class ProductTypeController extends BaseController {
    @Resource
    private IProductTypeService productTypeService;

    @ApiOperation("查询商品类别列表")
    @PreAuthorize("@ss.hasPermi('doc:product_type:list')")
    @GetMapping("/list")
    public TableDataInfo list(ProductType productType) {
        startPage();
        List<ProductType> list = productTypeService.selectProductTypeList(productType);
        return getDataTable(list);
    }

    @ApiOperation("导出商品类别列表")
    @PreAuthorize("@ss.hasPermi('doc:product_type:export')")
    @Log(title = "商品类别", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ProductType productType) {
        List<ProductType> list = productTypeService.selectProductTypeList(productType);
        ExcelUtil<ProductType> util = new ExcelUtil<ProductType>(ProductType.class);
        util.exportExcel(response, list, "商品类别数据");
    }

    @ApiOperation("获取商品类别详细信息")
    @PreAuthorize("@ss.hasPermi('doc:product_type:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(productTypeService.selectProductTypeById(id));
    }

    @ApiOperation("新增商品类别")
    @PreAuthorize("@ss.hasPermi('doc:product_type:add')")
    @Log(title = "商品类别", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ProductType productType) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        productType.setCreateBy(username);
        productType.setCreateTime(nowDate);
        productType.setUpdateBy(username);
        productType.setUpdateTime(nowDate);
        return toAjax(productTypeService.insertProductType(productType));
    }

    @ApiOperation("批量新增商品类别")
    @PreAuthorize("@ss.hasPermi('doc:product_type:add')")
    @Log(title = "商品类别", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<ProductType> productTypeList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(productTypeList).forEach(productType -> {
            productType.setCreateBy(username);
            productType.setCreateTime(nowDate);
            productType.setUpdateBy(username);
            productType.setUpdateTime(nowDate);
        });
        return toAjax(productTypeService.insertProductTypeBatch(productTypeList));
    }

    @ApiOperation("修改商品类别")
    @PreAuthorize("@ss.hasPermi('doc:product_type:edit')")
    @Log(title = "商品类别", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ProductType productType) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        productType.setUpdateBy(username);
        productType.setUpdateTime(nowDate);
        return toAjax(productTypeService.updateProductType(productType));
    }

    @ApiOperation("批量修改商品类别")
    @PreAuthorize("@ss.hasPermi('doc:product_type:edit')")
    @Log(title = "商品类别", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<ProductType> productTypeList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(productTypeList).forEach(productType -> {
            productType.setUpdateBy(username);
            productType.setUpdateTime(nowDate);
        });
        return toAjax(productTypeService.updateProductTypeBatch(productTypeList));
    }

    @ApiOperation("删除商品类别")
    @PreAuthorize("@ss.hasPermi('doc:product_type:remove')")
    @Log(title = "商品类别", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(productTypeService.deleteProductTypeByIds(ids));
    }
}
