package com.ruoyi.business.after.service;

import java.util.List;
import com.ruoyi.business.after.domain.BsFeedback;

/**
 * 反馈评价管理Service接口
 * 
 * @author hongru
 * @date 2025-02-19
 */
public interface IBsFeedbackService {
    /**
     * 查询反馈评价管理
     * 
     * @param id 反馈评价管理主键
     * @return 反馈评价管理
     */
    BsFeedback selectBsFeedbackById(Long id);

    /**
     * 查询反馈评价管理列表
     * 
     * @param bsFeedback 反馈评价管理
     * @return 反馈评价管理集合
     */
    List<BsFeedback> selectBsFeedbackList(BsFeedback bsFeedback);

    /**
     * 新增反馈评价管理
     * 
     * @param bsFeedback 反馈评价管理
     * @return 结果
     */
    int insertBsFeedback(BsFeedback bsFeedback);

    /**
     * 批量新增反馈评价管理
     *
     * @param bsFeedbackList 反馈评价管理集合
     * @return 结果
     */
    int insertBsFeedbackBatch(List<BsFeedback> bsFeedbackList);

    /**
     * 修改反馈评价管理
     * 
     * @param bsFeedback 反馈评价管理
     * @return 结果
     */
    int updateBsFeedback(BsFeedback bsFeedback);

    /**
     * 批量修改反馈评价管理
     * 
     * @param bsFeedbackList 反馈评价管理集合
     * @return 结果
     */
    int updateBsFeedbackBatch(List<BsFeedback> bsFeedbackList);

    /**
     * 批量删除反馈评价管理
     * 
     * @param ids 需要删除的反馈评价管理主键集合
     * @return 结果
     */
    int deleteBsFeedbackByIds(Long[] ids);

    /**
     * 删除反馈评价管理信息
     * 
     * @param id 反馈评价管理主键
     * @return 结果
     */
    int deleteBsFeedbackById(Long id);
}
