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
import com.ruoyi.doc.domain.CustomerAfter;
import com.ruoyi.doc.domain.wrapper.CustomerAfterWrapper;
import com.ruoyi.doc.service.ICustomerAfterService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 客户售后Controller
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-14
 */
@Api(tags = "客户售后")
@RestController
@RequestMapping("/doc/customer_after")
public class CustomerAfterController extends BaseController {
    @Resource
    private ICustomerAfterService customerAfterService;

    @ApiOperation("检查编码是否重复")
    @PreAuthorize("@ss.hasPermi('doc:customer_after:query')")
    @GetMapping("/code/check/{code}")
    public AjaxResult checkCodeUnique(@PathVariable("code") String code) {
        return AjaxResult.success(customerAfterService.checkCodeUnique(code));
    }

    @ApiOperation("查询客户售后列表")
    @PreAuthorize("@ss.hasPermi('doc:customer_after:list')")
    @GetMapping("/list")
    public TableDataInfo list(CustomerAfter customerAfter) {
        startPage();
        List<CustomerAfter> list = customerAfterService.selectCustomerAfterList(customerAfter);
        return getDataTable(list);
    }

    @ApiOperation("查询客户售后列表,含包装数据")
    @PreAuthorize("@ss.hasPermi('doc:customer_after:list')")
    @GetMapping("/list/wrapper")
    public TableDataInfo listWrapper(CustomerAfter customerAfter) {
        startPage();
        List<CustomerAfter> list = customerAfterService.selectCustomerAfterList(customerAfter);
        return getDataTableWrapper(list, customerAfterService::wrapper);
    }

    @ApiOperation("导出客户售后列表")
    @PreAuthorize("@ss.hasPermi('doc:customer_after:export')")
    @Log(title = "客户售后", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CustomerAfter customerAfter) {
        List<CustomerAfter> list = customerAfterService.selectCustomerAfterList(customerAfter);
        ExcelUtil<CustomerAfter> util = new ExcelUtil<CustomerAfter>(CustomerAfter.class);
        util.exportExcel(response, list, "客户售后数据");
    }

    @ApiOperation("获取客户售后详细信息")
    @PreAuthorize("@ss.hasPermi('doc:customer_after:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(customerAfterService.selectCustomerAfterById(id));
    }

    @ApiOperation("新增客户售后")
    @PreAuthorize("@ss.hasPermi('doc:customer_after:add')")
    @Log(title = "客户售后", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CustomerAfterWrapper customerAfter) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        customerAfter.setCreateBy(username);
        customerAfter.setCreateTime(nowDate);
        customerAfter.setUpdateBy(username);
        customerAfter.setUpdateTime(nowDate);
        return toAjax(customerAfterService.insertCustomerAfter(customerAfter));
    }

    @ApiOperation("批量新增客户售后")
    @PreAuthorize("@ss.hasPermi('doc:customer_after:add')")
    @Log(title = "客户售后", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<CustomerAfterWrapper> customerAfterList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(customerAfterList).forEach(customerAfter -> {
            customerAfter.setCreateBy(username);
            customerAfter.setCreateTime(nowDate);
            customerAfter.setUpdateBy(username);
            customerAfter.setUpdateTime(nowDate);
        });
        return toAjax(customerAfterService.insertCustomerAfterBatch(customerAfterList));
    }

    @ApiOperation("修改客户售后")
    @PreAuthorize("@ss.hasPermi('doc:customer_after:edit')")
    @Log(title = "客户售后", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CustomerAfterWrapper customerAfter) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        customerAfter.setUpdateBy(username);
        customerAfter.setUpdateTime(nowDate);
        return toAjax(customerAfterService.updateCustomerAfter(customerAfter));
    }

    @ApiOperation("修改客户售后,不包含子表")
    @PreAuthorize("@ss.hasPermi('doc:customer_after:edit')")
    @Log(title = "客户售后", businessType = BusinessType.UPDATE)
    @PutMapping("/origin")
    public AjaxResult editOrigin(@RequestBody CustomerAfterWrapper customerAfter) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        customerAfter.setUpdateBy(username);
        customerAfter.setUpdateTime(nowDate);
        return toAjax(customerAfterService.updateCustomerAfterOrigin(customerAfter));
    }

    @ApiOperation("批量修改客户售后")
    @PreAuthorize("@ss.hasPermi('doc:customer_after:edit')")
    @Log(title = "客户售后", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<CustomerAfterWrapper> customerAfterList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(customerAfterList).forEach(customerAfter -> {
            customerAfter.setUpdateBy(username);
            customerAfter.setUpdateTime(nowDate);
        });
        return toAjax(customerAfterService.updateCustomerAfterBatch(customerAfterList));
    }

    @ApiOperation("删除客户售后 - (逻辑删除)")
    @PreAuthorize("@ss.hasPermi('doc:customer_after:remove')")
    @Log(title = "客户售后 - (逻辑删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(customerAfterService.deleteCustomerAfterByIds(ids));
    }

    @ApiOperation("删除客户售后 - (物理删除)")
    @PreAuthorize("@ss.hasPermi('doc:customer_after:remove')")
    @Log(title = "客户售后 - (物理删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/real/{ids}")
    public AjaxResult removeReal(@PathVariable Long[] ids) {
        return toAjax(customerAfterService.deleteCustomerAfterByIdsReal(ids));
    }
}
