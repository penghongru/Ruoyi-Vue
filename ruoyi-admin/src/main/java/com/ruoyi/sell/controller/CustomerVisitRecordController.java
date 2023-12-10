package com.ruoyi.sell.controller;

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
import com.ruoyi.sell.domain.CustomerVisitRecord;
import com.ruoyi.sell.service.ICustomerVisitRecordService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 销售客户拜访记录Controller
 *
 * @author hongru
 * @date 2023-12-10
 */
@RestController
@RequestMapping("/sell/customer_visit_record")
public class CustomerVisitRecordController extends BaseController {
    @Resource
    private ICustomerVisitRecordService customerVisitRecordService;

    /**
     * 查询销售客户拜访记录列表
     */
    @PreAuthorize("@ss.hasPermi('sell:customer_visit_record:list')")
    @GetMapping("/list")
    public TableDataInfo list(CustomerVisitRecord customerVisitRecord) {
        startPage();
        List<CustomerVisitRecord> list = customerVisitRecordService.selectCustomerVisitRecordList(customerVisitRecord);
        return getDataTableWrapper(list, v -> customerVisitRecordService.wrapper(v));
    }

    /**
     * 导出销售客户拜访记录列表
     */
    @PreAuthorize("@ss.hasPermi('sell:customer_visit_record:export')")
    @Log(title = "销售客户拜访记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CustomerVisitRecord customerVisitRecord) {
        List<CustomerVisitRecord> list = customerVisitRecordService.selectCustomerVisitRecordList(customerVisitRecord);
        ExcelUtil<CustomerVisitRecord> util = new ExcelUtil<CustomerVisitRecord>(CustomerVisitRecord.class);
        util.exportExcel(response, list, "销售客户拜访记录数据");
    }

    /**
     * 获取销售客户拜访记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('sell:customer_visit_record:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(customerVisitRecordService.wrapper(customerVisitRecordService.selectCustomerVisitRecordById(id)));
    }

    /**
     * 新增销售客户拜访记录
     */
    @PreAuthorize("@ss.hasPermi('sell:customer_visit_record:add')")
    @Log(title = "销售客户拜访记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CustomerVisitRecord customerVisitRecord) {
        return AjaxResult.success(customerVisitRecordService.insertCustomerVisitRecord(customerVisitRecord));
    }

    /**
     * 修改销售客户拜访记录
     */
    @PreAuthorize("@ss.hasPermi('sell:customer_visit_record:edit')")
    @Log(title = "销售客户拜访记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CustomerVisitRecord customerVisitRecord) {
        return AjaxResult.success(customerVisitRecordService.updateCustomerVisitRecord(customerVisitRecord));
    }

    /**
     * 删除销售客户拜访记录
     */
    @PreAuthorize("@ss.hasPermi('sell:customer_visit_record:remove')")
    @Log(title = "销售客户拜访记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(customerVisitRecordService.deleteCustomerVisitRecordByIds(ids));
    }
}
