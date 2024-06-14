package com.ruoyi.business.controller;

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
import com.ruoyi.business.domain.CustomerActivity;
import com.ruoyi.business.service.ICustomerActivityService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 报名Controller
 * 
 * @author hongru
 * @date 2024-06-14
 */
@Api(tags = "报名")
@RestController
@RequestMapping("/business/sign")
public class CustomerActivityController extends BaseController {
    @Resource
    private ICustomerActivityService customerActivityService;

    @ApiOperation("查询报名列表")
    @PreAuthorize("@ss.hasPermi('business:sign:list')")
    @GetMapping("/list")
    public TableDataInfo list(CustomerActivity customerActivity) {
        startPage();
        List<CustomerActivity> list = customerActivityService.selectCustomerActivityList(customerActivity);
        return getDataTable(list);
    }

    @ApiOperation("导出报名列表")
    @PreAuthorize("@ss.hasPermi('business:sign:export')")
    @Log(title = "报名", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CustomerActivity customerActivity) {
        List<CustomerActivity> list = customerActivityService.selectCustomerActivityList(customerActivity);
        ExcelUtil<CustomerActivity> util = new ExcelUtil<CustomerActivity>(CustomerActivity.class);
        util.exportExcel(response, list, "报名数据");
    }

    @ApiOperation("获取报名详细信息")
    @PreAuthorize("@ss.hasPermi('business:sign:query')")
    @GetMapping(value = "/{activityId}")
    public AjaxResult getInfo(@PathVariable("activityId") Long activityId) {
        return success(customerActivityService.selectCustomerActivityByActivityId(activityId));
    }

    @ApiOperation("新增报名")
    @PreAuthorize("@ss.hasPermi('business:sign:add')")
    @Log(title = "报名", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CustomerActivity customerActivity) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        customerActivity.setCreateBy(username);
        customerActivity.setCreateTime(nowDate);
        customerActivity.setUpdateBy(username);
        customerActivity.setUpdateTime(nowDate);
        return toAjax(customerActivityService.insertCustomerActivity(customerActivity));
    }

    @ApiOperation("批量新增报名")
    @PreAuthorize("@ss.hasPermi('business:sign:add')")
    @Log(title = "报名", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<CustomerActivity> customerActivityList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(customerActivityList).forEach(customerActivity -> {
            customerActivity.setCreateBy(username);
            customerActivity.setCreateTime(nowDate);
            customerActivity.setUpdateBy(username);
            customerActivity.setUpdateTime(nowDate);
        });
        return toAjax(customerActivityService.insertCustomerActivityBatch(customerActivityList));
    }

    @ApiOperation("修改报名")
    @PreAuthorize("@ss.hasPermi('business:sign:edit')")
    @Log(title = "报名", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CustomerActivity customerActivity) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        customerActivity.setUpdateBy(username);
        customerActivity.setUpdateTime(nowDate);
        return toAjax(customerActivityService.updateCustomerActivity(customerActivity));
    }

    @ApiOperation("批量修改报名")
    @PreAuthorize("@ss.hasPermi('business:sign:edit')")
    @Log(title = "报名", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<CustomerActivity> customerActivityList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(customerActivityList).forEach(customerActivity -> {
            customerActivity.setUpdateBy(username);
            customerActivity.setUpdateTime(nowDate);
        });
        return toAjax(customerActivityService.updateCustomerActivityBatch(customerActivityList));
    }

    @ApiOperation("删除报名")
    @PreAuthorize("@ss.hasPermi('business:sign:remove')")
    @Log(title = "报名", businessType = BusinessType.DELETE)
    @DeleteMapping("/{activityIds}")
    public AjaxResult remove(@PathVariable Long[] activityIds) {
        return toAjax(customerActivityService.deleteCustomerActivityByActivityIds(activityIds));
    }
}
