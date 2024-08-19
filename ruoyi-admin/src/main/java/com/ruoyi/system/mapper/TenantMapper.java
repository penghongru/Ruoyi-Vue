package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.Tenant;
import org.apache.ibatis.annotations.Param;

/**
 * 租户信息Mapper接口
 *
 * @author hongru
 * @date 2024-08-19
 */
public interface TenantMapper {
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
     * 修改租户信息
     *
     * @param tenant 租户信息
     * @return 结果
     */
    int updateTenant(Tenant tenant);

    /**
     * 删除租户信息
     *
     * @param id 租户信息主键
     * @return 结果
     */
    int deleteTenantById(Long id);

    /**
     * 批量删除租户信息
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteTenantByIds(Long[] ids);

    Tenant selectTenantByName(@Param("name") String name);
}
