package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.system.mapper.TenantMapper;
import com.ruoyi.system.domain.Tenant;
import com.ruoyi.system.service.ITenantService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 租户管理Service业务层处理
 *
 * @author hongru
 * @date 2024-08-19
 */
@Service
public class TenantServiceImpl implements ITenantService {
    @Resource
    private TenantMapper tenantMapper;

    /**
     * 查询租户管理
     *
     * @param id 租户管理主键
     * @return 租户管理
     */
    @Override
    public Tenant selectTenantById(Long id) {
        return tenantMapper.selectTenantById(id);
    }

    /**
     * 查询租户管理列表
     *
     * @param tenant 租户管理
     * @return 租户管理
     */
    @Override
    public List<Tenant> selectTenantList(Tenant tenant) {
        return tenantMapper.selectTenantList(tenant);
    }

    /**
     * 新增租户管理
     *
     * @param tenant 租户管理
     * @return 结果
     */
    @Override
    public int insertTenant(Tenant tenant) {
        return tenantMapper.insertTenant(tenant);
    }

    @Transactional
    @Override
    public int insertTenantBatch(List<Tenant> tenantList) {
        return StreamUtil.of(tenantList)
                .mapToInt(this::insertTenant)
                .sum();
    }

    /**
     * 修改租户管理
     *
     * @param tenant 租户管理
     * @return 结果
     */
    @Override
    public int updateTenant(Tenant tenant) {
        return tenantMapper.updateTenant(tenant);
    }

    @Transactional
    @Override
    public int updateTenantBatch(List<Tenant> tenantList) {
        return StreamUtil.of(tenantList)
                .mapToInt(this::updateTenant)
                .sum();
    }

    /**
     * 批量删除租户管理
     *
     * @param ids 需要删除的租户管理主键
     * @return 结果
     */
    @Override
    public int deleteTenantByIds(Long[] ids) {
        return tenantMapper.deleteTenantByIds(ids);
    }

    /**
     * 删除租户管理信息
     *
     * @param id 租户管理主键
     * @return 结果
     */
    @Override
    public int deleteTenantById(Long id) {
        return tenantMapper.deleteTenantById(id);
    }
}
