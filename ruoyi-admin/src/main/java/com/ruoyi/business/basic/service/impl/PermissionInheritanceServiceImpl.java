package com.ruoyi.business.basic.service.impl;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import com.ruoyi.business.basic.service.IPermissionInheritanceService;
import com.ruoyi.business.basic.service.IRoleHierarchyService;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.system.mapper.SysRoleMapper;
import com.ruoyi.system.service.ISysMenuService;
import com.ruoyi.system.service.ISysRoleService;

/**
 * 权限继承规则服务实现
 * 
 * @author ruoyi
 */
@Service
public class PermissionInheritanceServiceImpl implements IPermissionInheritanceService
{
    private static final Logger log = LoggerFactory.getLogger(PermissionInheritanceServiceImpl.class);

    @Autowired
    private SysRoleMapper roleMapper;

    @Autowired
    private ISysRoleService roleService;

    @Autowired
    private ISysMenuService menuService;

    @Autowired
    private IRoleHierarchyService roleHierarchyService;

    /**
     * 验证权限继承规则
     * 确保下级角色权限是上级角色权限的子集
     * 
     * @param parentRoleId 上级角色ID
     * @param childRoleId 下级角色ID
     * @return 验证结果
     */
    @Override
    public PermissionInheritanceResult validateInheritance(Long parentRoleId, Long childRoleId)
    {
        PermissionInheritanceResult result = new PermissionInheritanceResult();
        
        SysRole parentRole = roleMapper.selectRoleById(parentRoleId);
        SysRole childRole = roleMapper.selectRoleById(childRoleId);
        
        if (parentRole == null || childRole == null)
        {
            result.setValid(false);
            result.setMessage("角色不存在");
            return result;
        }

        result.setRoleId(childRoleId);
        result.setRoleName(childRole.getRoleName());

        // 获取父角色和子角色的权限
        Set<Long> parentPermissions = getOwnPermissions(parentRoleId);
        Set<Long> childPermissions = getOwnPermissions(childRoleId);

        // 计算超出范围的权限
        Set<Long> exceededPermissions = calculateExceededPermissions(parentPermissions, childPermissions);
        
        result.setExceededPermissions(exceededPermissions);
        result.setValidPermissions(new HashSet<>(childPermissions));
        result.getValidPermissions().removeAll(exceededPermissions);

        if (exceededPermissions.isEmpty())
        {
            result.setValid(true);
            result.setMessage("权限继承验证通过");
        }
        else
        {
            result.setValid(false);
            result.setMessage(String.format("发现 %d 个超出父角色权限范围的权限", exceededPermissions.size()));
        }

        return result;
    }

    /**
     * 修复权限继承关系
     * 移除下级角色中超出上级权限范围的权限
     * 
     * @param parentRoleId 上级角色ID
     * @param childRoleId 下级角色ID
     * @return 修复结果
     */
    @Override
    @Transactional
    public PermissionInheritanceResult fixInheritance(Long parentRoleId, Long childRoleId)
    {
        PermissionInheritanceResult result = validateInheritance(parentRoleId, childRoleId);
        
        if (result.isValid())
        {
            result.setFixed(true);
            result.setMessage("权限继承关系正常，无需修复");
            return result;
        }

        try
        {
            // 获取有效权限
            Set<Long> validPermissions = result.getValidPermissions();
            
            // 更新子角色权限
            SysRole childRole = new SysRole();
            childRole.setRoleId(childRoleId);
            childRole.setMenuIds(validPermissions.toArray(new Long[0]));
            childRole.setUpdateBy(SecurityUtils.getUsername());
            
            roleService.updateRole(childRole);
            
            result.setFixed(true);
            result.setRemovedPermissions(result.getExceededPermissions());
            result.setMessage(String.format("成功修复权限继承关系，移除了 %d 个超出范围的权限", 
                result.getExceededPermissions().size()));
            
            log.info("修复权限继承关系: 子角色ID={}, 移除权限={}", 
                childRoleId, result.getExceededPermissions());
        }
        catch (Exception e)
        {
            result.setFixed(false);
            result.setMessage("修复权限继承关系失败: " + e.getMessage());
            log.error("修复权限继承关系失败: 子角色ID={}", childRoleId, e);
        }

        return result;
    }

