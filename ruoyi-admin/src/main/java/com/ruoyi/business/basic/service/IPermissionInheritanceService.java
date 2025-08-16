package com.ruoyi.business.basic.service;

import java.util.List;
import java.util.Set;
import com.ruoyi.common.core.domain.entity.SysRole;

/**
 * 权限继承规则服务接口
 * 
 * @author ruoyi
 */
public interface IPermissionInheritanceService
{
    /**
     * 验证权限继承规则
     * 确保下级角色权限是上级角色权限的子集
     * 
     * @param parentRoleId 上级角色ID
     * @param childRoleId 下级角色ID
     * @return 验证结果
     */
    PermissionInheritanceResult validateInheritance(Long parentRoleId, Long childRoleId);

    /**
     * 修复权限继承关系
     * 移除下级角色中超出上级权限范围的权限
     * 
     * @param parentRoleId 上级角色ID
     * @param childRoleId 下级角色ID
     * @return 修复结果
     */
    PermissionInheritanceResult fixInheritance(Long parentRoleId, Long childRoleId);

    /**
     * 批量验证权限继承规则
     * 
     * @param parentRoleId 上级角色ID
     * @param childRoleIds 下级角色ID列表
     * @return 验证结果列表
     */
    List<PermissionInheritanceResult> batchValidateInheritance(Long parentRoleId, List<Long> childRoleIds);

    /**
     * 批量修复权限继承关系
     * 
     * @param parentRoleId 上级角色ID
     * @param childRoleIds 下级角色ID列表
     * @return 修复结果列表
     */
    List<PermissionInheritanceResult> batchFixInheritance(Long parentRoleId, List<Long> childRoleIds);

    /**
     * 获取角色的有效权限
     * 基于继承规则计算角色的实际可用权限
     * 
     * @param roleId 角色ID
     * @return 有效权限集合
     */
    Set<Long> getEffectivePermissions(Long roleId);

    /**
     * 获取角色的继承权限
     * 从上级角色继承的权限
     * 
     * @param roleId 角色ID
     * @return 继承权限集合
     */
    Set<Long> getInheritedPermissions(Long roleId);

    /**
     * 获取角色的自有权限
     * 角色直接分配的权限（不包括继承的）
     * 
     * @param roleId 角色ID
     * @return 自有权限集合
     */
    Set<Long> getOwnPermissions(Long roleId);

    /**
     * 计算权限差集
     * 找出子角色中超出父角色权限范围的权限
     * 
     * @param parentPermissions 父角色权限
     * @param childPermissions 子角色权限
     * @return 超出范围的权限
     */
    Set<Long> calculateExceededPermissions(Set<Long> parentPermissions, Set<Long> childPermissions);

    /**
     * 应用权限继承规则
     * 根据继承规则自动调整角色权限
     * 
     * @param roleId 角色ID
     * @param inheritanceMode 继承模式
     * @return 应用结果
     */
    PermissionInheritanceResult applyInheritanceRules(Long roleId, InheritanceMode inheritanceMode);

    /**
     * 检查权限继承链的完整性
     * 验证整个继承链是否符合规则
     * 
     * @param roleId 角色ID
     * @return 检查结果
     */
    InheritanceChainResult checkInheritanceChain(Long roleId);

    /**
     * 权限继承结果
     */
    class PermissionInheritanceResult
    {
        private boolean valid;
        private String message;
        private Long roleId;
        private String roleName;
        private Set<Long> exceededPermissions;
        private Set<Long> validPermissions;
        private Set<Long> removedPermissions;
        private boolean fixed;

        public PermissionInheritanceResult()
        {
        }

        public PermissionInheritanceResult(boolean valid, String message)
        {
            this.valid = valid;
            this.message = message;
        }

        // Getters and Setters
        public boolean isValid()
        {
            return valid;
        }

        public void setValid(boolean valid)
        {
            this.valid = valid;
        }

        public String getMessage()
        {
            return message;
        }

        public void setMessage(String message)
        {
            this.message = message;
        }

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

        public Set<Long> getExceededPermissions()
        {
            return exceededPermissions;
        }

        public void setExceededPermissions(Set<Long> exceededPermissions)
        {
            this.exceededPermissions = exceededPermissions;
        }

        public Set<Long> getValidPermissions()
        {
            return validPermissions;
        }

        public void setValidPermissions(Set<Long> validPermissions)
        {
            this.validPermissions = validPermissions;
        }

        public Set<Long> getRemovedPermissions()
        {
            return removedPermissions;
        }

        public void setRemovedPermissions(Set<Long> removedPermissions)
        {
            this.removedPermissions = removedPermissions;
        }

        public boolean isFixed()
        {
            return fixed;
        }

        public void setFixed(boolean fixed)
        {
            this.fixed = fixed;
        }
    }

    /**
     * 继承链检查结果
     */
    class InheritanceChainResult
    {
        private boolean valid;
        private String message;
        private List<PermissionInheritanceResult> chainResults;
        private int totalRoles;
        private int validRoles;
        private int invalidRoles;

        public InheritanceChainResult()
        {
        }

        public InheritanceChainResult(boolean valid, String message)
        {
            this.valid = valid;
            this.message = message;
        }

        // Getters and Setters
        public boolean isValid()
        {
            return valid;
        }

        public void setValid(boolean valid)
        {
            this.valid = valid;
        }

        public String getMessage()
        {
            return message;
        }

        public void setMessage(String message)
        {
            this.message = message;
        }

        public List<PermissionInheritanceResult> getChainResults()
        {
            return chainResults;
        }

        public void setChainResults(List<PermissionInheritanceResult> chainResults)
        {
            this.chainResults = chainResults;
        }

        public int getTotalRoles()
        {
            return totalRoles;
        }

        public void setTotalRoles(int totalRoles)
        {
            this.totalRoles = totalRoles;
        }

        public int getValidRoles()
        {
            return validRoles;
        }

        public void setValidRoles(int validRoles)
        {
            this.validRoles = validRoles;
        }

        public int getInvalidRoles()
        {
            return invalidRoles;
        }

        public void setInvalidRoles(int invalidRoles)
        {
            this.invalidRoles = invalidRoles;
        }
    }

    /**
     * 权限继承模式
     */
    enum InheritanceMode
    {
        STRICT("strict", "严格继承", "子角色权限必须是父角色权限的严格子集"),
        LOOSE("loose", "宽松继承", "子角色可以拥有父角色没有的权限"),
        MERGE("merge", "合并继承", "子角色权限是父角色权限与自身权限的合并"),
        OVERRIDE("override", "覆盖继承", "子角色权限完全覆盖父角色权限");

        private final String code;
        private final String name;
        private final String description;

        InheritanceMode(String code, String name, String description)
        {
            this.code = code;
            this.name = name;
            this.description = description;
        }

        public String getCode()
        {
            return code;
        }

        public String getName()
        {
            return name;
        }

        public String getDescription()
        {
            return description;
        }
    }
}
