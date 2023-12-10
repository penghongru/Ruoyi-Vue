package com.ruoyi.sell.controller;

import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.sell.domain.CustomerWrapper;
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
import com.ruoyi.sell.domain.Customer;
import com.ruoyi.sell.service.ICustomerService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 销售客户Controller
 * 
 * @author hongru
 * @date 2023-12-10
 */
@RestController
@RequestMapping("/sell/customer")
public class CustomerController extends BaseController {
    @Resource
    private ICustomerService customerService;

    /**
     * 查询销售客户列表
     */
    @PreAuthorize("@ss.hasPermi('sell:customer:list')")
    @GetMapping("/list")
    public TableDataInfo list(Customer customer) {
        startPage();
        List<Customer> list = customerService.selectCustomerList(customer);
        return getDataTableWrapper(list,v-> customerService.wrapper(v));
    }

    /**
     * 导出销售客户列表
     */
    @PreAuthorize("@ss.hasPermi('sell:customer:export')")
    @Log(title = "销售客户", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Customer customer) {
        List<Customer> list = customerService.selectCustomerList(customer);
        ExcelUtil<Customer> util = new ExcelUtil<Customer>(Customer.class);
        util.exportExcel(response, list, "销售客户数据");
    }

    /**
     * 获取销售客户详细信息
     */
    @PreAuthorize("@ss.hasPermi('sell:customer:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(customerService.wrapper(customerService.selectCustomerById(id)));
    }

    /**
     * 新增销售客户
     */
    @PreAuthorize("@ss.hasPermi('sell:customer:add')")
    @Log(title = "销售客户", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CustomerWrapper customer) {
        return AjaxResult.success(customerService.insertCustomer(customer));
    }

    /**
     * 修改销售客户
     */
    @PreAuthorize("@ss.hasPermi('sell:customer:edit')")
    @Log(title = "销售客户", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CustomerWrapper customer) {
        return AjaxResult.success(customerService.updateCustomer(customer));
    }

    /**
     * 删除销售客户
     */
    @PreAuthorize("@ss.hasPermi('sell:customer:remove')")
    @Log(title = "销售客户", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(customerService.deleteCustomerByIds(ids));
    }
}
