package com.ruoyi.business.basic.aspect;

import java.util.Arrays;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.ruoyi.business.basic.service.IRoleCascadeService;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.system.service.ISysMenuService;

/**
 * 角色权限级联更新切面
 * 监听角色权限变更，自动触发级联更新逻辑
 * 
 * @author ruoyi
 */
@Aspect
@Component
public class RolePermissionCascadeAspect
{
    private static final Logger log = LoggerFactory.getLogger(RolePermissionCascadeAspect.class);

    @Autowired
    private IRoleCascadeService roleCascadeService;

    @Autowired
    private ISysMenuService menuService;

    /**
     * 存储更新前的角色权限信息
     */
    private ThreadLocal<Long[]> beforeUpdateMenuIds = new ThreadLocal<>();

    /**
     * 监听角色更新前的状态
     * 
     * @param joinPoint 切入点
     * @param role 角色信息
     */
    @Before("execution(* com.ruoyi.business.basic.service.impl.RoleManageServiceImpl.updateRole(..)) && args(role)")
    public void beforeUpdateRole(JoinPoint joinPoint, SysRole role)
    {
        try
        {
            if (role.getRoleId() != null)
            {
                // 获取更新前的菜单权限
                Long[] oldMenuIds = menuService.selectMenuListByRoleId(role.getRoleId())
                    .toArray(new Long[0]);
                beforeUpdateMenuIds.set(oldMenuIds);
                
                log.debug("记录角色更新前权限: 角色ID={}, 权限={}", 
                    role.getRoleId(), Arrays.toString(oldMenuIds));
            }
        }
        catch (Exception e)
        {
            log.error("记录角色更新前权限失败: 角色ID={}", role.getRoleId(), e);
        }
    }

    /**
     * 监听角色更新后的状态，触发级联更新
     * 
     * @param joinPoint 切入点
     * @param role 角色信息
     */
    @After("execution(* com.ruoyi.business.basic.service.impl.RoleManageServiceImpl.updateRole(..)) && args(role)")
    public void afterUpdateRole(JoinPoint joinPoint, SysRole role)
    {
        try
        {
            if (role.getRoleId() != null)
            {
                Long[] oldMenuIds = beforeUpdateMenuIds.get();
                Long[] newMenuIds = role.getMenuIds();
                
                if (oldMenuIds != null)
                {
                    log.info("检测到角色权限变更: 角色ID={}, 原权限={}, 新权限={}", 
                        role.getRoleId(), Arrays.toString(oldMenuIds), Arrays.toString(newMenuIds));
                    
                    // 触发级联更新
                    roleCascadeService.cascadeUpdatePermissions(role.getRoleId(), oldMenuIds, newMenuIds);
                }
            }
        }
        catch (Exception e)
        {
            log.error("执行权限级联更新失败: 角色ID={}", role.getRoleId(), e);
        }
        finally
        {
            // 清理ThreadLocal
            beforeUpdateMenuIds.remove();
        }
    }

    /**
     * 监听系统角色服务的角色更新（兼容性支持）
     * 
     * @param joinPoint 切入点
     * @param role 角色信息
     */
    @Before("execution(* com.ruoyi.system.service.impl.SysRoleServiceImpl.updateRole(..)) && args(role)")
    public void beforeSystemUpdateRole(JoinPoint joinPoint, SysRole role)
    {
        try
        {
            if (role.getRoleId() != null && isMultiTenantRole(role))
            {
                // 获取更新前的菜单权限
                Long[] oldMenuIds = menuService.selectMenuListByRoleId(role.getRoleId())
                    .toArray(new Long[0]);
                beforeUpdateMenuIds.set(oldMenuIds);
                
                log.debug("记录系统角色更新前权限: 角色ID={}, 权限={}", 
                    role.getRoleId(), Arrays.toString(oldMenuIds));
            }
        }
        catch (Exception e)
        {
            log.error("记录系统角色更新前权限失败: 角色ID={}", role.getRoleId(), e);
        }
    }

    /**
     * 监听系统角色服务的角色更新后状态（兼容性支持）
     * 
     * @param joinPoint 切入点
     * @param role 角色信息
     */
    @After("execution(* com.ruoyi.system.service.impl.SysRoleServiceImpl.updateRole(..)) && args(role)")
    public void afterSystemUpdateRole(JoinPoint joinPoint, SysRole role)
    {
        try
        {
            if (role.getRoleId() != null && isMultiTenantRole(role))
            {
                Long[] oldMenuIds = beforeUpdateMenuIds.get();
                Long[] newMenuIds = role.getMenuIds();
                
                if (oldMenuIds != null)
                {
                    log.info("检测到系统角色权限变更: 角色ID={}, 原权限={}, 新权限={}", 
                        role.getRoleId(), Arrays.toString(oldMenuIds), Arrays.toString(newMenuIds));
                    
                    // 触发级联更新
                    roleCascadeService.cascadeUpdatePermissions(role.getRoleId(), oldMenuIds, newMenuIds);
                }
            }
        }
        catch (Exception e)
        {
            log.error("执行系统角色权限级联更新失败: 角色ID={}", role.getRoleId(), e);
        }
        finally
        {
            // 清理ThreadLocal
            beforeUpdateMenuIds.remove();
        }
    }

    /**
     * 监听角色删除操作
     * 
     * @param joinPoint 切入点
     * @param roleId 角色ID
     */
    @After("execution(* com.ruoyi.business.basic.service.impl.RoleManageServiceImpl.deleteRoleById(..)) && args(roleId)")
    public void afterDeleteRole(JoinPoint joinPoint, Long roleId)
    {
        try
        {
            log.info("检测到角色删除: 角色ID={}", roleId);
            
            // 角色删除时，相当于移除了所有权限，触发级联更新
            roleCascadeService.cascadeUpdatePermissions(roleId, new Long[0], new Long[0]);
        }
        catch (Exception e)
        {
            log.error("执行角色删除后级联更新失败: 角色ID={}", roleId, e);
        }
    }

    /**
     * 监听批量角色删除操作
     * 
     * @param joinPoint 切入点
     * @param roleIds 角色ID数组
     */
    @After("execution(* com.ruoyi.business.basic.service.impl.RoleManageServiceImpl.deleteRoleByIds(..)) && args(roleIds)")
    public void afterDeleteRoles(JoinPoint joinPoint, Long[] roleIds)
    {
        try
        {
            log.info("检测到批量角色删除: 角色IDs={}", Arrays.toString(roleIds));
            
            // 批量角色删除时，逐个触发级联更新
            for (Long roleId : roleIds)
            {
                roleCascadeService.cascadeUpdatePermissions(roleId, new Long[0], new Long[0]);
            }
        }
        catch (Exception e)
        {
            log.error("执行批量角色删除后级联更新失败: 角色IDs={}", Arrays.toString(roleIds), e);
        }
    }

    /**
     * 判断是否为多租户角色（需要级联更新的角色）
     * 
     * @param role 角色信息
     * @return 是否为多租户角色
     */
    private boolean isMultiTenantRole(SysRole role)
    {
        return role.isCustomerRole() || role.isAgentRole();
    }
}
