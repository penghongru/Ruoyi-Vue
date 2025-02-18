package com.ruoyi.business.device.controller;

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
import com.ruoyi.business.device.domain.BsProductProperty;
import com.ruoyi.business.device.service.IBsProductPropertyService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 产品属性Controller
 * 
 * @author hongru
 * @date 2025-02-18
 */
@Api(tags = "产品属性")
@RestController
@RequestMapping("/business/product_property")
public class BsProductPropertyController extends BaseController {
    @Resource
    private IBsProductPropertyService bsProductPropertyService;

    @ApiOperation("查询产品属性列表")
    @PreAuthorize("@ss.hasPermi('business:product_property:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsProductProperty bsProductProperty) {
        startPage();
        List<BsProductProperty> list = bsProductPropertyService.selectBsProductPropertyList(bsProductProperty);
        return getDataTable(list);
    }

    @ApiOperation("导出产品属性列表")
    @PreAuthorize("@ss.hasPermi('business:product_property:export')")
    @Log(title = "产品属性", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsProductProperty bsProductProperty) {
        List<BsProductProperty> list = bsProductPropertyService.selectBsProductPropertyList(bsProductProperty);
        ExcelUtil<BsProductProperty> util = new ExcelUtil<BsProductProperty>(BsProductProperty.class);
        util.exportExcel(response, list, "产品属性数据");
    }

    @ApiOperation("获取产品属性详细信息")
    @PreAuthorize("@ss.hasPermi('business:product_property:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsProductPropertyService.selectBsProductPropertyById(id));
    }

    @ApiOperation("新增产品属性")
    @PreAuthorize("@ss.hasPermi('business:product_property:add')")
    @Log(title = "产品属性", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsProductProperty bsProductProperty) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsProductProperty.setCreateBy(username);
        bsProductProperty.setCreateTime(nowDate);
        bsProductProperty.setUpdateBy(username);
        bsProductProperty.setUpdateTime(nowDate);
        return toAjax(bsProductPropertyService.insertBsProductProperty(bsProductProperty));
    }

    @ApiOperation("批量新增产品属性")
    @PreAuthorize("@ss.hasPermi('business:product_property:add')")
    @Log(title = "产品属性", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsProductProperty> bsProductPropertyList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsProductPropertyList).forEach(bsProductProperty -> {
            bsProductProperty.setCreateBy(username);
            bsProductProperty.setCreateTime(nowDate);
            bsProductProperty.setUpdateBy(username);
            bsProductProperty.setUpdateTime(nowDate);
        });
        return toAjax(bsProductPropertyService.insertBsProductPropertyBatch(bsProductPropertyList));
    }

    @ApiOperation("修改产品属性")
    @PreAuthorize("@ss.hasPermi('business:product_property:edit')")
    @Log(title = "产品属性", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsProductProperty bsProductProperty) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsProductProperty.setUpdateBy(username);
        bsProductProperty.setUpdateTime(nowDate);
        return toAjax(bsProductPropertyService.updateBsProductProperty(bsProductProperty));
    }

    @ApiOperation("批量修改产品属性")
    @PreAuthorize("@ss.hasPermi('business:product_property:edit')")
    @Log(title = "产品属性", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsProductProperty> bsProductPropertyList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsProductPropertyList).forEach(bsProductProperty -> {
            bsProductProperty.setUpdateBy(username);
            bsProductProperty.setUpdateTime(nowDate);
        });
        return toAjax(bsProductPropertyService.updateBsProductPropertyBatch(bsProductPropertyList));
    }

    @ApiOperation("删除产品属性")
    @PreAuthorize("@ss.hasPermi('business:product_property:remove')")
    @Log(title = "产品属性", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsProductPropertyService.deleteBsProductPropertyByIds(ids));
    }
}
