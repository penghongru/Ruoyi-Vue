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
import com.ruoyi.business.doc.domain.CustomerFollow;
import com.ruoyi.business.doc.service.ICustomerFollowService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 客户跟进Controller
 *
 * @author hongru
 * @date 2024-09-08
 */
@Api(tags = "客户跟进")
@RestController
@RequestMapping("/doc/customer_follow")
public class CustomerFollowController extends BaseController {
    @Resource
    private ICustomerFollowService customerFollowService;

    @ApiOperation("查询客户跟进列表")
    @PreAuthorize("@ss.hasPermi('doc:customer_follow:list')")
    @GetMapping("/list")
    public TableDataInfo list(CustomerFollow customerFollow) {
        startPage();
        List<CustomerFollow> list = customerFollowService.selectCustomerFollowList(customerFollow);
        return getDataTable(list);
    }

    @ApiOperation("导出客户跟进列表")
    @PreAuthorize("@ss.hasPermi('doc:customer_follow:export')")
    @Log(title = "客户跟进", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CustomerFollow customerFollow) {
        List<CustomerFollow> list = customerFollowService.selectCustomerFollowList(customerFollow);
        ExcelUtil<CustomerFollow> util = new ExcelUtil<CustomerFollow>(CustomerFollow.class);
        util.exportExcel(response, list, "客户跟进数据");
    }

    @ApiOperation("获取客户跟进详细信息")
    @PreAuthorize("@ss.hasPermi('doc:customer_follow:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(customerFollowService.selectCustomerFollowById(id));
    }

    @ApiOperation("新增客户跟进")
    @PreAuthorize("@ss.hasPermi('doc:customer_follow:add')")
    @Log(title = "客户跟进", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CustomerFollow customerFollow) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        customerFollow.setCreateBy(username);
        customerFollow.setCreateTime(nowDate);
        customerFollow.setUpdateBy(username);
        customerFollow.setUpdateTime(nowDate);
        return toAjax(customerFollowService.insertCustomerFollow(customerFollow));
    }

    @ApiOperation("批量新增客户跟进")
    @PreAuthorize("@ss.hasPermi('doc:customer_follow:add')")
    @Log(title = "客户跟进", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<CustomerFollow> customerFollowList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(customerFollowList).forEach(customerFollow -> {
            customerFollow.setCreateBy(username);
            customerFollow.setCreateTime(nowDate);
            customerFollow.setUpdateBy(username);
            customerFollow.setUpdateTime(nowDate);
        });
        return toAjax(customerFollowService.insertCustomerFollowBatch(customerFollowList));
    }

    @ApiOperation("修改客户跟进")
    @PreAuthorize("@ss.hasPermi('doc:customer_follow:edit')")
    @Log(title = "客户跟进", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CustomerFollow customerFollow) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        customerFollow.setUpdateBy(username);
        customerFollow.setUpdateTime(nowDate);
        return toAjax(customerFollowService.updateCustomerFollow(customerFollow));
    }

    @ApiOperation("批量修改客户跟进")
    @PreAuthorize("@ss.hasPermi('doc:customer_follow:edit')")
    @Log(title = "客户跟进", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<CustomerFollow> customerFollowList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(customerFollowList).forEach(customerFollow -> {
            customerFollow.setUpdateBy(username);
            customerFollow.setUpdateTime(nowDate);
        });
        return toAjax(customerFollowService.updateCustomerFollowBatch(customerFollowList));
    }

    @ApiOperation("删除客户跟进")
    @PreAuthorize("@ss.hasPermi('doc:customer_follow:remove')")
    @Log(title = "客户跟进", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(customerFollowService.deleteCustomerFollowByIds(ids));
    }
}
