package com.ruoyi.business.service;

import java.util.List;
import com.ruoyi.business.domain.CustomerActivity;

/**
 * 报名Service接口
 * 
 * @author hongru
 * @date 2024-06-17
 */
public interface ICustomerActivityService {
    /**
     * 查询报名
     * 
     * @param relId 报名主键
     * @return 报名
     */
    CustomerActivity selectCustomerActivityByRelId(Long relId);

    /**
     * 查询报名列表
     * 
     * @param customerActivity 报名
     * @return 报名集合
     */
    List<CustomerActivity> selectCustomerActivityList(CustomerActivity customerActivity);

    /**
     * 新增报名
     * 
     * @param customerActivity 报名
     * @return 结果
     */
    int insertCustomerActivity(CustomerActivity customerActivity);

    /**
     * 批量新增报名
     *
     * @param customerActivityList 报名集合
     * @return 结果
     */
    int insertCustomerActivityBatch(List<CustomerActivity> customerActivityList);

    /**
     * 修改报名
     * 
     * @param customerActivity 报名
     * @return 结果
     */
    int updateCustomerActivity(CustomerActivity customerActivity);

    /**
     * 批量修改报名
     * 
     * @param customerActivityList 报名集合
     * @return 结果
     */
    int updateCustomerActivityBatch(List<CustomerActivity> customerActivityList);

    /**
     * 批量删除报名
     * 
     * @param relIds 需要删除的报名主键集合
     * @return 结果
     */
    int deleteCustomerActivityByRelIds(Long[] relIds);

    /**
     * 删除报名信息
     * 
     * @param relId 报名主键
     * @return 结果
     */
    int deleteCustomerActivityByRelId(Long relId);
}
