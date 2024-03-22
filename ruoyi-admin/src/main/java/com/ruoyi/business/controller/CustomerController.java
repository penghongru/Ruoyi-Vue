package com.ruoyi.business.controller;

import com.ruoyi.business.domain.Customer;
import com.ruoyi.business.domain.CustomerImport;
import com.ruoyi.business.service.ICustomerService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 客户Controller
 * 
 * @author hongru
 * @date 2024-01-04
 */
@RestController
@RequestMapping("/business/customer")
public class CustomerController extends BaseController {
    @Resource
    private ICustomerService customerService;

    /**
     * 查询客户列表
     */
    @PreAuthorize("@ss.hasPermi('business:customer:list')")
    @GetMapping("/list")
    public TableDataInfo list(Customer customer) {
        startPage();
        List<Customer> list = customerService.selectCustomerList(customer);
        return getDataTable(list);
    }

    /**
     * 导出客户列表
     */
    @PreAuthorize("@ss.hasPermi('business:customer:export')")
    @Log(title = "客户", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Customer customer) {
        List<Customer> list = customerService.selectCustomerList(customer);
        ExcelUtil<Customer> util = new ExcelUtil<Customer>(Customer.class);
        util.exportExcel(response, list, "客户数据");
    }

    @PostMapping("/importCustomer")
    public AjaxResult importData(@RequestBody CustomerImport customerImport) throws Exception
    {
        ExcelUtil<Customer> util = new ExcelUtil<>(Customer.class);
        String uploadPath = RuoYiConfig.getUploadPath();
        List<Customer> customers = Optional.ofNullable(customerImport)
                .map(CustomerImport::getFileList)
                .map(fileList -> fileList.split(","))
                .map(Stream::of)
                .orElse(Stream.empty())
                .map(fileResource ->
                        new File(uploadPath + fileResource.replace("/profile/upload", "")))
                .map(file -> {
                    try {
                        return util.importExcel(new FileInputStream(file));
                    } catch (FileNotFoundException e) {
                        return new ArrayList<Customer>();
                    }
                })
                .flatMap(Collection::stream)
                .filter(Objects::nonNull)
                .map(customerService::insertCustomer)
                .collect(Collectors.toList());
        return AjaxResult.success();
    }

    /**
     * 获取客户详细信息
     */
    @PreAuthorize("@ss.hasPermi('business:customer:query')")
    @GetMapping(value = "/{customerId}")
    public AjaxResult getInfo(@PathVariable("customerId") Long customerId) {
        return success(customerService.selectCustomerByCustomerId(customerId));
    }

    /**
     * 新增客户
     */
    @PreAuthorize("@ss.hasPermi('business:customer:add')")
    @Log(title = "客户", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Customer customer) {
        return AjaxResult.success(customerService.insertCustomer(customer));
    }

    /**
     * 修改客户
     */
    @PreAuthorize("@ss.hasPermi('business:customer:edit')")
    @Log(title = "客户", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Customer customer) {
        return AjaxResult.success(customerService.updateCustomer(customer));
    }

    /**
     * 删除客户
     */
    @PreAuthorize("@ss.hasPermi('business:customer:remove')")
    @Log(title = "客户", businessType = BusinessType.DELETE)
	@DeleteMapping("/{customerIds}")
    public AjaxResult remove(@PathVariable Long[] customerIds) {
        return toAjax(customerService.deleteCustomerByCustomerIds(customerIds));
    }
}
