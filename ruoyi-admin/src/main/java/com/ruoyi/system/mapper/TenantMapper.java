package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.Tenant;

/**
 * 租户管理Mapper接口
 * 
 * @author hongru
 * @date 2024-08-19
 */
public interface TenantMapper {
    /**
     * 查询租户管理
     * 
     * @param id 租户管理主键
     * @return 租户管理
     */
    Tenant selectTenantById(Long id);

    /**
     * 查询租户管理列表
     * 
     * @param tenant 租户管理
     * @return 租户管理集合
     */
    List<Tenant> selectTenantList(Tenant tenant);

    /**
     * 新增租户管理
     * 
     * @param tenant 租户管理
     * @return 结果
     */
    int insertTenant(Tenant tenant);

    /**
     * 修改租户管理
     * 
     * @param tenant 租户管理
     * @return 结果
     */
    int updateTenant(Tenant tenant);

    /**
     * 删除租户管理
     * 
     * @param id 租户管理主键
     * @return 结果
     */
    int deleteTenantById(Long id);

    /**
     * 批量删除租户管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteTenantByIds(Long[] ids);
}
