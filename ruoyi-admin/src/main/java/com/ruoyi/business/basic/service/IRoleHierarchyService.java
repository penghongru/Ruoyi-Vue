package com.ruoyi.business.basic.service;

import java.util.List;
import java.util.Map;
import com.ruoyi.common.core.domain.entity.SysRole;

/**
 * 角色层级关系管理服务接口
 * 
 * @author ruoyi
 */
public interface IRoleHierarchyService
{
    /**
     * 获取角色的层级关系树
     * 
     * @param tenantType 租户类型：customer-终端客户，agent-渠道伙伴
     * @param tenantId 租户ID
     * @return 角色层级树
     */
    List<RoleHierarchyNode> getRoleHierarchyTree(String tenantType, Long tenantId);

    /**
     * 获取角色的直接上级角色
     * 
     * @param roleId 角色ID
     * @return 上级角色
     */
    SysRole getParentRole(Long roleId);

    /**
     * 获取角色的所有下级角色
     * 
     * @param roleId 角色ID
     * @return 下级角色列表
     */
    List<SysRole> getChildRoles(Long roleId);

    /**
     * 获取角色的所有下级角色（递归）
     * 
     * @param roleId 角色ID
     * @return 所有下级角色列表
     */
    List<SysRole> getAllDescendantRoles(Long roleId);

    /**
     * 检查角色是否为另一个角色的上级
     * 
     * @param parentRoleId 上级角色ID
     * @param childRoleId 下级角色ID
     * @return 是否为上级关系
     */
    boolean isParentRole(Long parentRoleId, Long childRoleId);

    /**
     * 获取角色在层级中的级别
     * 
     * @param roleId 角色ID
     * @return 层级级别（0为顶级）
     */
    int getRoleLevel(Long roleId);

    /**
     * 获取角色的管理员角色
     * 根据业务规则确定哪个角色是管理员角色
     * 
     * @param tenantType 租户类型
     * @param tenantId 租户ID
     * @return 管理员角色
     */
    SysRole getAdminRole(String tenantType, Long tenantId);

    /**
     * 检查角色是否为管理员角色
     * 
     * @param roleId 角色ID
     * @return 是否为管理员角色
     */
    boolean isAdminRole(Long roleId);

    /**
     * 获取用户在租户中的最高级别角色
     * 
     * @param userId 用户ID
     * @param tenantType 租户类型
     * @param tenantId 租户ID
     * @return 最高级别角色
     */
    SysRole getUserTopRole(Long userId, String tenantType, Long tenantId);

    /**
     * 验证角色层级关系的合法性
     * 
     * @param parentRoleId 上级角色ID
     * @param childRoleId 下级角色ID
     * @return 验证结果
     */
    boolean validateRoleHierarchy(Long parentRoleId, Long childRoleId);

    /**
     * 获取角色的权限继承路径
     * 从顶级角色到当前角色的权限继承链
     * 
     * @param roleId 角色ID
     * @return 权限继承路径
     */
    List<SysRole> getPermissionInheritancePath(Long roleId);

    /**
     * 角色层级节点
     */
    class RoleHierarchyNode
    {
        private Long roleId;
        private String roleName;
        private String roleKey;
        private Integer roleSort;
        private String status;
        private Integer level;
        private Long parentRoleId;
        private List<RoleHierarchyNode> children;
        private Map<String, Object> attributes;

        public RoleHierarchyNode()
        {
        }

        public RoleHierarchyNode(SysRole role)
        {
            this.roleId = role.getRoleId();
            this.roleName = role.getRoleName();
            this.roleKey = role.getRoleKey();
            this.roleSort = role.getRoleSort();
            this.status = role.getStatus();
        }

        // Getters and Setters
        public Long getRoleId()
        {
            return roleId;
        }

        public void setRoleId(Long roleId)
        {
            this.roleId = roleId;
        }

        public String getRoleName()
        {
            return roleName;
        }

        public void setRoleName(String roleName)
        {
            this.roleName = roleName;
        }

        public String getRoleKey()
        {
            return roleKey;
        }

        public void setRoleKey(String roleKey)
        {
            this.roleKey = roleKey;
        }

        public Integer getRoleSort()
        {
            return roleSort;
        }

        public void setRoleSort(Integer roleSort)
        {
            this.roleSort = roleSort;
        }

        public String getStatus()
        {
            return status;
        }

        public void setStatus(String status)
        {
            this.status = status;
        }

        public Integer getLevel()
        {
            return level;
        }

        public void setLevel(Integer level)
        {
            this.level = level;
        }

        public Long getParentRoleId()
        {
            return parentRoleId;
        }

        public void setParentRoleId(Long parentRoleId)
        {
            this.parentRoleId = parentRoleId;
        }

        public List<RoleHierarchyNode> getChildren()
        {
            return children;
        }

        public void setChildren(List<RoleHierarchyNode> children)
        {
            this.children = children;
        }

        public Map<String, Object> getAttributes()
        {
            return attributes;
        }

        public void setAttributes(Map<String, Object> attributes)
        {
            this.attributes = attributes;
        }
    }

    /**
     * 角色关系类型枚举
     */
    enum RoleRelationType
    {
        PARENT("parent", "上级角色"),
        CHILD("child", "下级角色"),
        SIBLING("sibling", "同级角色"),
        ANCESTOR("ancestor", "祖先角色"),
        DESCENDANT("descendant", "后代角色");

        private final String code;
        private final String description;

        RoleRelationType(String code, String description)
        {
            this.code = code;
            this.description = description;
        }

        public String getCode()
        {
            return code;
        }

        public String getDescription()
        {
            return description;
        }
    }
}
