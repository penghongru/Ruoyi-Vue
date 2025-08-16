package com.ruoyi.business.basic.service.impl;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import com.ruoyi.business.basic.service.IRoleHierarchyService;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.system.mapper.SysRoleMapper;
import com.ruoyi.system.mapper.SysUserRoleMapper;

/**
 * 角色层级关系管理服务实现
 * 
 * @author ruoyi
 */
@Service
public class RoleHierarchyServiceImpl implements IRoleHierarchyService
{
    private static final Logger log = LoggerFactory.getLogger(RoleHierarchyServiceImpl.class);

    @Autowired
    private SysRoleMapper roleMapper;

    @Autowired
    private SysUserRoleMapper userRoleMapper;

    /**
     * 获取角色的层级关系树
     * 
     * @param tenantType 租户类型：customer-终端客户，agent-渠道伙伴
     * @param tenantId 租户ID
     * @return 角色层级树
     */
    @Override
    public List<RoleHierarchyNode> getRoleHierarchyTree(String tenantType, Long tenantId)
    {
        // 获取租户下的所有角色
        List<SysRole> roles = getTenantRoles(tenantType, tenantId);
        
        if (CollectionUtils.isEmpty(roles))
        {
            return new ArrayList<>();
        }

        // 转换为层级节点
        List<RoleHierarchyNode> nodes = roles.stream()
            .map(role -> {
                RoleHierarchyNode node = new RoleHierarchyNode(role);
                node.setLevel(calculateRoleLevel(role));
                return node;
            })
            .sorted(Comparator.comparing(RoleHierarchyNode::getLevel)
                .thenComparing(RoleHierarchyNode::getRoleSort))
            .collect(Collectors.toList());

        // 构建层级关系
        return buildHierarchyTree(nodes);
    }

    /**
     * 获取角色的直接上级角色
     * 
     * @param roleId 角色ID
     * @return 上级角色
     */
    @Override
    public SysRole getParentRole(Long roleId)
    {
        SysRole role = roleMapper.selectRoleById(roleId);
        if (role == null)
        {
            return null;
        }

        // 根据业务规则确定上级角色
        // 在同一租户内，管理员角色是其他角色的上级
        SysRole adminRole = getAdminRole(getTenantType(role), getTenantId(role));
        
        if (adminRole != null && !adminRole.getRoleId().equals(roleId))
        {
            return adminRole;
        }

        return null;
    }

    /**
     * 获取角色的所有下级角色
     * 
     * @param roleId 角色ID
     * @return 下级角色列表
     */
    @Override
    public List<SysRole> getChildRoles(Long roleId)
    {
        SysRole role = roleMapper.selectRoleById(roleId);
        if (role == null)
        {
            return new ArrayList<>();
        }

        // 如果是管理员角色，返回同租户下的其他角色
        if (isAdminRole(roleId))
        {
            String tenantType = getTenantType(role);
            Long tenantId = getTenantId(role);
            
            List<SysRole> allRoles = getTenantRoles(tenantType, tenantId);
            return allRoles.stream()
                .filter(r -> !r.getRoleId().equals(roleId))
                .collect(Collectors.toList());
        }

        return new ArrayList<>();
    }

    /**
     * 获取角色的所有下级角色（递归）
     * 
     * @param roleId 角色ID
     * @return 所有下级角色列表
     */
    @Override
    public List<SysRole> getAllDescendantRoles(Long roleId)
    {
        List<SysRole> descendants = new ArrayList<>();
        List<SysRole> children = getChildRoles(roleId);
        
        for (SysRole child : children)
        {
            descendants.add(child);
            descendants.addAll(getAllDescendantRoles(child.getRoleId()));
        }
        
        return descendants;
    }

    /**
     * 检查角色是否为另一个角色的上级
     * 
     * @param parentRoleId 上级角色ID
     * @param childRoleId 下级角色ID
     * @return 是否为上级关系
     */
    @Override
    public boolean isParentRole(Long parentRoleId, Long childRoleId)
    {
        if (parentRoleId.equals(childRoleId))
        {
            return false;
        }

        SysRole parentRole = getParentRole(childRoleId);
        return parentRole != null && parentRole.getRoleId().equals(parentRoleId);
    }

