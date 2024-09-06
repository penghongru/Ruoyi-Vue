package com.ruoyi.business.doc.controller;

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
import com.ruoyi.business.doc.domain.ProductSpec;
import com.ruoyi.business.doc.service.IProductSpecService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 产品规格Controller
 *
 * @author hongru
 * @date 2024-09-06
 */
@Api(tags = "产品规格")
@RestController
@RequestMapping("/doc/product_spec")
public class ProductSpecController extends BaseController {
    @Resource
    private IProductSpecService productSpecService;

    @ApiOperation("查询产品规格列表")
    @PreAuthorize("@ss.hasPermi('doc:product_spec:list')")
    @GetMapping("/list")
    public TableDataInfo list(ProductSpec productSpec) {
        startPage();
        List<ProductSpec> list = productSpecService.selectProductSpecList(productSpec);
        return getDataTable(list);
    }

    @ApiOperation("导出产品规格列表")
    @PreAuthorize("@ss.hasPermi('doc:product_spec:export')")
    @Log(title = "产品规格", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ProductSpec productSpec) {
        List<ProductSpec> list = productSpecService.selectProductSpecList(productSpec);
        ExcelUtil<ProductSpec> util = new ExcelUtil<ProductSpec>(ProductSpec.class);
        util.exportExcel(response, list, "产品规格数据");
    }

    @ApiOperation("获取产品规格详细信息")
    @PreAuthorize("@ss.hasPermi('doc:product_spec:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(productSpecService.selectProductSpecById(id));
    }

    @ApiOperation("新增产品规格")
    @PreAuthorize("@ss.hasPermi('doc:product_spec:add')")
    @Log(title = "产品规格", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ProductSpec productSpec) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        productSpec.setCreateBy(username);
        productSpec.setCreateTime(nowDate);
        productSpec.setUpdateBy(username);
        productSpec.setUpdateTime(nowDate);
        return toAjax(productSpecService.insertProductSpec(productSpec));
    }

    @ApiOperation("批量新增产品规格")
    @PreAuthorize("@ss.hasPermi('doc:product_spec:add')")
    @Log(title = "产品规格", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<ProductSpec> productSpecList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(productSpecList).forEach(productSpec -> {
            productSpec.setCreateBy(username);
            productSpec.setCreateTime(nowDate);
            productSpec.setUpdateBy(username);
            productSpec.setUpdateTime(nowDate);
        });
        return toAjax(productSpecService.insertProductSpecBatch(productSpecList));
    }

    @ApiOperation("修改产品规格")
    @PreAuthorize("@ss.hasPermi('doc:product_spec:edit')")
    @Log(title = "产品规格", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ProductSpec productSpec) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        productSpec.setUpdateBy(username);
        productSpec.setUpdateTime(nowDate);
        return toAjax(productSpecService.updateProductSpec(productSpec));
    }

    @ApiOperation("批量修改产品规格")
    @PreAuthorize("@ss.hasPermi('doc:product_spec:edit')")
    @Log(title = "产品规格", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<ProductSpec> productSpecList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(productSpecList).forEach(productSpec -> {
            productSpec.setUpdateBy(username);
            productSpec.setUpdateTime(nowDate);
        });
        return toAjax(productSpecService.updateProductSpecBatch(productSpecList));
    }

    @ApiOperation("删除产品规格")
    @PreAuthorize("@ss.hasPermi('doc:product_spec:remove')")
    @Log(title = "产品规格", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(productSpecService.deleteProductSpecByIds(ids));
    }
}
