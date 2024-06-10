package com.ruoyi.business.service;

import java.util.List;

import com.ruoyi.business.domain.Activity;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysUser;

/**
 * 活动Service接口
 *
 * @author hongru
 * @date 2024-05-28
 */
public interface IActivityService {
    /**
     * 查询活动
     *
     * @param activityId 活动主键
     * @return 活动
     */
    Activity selectActivityByActivityId(Long activityId);

    /**
     * 查询活动列表
     *
     * @param activity 活动
     * @return 活动集合
     */
    List<Activity> selectActivityList(Activity activity);

    /**
     * 新增活动
     *
     * @param activity 活动
     * @return 结果
     */
    int insertActivity(Activity activity);

    /**
     * 批量新增活动
     *
     * @param activityList 活动集合
     * @return 结果
     */
    int insertActivityBatch(List<Activity> activityList);

    /**
     * 修改活动
     *
     * @param activity 活动
     * @return 结果
     */
    int updateActivity(Activity activity);

    /**
     * 批量修改活动
     *
     * @param activityList 活动集合
     * @return 结果
     */
    int updateActivityBatch(List<Activity> activityList);

    /**
     * 批量删除活动
     *
     * @param activityIds 需要删除的活动主键集合
     * @return 结果
     */
    int deleteActivityByActivityIds(Long[] activityIds);

    /**
     * 删除活动信息
     *
     * @param activityId 活动主键
     * @return 结果
     */
    int deleteActivityByActivityId(Long activityId);

    List<Activity> selectActivityListByUserId(long userId);

    int joinActivity(long userId, long activityId);

    int levelActivity(long userId, long activityId);

    List<SysUser> joinCustomerList(Long activityId);
}
