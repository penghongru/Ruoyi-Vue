package com.ruoyi.system.service.impl;

import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.system.domain.Tenant;
import com.ruoyi.system.mapper.TenantMapper;
import com.ruoyi.system.service.ITenantService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.List;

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
    @Resource
    private RedisCache redisCache;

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
        int rows = tenantMapper.insertTenant(tenant);
        cacheTenant(tenant);
        return rows;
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
        cacheTenant(tenant);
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
        Arrays.stream(ids).forEach(this::removeCacheTenant);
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
        removeCacheTenant(id);
        return tenantMapper.deleteTenantById(id);
    }

    private void cacheTenant(Tenant tenant) {
        redisCache.setCacheObject(getTenantCacheKey(tenant.getTenantName()), tenant);
    }

    private void removeCacheTenant(Long id) {
        Tenant tenant = tenantMapper.selectTenantById(id);
        redisCache.deleteObject(getTenantCacheKey(tenant.getTenantName()));
    }

    @Override
    public String getTenantCacheKey(String tenantName) {
        return String.format("tenant:%s", tenantName);
    }

    @Override
    public Tenant selectTenantByName(String tenantName) {
        return tenantMapper.selectTenantByName(tenantName);
    }

}
