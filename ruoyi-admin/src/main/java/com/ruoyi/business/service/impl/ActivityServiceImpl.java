package com.ruoyi.business.service.impl;

import java.util.List;

import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.system.mapper.SysUserMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.mapper.ActivityMapper;
import com.ruoyi.business.domain.Activity;
import com.ruoyi.business.service.IActivityService;

import org.springframework.transaction.annotation.Transactional;

/**
 * 活动Service业务层处理
 *
 * @author hongru
 * @date 2024-05-28
 */
@Service
public class ActivityServiceImpl implements IActivityService {
    @Resource
    private ActivityMapper activityMapper;

    @Resource
    private SysUserMapper sysUserMapper;

    /**
     * 查询活动
     *
     * @param activityId 活动主键
     * @return 活动
     */
    @Override
    public Activity selectActivityByActivityId(Long activityId) {
        return activityMapper.selectActivityByActivityId(activityId);
    }

    /**
     * 查询活动列表
     *
     * @param activity 活动
     * @return 活动
     */
    @Override
    public List<Activity> selectActivityList(Activity activity) {
        return activityMapper.selectActivityList(activity);
    }

    /**
     * 新增活动
     *
     * @param activity 活动
     * @return 结果
     */
    @Override
    public int insertActivity(Activity activity) {
        return activityMapper.insertActivity(activity);
    }

    @Transactional
    @Override
    public int insertActivityBatch(List<Activity> activityList) {
        return StreamUtil.of(activityList)
                .mapToInt(this::insertActivity)
                .sum();
    }

    /**
     * 修改活动
     *
     * @param activity 活动
     * @return 结果
     */
    @Override
    public int updateActivity(Activity activity) {
        return activityMapper.updateActivity(activity);
    }

    @Transactional
    @Override
    public int updateActivityBatch(List<Activity> activityList) {
        return StreamUtil.of(activityList)
                .mapToInt(this::updateActivity)
                .sum();
    }

    /**
     * 批量删除活动
     *
     * @param activityIds 需要删除的活动主键
     * @return 结果
     */
    @Override
    public int deleteActivityByActivityIds(Long[] activityIds) {
        return activityMapper.deleteActivityByActivityIds(activityIds);
    }

    /**
     * 删除活动信息
     *
     * @param activityId 活动主键
     * @return 结果
     */
    @Override
    public int deleteActivityByActivityId(Long activityId) {
        return activityMapper.deleteActivityByActivityId(activityId);
    }

    @Override
    public List<Activity> selectActivityListByUserId(long userId) {
        return activityMapper.selectActivityListByUserId(userId);
    }

    @Override
    public int joinActivity(long userId, long activityId) {
        if (activityMapper.checkUserActivity(userId, activityId) > 0) {
            throw new ServiceException("用户已参加当前活动");
        }
        return activityMapper.joinActivity(userId, activityId);
    }

    @Override
    public int levelActivity(long userId, long activityId) {
        return activityMapper.levelActivity(userId, activityId);
    }

    @Override
    public List<SysUser> joinCustomerList(Long activityId) {
        return sysUserMapper.selectUserByActivityId(activityId);
    }
}
