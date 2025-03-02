package com.ruoyi.business.sales.controller;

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
import com.ruoyi.business.sales.domain.Customer;
import com.ruoyi.business.sales.service.ICustomerService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 销售客户Controller
 * 
 * @author hongru
 * @date 2025-03-02
 */
@Api(tags = "销售客户")
@RestController
@RequestMapping("/business/customer")
public class CustomerController extends BaseController {
    @Resource
    private ICustomerService customerService;

    @ApiOperation("查询销售客户列表")
    @PreAuthorize("@ss.hasPermi('business:customer:list')")
    @GetMapping("/list")
    public TableDataInfo list(Customer customer) {
        startPage();
        List<Customer> list = customerService.selectCustomerList(customer);
        return getDataTable(list);
    }

    @ApiOperation("导出销售客户列表")
    @PreAuthorize("@ss.hasPermi('business:customer:export')")
    @Log(title = "销售客户", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Customer customer) {
        List<Customer> list = customerService.selectCustomerList(customer);
        ExcelUtil<Customer> util = new ExcelUtil<Customer>(Customer.class);
        util.exportExcel(response, list, "销售客户数据");
    }

    @ApiOperation("获取销售客户详细信息")
    @PreAuthorize("@ss.hasPermi('business:customer:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(customerService.selectCustomerById(id));
    }

    @ApiOperation("新增销售客户")
    @PreAuthorize("@ss.hasPermi('business:customer:add')")
    @Log(title = "销售客户", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Customer customer) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        customer.setCreateBy(username);
        customer.setCreateTime(nowDate);
        customer.setUpdateBy(username);
        customer.setUpdateTime(nowDate);
        return toAjax(customerService.insertCustomer(customer));
    }

    @ApiOperation("批量新增销售客户")
    @PreAuthorize("@ss.hasPermi('business:customer:add')")
    @Log(title = "销售客户", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<Customer> customerList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(customerList).forEach(customer -> {
            customer.setCreateBy(username);
            customer.setCreateTime(nowDate);
            customer.setUpdateBy(username);
            customer.setUpdateTime(nowDate);
        });
        return toAjax(customerService.insertCustomerBatch(customerList));
    }

    @ApiOperation("修改销售客户")
    @PreAuthorize("@ss.hasPermi('business:customer:edit')")
    @Log(title = "销售客户", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Customer customer) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        customer.setUpdateBy(username);
        customer.setUpdateTime(nowDate);
        return toAjax(customerService.updateCustomer(customer));
    }

    @ApiOperation("批量修改销售客户")
    @PreAuthorize("@ss.hasPermi('business:customer:edit')")
    @Log(title = "销售客户", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<Customer> customerList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(customerList).forEach(customer -> {
            customer.setUpdateBy(username);
            customer.setUpdateTime(nowDate);
        });
        return toAjax(customerService.updateCustomerBatch(customerList));
    }

    @ApiOperation("删除销售客户")
    @PreAuthorize("@ss.hasPermi('business:customer:remove')")
    @Log(title = "销售客户", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(customerService.deleteCustomerByIds(ids));
    }
}
