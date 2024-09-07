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
import com.ruoyi.business.doc.domain.CustomerRefund;
import com.ruoyi.business.doc.service.ICustomerRefundService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 客户回访Controller
 *
 * @author hongru
 * @date 2024-09-08
 */
@Api(tags = "客户回访")
@RestController
@RequestMapping("/doc/customer_refund")
public class CustomerRefundController extends BaseController {
    @Resource
    private ICustomerRefundService customerRefundService;

    @ApiOperation("查询客户回访列表")
    @PreAuthorize("@ss.hasPermi('doc:customer_refund:list')")
    @GetMapping("/list")
    public TableDataInfo list(CustomerRefund customerRefund) {
        startPage();
        List<CustomerRefund> list = customerRefundService.selectCustomerRefundList(customerRefund);
        return getDataTable(list);
    }

    @ApiOperation("导出客户回访列表")
    @PreAuthorize("@ss.hasPermi('doc:customer_refund:export')")
    @Log(title = "客户回访", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CustomerRefund customerRefund) {
        List<CustomerRefund> list = customerRefundService.selectCustomerRefundList(customerRefund);
        ExcelUtil<CustomerRefund> util = new ExcelUtil<CustomerRefund>(CustomerRefund.class);
        util.exportExcel(response, list, "客户回访数据");
    }

    @ApiOperation("获取客户回访详细信息")
    @PreAuthorize("@ss.hasPermi('doc:customer_refund:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(customerRefundService.selectCustomerRefundById(id));
    }

    @ApiOperation("新增客户回访")
    @PreAuthorize("@ss.hasPermi('doc:customer_refund:add')")
    @Log(title = "客户回访", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CustomerRefund customerRefund) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        customerRefund.setCreateBy(username);
        customerRefund.setCreateTime(nowDate);
        customerRefund.setUpdateBy(username);
        customerRefund.setUpdateTime(nowDate);
        return toAjax(customerRefundService.insertCustomerRefund(customerRefund));
    }

    @ApiOperation("批量新增客户回访")
    @PreAuthorize("@ss.hasPermi('doc:customer_refund:add')")
    @Log(title = "客户回访", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<CustomerRefund> customerRefundList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(customerRefundList).forEach(customerRefund -> {
            customerRefund.setCreateBy(username);
            customerRefund.setCreateTime(nowDate);
            customerRefund.setUpdateBy(username);
            customerRefund.setUpdateTime(nowDate);
        });
        return toAjax(customerRefundService.insertCustomerRefundBatch(customerRefundList));
    }

    @ApiOperation("修改客户回访")
    @PreAuthorize("@ss.hasPermi('doc:customer_refund:edit')")
    @Log(title = "客户回访", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CustomerRefund customerRefund) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        customerRefund.setUpdateBy(username);
        customerRefund.setUpdateTime(nowDate);
        return toAjax(customerRefundService.updateCustomerRefund(customerRefund));
    }

    @ApiOperation("批量修改客户回访")
    @PreAuthorize("@ss.hasPermi('doc:customer_refund:edit')")
    @Log(title = "客户回访", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<CustomerRefund> customerRefundList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(customerRefundList).forEach(customerRefund -> {
            customerRefund.setUpdateBy(username);
            customerRefund.setUpdateTime(nowDate);
        });
        return toAjax(customerRefundService.updateCustomerRefundBatch(customerRefundList));
    }

    @ApiOperation("删除客户回访")
    @PreAuthorize("@ss.hasPermi('doc:customer_refund:remove')")
    @Log(title = "客户回访", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(customerRefundService.deleteCustomerRefundByIds(ids));
    }
}
