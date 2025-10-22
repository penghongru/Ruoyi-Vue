package com.ruoyi.business.basic.service.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import com.ruoyi.business.basic.domain.BsAgent;
import com.ruoyi.business.basic.domain.BsEndCustomer;
import com.ruoyi.business.basic.mapper.BsAgentMapper;
import com.ruoyi.business.basic.mapper.BsEndCustomerMapper;
import com.ruoyi.business.basic.service.IRoleCascadeService;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.system.mapper.SysRoleMapper;
import com.ruoyi.system.mapper.SysUserRoleMapper;
import com.ruoyi.system.service.ISysMenuService;
import com.ruoyi.system.service.ISysRoleService;

/**
 * 角色权限级联更新服务实现
 *
 * @author ruoyi
 */
@Service
public class RoleCascadeServiceImpl implements IRoleCascadeService
{
    private static final Logger log = LoggerFactory.getLogger(RoleCascadeServiceImpl.class);

    /**
     * 角色权限缓存，提高查询性能
     */
    private final Map<Long, Set<Long>> rolePermissionCache = new ConcurrentHashMap<>();

    /**
     * 角色层级关系缓存
     */
    private final Map<Long, List<SysRole>> subordinateRoleCache = new ConcurrentHashMap<>();

    @Autowired
    private SysRoleMapper roleMapper;

    @Autowired
    private ISysRoleService roleService;

    @Autowired
    private ISysMenuService menuService;

    @Autowired
    private BsEndCustomerMapper endCustomerMapper;

    @Autowired
    private BsAgentMapper agentMapper;

    @Autowired
    private SysUserRoleMapper userRoleMapper;

    /**
     * 权限级联更新：当管理员角色权限被移除时，自动检查并移除下级角色的相应权限
     * 
     * @param adminRoleId 管理员角色ID
     * @param oldMenuIds 原有的菜单权限ID数组
     * @param newMenuIds 新的菜单权限ID数组
     */
    @Override
    @Transactional
    public void cascadeUpdatePermissions(Long adminRoleId, Long[] oldMenuIds, Long[] newMenuIds)
    {
        log.info("开始执行权限级联更新，管理员角色ID: {}", adminRoleId);
        
        // 获取被移除的权限
        Set<Long> removedMenuIds = getRemovedMenuIds(oldMenuIds, newMenuIds);
        
        if (!removedMenuIds.isEmpty())
        {
            log.info("检测到被移除的菜单权限: {}", removedMenuIds);
            cascadeRemoveMenuPermissions(adminRoleId, removedMenuIds);
        }
        
        // 验证并修复权限继承关系
        validateAndFixPermissionInheritance(adminRoleId);
        
        log.info("权限级联更新完成，管理员角色ID: {}", adminRoleId);
    }

    /**
     * 权限级联移除：移除下级角色中指定的菜单权限
     * 
     * @param adminRoleId 管理员角色ID
     * @param removedMenuIds 被移除的菜单ID列表
     */
    @Override
    @Transactional
    public void cascadeRemoveMenuPermissions(Long adminRoleId, Set<Long> removedMenuIds)
    {
        if (CollectionUtils.isEmpty(removedMenuIds))
        {
            return;
        }

        // 获取管理员角色管理的所有下级角色（使用缓存）
        List<SysRole> subordinateRoles = getSubordinateRolesWithCache(adminRoleId);
        
        if (subordinateRoles.isEmpty())
        {
            log.info("管理员角色 {} 没有下级角色，无需级联更新", adminRoleId);
            return;
        }

        List<RolePermissionUpdate> updates = new ArrayList<>();
        
        for (SysRole role : subordinateRoles)
        {
            // 获取角色当前的菜单权限
            List<Long> currentMenuIds = menuService.selectMenuListByRoleId(role.getRoleId());
            
            if (currentMenuIds.isEmpty())
            {
                continue;
            }

            // 检查是否需要移除权限
            Set<Long> currentMenuSet = new HashSet<>(currentMenuIds);
            Set<Long> intersection = new HashSet<>(currentMenuSet);
            intersection.retainAll(removedMenuIds);
            
            if (!intersection.isEmpty())
            {
                // 移除被删除的权限
                currentMenuSet.removeAll(removedMenuIds);
                
                Long[] newMenuIds = currentMenuSet.toArray(new Long[0]);
                updates.add(new RolePermissionUpdate(
                    role.getRoleId(), 
                    newMenuIds, 
                    "级联移除权限，管理员角色: " + adminRoleId
                ));
                
                log.info("角色 {} ({}) 将移除权限: {}", 
                    role.getRoleId(), role.getRoleName(), intersection);
            }
        }

        // 批量更新角色权限
        if (!updates.isEmpty())
        {
            batchUpdateRolePermissions(updates);
            log.info("成功级联更新 {} 个角色的权限", updates.size());
        }
    }

