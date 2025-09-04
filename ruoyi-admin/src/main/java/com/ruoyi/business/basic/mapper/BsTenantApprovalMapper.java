package com.ruoyi.business.basic.mapper;

import java.util.List;
import com.ruoyi.business.basic.domain.BsTenantApproval;
import com.ruoyi.business.basic.domain.BsTenantApprovalStep;

/**
 * 租户审批配置Mapper接口
 * 
 * @author hongru
 * @date 2025-01-14
 */
public interface BsTenantApprovalMapper {
    /**
     * 查询租户审批配置
     * 
     * @param id 租户审批配置主键
     * @return 租户审批配置
     */
    BsTenantApproval selectBsTenantApprovalById(Long id);

    /**
     * 查询租户审批配置列表
     * 
     * @param bsTenantApproval 租户审批配置
     * @return 租户审批配置集合
     */
    List<BsTenantApproval> selectBsTenantApprovalList(BsTenantApproval bsTenantApproval);

    /**
     * 新增租户审批配置
     * 
     * @param bsTenantApproval 租户审批配置
     * @return 结果
     */
    int insertBsTenantApproval(BsTenantApproval bsTenantApproval);

    /**
     * 修改租户审批配置
     * 
     * @param bsTenantApproval 租户审批配置
     * @return 结果
     */
    int updateBsTenantApproval(BsTenantApproval bsTenantApproval);

    /**
     * 删除租户审批配置
     * 
     * @param id 租户审批配置主键
     * @return 结果
     */
    int deleteBsTenantApprovalById(Long id);

    /**
     * 批量删除租户审批配置
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsTenantApprovalByIds(Long[] ids);

    /**
     * 批量删除租户审批配置步骤
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsTenantApprovalStepByApprovalIds(Long[] ids);
    
    /**
     * 批量新增租户审批配置步骤
     * 
     * @param bsTenantApprovalStepList 租户审批配置步骤列表
     * @return 结果
     */
    int batchBsTenantApprovalStep(List<BsTenantApprovalStep> bsTenantApprovalStepList);
    
    /**
     * 通过租户审批配置主键删除租户审批配置步骤信息
     *
     * @param id 租户审批配置ID
     * @return 结果
     */
    int deleteBsTenantApprovalStepByApprovalId(Long id);

    /**
     * 根据前缀查询最大编号
     *
     * @param prefix 编号前缀
     * @return 最大编号
     */
    String selectMaxCodeByPrefix(String prefix);

    /**
     * 获取租户审批配置的步骤数量
     *
     * @param approvalId 租户审批配置ID
     * @return 步骤数量
     */
    int selectStepCountByApprovalId(Long approvalId);

    /**
     * 更新租户审批配置状态
     *
     * @param id 租户审批配置ID
     * @param status 状态
     * @return 结果
     */
    int updateBsTenantApprovalStatus(Long id, String status);

    /**
     * 根据租户信息查询审批配置列表
     *
     * @param customerId 客户ID
     * @param agentId 代理商ID
     * @return 租户审批配置集合
     */
    List<BsTenantApproval> selectBsTenantApprovalByTenant(Long customerId, Long agentId);

    /**
     * 批量导出租户审批配置（JSON格式）
     *
     * @param ids 需要导出的数据主键集合
     * @return 租户审批配置集合（包含步骤信息）
     */
    List<BsTenantApproval> selectBsTenantApprovalForExport(Long[] ids);
}
