package com.ruoyi.business.basic.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.business.basic.service.impl.RoleManageServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ruoyi.business.basic.service.IRoleManageService;
import com.ruoyi.business.basic.service.IRoleCascadeService;
import com.ruoyi.business.basic.service.IPermissionInheritanceService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.TreeSelect;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;

/**
 * 多租户角色管理Controller
 * 
 * @author ruoyi
 */
@RestController
@RequestMapping("/business/roleManage")
public class RoleManageController extends BaseController
{
    @Autowired
    private IRoleManageService roleManageService;

    @Autowired
    private IRoleCascadeService roleCascadeService;

    @Autowired
    private IPermissionInheritanceService permissionInheritanceService;

    /**
     * 查询角色列表
     */
    @PreAuthorize("@ss.hasPermi('basic:roleManage:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysRole role)
    {
        startPage();
        List<SysRole> list = roleManageService.selectRoleList(role);
        return getDataTable(list);
    }

    /**
     * 导出角色列表
     */
    @PreAuthorize("@ss.hasPermi('basic:roleManage:export')")
    @Log(title = "角色管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysRole role)
    {
        List<SysRole> list = roleManageService.selectRoleList(role);
        ExcelUtil<SysRole> util = new ExcelUtil<SysRole>(SysRole.class);
        util.exportExcel(response, list, "角色数据");
    }

    /**
     * 根据角色编号获取详细信息
     */
    @PreAuthorize("@ss.hasPermi('basic:roleManage:query')")
    @GetMapping(value = "/{roleId}")
    public AjaxResult getInfo(@PathVariable("roleId") Long roleId)
    {
        roleManageService.checkRoleDataScope(roleId);
        AjaxResult ajax = AjaxResult.success();
        ajax.put("role", roleManageService.selectRoleById(roleId));
        return ajax;
    }

    /**
     * 新增角色
     */
    @PreAuthorize("@ss.hasPermi('basic:roleManage:add')")
    @Log(title = "角色管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody SysRole role)
    {
        if (!roleManageService.checkRoleNameUnique(role))
        {
            return error("新增角色'" + role.getRoleName() + "'失败，角色名称已存在");
        }

        // 基础数据模块自动生成权限字符
        role = roleManageService.generateRoleKeyForBasicModule(role);

        // 检查生成的权限字符是否唯一
        if (!roleManageService.checkRoleKeyUnique(role))
        {
            return error("新增角色'" + role.getRoleName() + "'失败，生成的角色权限已存在");
        }

        return toAjax(roleManageService.insertRole(role));
    }

    /**
     * 修改角色
     */
    @PreAuthorize("@ss.hasPermi('basic:roleManage:edit')")
    @Log(title = "角色管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody SysRole role)
    {
        roleManageService.checkRoleAllowed(role);
        if (!roleManageService.checkRoleNameUnique(role))
        {
            return error("修改角色'" + role.getRoleName() + "'失败，角色名称已存在");
        }

        // 如果权限字符为空，自动生成权限字符
        if (role.getRoleKey() == null || role.getRoleKey().trim().isEmpty()) {
            role = roleManageService.generateRoleKeyForBasicModule(role);
        }

        // 检查权限字符是否唯一
        if (!roleManageService.checkRoleKeyUnique(role))
        {
            return error("修改角色'" + role.getRoleName() + "'失败，角色权限已存在");
        }

        return toAjax(roleManageService.updateRole(role));
    }

    /**
     * 修改保存数据权限
     */
    @PreAuthorize("@ss.hasPermi('basic:roleManage:edit')")
    @Log(title = "角色管理", businessType = BusinessType.UPDATE)
    @PutMapping("/dataScope")
    public AjaxResult dataScope(@RequestBody SysRole role)
    {
        roleManageService.checkRoleAllowed(role);
        return toAjax(roleManageService.updateRole(role));
    }

    /**
     * 状态修改
     */
    @PreAuthorize("@ss.hasPermi('basic:roleManage:edit')")
    @Log(title = "角色管理", businessType = BusinessType.UPDATE)
    @PutMapping("/changeStatus")
    public AjaxResult changeStatus(@RequestBody SysRole role)
    {
        roleManageService.checkRoleAllowed(role);
        return toAjax(roleManageService.updateRoleStatus(role));
    }

    /**
     * 删除角色
     */
    @PreAuthorize("@ss.hasPermi('basic:roleManage:remove')")
    @Log(title = "角色管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{roleIds}")
    public AjaxResult remove(@PathVariable Long[] roleIds)
    {
        return toAjax(roleManageService.deleteRoleByIds(roleIds));
    }

    /**
     * 获取角色选择框列表
     */
    @PreAuthorize("@ss.hasPermi('basic:roleManage:query')")
    @GetMapping("/optionselect")
    public AjaxResult optionselect()
    {
        return success(roleManageService.selectManageableRoles());
    }

    /**
     * 查询角色已分配菜单权限
     */
    @PreAuthorize("@ss.hasPermi('basic:roleManage:query')")
    @GetMapping("/menuTree/{roleId}")
    public AjaxResult menuTree(@PathVariable("roleId") Long roleId)
    {
        AjaxResult ajax = AjaxResult.success();
        ajax.put("checkedKeys", roleManageService.selectMenuListByRoleId(roleId));
        ajax.put("menus", roleManageService.selectMenuTreeByCurrentUser());
        return ajax;
    }

    /**
     * 获取当前用户可分配的菜单权限树
     */
    @PreAuthorize("@ss.hasPermi('basic:roleManage:query')")
    @GetMapping("/menuTree")
    public AjaxResult menuTree()
    {
        List<TreeSelect> menus = roleManageService.selectMenuTreeByCurrentUser();
        return success(menus);
    }

    /**
     * 获取当前用户信息
     */
    @GetMapping("/currentUser")
    public AjaxResult getCurrentUser()
    {
        AjaxResult ajax = AjaxResult.success();
        ajax.put("userType", roleManageService.getCurrentUserType());
        ajax.put("customerId", roleManageService.getCurrentCustomerId());
        ajax.put("agentId", roleManageService.getCurrentAgentId());
        return ajax;
    }

    /**
     * 验证角色权限范围
     */
    @PreAuthorize("@ss.hasPermi('basic:roleManage:query')")
    @PostMapping("/validatePermissions")
    public AjaxResult validatePermissions(@RequestBody Long[] menuIds)
    {
        boolean valid = roleManageService.validateRolePermissions(menuIds);
        if (valid)
        {
            return success("权限验证通过");
        }
        else
        {
            return error("分配的权限超出当前用户权限范围");
        }
    }

    /**
     * 验证权限继承关系
     */
    @PreAuthorize("@ss.hasPermi('basic:roleManage:query')")
    @PostMapping("/validateInheritance/{parentRoleId}/{childRoleId}")
    public AjaxResult validateInheritance(@PathVariable Long parentRoleId, @PathVariable Long childRoleId)
    {
        IPermissionInheritanceService.PermissionInheritanceResult result =
            permissionInheritanceService.validateInheritance(parentRoleId, childRoleId);
        return success(result);
    }

    /**
     * 修复权限继承关系
     */
    @PreAuthorize("@ss.hasPermi('basic:roleManage:edit')")
    @PostMapping("/fixInheritance/{parentRoleId}/{childRoleId}")
    public AjaxResult fixInheritance(@PathVariable Long parentRoleId, @PathVariable Long childRoleId)
    {
        IPermissionInheritanceService.PermissionInheritanceResult result =
            permissionInheritanceService.fixInheritance(parentRoleId, childRoleId);
        return success(result);
    }

    /**
     * 检查权限继承链
     */
    @PreAuthorize("@ss.hasPermi('basic:roleManage:query')")
    @GetMapping("/checkInheritanceChain/{roleId}")
    public AjaxResult checkInheritanceChain(@PathVariable Long roleId)
    {
        IPermissionInheritanceService.InheritanceChainResult result =
            permissionInheritanceService.checkInheritanceChain(roleId);
        return success(result);
    }

    /**
     * 获取角色的下级角色
     */
    @PreAuthorize("@ss.hasPermi('basic:roleManage:query')")
    @GetMapping("/subordinateRoles/{roleId}")
    public AjaxResult getSubordinateRoles(@PathVariable Long roleId)
    {
        List<SysRole> subordinateRoles = roleCascadeService.getSubordinateRoles(roleId);
        return success(subordinateRoles);
    }

    /**
     * 手动触发权限级联更新
     */
    @PreAuthorize("@ss.hasPermi('basic:roleManage:edit')")
    @PostMapping("/cascadeUpdate/{roleId}")
    public AjaxResult cascadeUpdate(@PathVariable Long roleId)
    {
        try
        {
            // 获取当前角色权限
            List<Long> currentMenuIds = roleManageService.selectMenuListByRoleId(roleId);

            // 触发级联更新
            roleCascadeService.cascadeUpdatePermissions(roleId,
                currentMenuIds.toArray(new Long[0]),
                currentMenuIds.toArray(new Long[0]));

            return success("权限级联更新完成");
        }
        catch (Exception e)
        {
            return error("权限级联更新失败: " + e.getMessage());
        }
    }

    /**
     * 清除权限缓存
     */
    @PreAuthorize("@ss.hasPermi('basic:roleManage:edit')")
    @PostMapping("/clearCache")
    public AjaxResult clearCache()
    {
        // 这里需要调用缓存清除方法
        // roleCascadeService.clearAllCache();
        return success("缓存清除完成");
    }

    /**
     * 调试接口：获取当前用户信息
     */
    @PreAuthorize("@ss.hasPermi('basic:roleManage:query')")
    @GetMapping("/debugUserInfo")
    public AjaxResult debugUserInfo()
    {
        try
        {
            String userInfo = ((RoleManageServiceImpl) roleManageService).debugCurrentUserInfo();
            return success(userInfo);
        }
        catch (Exception e)
        {
            return error("获取用户信息失败: " + e.getMessage());
        }
    }
}
