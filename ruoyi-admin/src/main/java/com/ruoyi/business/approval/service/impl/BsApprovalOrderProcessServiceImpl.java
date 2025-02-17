package com.ruoyi.business.approval.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.approval.mapper.BsApprovalOrderProcessMapper;
import com.ruoyi.business.approval.domain.BsApprovalOrderProcess;
import com.ruoyi.business.approval.service.IBsApprovalOrderProcessService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 审批单流程Service业务层处理
 *
 * @author hongru
 * @date 2025-02-18
 */
@Service
public class BsApprovalOrderProcessServiceImpl implements IBsApprovalOrderProcessService {
    @Resource
    private BsApprovalOrderProcessMapper bsApprovalOrderProcessMapper;

    /**
     * 查询审批单流程
     *
     * @param id 审批单流程主键
     * @return 审批单流程
     */
    @Override
    public BsApprovalOrderProcess selectBsApprovalOrderProcessById(Long id) {
        return bsApprovalOrderProcessMapper.selectBsApprovalOrderProcessById(id);
    }

    /**
     * 查询审批单流程列表
     *
     * @param bsApprovalOrderProcess 审批单流程
     * @return 审批单流程
     */
    @Override
    public List<BsApprovalOrderProcess> selectBsApprovalOrderProcessList(BsApprovalOrderProcess bsApprovalOrderProcess) {
        return bsApprovalOrderProcessMapper.selectBsApprovalOrderProcessList(bsApprovalOrderProcess);
    }

    /**
     * 新增审批单流程
     *
     * @param bsApprovalOrderProcess 审批单流程
     * @return 结果
     */
    @Override
    public int insertBsApprovalOrderProcess(BsApprovalOrderProcess bsApprovalOrderProcess) {
        return bsApprovalOrderProcessMapper.insertBsApprovalOrderProcess(bsApprovalOrderProcess);
    }

    @Transactional
    @Override
    public int insertBsApprovalOrderProcessBatch(List<BsApprovalOrderProcess> bsApprovalOrderProcessList) {
        return StreamUtil.of(bsApprovalOrderProcessList)
                .mapToInt(this::insertBsApprovalOrderProcess)
                .sum();
    }

    /**
     * 修改审批单流程
     *
     * @param bsApprovalOrderProcess 审批单流程
     * @return 结果
     */
    @Override
    public int updateBsApprovalOrderProcess(BsApprovalOrderProcess bsApprovalOrderProcess) {
        return bsApprovalOrderProcessMapper.updateBsApprovalOrderProcess(bsApprovalOrderProcess);
    }

    @Transactional
    @Override
    public int updateBsApprovalOrderProcessBatch(List<BsApprovalOrderProcess> bsApprovalOrderProcessList) {
        return StreamUtil.of(bsApprovalOrderProcessList)
                .mapToInt(this::updateBsApprovalOrderProcess)
                .sum();
    }

    /**
     * 批量删除审批单流程
     *
     * @param ids 需要删除的审批单流程主键
     * @return 结果
     */
    @Override
    public int deleteBsApprovalOrderProcessByIds(Long[] ids) {
        return bsApprovalOrderProcessMapper.deleteBsApprovalOrderProcessByIds(ids);
    }

    /**
     * 删除审批单流程信息
     *
     * @param id 审批单流程主键
     * @return 结果
     */
    @Override
    public int deleteBsApprovalOrderProcessById(Long id) {
        return bsApprovalOrderProcessMapper.deleteBsApprovalOrderProcessById(id);
    }
}