    /**
     * 权限级联移除：移除下级角色中指定的权限
     * 
     * @param adminRoleId 管理员角色ID
     * @param removedPermissions 被移除的权限列表
     */
    @Override
    @Transactional
    public void cascadeRemovePermissions(Long adminRoleId, Set<String> removedPermissions)
    {
        if (CollectionUtils.isEmpty(removedPermissions))
        {
            return;
        }

        // 将权限字符串转换为菜单ID
        Set<Long> removedMenuIds = convertPermissionsToMenuIds(removedPermissions);
        
        if (!removedMenuIds.isEmpty())
        {
            cascadeRemoveMenuPermissions(adminRoleId, removedMenuIds);
        }
    }

    /**
     * 获取角色管理的所有下级角色
     *
     * 注意：只有管理员角色的权限删除才会同步到当前租户下的所有角色，
     * 其他角色的权限变更只影响自己。
     *
     * @param adminRoleId 管理员角色ID
     * @return 下级角色列表
     */
    @Override
    public List<SysRole> getSubordinateRoles(Long adminRoleId)
    {
        SysRole adminRole = roleMapper.selectRoleById(adminRoleId);
        if (adminRole == null)
        {
            return new ArrayList<>();
        }

        SysRole searchRole = new SysRole();
        Long tenantAdminUserId = null;

        // 根据管理员角色类型查找下级角色
        if (adminRole.isCustomerRole())
        {
            searchRole.setCustomerId(adminRole.getCustomerId());
            // 获取终端客户的管理员用户ID
            BsEndCustomer customer = endCustomerMapper.selectBsEndCustomerById(adminRole.getCustomerId());
            if (customer != null)
            {
                tenantAdminUserId = customer.getUserId();
            }
        }
        else if (adminRole.isAgentRole())
        {
            searchRole.setAgentId(adminRole.getAgentId());
            // 获取代理商的管理员用户ID
            BsAgent agent = agentMapper.selectBsAgentById(adminRole.getAgentId());
            if (agent != null)
            {
                tenantAdminUserId = agent.getUserId();
            }
        }
        else
        {
            // 系统角色不进行级联更新
            return new ArrayList<>();
        }

        // 检查当前修改的角色是否是管理员角色
        // 只有管理员角色的权限删除才会同步到其他角色
        boolean isAdminRole = false;
        if (tenantAdminUserId != null)
        {
            Set<Long> adminUserRoleIds = userRoleMapper.selectRoleIdsByUserId(tenantAdminUserId);
            isAdminRole = adminUserRoleIds.contains(adminRoleId);
        }

        // 如果不是管理员角色，不进行级联更新
        if (!isAdminRole)
        {
            log.info("角色ID={} 不是管理员角色，不进行权限级联更新", adminRoleId);
            return new ArrayList<>();
        }

        List<SysRole> allRoles = roleMapper.selectRoleList(searchRole);

        // 获取管理员用户的所有角色ID
        Set<Long> adminUserRoleIds = new HashSet<>();
        if (tenantAdminUserId != null)
        {
            adminUserRoleIds = userRoleMapper.selectRoleIdsByUserId(tenantAdminUserId);
        }

        final Set<Long> finalAdminUserRoleIds = adminUserRoleIds;

        // 排除管理员角色自身和管理员用户的所有角色
        return allRoles.stream()
            .filter(role -> !role.getRoleId().equals(adminRoleId))
            .filter(role -> !finalAdminUserRoleIds.contains(role.getRoleId()))
            .collect(Collectors.toList());
    }

    /**
     * 验证角色权限是否在管理员权限范围内
     * 
     * @param adminRoleId 管理员角色ID
     * @param targetMenuIds 目标菜单权限ID数组
     * @return 验证结果
     */
    @Override
    public boolean validatePermissionScope(Long adminRoleId, Long[] targetMenuIds)
    {
        if (targetMenuIds == null || targetMenuIds.length == 0)
        {
            return true;
        }

        // 获取管理员角色的权限
        List<Long> adminMenuIds = menuService.selectMenuListByRoleId(adminRoleId);
        Set<Long> adminMenuSet = new HashSet<>(adminMenuIds);
        
        // 检查目标权限是否都在管理员权限范围内
        for (Long menuId : targetMenuIds)
        {
            if (!adminMenuSet.contains(menuId))
            {
                return false;
            }
        }
        
        return true;
    }

