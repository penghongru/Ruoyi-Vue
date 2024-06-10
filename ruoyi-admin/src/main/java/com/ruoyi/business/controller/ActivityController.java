package com.ruoyi.business.controller;

import java.util.Date;
import java.util.List;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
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
import com.ruoyi.business.domain.Activity;
import com.ruoyi.business.service.IActivityService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 活动Controller
 *
 * @author hongru
 * @date 2024-05-28
 */
@Api(tags = "活动")
@RestController
@RequestMapping("/business/activity")
public class ActivityController extends BaseController {
    @Resource
    private IActivityService activityService;

    @ApiOperation("查询活动参与的用户")
    @GetMapping("/join/customer/{activityId}")
    public AjaxResult joinCustomer(@PathVariable("activityId") String activityId) {
        return AjaxResult.success(activityService.joinCustomerList(Long.parseLong(activityId)));
    }


    @ApiOperation("用户参加活动")
    @PostMapping("/join/{activityId}/{userId}")
    public AjaxResult joinActivity(@PathVariable("userId") String userId, @PathVariable("activityId") String activityId) {
        return AjaxResult.success(activityService.joinActivity(Long.parseLong(userId), Long.parseLong(activityId)));
    }

    @ApiOperation("用户参加活动")
    @PostMapping("/level/{activityId}/{userId}")
    public AjaxResult levelActivity(@PathVariable("userId") String userId, @PathVariable("activityId") String activityId) {
        return AjaxResult.success(activityService.levelActivity(Long.parseLong(userId), Long.parseLong(activityId)));
    }



    @ApiOperation("查询用户参与的活动列表")
    @GetMapping("/owner/list/{userId}")
    public TableDataInfo ownerList(@PathVariable("userId") String userId) {
        startPage();
        List<Activity> list = activityService.selectActivityListByUserId(Long.parseLong(userId));
        return getDataTable(list);
    }


    @ApiOperation("查询活动列表")
    @GetMapping("/list")
    public TableDataInfo list(Activity activity) {
        startPage();
        List<Activity> list = activityService.selectActivityList(activity);
        return getDataTable(list);
    }

    @ApiOperation("导出活动列表")
    @PreAuthorize("@ss.hasPermi('business:activity:export')")
    @Log(title = "活动", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Activity activity) {
        List<Activity> list = activityService.selectActivityList(activity);
        ExcelUtil<Activity> util = new ExcelUtil<Activity>(Activity.class);
        util.exportExcel(response, list, "活动数据");
    }

    @ApiOperation("获取活动详细信息")
    @GetMapping(value = "/{activityId}")
    public AjaxResult getInfo(@PathVariable("activityId") Long activityId) {
        return success(activityService.selectActivityByActivityId(activityId));
    }

    @ApiOperation("新增活动")
    @PreAuthorize("@ss.hasPermi('business:activity:add')")
    @Log(title = "活动", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Activity activity) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        activity.setCreateBy(username);
        activity.setCreateTime(nowDate);
        activity.setUpdateBy(username);
        activity.setUpdateTime(nowDate);
        return toAjax(activityService.insertActivity(activity));
    }

    @ApiOperation("批量新增活动")
    @PreAuthorize("@ss.hasPermi('business:activity:add')")
    @Log(title = "活动", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<Activity> activityList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(activityList).forEach(activity -> {
            activity.setCreateBy(username);
            activity.setCreateTime(nowDate);
            activity.setUpdateBy(username);
            activity.setUpdateTime(nowDate);
        });
        return toAjax(activityService.insertActivityBatch(activityList));
    }

    @ApiOperation("修改活动")
    @PreAuthorize("@ss.hasPermi('business:activity:edit')")
    @Log(title = "活动", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Activity activity) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        activity.setUpdateBy(username);
        activity.setUpdateTime(nowDate);
        return toAjax(activityService.updateActivity(activity));
    }

    @ApiOperation("批量修改活动")
    @PreAuthorize("@ss.hasPermi('business:activity:edit')")
    @Log(title = "活动", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<Activity> activityList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(activityList).forEach(activity -> {
            activity.setUpdateBy(username);
            activity.setUpdateTime(nowDate);
        });
        return toAjax(activityService.updateActivityBatch(activityList));
    }

    @ApiOperation("删除活动")
    @PreAuthorize("@ss.hasPermi('business:activity:remove')")
    @Log(title = "活动", businessType = BusinessType.DELETE)
    @DeleteMapping("/{activityIds}")
    public AjaxResult remove(@PathVariable Long[] activityIds) {
        return toAjax(activityService.deleteActivityByActivityIds(activityIds));
    }
}
