package com.ruoyi.business.after.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.after.mapper.BsFeedbackMapper;
import com.ruoyi.business.after.domain.BsFeedback;
import com.ruoyi.business.after.service.IBsFeedbackService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 反馈评价管理Service业务层处理
 *
 * @author hongru
 * @date 2025-02-19
 */
@Service
public class BsFeedbackServiceImpl implements IBsFeedbackService {
    @Resource
    private BsFeedbackMapper bsFeedbackMapper;

    /**
     * 查询反馈评价管理
     *
     * @param id 反馈评价管理主键
     * @return 反馈评价管理
     */
    @Override
    public BsFeedback selectBsFeedbackById(Long id) {
        return bsFeedbackMapper.selectBsFeedbackById(id);
    }

    /**
     * 查询反馈评价管理列表
     *
     * @param bsFeedback 反馈评价管理
     * @return 反馈评价管理
     */
    @Override
    public List<BsFeedback> selectBsFeedbackList(BsFeedback bsFeedback) {
        return bsFeedbackMapper.selectBsFeedbackList(bsFeedback);
    }

    /**
     * 新增反馈评价管理
     *
     * @param bsFeedback 反馈评价管理
     * @return 结果
     */
    @Override
    public int insertBsFeedback(BsFeedback bsFeedback) {
        return bsFeedbackMapper.insertBsFeedback(bsFeedback);
    }

    @Transactional
    @Override
    public int insertBsFeedbackBatch(List<BsFeedback> bsFeedbackList) {
        return StreamUtil.of(bsFeedbackList)
                .mapToInt(this::insertBsFeedback)
                .sum();
    }

    /**
     * 修改反馈评价管理
     *
     * @param bsFeedback 反馈评价管理
     * @return 结果
     */
    @Override
    public int updateBsFeedback(BsFeedback bsFeedback) {
        return bsFeedbackMapper.updateBsFeedback(bsFeedback);
    }

    @Transactional
    @Override
    public int updateBsFeedbackBatch(List<BsFeedback> bsFeedbackList) {
        return StreamUtil.of(bsFeedbackList)
                .mapToInt(this::updateBsFeedback)
                .sum();
    }

    /**
     * 批量删除反馈评价管理
     *
     * @param ids 需要删除的反馈评价管理主键
     * @return 结果
     */
    @Override
    public int deleteBsFeedbackByIds(Long[] ids) {
        return bsFeedbackMapper.deleteBsFeedbackByIds(ids);
    }

    /**
     * 删除反馈评价管理信息
     *
     * @param id 反馈评价管理主键
     * @return 结果
     */
    @Override
    public int deleteBsFeedbackById(Long id) {
        return bsFeedbackMapper.deleteBsFeedbackById(id);
    }
}
