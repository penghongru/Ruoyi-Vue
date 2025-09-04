package com.ruoyi.business.basic.service;

import java.util.List;
import com.ruoyi.business.basic.domain.BsTenantApproval;
import com.ruoyi.common.core.domain.entity.SysUser;

/**
 * 租户审批配置Service接口
 * 
 * @author hongru
 * @date 2025-01-14
 */
public interface IBsTenantApprovalService {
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
     * 批量删除租户审批配置
     * 
     * @param ids 需要删除的租户审批配置主键集合
     * @return 结果
     */
    int deleteBsTenantApprovalByIds(Long[] ids);

    /**
     * 删除租户审批配置信息
     * 
     * @param id 租户审批配置主键
     * @return 结果
     */
    int deleteBsTenantApprovalById(Long id);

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
     * @return JSON字符串
     */
    String exportBsTenantApprovalToJson(Long[] ids);

    /**
     * 批量导入租户审批配置（JSON格式）
     *
     * @param jsonData JSON字符串
     * @param customerId 客户ID
     * @param customerName 客户名称
     * @param agentId 代理商ID
     * @param agentName 代理商名称
     * @return 结果
     */
    int importBsTenantApprovalFromJson(String jsonData, Long customerId, String customerName, Long agentId, String agentName);

    /**
     * 生成租户审批配置编号
     *
     * @return 编号
     */
    String generateCode();

    /**
     * 获取租户用户列表
     *
     * @return 用户列表
     */
    List<SysUser> getTenantUserList();
}
