package com.ruoyi.business.service.impl;

import java.util.List;

import com.ruoyi.business.mapper.ActivityMapper;
import com.ruoyi.common.exception.ServiceException;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.mapper.CustomerActivityMapper;
import com.ruoyi.business.domain.CustomerActivity;
import com.ruoyi.business.service.ICustomerActivityService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 报名Service业务层处理
 * 
 * @author hongru
 * @date 2024-06-14
 */
@Service
public class CustomerActivityServiceImpl implements ICustomerActivityService {
    @Resource
    private CustomerActivityMapper customerActivityMapper;
    @Resource
    private ActivityMapper activityMapper;

    /**
     * 查询报名
     * 
     * @param activityId 报名主键
     * @return 报名
     */
    @Override
    public CustomerActivity selectCustomerActivityByActivityId(Long activityId) {
        return customerActivityMapper.selectCustomerActivityByActivityId(activityId);
    }

    /**
     * 查询报名列表
     * 
     * @param customerActivity 报名
     * @return 报名
     */
    @Override
    public List<CustomerActivity> selectCustomerActivityList(CustomerActivity customerActivity) {
        return customerActivityMapper.selectCustomerActivityList(customerActivity);
    }

    /**
     * 新增报名
     * 
     * @param customerActivity 报名
     * @return 结果
     */
    @Override
    public int insertCustomerActivity(CustomerActivity customerActivity) {
        if (activityMapper.checkUserActivity(customerActivity.getUserId(), customerActivity.getActivityId()) > 0) {
            throw new ServiceException("用户已参加当前活动");
        }
        return customerActivityMapper.insertCustomerActivity(customerActivity);
    }

    @Transactional
    @Override
    public int insertCustomerActivityBatch(List<CustomerActivity> customerActivityList) {
        return StreamUtil.of(customerActivityList)
                .mapToInt(this::insertCustomerActivity)
                .sum();
    }

    /**
     * 修改报名
     * 
     * @param customerActivity 报名
     * @return 结果
     */
    @Override
    public int updateCustomerActivity(CustomerActivity customerActivity) {
        return customerActivityMapper.updateCustomerActivity(customerActivity);
    }

    @Transactional
    @Override
    public int updateCustomerActivityBatch(List<CustomerActivity> customerActivityList) {
        return StreamUtil.of(customerActivityList)
                .mapToInt(this::updateCustomerActivity)
                .sum();
    }

    /**
     * 批量删除报名
     * 
     * @param activityIds 需要删除的报名主键
     * @return 结果
     */
    @Override
    public int deleteCustomerActivityByActivityIds(Long[] activityIds) {
        return customerActivityMapper.deleteCustomerActivityByActivityIds(activityIds);
    }

    /**
     * 删除报名信息
     * 
     * @param activityId 报名主键
     * @return 结果
     */
    @Override
    public int deleteCustomerActivityByActivityId(Long activityId) {
        return customerActivityMapper.deleteCustomerActivityByActivityId(activityId);
    }
}
