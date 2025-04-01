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
import com.ruoyi.doc.domain.Customer;
import com.ruoyi.doc.domain.wrapper.CustomerWrapper;
import com.ruoyi.doc.service.ICustomerService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 客户管理Controller
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-14
 */
@Api(tags = "客户管理")
@RestController
@RequestMapping("/doc/customer")
public class CustomerController extends BaseController {
    @Resource
    private ICustomerService customerService;

    @ApiOperation("检查编码是否重复")
    @PreAuthorize("@ss.hasPermi('doc:customer:query')")
    @GetMapping("/code/check/{code}")
    public AjaxResult checkCodeUnique(@PathVariable("code") String code) {
        return AjaxResult.success(customerService.checkCodeUnique(code));
    }

    @ApiOperation("查询客户管理列表")
    @PreAuthorize("@ss.hasPermi('doc:customer:list')")
    @GetMapping("/list")
    public TableDataInfo list(Customer customer) {
        startPage();
        List<Customer> list = customerService.selectCustomerList(customer);
        return getDataTable(list);
    }

    @ApiOperation("查询客户管理列表,含包装数据")
    @PreAuthorize("@ss.hasPermi('doc:customer:list')")
    @GetMapping("/list/wrapper")
    public TableDataInfo listWrapper(Customer customer) {
        startPage();
        List<Customer> list = customerService.selectCustomerList(customer);
        return getDataTableWrapper(list, customerService::wrapper);
    }

    @ApiOperation("导出客户管理列表")
    @PreAuthorize("@ss.hasPermi('doc:customer:export')")
    @Log(title = "客户管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Customer customer) {
        List<Customer> list = customerService.selectCustomerList(customer);
        ExcelUtil<Customer> util = new ExcelUtil<Customer>(Customer.class);
        util.exportExcel(response, list, "客户管理数据");
    }

    @ApiOperation("获取客户管理详细信息")
    @PreAuthorize("@ss.hasPermi('doc:customer:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(customerService.selectCustomerById(id));
    }

    @ApiOperation("新增客户管理")
    @PreAuthorize("@ss.hasPermi('doc:customer:add')")
    @Log(title = "客户管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CustomerWrapper customer) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        customer.setCreateBy(username);
        customer.setCreateTime(nowDate);
        customer.setUpdateBy(username);
        customer.setUpdateTime(nowDate);
        return toAjax(customerService.insertCustomer(customer));
    }

    @ApiOperation("批量新增客户管理")
    @PreAuthorize("@ss.hasPermi('doc:customer:add')")
    @Log(title = "客户管理", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<CustomerWrapper> customerList) {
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

    @ApiOperation("修改客户管理")
    @PreAuthorize("@ss.hasPermi('doc:customer:edit')")
    @Log(title = "客户管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CustomerWrapper customer) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        customer.setUpdateBy(username);
        customer.setUpdateTime(nowDate);
        return toAjax(customerService.updateCustomer(customer));
    }

    @ApiOperation("修改客户管理,不包含子表")
    @PreAuthorize("@ss.hasPermi('doc:customer:edit')")
    @Log(title = "客户管理", businessType = BusinessType.UPDATE)
    @PutMapping("/origin")
    public AjaxResult editOrigin(@RequestBody CustomerWrapper customer) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        customer.setUpdateBy(username);
        customer.setUpdateTime(nowDate);
        return toAjax(customerService.updateCustomerOrigin(customer));
    }

    @ApiOperation("批量修改客户管理")
    @PreAuthorize("@ss.hasPermi('doc:customer:edit')")
    @Log(title = "客户管理", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<CustomerWrapper> customerList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(customerList).forEach(customer -> {
            customer.setUpdateBy(username);
            customer.setUpdateTime(nowDate);
        });
        return toAjax(customerService.updateCustomerBatch(customerList));
    }

    @ApiOperation("删除客户管理 - (逻辑删除)")
    @PreAuthorize("@ss.hasPermi('doc:customer:remove')")
    @Log(title = "客户管理 - (逻辑删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(customerService.deleteCustomerByIds(ids));
    }

    @ApiOperation("删除客户管理 - (物理删除)")
    @PreAuthorize("@ss.hasPermi('doc:customer:remove')")
    @Log(title = "客户管理 - (物理删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/real/{ids}")
    public AjaxResult removeReal(@PathVariable Long[] ids) {
        return toAjax(customerService.deleteCustomerByIdsReal(ids));
    }
}
