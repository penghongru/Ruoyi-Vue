package com.ruoyi.business.basic.mapper;

import java.util.List;
import com.ruoyi.business.basic.domain.BsModuleApprovalConfig;
import org.apache.ibatis.annotations.Param;

/**
 * 基础数据模块审批配置Mapper接口
 * 
 * @author ruoyi
 * @date 2025-01-15
 */
public interface BsModuleApprovalConfigMapper 
{
    /**
     * 查询基础数据模块审批配置
     * 
     * @param id 基础数据模块审批配置主键
     * @return 基础数据模块审批配置
     */
    public BsModuleApprovalConfig selectBsModuleApprovalConfigById(Long id);

    /**
     * 查询基础数据模块审批配置列表
     * 
     * @param bsModuleApprovalConfig 基础数据模块审批配置
     * @return 基础数据模块审批配置集合
     */
    public List<BsModuleApprovalConfig> selectBsModuleApprovalConfigList(BsModuleApprovalConfig bsModuleApprovalConfig);

    /**
     * 新增基础数据模块审批配置
     * 
     * @param bsModuleApprovalConfig 基础数据模块审批配置
     * @return 结果
     */
    public int insertBsModuleApprovalConfig(BsModuleApprovalConfig bsModuleApprovalConfig);

    /**
     * 修改基础数据模块审批配置
     * 
     * @param bsModuleApprovalConfig 基础数据模块审批配置
     * @return 结果
     */
    public int updateBsModuleApprovalConfig(BsModuleApprovalConfig bsModuleApprovalConfig);

    /**
     * 删除基础数据模块审批配置
     * 
     * @param id 基础数据模块审批配置主键
     * @return 结果
     */
    public int deleteBsModuleApprovalConfigById(Long id);

    /**
     * 批量删除基础数据模块审批配置
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBsModuleApprovalConfigByIds(Long[] ids);

    /**
     * 根据租户和模块类型查询审批配置ID
     * 
     * @param customerId 客户ID
     * @param agentId 代理商ID
     * @param moduleType 模块类型
     * @return 审批配置ID
     */
    public Long selectApprovalIdByTenantAndModule(@Param("customerId") Long customerId, 
                                                  @Param("agentId") Long agentId, 
                                                  @Param("moduleType") String moduleType);

    /**
     * 根据租户和模块类型查询配置
     * 
     * @param customerId 客户ID
     * @param agentId 代理商ID
     * @param moduleType 模块类型
     * @return 配置信息
     */
    public BsModuleApprovalConfig selectConfigByTenantAndModule(@Param("customerId") Long customerId, 
                                                                @Param("agentId") Long agentId, 
                                                                @Param("moduleType") String moduleType);

    /**
     * 检查配置是否存在
     * 
     * @param bsModuleApprovalConfig 配置信息
     * @return 数量
     */
    public int checkConfigExists(BsModuleApprovalConfig bsModuleApprovalConfig);
}
