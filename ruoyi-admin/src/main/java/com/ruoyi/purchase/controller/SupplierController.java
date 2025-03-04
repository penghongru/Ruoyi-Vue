package com.ruoyi.purchase.controller;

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
import com.ruoyi.purchase.domain.Supplier;
import com.ruoyi.purchase.service.ISupplierService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 供应商管理Controller
 * 
 * @author hongru
 * @date 2025-03-04
 */
@Api(tags = "供应商管理")
@RestController
@RequestMapping("/purchase/supplier")
public class SupplierController extends BaseController {
    @Resource
    private ISupplierService supplierService;

    @ApiOperation("查询供应商管理列表")
    @PreAuthorize("@ss.hasPermi('purchase:supplier:list')")
    @GetMapping("/list")
    public TableDataInfo list(Supplier supplier) {
        startPage();
        List<Supplier> list = supplierService.selectSupplierList(supplier);
        return getDataTable(list);
    }

    @ApiOperation("导出供应商管理列表")
    @PreAuthorize("@ss.hasPermi('purchase:supplier:export')")
    @Log(title = "供应商管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Supplier supplier) {
        List<Supplier> list = supplierService.selectSupplierList(supplier);
        ExcelUtil<Supplier> util = new ExcelUtil<Supplier>(Supplier.class);
        util.exportExcel(response, list, "供应商管理数据");
    }

    @ApiOperation("获取供应商管理详细信息")
    @PreAuthorize("@ss.hasPermi('purchase:supplier:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(supplierService.selectSupplierById(id));
    }

    @ApiOperation("新增供应商管理")
    @PreAuthorize("@ss.hasPermi('purchase:supplier:add')")
    @Log(title = "供应商管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Supplier supplier) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        supplier.setCreateBy(username);
        supplier.setCreateTime(nowDate);
        supplier.setUpdateBy(username);
        supplier.setUpdateTime(nowDate);
        return toAjax(supplierService.insertSupplier(supplier));
    }

    @ApiOperation("批量新增供应商管理")
    @PreAuthorize("@ss.hasPermi('purchase:supplier:add')")
    @Log(title = "供应商管理", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<Supplier> supplierList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(supplierList).forEach(supplier -> {
            supplier.setCreateBy(username);
            supplier.setCreateTime(nowDate);
            supplier.setUpdateBy(username);
            supplier.setUpdateTime(nowDate);
        });
        return toAjax(supplierService.insertSupplierBatch(supplierList));
    }

    @ApiOperation("修改供应商管理")
    @PreAuthorize("@ss.hasPermi('purchase:supplier:edit')")
    @Log(title = "供应商管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Supplier supplier) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        supplier.setUpdateBy(username);
        supplier.setUpdateTime(nowDate);
        return toAjax(supplierService.updateSupplier(supplier));
    }

    @ApiOperation("批量修改供应商管理")
    @PreAuthorize("@ss.hasPermi('purchase:supplier:edit')")
    @Log(title = "供应商管理", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<Supplier> supplierList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(supplierList).forEach(supplier -> {
            supplier.setUpdateBy(username);
            supplier.setUpdateTime(nowDate);
        });
        return toAjax(supplierService.updateSupplierBatch(supplierList));
    }

    @ApiOperation("删除供应商管理")
    @PreAuthorize("@ss.hasPermi('purchase:supplier:remove')")
    @Log(title = "供应商管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(supplierService.deleteSupplierByIds(ids));
    }
}