    /**
     * 获取角色在层级中的级别
     * 
     * @param roleId 角色ID
     * @return 层级级别（0为顶级）
     */
    @Override
    public int getRoleLevel(Long roleId)
    {
        SysRole role = roleMapper.selectRoleById(roleId);
        if (role == null)
        {
            return -1;
        }

        return calculateRoleLevel(role);
    }

    /**
     * 获取角色的管理员角色
     * 根据业务规则确定哪个角色是管理员角色
     * 
     * @param tenantType 租户类型
     * @param tenantId 租户ID
     * @return 管理员角色
     */
    @Override
    public SysRole getAdminRole(String tenantType, Long tenantId)
    {
        List<SysRole> roles = getTenantRoles(tenantType, tenantId);
        
        // 查找管理员角色（根据角色标识或名称）
        return roles.stream()
            .filter(role -> isAdminRoleByKey(role.getRoleKey()) || isAdminRoleByName(role.getRoleName()))
            .min(Comparator.comparing(SysRole::getRoleSort))
            .orElse(roles.isEmpty() ? null : roles.get(0)); // 如果没有明确的管理员角色，返回第一个角色
    }

    /**
     * 检查角色是否为管理员角色
     * 
     * @param roleId 角色ID
     * @return 是否为管理员角色
     */
    @Override
    public boolean isAdminRole(Long roleId)
    {
        SysRole role = roleMapper.selectRoleById(roleId);
        if (role == null)
        {
            return false;
        }

        return isAdminRoleByKey(role.getRoleKey()) || isAdminRoleByName(role.getRoleName());
    }

    /**
     * 获取用户在租户中的最高级别角色
     * 
     * @param userId 用户ID
     * @param tenantType 租户类型
     * @param tenantId 租户ID
     * @return 最高级别角色
     */
    @Override
    public SysRole getUserTopRole(Long userId, String tenantType, Long tenantId)
    {
        // 获取用户的所有角色
        List<Long> userRoleIds = roleMapper.selectRoleListByUserId(userId);
        
        if (CollectionUtils.isEmpty(userRoleIds))
        {
            return null;
        }

        // 获取租户下的角色
        List<SysRole> tenantRoles = getTenantRoles(tenantType, tenantId);
        
        // 找到用户在该租户下的角色
        List<SysRole> userTenantRoles = tenantRoles.stream()
            .filter(role -> userRoleIds.contains(role.getRoleId()))
            .collect(Collectors.toList());

        // 返回级别最高的角色（级别数字越小，级别越高）
        return userTenantRoles.stream()
            .min(Comparator.comparing(this::calculateRoleLevel)
                .thenComparing(SysRole::getRoleSort))
            .orElse(null);
    }

    /**
     * 验证角色层级关系的合法性
     * 
     * @param parentRoleId 上级角色ID
     * @param childRoleId 下级角色ID
     * @return 验证结果
     */
    @Override
    public boolean validateRoleHierarchy(Long parentRoleId, Long childRoleId)
    {
        if (parentRoleId.equals(childRoleId))
        {
            return false; // 不能自己是自己的上级
        }

        SysRole parentRole = roleMapper.selectRoleById(parentRoleId);
        SysRole childRole = roleMapper.selectRoleById(childRoleId);
        
        if (parentRole == null || childRole == null)
        {
            return false;
        }

        // 检查是否在同一租户内
        if (!isSameTenant(parentRole, childRole))
        {
            return false;
        }

        // 检查层级关系是否合理
        int parentLevel = calculateRoleLevel(parentRole);
        int childLevel = calculateRoleLevel(childRole);
        
        return parentLevel < childLevel; // 上级角色的级别应该小于下级角色
    }

    /**
     * 获取角色的权限继承路径
     * 从顶级角色到当前角色的权限继承链
     * 
     * @param roleId 角色ID
     * @return 权限继承路径
     */
    @Override
    public List<SysRole> getPermissionInheritancePath(Long roleId)
    {
        List<SysRole> path = new ArrayList<>();
        SysRole currentRole = roleMapper.selectRoleById(roleId);
        
        while (currentRole != null)
        {
            path.add(0, currentRole); // 添加到路径开头
            currentRole = getParentRole(currentRole.getRoleId());
        }
        
        return path;
    }

