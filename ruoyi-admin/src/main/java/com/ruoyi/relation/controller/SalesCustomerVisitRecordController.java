package com.ruoyi.relation.controller;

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
import com.ruoyi.relation.domain.SalesCustomerVisitRecord;
import com.ruoyi.relation.service.ISalesCustomerVisitRecordService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 销售客户拜访记录Controller
 * 
 * @author hongru
 * @date 2023-12-01
 */
@RestController
@RequestMapping("/relation/sales_customer_record")
public class SalesCustomerVisitRecordController extends BaseController {
    @Resource
    private ISalesCustomerVisitRecordService salesCustomerVisitRecordService;

    /**
     * 查询销售客户拜访记录列表
     */
    @PreAuthorize("@ss.hasPermi('relation:sales_customer_record:list')")
    @GetMapping("/list")
    public TableDataInfo list(SalesCustomerVisitRecord salesCustomerVisitRecord) {
        startPage();
        List<SalesCustomerVisitRecord> list = salesCustomerVisitRecordService.selectSalesCustomerVisitRecordList(salesCustomerVisitRecord);
        return getDataTable(list);
    }

    /**
     * 导出销售客户拜访记录列表
     */
    @PreAuthorize("@ss.hasPermi('relation:sales_customer_record:export')")
    @Log(title = "销售客户拜访记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SalesCustomerVisitRecord salesCustomerVisitRecord) {
        List<SalesCustomerVisitRecord> list = salesCustomerVisitRecordService.selectSalesCustomerVisitRecordList(salesCustomerVisitRecord);
        ExcelUtil<SalesCustomerVisitRecord> util = new ExcelUtil<SalesCustomerVisitRecord>(SalesCustomerVisitRecord.class);
        util.exportExcel(response, list, "销售客户拜访记录数据");
    }

    /**
     * 获取销售客户拜访记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('relation:sales_customer_record:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(salesCustomerVisitRecordService.selectSalesCustomerVisitRecordById(id));
    }

    /**
     * 新增销售客户拜访记录
     */
    @PreAuthorize("@ss.hasPermi('relation:sales_customer_record:add')")
    @Log(title = "销售客户拜访记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SalesCustomerVisitRecord salesCustomerVisitRecord) {
        return toAjax(salesCustomerVisitRecordService.insertSalesCustomerVisitRecord(salesCustomerVisitRecord));
    }

    /**
     * 修改销售客户拜访记录
     */
    @PreAuthorize("@ss.hasPermi('relation:sales_customer_record:edit')")
    @Log(title = "销售客户拜访记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SalesCustomerVisitRecord salesCustomerVisitRecord) {
        return toAjax(salesCustomerVisitRecordService.updateSalesCustomerVisitRecord(salesCustomerVisitRecord));
    }

    /**
     * 删除销售客户拜访记录
     */
    @PreAuthorize("@ss.hasPermi('relation:sales_customer_record:remove')")
    @Log(title = "销售客户拜访记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(salesCustomerVisitRecordService.deleteSalesCustomerVisitRecordByIds(ids));
    }
}