    /**
     * 获取两个权限集合的差集（被移除的权限）
     * 
     * @param oldMenuIds 原有权限
     * @param newMenuIds 新权限
     * @return 被移除的菜单ID集合
     */
    @Override
    public Set<Long> getRemovedMenuIds(Long[] oldMenuIds, Long[] newMenuIds)
    {
        Set<Long> oldSet = oldMenuIds != null ? 
            new HashSet<>(Arrays.asList(oldMenuIds)) : new HashSet<>();
        Set<Long> newSet = newMenuIds != null ? 
            new HashSet<>(Arrays.asList(newMenuIds)) : new HashSet<>();
        
        Set<Long> removed = new HashSet<>(oldSet);
        removed.removeAll(newSet);
        
        return removed;
    }

    /**
     * 获取两个权限集合的差集（新增的权限）
     * 
     * @param oldMenuIds 原有权限
     * @param newMenuIds 新权限
     * @return 新增的菜单ID集合
     */
    @Override
    public Set<Long> getAddedMenuIds(Long[] oldMenuIds, Long[] newMenuIds)
    {
        Set<Long> oldSet = oldMenuIds != null ? 
            new HashSet<>(Arrays.asList(oldMenuIds)) : new HashSet<>();
        Set<Long> newSet = newMenuIds != null ? 
            new HashSet<>(Arrays.asList(newMenuIds)) : new HashSet<>();
        
        Set<Long> added = new HashSet<>(newSet);
        added.removeAll(oldSet);
        
        return added;
    }

    /**
     * 检查并修复权限继承关系
     * 确保下级角色的权限始终是上级角色权限的子集
     * 
     * @param adminRoleId 管理员角色ID
     */
    @Override
    @Transactional
    public void validateAndFixPermissionInheritance(Long adminRoleId)
    {
        List<SysRole> subordinateRoles = getSubordinateRoles(adminRoleId);
        
        if (subordinateRoles.isEmpty())
        {
            return;
        }

        // 获取管理员角色的权限
        List<Long> adminMenuIds = menuService.selectMenuListByRoleId(adminRoleId);
        Set<Long> adminMenuSet = new HashSet<>(adminMenuIds);
        
        List<RolePermissionUpdate> updates = new ArrayList<>();
        
        for (SysRole role : subordinateRoles)
        {
            List<Long> roleMenuIds = menuService.selectMenuListByRoleId(role.getRoleId());
            Set<Long> roleMenuSet = new HashSet<>(roleMenuIds);
            
            // 检查是否有超出管理员权限范围的权限
            Set<Long> exceededPermissions = new HashSet<>(roleMenuSet);
            exceededPermissions.removeAll(adminMenuSet);
            
            if (!exceededPermissions.isEmpty())
            {
                // 移除超出范围的权限
                roleMenuSet.removeAll(exceededPermissions);
                
                Long[] newMenuIds = roleMenuSet.toArray(new Long[0]);
                updates.add(new RolePermissionUpdate(
                    role.getRoleId(), 
                    newMenuIds, 
                    "修复权限继承关系，移除超出范围的权限"
                ));
                
                log.warn("角色 {} ({}) 存在超出管理员权限范围的权限: {}", 
                    role.getRoleId(), role.getRoleName(), exceededPermissions);
            }
        }
        
        // 批量更新角色权限
        if (!updates.isEmpty())
        {
            batchUpdateRolePermissions(updates);
            log.info("修复了 {} 个角色的权限继承关系", updates.size());
        }
    }

    /**
     * 批量更新角色权限（优化性能）
     *
     * @param rolePermissionUpdates 角色权限更新列表
     */
    @Override
    @Transactional
    public void batchUpdateRolePermissions(List<RolePermissionUpdate> rolePermissionUpdates)
    {
        if (rolePermissionUpdates.isEmpty())
        {
            return;
        }

        // 分批处理，避免一次性处理过多数据
        int batchSize = 50;
        List<List<RolePermissionUpdate>> batches = partitionList(rolePermissionUpdates, batchSize);

        for (List<RolePermissionUpdate> batch : batches)
        {
            processBatch(batch);
        }
    }

