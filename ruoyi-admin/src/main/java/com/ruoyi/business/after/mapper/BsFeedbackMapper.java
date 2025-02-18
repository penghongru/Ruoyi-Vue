package com.ruoyi.business.after.mapper;

import java.util.List;
import com.ruoyi.business.after.domain.BsFeedback;

/**
 * 反馈评价管理Mapper接口
 * 
 * @author hongru
 * @date 2025-02-19
 */
public interface BsFeedbackMapper {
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
     * 修改反馈评价管理
     * 
     * @param bsFeedback 反馈评价管理
     * @return 结果
     */
    int updateBsFeedback(BsFeedback bsFeedback);

    /**
     * 删除反馈评价管理
     * 
     * @param id 反馈评价管理主键
     * @return 结果
     */
    int deleteBsFeedbackById(Long id);

    /**
     * 批量删除反馈评价管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsFeedbackByIds(Long[] ids);
}
