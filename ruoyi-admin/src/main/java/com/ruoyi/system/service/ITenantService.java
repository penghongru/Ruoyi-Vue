package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.Tenant;

/**
 * 租户信息Service接口
 *
 * @author hongru
 * @date 2024-08-19
 */
public interface ITenantService {
    /**
     * 查询租户信息
     *
     * @param id 租户信息主键
     * @return 租户信息
     */
    Tenant selectTenantById(Long id);

    /**
     * 查询租户信息列表
     *
     * @param tenant 租户信息
     * @return 租户信息集合
     */
    List<Tenant> selectTenantList(Tenant tenant);

    /**
     * 新增租户信息
     *
     * @param tenant 租户信息
     * @return 结果
     */
    int insertTenant(Tenant tenant);

    /**
     * 批量新增租户信息
     *
     * @param tenantList 租户信息集合
     * @return 结果
     */
    int insertTenantBatch(List<Tenant> tenantList);

    /**
     * 修改租户信息
     *
     * @param tenant 租户信息
     * @return 结果
     */
    int updateTenant(Tenant tenant);

    /**
     * 批量修改租户信息
     *
     * @param tenantList 租户信息集合
     * @return 结果
     */
    int updateTenantBatch(List<Tenant> tenantList);

    /**
     * 批量删除租户信息
     *
     * @param ids 需要删除的租户信息主键集合
     * @return 结果
     */
    int deleteTenantByIds(Long[] ids);

    /**
     * 删除租户信息信息
     *
     * @param id 租户信息主键
     * @return 结果
     */
    int deleteTenantById(Long id);

    String getTenantCacheKey(String tenantName);

    Tenant selectTenantByName(String tenantName);
}