    /**
     * 获取租户下的所有角色
     * 
     * @param tenantType 租户类型
     * @param tenantId 租户ID
     * @return 角色列表
     */
    private List<SysRole> getTenantRoles(String tenantType, Long tenantId)
    {
        SysRole searchRole = new SysRole();
        
        if ("customer".equals(tenantType))
        {
            searchRole.setCustomerId(tenantId);
        }
        else if ("agent".equals(tenantType))
        {
            searchRole.setAgentId(tenantId);
        }
        else
        {
            return new ArrayList<>();
        }

        return roleMapper.selectRoleList(searchRole);
    }

    /**
     * 计算角色级别
     * 
     * @param role 角色信息
     * @return 角色级别
     */
    private int calculateRoleLevel(SysRole role)
    {
        // 根据角色标识或名称确定级别
        if (isAdminRoleByKey(role.getRoleKey()) || isAdminRoleByName(role.getRoleName()))
        {
            return 0; // 管理员角色为顶级
        }
        
        // 其他角色为下级
        return 1;
    }

    /**
     * 根据角色标识判断是否为管理员角色
     * 
     * @param roleKey 角色标识
     * @return 是否为管理员角色
     */
    private boolean isAdminRoleByKey(String roleKey)
    {
        return roleKey != null && (roleKey.contains("admin") || roleKey.contains("manager"));
    }

    /**
     * 根据角色名称判断是否为管理员角色
     *
     * @param roleName 角色名称
     * @return 是否为管理员角色
     */
    private boolean isAdminRoleByName(String roleName)
    {
        return roleName != null && (roleName.contains("管理员") || roleName.contains("管理者"));
    }

    /**
     * 获取角色的租户类型
     *
     * @param role 角色信息
     * @return 租户类型
     */
    private String getTenantType(SysRole role)
    {
        if (role.isCustomerRole())
        {
            return "customer";
        }
        else if (role.isAgentRole())
        {
            return "agent";
        }
        else
        {
            return "system";
        }
    }

    /**
     * 获取角色的租户ID
     *
     * @param role 角色信息
     * @return 租户ID
     */
    private Long getTenantId(SysRole role)
    {
        if (role.isCustomerRole())
        {
            return role.getCustomerId();
        }
        else if (role.isAgentRole())
        {
            return role.getAgentId();
        }
        else
        {
            return null;
        }
    }

    /**
     * 检查两个角色是否在同一租户内
     *
     * @param role1 角色1
     * @param role2 角色2
     * @return 是否在同一租户
     */
    private boolean isSameTenant(SysRole role1, SysRole role2)
    {
        String type1 = getTenantType(role1);
        String type2 = getTenantType(role2);

        if (!type1.equals(type2))
        {
            return false;
        }

        Long id1 = getTenantId(role1);
        Long id2 = getTenantId(role2);

        if (id1 == null && id2 == null)
        {
            return true; // 都是系统角色
        }

        return id1 != null && id1.equals(id2);
    }

    /**
     * 构建层级关系树
     *
     * @param nodes 角色节点列表
     * @return 层级树
     */
    private List<RoleHierarchyNode> buildHierarchyTree(List<RoleHierarchyNode> nodes)
    {
        if (CollectionUtils.isEmpty(nodes))
        {
            return new ArrayList<>();
        }

        // 按级别分组
        Map<Integer, List<RoleHierarchyNode>> levelMap = nodes.stream()
            .collect(Collectors.groupingBy(RoleHierarchyNode::getLevel));

        // 构建父子关系
        List<RoleHierarchyNode> rootNodes = new ArrayList<>();

        for (RoleHierarchyNode node : nodes)
        {
            if (node.getLevel() == 0)
            {
                // 顶级节点
                rootNodes.add(node);

                // 设置子节点
                List<RoleHierarchyNode> children = levelMap.getOrDefault(1, new ArrayList<>());
                node.setChildren(children);

                // 设置子节点的父节点ID
                for (RoleHierarchyNode child : children)
                {
                    child.setParentRoleId(node.getRoleId());
                }
            }
        }

        return rootNodes;
    }
}
