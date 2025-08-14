package com.ruoyi.business.approval.mapper;

import java.util.List;
import com.ruoyi.business.approval.domain.BsApproval;
import com.ruoyi.business.approval.domain.BsApprovalStep;

/**
 * 审批配置Mapper接口
 * 
 * @author hongru
 * @date 2025-02-18
 */
public interface BsApprovalMapper {
    /**
     * 查询审批配置
     * 
     * @param id 审批配置主键
     * @return 审批配置
     */
    BsApproval selectBsApprovalById(Long id);

    /**
     * 查询审批配置列表
     * 
     * @param bsApproval 审批配置
     * @return 审批配置集合
     */
    List<BsApproval> selectBsApprovalList(BsApproval bsApproval);

    /**
     * 新增审批配置
     * 
     * @param bsApproval 审批配置
     * @return 结果
     */
    int insertBsApproval(BsApproval bsApproval);

    /**
     * 修改审批配置
     * 
     * @param bsApproval 审批配置
     * @return 结果
     */
    int updateBsApproval(BsApproval bsApproval);

    /**
     * 删除审批配置
     * 
     * @param id 审批配置主键
     * @return 结果
     */
    int deleteBsApprovalById(Long id);

    /**
     * 批量删除审批配置
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsApprovalByIds(Long[] ids);

    /**
     * 批量删除审批配置步骤
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsApprovalStepByApprovalIds(Long[] ids);
    
    /**
     * 批量新增审批配置步骤
     * 
     * @param bsApprovalStepList 审批配置步骤列表
     * @return 结果
     */
    int batchBsApprovalStep(List<BsApprovalStep> bsApprovalStepList);
    

    /**
     * 通过审批配置主键删除审批配置步骤信息
     *
     * @param id 审批配置ID
     * @return 结果
     */
    int deleteBsApprovalStepByApprovalId(Long id);

    /**
     * 根据前缀查询最大编号
     *
     * @param prefix 编号前缀
     * @return 最大编号
     */
    String selectMaxCodeByPrefix(String prefix);

    /**
     * 获取审批配置的步骤数量
     *
     * @param approvalId 审批配置ID
     * @return 步骤数量
     */
    int selectStepCountByApprovalId(Long approvalId);
}
