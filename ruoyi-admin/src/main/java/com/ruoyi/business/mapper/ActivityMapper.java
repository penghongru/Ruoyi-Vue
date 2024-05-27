package com.ruoyi.business.mapper;

import java.util.List;

import com.ruoyi.business.domain.Activity;
import org.apache.ibatis.annotations.Param;

/**
 * 活动Mapper接口
 *
 * @author hongru
 * @date 2024-05-28
 */
public interface ActivityMapper {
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
     * 修改活动
     *
     * @param activity 活动
     * @return 结果
     */
    int updateActivity(Activity activity);

    /**
     * 删除活动
     *
     * @param activityId 活动主键
     * @return 结果
     */
    int deleteActivityByActivityId(Long activityId);

    /**
     * 批量删除活动
     *
     * @param activityIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteActivityByActivityIds(Long[] activityIds);

    List<Activity> selectActivityListByUserId(@Param("userId") long userId);

    int checkUserActivity(@Param("userId") long userId, @Param("activityId") long activityId);

    int joinActivity(@Param("userId") long userId, @Param("activityId") long activityId);

    int levelActivity(@Param("userId") long userId, @Param("activityId") long activityId);
}