    /**
     * 处理单个批次的角色权限更新
     *
     * @param batch 批次数据
     */
    private void processBatch(List<RolePermissionUpdate> batch)
    {
        for (RolePermissionUpdate update : batch)
        {
            try
            {
                SysRole role = new SysRole();
                role.setRoleId(update.getRoleId());
                role.setMenuIds(update.getMenuIds());
                role.setUpdateBy(SecurityUtils.getUsername());

                roleService.updateRole(role);

                // 清除相关缓存
                clearRoleCache(update.getRoleId());

                log.debug("成功更新角色权限: 角色ID={}, 原因={}",
                    update.getRoleId(), update.getUpdateReason());
            }
            catch (Exception e)
            {
                log.error("更新角色权限失败: 角色ID={}, 原因={}",
                    update.getRoleId(), update.getUpdateReason(), e);
            }
        }
    }

    /**
     * 将列表分割成指定大小的批次
     *
     * @param list 原始列表
     * @param batchSize 批次大小
     * @return 分批后的列表
     */
    private <T> List<List<T>> partitionList(List<T> list, int batchSize)
    {
        List<List<T>> partitions = new ArrayList<>();

        for (int i = 0; i < list.size(); i += batchSize)
        {
            int end = Math.min(i + batchSize, list.size());
            partitions.add(new ArrayList<>(list.subList(i, end)));
        }

        return partitions;
    }

    /**
     * 将权限字符串转换为菜单ID
     *
     * @param permissions 权限字符串集合
     * @return 菜单ID集合
     */
    private Set<Long> convertPermissionsToMenuIds(Set<String> permissions)
    {
        // 这里需要根据实际情况实现权限字符串到菜单ID的转换
        // 可以通过查询菜单表来实现
        Set<Long> menuIds = new HashSet<>();

        // TODO: 实现权限字符串到菜单ID的转换逻辑
        // 可以缓存权限字符串与菜单ID的映射关系以提高性能

        return menuIds;
    }

    /**
     * 获取角色权限（带缓存）
     *
     * @param roleId 角色ID
     * @return 权限集合
     */
    private Set<Long> getRolePermissionsWithCache(Long roleId)
    {
        return rolePermissionCache.computeIfAbsent(roleId, id -> {
            List<Long> menuIds = menuService.selectMenuListByRoleId(id);
            return new HashSet<>(menuIds);
        });
    }

    /**
     * 获取下级角色（带缓存）
     *
     * @param adminRoleId 管理员角色ID
     * @return 下级角色列表
     */
    private List<SysRole> getSubordinateRolesWithCache(Long adminRoleId)
    {
        return subordinateRoleCache.computeIfAbsent(adminRoleId, this::getSubordinateRoles);
    }

    /**
     * 清除角色相关缓存
     *
     * @param roleId 角色ID
     */
    private void clearRoleCache(Long roleId)
    {
        rolePermissionCache.remove(roleId);
        subordinateRoleCache.remove(roleId);

        // 清除可能受影响的其他角色缓存
        SysRole role = roleMapper.selectRoleById(roleId);
        if (role != null)
        {
            // 清除同租户下的所有角色缓存
            clearTenantCache(role);
        }
    }

    /**
     * 清除租户相关缓存
     *
     * @param role 角色信息
     */
    private void clearTenantCache(SysRole role)
    {
        SysRole searchRole = new SysRole();

        if (role.isCustomerRole())
        {
            searchRole.setCustomerId(role.getCustomerId());
        }
        else if (role.isAgentRole())
        {
            searchRole.setAgentId(role.getAgentId());
        }
        else
        {
            return; // 系统角色不需要清除租户缓存
        }

        List<SysRole> tenantRoles = roleMapper.selectRoleList(searchRole);
        for (SysRole tenantRole : tenantRoles)
        {
            rolePermissionCache.remove(tenantRole.getRoleId());
            subordinateRoleCache.remove(tenantRole.getRoleId());
        }
    }

    /**
     * 清除所有缓存
     */
    public void clearAllCache()
    {
        rolePermissionCache.clear();
        subordinateRoleCache.clear();
        log.info("已清除所有角色权限缓存");
    }

    /**
     * 获取缓存统计信息
     *
     * @return 缓存统计
     */
    public Map<String, Object> getCacheStats()
    {
        Map<String, Object> stats = new HashMap<>();
        stats.put("rolePermissionCacheSize", rolePermissionCache.size());
        stats.put("subordinateRoleCacheSize", subordinateRoleCache.size());
        return stats;
    }
}
