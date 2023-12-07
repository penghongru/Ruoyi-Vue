package com.ruoyi.purchase.controller;

import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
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
import com.ruoyi.purchase.domain.SupplierVisitRecord;
import com.ruoyi.purchase.service.ISupplierVisitRecordService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 供应商拜访记录Controller
 * 
 * @author hongru
 * @date 2023-12-08
 */
@RestController
@RequestMapping("/purchase/supplier_visit_record")
public class SupplierVisitRecordController extends BaseController {
    @Resource
    private ISupplierVisitRecordService supplierVisitRecordService;

    /**
     * 查询供应商拜访记录列表
     */
    @PreAuthorize("@ss.hasPermi('purchase:supplier_visit_record:list')")
    @GetMapping("/list")
    public TableDataInfo list(SupplierVisitRecord supplierVisitRecord) {
        startPage();
        List<SupplierVisitRecord> list = supplierVisitRecordService.selectSupplierVisitRecordList(supplierVisitRecord);
        return getDataTableWrapper(list,v -> supplierVisitRecordService.wrapper(v));
    }

    /**
     * 导出供应商拜访记录列表
     */
    @PreAuthorize("@ss.hasPermi('purchase:supplier_visit_record:export')")
    @Log(title = "供应商拜访记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SupplierVisitRecord supplierVisitRecord) {
        List<SupplierVisitRecord> list = supplierVisitRecordService.selectSupplierVisitRecordList(supplierVisitRecord);
        ExcelUtil<SupplierVisitRecord> util = new ExcelUtil<SupplierVisitRecord>(SupplierVisitRecord.class);
        util.exportExcel(response, list, "供应商拜访记录数据");
    }

    /**
     * 获取供应商拜访记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('purchase:supplier_visit_record:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(supplierVisitRecordService.wrapper(supplierVisitRecordService.selectSupplierVisitRecordById(id)));
    }

    /**
     * 新增供应商拜访记录
     */
    @PreAuthorize("@ss.hasPermi('purchase:supplier_visit_record:add')")
    @Log(title = "供应商拜访记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SupplierVisitRecord supplierVisitRecord) {
        return AjaxResult.success(supplierVisitRecordService.insertSupplierVisitRecord(supplierVisitRecord));
    }

    /**
     * 修改供应商拜访记录
     */
    @PreAuthorize("@ss.hasPermi('purchase:supplier_visit_record:edit')")
    @Log(title = "供应商拜访记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SupplierVisitRecord supplierVisitRecord) {
        return AjaxResult.success(supplierVisitRecordService.updateSupplierVisitRecord(supplierVisitRecord));
    }

    /**
     * 删除供应商拜访记录
     */
    @PreAuthorize("@ss.hasPermi('purchase:supplier_visit_record:remove')")
    @Log(title = "供应商拜访记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(supplierVisitRecordService.deleteSupplierVisitRecordByIds(ids));
    }
}
