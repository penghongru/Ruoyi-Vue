package com.ruoyi.business.approval.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import java.util.ArrayList;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.business.approval.domain.BsApprovalStep;
import com.ruoyi.business.approval.mapper.BsApprovalMapper;
import com.ruoyi.business.approval.domain.BsApproval;
import com.ruoyi.business.approval.service.IBsApprovalService;

import javax.annotation.Resource;

/**
 * 审批配置Service业务层处理
 *
 * @author hongru
 * @date 2025-02-18
 */
@Service
public class BsApprovalServiceImpl implements IBsApprovalService {
    @Resource
    private BsApprovalMapper bsApprovalMapper;

    /**
     * 查询审批配置
     *
     * @param id 审批配置主键
     * @return 审批配置
     */
    @Override
    public BsApproval selectBsApprovalById(Long id) {
        return bsApprovalMapper.selectBsApprovalById(id);
    }

    /**
     * 查询审批配置列表
     *
     * @param bsApproval 审批配置
     * @return 审批配置
     */
    @Override
    public List<BsApproval> selectBsApprovalList(BsApproval bsApproval) {
        return bsApprovalMapper.selectBsApprovalList(bsApproval);
    }

    /**
     * 新增审批配置
     *
     * @param bsApproval 审批配置
     * @return 结果
     */
    @Transactional
    @Override
    public int insertBsApproval(BsApproval bsApproval) {
        int rows = bsApprovalMapper.insertBsApproval(bsApproval);
        insertBsApprovalStep(bsApproval);
        return rows;
    }

    @Transactional
    @Override
    public int insertBsApprovalBatch(List<BsApproval> bsApprovalList) {
        return StreamUtil.of(bsApprovalList)
                .mapToInt(this::insertBsApproval)
                .sum();
    }

    /**
     * 修改审批配置
     *
     * @param bsApproval 审批配置
     * @return 结果
     */
    @Transactional
    @Override
    public int updateBsApproval(BsApproval bsApproval) {
        bsApprovalMapper.deleteBsApprovalStepByApprovalId(bsApproval.getId());
        insertBsApprovalStep(bsApproval);
        return bsApprovalMapper.updateBsApproval(bsApproval);
    }

    @Transactional
    @Override
    public int updateBsApprovalBatch(List<BsApproval> bsApprovalList) {
        return StreamUtil.of(bsApprovalList)
                .mapToInt(this::updateBsApproval)
                .sum();
    }

    /**
     * 批量删除审批配置
     *
     * @param ids 需要删除的审批配置主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteBsApprovalByIds(Long[] ids) {
        bsApprovalMapper.deleteBsApprovalStepByApprovalIds(ids);
        return bsApprovalMapper.deleteBsApprovalByIds(ids);
    }

    /**
     * 删除审批配置信息
     *
     * @param id 审批配置主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteBsApprovalById(Long id) {
        bsApprovalMapper.deleteBsApprovalStepByApprovalId(id);
        return bsApprovalMapper.deleteBsApprovalById(id);
    }

    /**
     * 新增审批配置步骤信息
     *
     * @param bsApproval 审批配置对象
     */
    public void insertBsApprovalStep(BsApproval bsApproval) {
        List<BsApprovalStep> bsApprovalStepList = bsApproval.getBsApprovalStepList();
        Long id = bsApproval.getId();
        if (StringUtils.isNotNull(bsApprovalStepList)) {
            List<BsApprovalStep> list = new ArrayList<BsApprovalStep>();
            for (BsApprovalStep bsApprovalStep : bsApprovalStepList) {
                bsApprovalStep.setApprovalId(id);
                bsApprovalStep.setCreateBy(bsApproval.getCreateBy());
                bsApprovalStep.setCreateTime(bsApproval.getCreateTime());
                bsApprovalStep.setUpdateBy(bsApproval.getUpdateBy());
                bsApprovalStep.setUpdateTime(bsApproval.getUpdateTime());
                list.add(bsApprovalStep);
            }
            if (!list.isEmpty()) {
                bsApprovalMapper.batchBsApprovalStep(list);
            }
        }
    }
}