    /**
     * 批量验证权限继承规则
     * 
     * @param parentRoleId 上级角色ID
     * @param childRoleIds 下级角色ID列表
     * @return 验证结果列表
     */
    @Override
    public List<PermissionInheritanceResult> batchValidateInheritance(Long parentRoleId, List<Long> childRoleIds)
    {
        List<PermissionInheritanceResult> results = new ArrayList<>();
        
        for (Long childRoleId : childRoleIds)
        {
            PermissionInheritanceResult result = validateInheritance(parentRoleId, childRoleId);
            results.add(result);
        }
        
        return results;
    }

    /**
     * 批量修复权限继承关系
     * 
     * @param parentRoleId 上级角色ID
     * @param childRoleIds 下级角色ID列表
     * @return 修复结果列表
     */
    @Override
    @Transactional
    public List<PermissionInheritanceResult> batchFixInheritance(Long parentRoleId, List<Long> childRoleIds)
    {
        List<PermissionInheritanceResult> results = new ArrayList<>();
        
        for (Long childRoleId : childRoleIds)
        {
            PermissionInheritanceResult result = fixInheritance(parentRoleId, childRoleId);
            results.add(result);
        }
        
        return results;
    }

    /**
     * 获取角色的有效权限
     * 基于继承规则计算角色的实际可用权限
     * 
     * @param roleId 角色ID
     * @return 有效权限集合
     */
    @Override
    public Set<Long> getEffectivePermissions(Long roleId)
    {
        Set<Long> effectivePermissions = new HashSet<>();
        
        // 获取继承权限
        Set<Long> inheritedPermissions = getInheritedPermissions(roleId);
        effectivePermissions.addAll(inheritedPermissions);
        
        // 获取自有权限
        Set<Long> ownPermissions = getOwnPermissions(roleId);
        
        // 只保留在继承权限范围内的自有权限
        for (Long permission : ownPermissions)
        {
            if (inheritedPermissions.isEmpty() || inheritedPermissions.contains(permission))
            {
                effectivePermissions.add(permission);
            }
        }
        
        return effectivePermissions;
    }

    /**
     * 获取角色的继承权限
     * 从上级角色继承的权限
     * 
     * @param roleId 角色ID
     * @return 继承权限集合
     */
    @Override
    public Set<Long> getInheritedPermissions(Long roleId)
    {
        SysRole parentRole = roleHierarchyService.getParentRole(roleId);
        
        if (parentRole == null)
        {
            return new HashSet<>(); // 顶级角色没有继承权限
        }
        
        return getOwnPermissions(parentRole.getRoleId());
    }

    /**
     * 获取角色的自有权限
     * 角色直接分配的权限（不包括继承的）
     * 
     * @param roleId 角色ID
     * @return 自有权限集合
     */
    @Override
    public Set<Long> getOwnPermissions(Long roleId)
    {
        List<Long> menuIds = menuService.selectMenuListByRoleId(roleId);
        return new HashSet<>(menuIds);
    }

    /**
     * 计算权限差集
     * 找出子角色中超出父角色权限范围的权限
     * 
     * @param parentPermissions 父角色权限
     * @param childPermissions 子角色权限
     * @return 超出范围的权限
     */
    @Override
    public Set<Long> calculateExceededPermissions(Set<Long> parentPermissions, Set<Long> childPermissions)
    {
        if (CollectionUtils.isEmpty(parentPermissions))
        {
            // 如果父角色没有权限，子角色的所有权限都是超出的
            return new HashSet<>(childPermissions);
        }
        
        Set<Long> exceeded = new HashSet<>(childPermissions);
        exceeded.removeAll(parentPermissions);
        
        return exceeded;
    }

