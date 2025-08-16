package com.ruoyi.business.basic.service;

import java.util.List;
import java.util.Set;
import com.ruoyi.common.core.domain.entity.SysRole;

/**
 * 角色权限级联更新服务接口
 * 
 * @author ruoyi
 */
public interface IRoleCascadeService
{
    /**
     * 权限级联更新：当管理员角色权限被移除时，自动检查并移除下级角色的相应权限
     * 
     * @param adminRoleId 管理员角色ID
     * @param oldMenuIds 原有的菜单权限ID数组
     * @param newMenuIds 新的菜单权限ID数组
     */
    void cascadeUpdatePermissions(Long adminRoleId, Long[] oldMenuIds, Long[] newMenuIds);

    /**
     * 权限级联移除：移除下级角色中指定的权限
     * 
     * @param adminRoleId 管理员角色ID
     * @param removedPermissions 被移除的权限列表
     */
    void cascadeRemovePermissions(Long adminRoleId, Set<String> removedPermissions);

    /**
     * 权限级联移除：移除下级角色中指定的菜单权限
     * 
     * @param adminRoleId 管理员角色ID
     * @param removedMenuIds 被移除的菜单ID列表
     */
    void cascadeRemoveMenuPermissions(Long adminRoleId, Set<Long> removedMenuIds);

    /**
     * 获取角色管理的所有下级角色
     * 
     * @param adminRoleId 管理员角色ID
     * @return 下级角色列表
     */
    List<SysRole> getSubordinateRoles(Long adminRoleId);

    /**
     * 验证角色权限是否在管理员权限范围内
     * 
     * @param adminRoleId 管理员角色ID
     * @param targetMenuIds 目标菜单权限ID数组
     * @return 验证结果
     */
    boolean validatePermissionScope(Long adminRoleId, Long[] targetMenuIds);

    /**
     * 获取两个权限集合的差集（被移除的权限）
     * 
     * @param oldMenuIds 原有权限
     * @param newMenuIds 新权限
     * @return 被移除的菜单ID集合
     */
    Set<Long> getRemovedMenuIds(Long[] oldMenuIds, Long[] newMenuIds);

    /**
     * 获取两个权限集合的差集（新增的权限）
     * 
     * @param oldMenuIds 原有权限
     * @param newMenuIds 新权限
     * @return 新增的菜单ID集合
     */
    Set<Long> getAddedMenuIds(Long[] oldMenuIds, Long[] newMenuIds);

    /**
     * 检查并修复权限继承关系
     * 确保下级角色的权限始终是上级角色权限的子集
     * 
     * @param adminRoleId 管理员角色ID
     */
    void validateAndFixPermissionInheritance(Long adminRoleId);

    /**
     * 批量更新角色权限（优化性能）
     * 
     * @param rolePermissionUpdates 角色权限更新列表
     */
    void batchUpdateRolePermissions(List<RolePermissionUpdate> rolePermissionUpdates);

    /**
     * 角色权限更新数据传输对象
     */
    class RolePermissionUpdate
    {
        private Long roleId;
        private Long[] menuIds;
        private String updateReason;

        public RolePermissionUpdate(Long roleId, Long[] menuIds, String updateReason)
        {
            this.roleId = roleId;
            this.menuIds = menuIds;
            this.updateReason = updateReason;
        }

        public Long getRoleId()
        {
            return roleId;
        }

        public void setRoleId(Long roleId)
        {
            this.roleId = roleId;
        }

        public Long[] getMenuIds()
        {
            return menuIds;
        }

        public void setMenuIds(Long[] menuIds)
        {
            this.menuIds = menuIds;
        }

        public String getUpdateReason()
        {
            return updateReason;
        }

        public void setUpdateReason(String updateReason)
        {
            this.updateReason = updateReason;
        }
    }

    /**
     * 权限级联更新事件
     */
    class PermissionCascadeEvent
    {
        private Long adminRoleId;
        private String adminRoleName;
        private Set<Long> removedMenuIds;
        private Set<Long> addedMenuIds;
        private List<Long> affectedRoleIds;
        private String eventType; // REMOVE, ADD, UPDATE

        public PermissionCascadeEvent(Long adminRoleId, String adminRoleName, String eventType)
        {
            this.adminRoleId = adminRoleId;
            this.adminRoleName = adminRoleName;
            this.eventType = eventType;
        }

        // Getters and Setters
        public Long getAdminRoleId()
        {
            return adminRoleId;
        }

        public void setAdminRoleId(Long adminRoleId)
        {
            this.adminRoleId = adminRoleId;
        }

        public String getAdminRoleName()
        {
            return adminRoleName;
        }

        public void setAdminRoleName(String adminRoleName)
        {
            this.adminRoleName = adminRoleName;
        }

        public Set<Long> getRemovedMenuIds()
        {
            return removedMenuIds;
        }

        public void setRemovedMenuIds(Set<Long> removedMenuIds)
        {
            this.removedMenuIds = removedMenuIds;
        }

        public Set<Long> getAddedMenuIds()
        {
            return addedMenuIds;
        }

        public void setAddedMenuIds(Set<Long> addedMenuIds)
        {
            this.addedMenuIds = addedMenuIds;
        }

        public List<Long> getAffectedRoleIds()
        {
            return affectedRoleIds;
        }

        public void setAffectedRoleIds(List<Long> affectedRoleIds)
        {
            this.affectedRoleIds = affectedRoleIds;
        }

        public String getEventType()
        {
            return eventType;
        }

        public void setEventType(String eventType)
        {
            this.eventType = eventType;
        }
    }
}