    /**
     * 应用权限继承规则
     * 根据继承规则自动调整角色权限
     * 
     * @param roleId 角色ID
     * @param inheritanceMode 继承模式
     * @return 应用结果
     */
    @Override
    @Transactional
    public PermissionInheritanceResult applyInheritanceRules(Long roleId, InheritanceMode inheritanceMode)
    {
        PermissionInheritanceResult result = new PermissionInheritanceResult();
        result.setRoleId(roleId);
        
        SysRole role = roleMapper.selectRoleById(roleId);
        if (role == null)
        {
            result.setValid(false);
            result.setMessage("角色不存在");
            return result;
        }
        
        result.setRoleName(role.getRoleName());
        
        try
        {
            Set<Long> newPermissions = calculatePermissionsByMode(roleId, inheritanceMode);
            
            // 更新角色权限
            SysRole updateRole = new SysRole();
            updateRole.setRoleId(roleId);
            updateRole.setMenuIds(newPermissions.toArray(new Long[0]));
            updateRole.setUpdateBy(SecurityUtils.getUsername());
            
            roleService.updateRole(updateRole);
            
            result.setValid(true);
            result.setFixed(true);
            result.setValidPermissions(newPermissions);
            result.setMessage(String.format("成功应用 %s 继承规则", inheritanceMode.getName()));
            
            log.info("应用权限继承规则: 角色ID={}, 模式={}, 权限数量={}", 
                roleId, inheritanceMode.getName(), newPermissions.size());
        }
        catch (Exception e)
        {
            result.setValid(false);
            result.setMessage("应用继承规则失败: " + e.getMessage());
            log.error("应用权限继承规则失败: 角色ID={}, 模式={}", roleId, inheritanceMode.getName(), e);
        }

        return result;
    }

    /**
     * 检查权限继承链的完整性
     * 验证整个继承链是否符合规则
     *
     * @param roleId 角色ID
     * @return 检查结果
     */
    @Override
    public InheritanceChainResult checkInheritanceChain(Long roleId)
    {
        InheritanceChainResult chainResult = new InheritanceChainResult();
        List<PermissionInheritanceResult> results = new ArrayList<>();

        // 获取权限继承路径
        List<SysRole> inheritancePath = roleHierarchyService.getPermissionInheritancePath(roleId);

        if (inheritancePath.size() <= 1)
        {
            chainResult.setValid(true);
            chainResult.setMessage("单一角色，无需检查继承链");
            chainResult.setTotalRoles(1);
            chainResult.setValidRoles(1);
            chainResult.setInvalidRoles(0);
            return chainResult;
        }

        int totalRoles = inheritancePath.size();
        int validRoles = 0;
        int invalidRoles = 0;

        // 逐级验证继承关系
        for (int i = 1; i < inheritancePath.size(); i++)
        {
            SysRole parentRole = inheritancePath.get(i - 1);
            SysRole childRole = inheritancePath.get(i);

            PermissionInheritanceResult result = validateInheritance(parentRole.getRoleId(), childRole.getRoleId());
            results.add(result);

            if (result.isValid())
            {
                validRoles++;
            }
            else
            {
                invalidRoles++;
            }
        }

        chainResult.setChainResults(results);
        chainResult.setTotalRoles(totalRoles);
        chainResult.setValidRoles(validRoles);
        chainResult.setInvalidRoles(invalidRoles);
        chainResult.setValid(invalidRoles == 0);

        if (chainResult.isValid())
        {
            chainResult.setMessage("权限继承链验证通过");
        }
        else
        {
            chainResult.setMessage(String.format("权限继承链存在问题，共 %d 个角色，其中 %d 个有效，%d 个无效",
                totalRoles, validRoles, invalidRoles));
        }

        return chainResult;
    }

    /**
     * 根据继承模式计算权限
     *
     * @param roleId 角色ID
     * @param inheritanceMode 继承模式
     * @return 计算后的权限集合
     */
    private Set<Long> calculatePermissionsByMode(Long roleId, InheritanceMode inheritanceMode)
    {
        Set<Long> ownPermissions = getOwnPermissions(roleId);
        Set<Long> inheritedPermissions = getInheritedPermissions(roleId);

        switch (inheritanceMode)
        {
            case STRICT:
                // 严格继承：只保留在父权限范围内的权限
                Set<Long> strictPermissions = new HashSet<>(ownPermissions);
                if (!inheritedPermissions.isEmpty())
                {
                    strictPermissions.retainAll(inheritedPermissions);
                }
                return strictPermissions;

            case LOOSE:
                // 宽松继承：保留所有权限
                return new HashSet<>(ownPermissions);

            case MERGE:
                // 合并继承：父权限与子权限的并集
                Set<Long> mergedPermissions = new HashSet<>(inheritedPermissions);
                mergedPermissions.addAll(ownPermissions);
                return mergedPermissions;

            case OVERRIDE:
                // 覆盖继承：完全使用父权限
                return new HashSet<>(inheritedPermissions);

            default:
                return new HashSet<>(ownPermissions);
        }
    }
}
