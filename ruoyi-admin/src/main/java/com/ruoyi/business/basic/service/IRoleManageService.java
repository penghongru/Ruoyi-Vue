package com.ruoyi.business.basic.service;

import java.util.List;
import java.util.Set;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.core.domain.entity.SysMenu;
import com.ruoyi.common.core.domain.TreeSelect;

/**
 * 多租户角色管理业务层接口
 * 
 * @author ruoyi
 */
public interface IRoleManageService
{
    /**
     * 根据条件分页查询角色数据（多租户过滤）
     * 
     * @param role 角色信息
     * @return 角色数据集合信息
     */
    public List<SysRole> selectRoleList(SysRole role);

    /**
     * 查询当前用户可管理的所有角色
     * 
     * @return 角色列表
     */
    public List<SysRole> selectManageableRoles();

    /**
     * 通过角色ID查询角色（权限验证）
     * 
     * @param roleId 角色ID
     * @return 角色对象信息
     */
    public SysRole selectRoleById(Long roleId);

    /**
     * 校验角色名称是否唯一（在当前租户范围内）
     * 
     * @param role 角色信息
     * @return 结果
     */
    public boolean checkRoleNameUnique(SysRole role);

    /**
     * 校验角色权限是否唯一（在当前租户范围内）
     * 
     * @param role 角色信息
     * @return 结果
     */
    public boolean checkRoleKeyUnique(SysRole role);

    /**
     * 校验角色是否允许操作（权限验证）
     *
     * @param role 角色信息
     */
    public void checkRoleAllowed(SysRole role);

    /**
     * 为基础数据模块生成唯一的权限字符
     *
     * @param role 角色信息
     * @return 设置了权限字符的角色信息
     */
    public SysRole generateRoleKeyForBasicModule(SysRole role);

    /**
     * 校验角色是否有数据权限（多租户权限验证）
     * 
     * @param roleIds 角色id
     */
    public void checkRoleDataScope(Long... roleIds);

    /**
     * 通过角色ID查询角色使用数量
     * 
     * @param roleId 角色ID
     * @return 结果
     */
    public int countUserRoleByRoleId(Long roleId);

    /**
     * 新增保存角色信息（多租户）
     * 
     * @param role 角色信息
     * @return 结果
     */
    public int insertRole(SysRole role);

    /**
     * 修改保存角色信息（多租户）
     * 
     * @param role 角色信息
     * @return 结果
     */
    public int updateRole(SysRole role);

    /**
     * 修改角色状态
     * 
     * @param role 角色信息
     * @return 结果
     */
    public int updateRoleStatus(SysRole role);

    /**
     * 通过角色ID删除角色（权限验证）
     * 
     * @param roleId 角色ID
     * @return 结果
     */
    public int deleteRoleById(Long roleId);

    /**
     * 批量删除角色信息（权限验证）
     * 
     * @param roleIds 需要删除的角色ID
     * @return 结果
     */
    public int deleteRoleByIds(Long[] roleIds);

    /**
     * 获取当前用户可分配的菜单权限树
     * 
     * @return 菜单权限树
     */
    public List<TreeSelect> selectMenuTreeByCurrentUser();

    /**
     * 根据角色ID查询菜单树信息（权限验证）
     * 
     * @param roleId 角色ID
     * @return 选中菜单列表
     */
    public List<Long> selectMenuListByRoleId(Long roleId);

    /**
     * 获取当前用户类型
     * 
     * @return 用户类型：system-系统用户，customer-终端客户，agent-渠道伙伴
     */
    public String getCurrentUserType();

    /**
     * 获取当前用户的客户ID（如果是终端客户）
     * 
     * @return 客户ID
     */
    public Long getCurrentCustomerId();

    /**
     * 获取当前用户的代理商ID（如果是渠道伙伴）
     * 
     * @return 代理商ID
     */
    public Long getCurrentAgentId();

    /**
     * 获取当前用户拥有的权限集合
     * 
     * @return 权限集合
     */
    public Set<String> getCurrentUserPermissions();

    /**
     * 权限级联更新：当管理员角色权限被移除时，检查并移除下级角色的相应权限
     * 
     * @param adminRoleId 管理员角色ID
     * @param removedPermissions 被移除的权限列表
     */
    public void cascadeRemovePermissions(Long adminRoleId, Set<String> removedPermissions);

    /**
     * 验证角色权限是否在当前用户权限范围内
     * 
     * @param menuIds 菜单权限ID数组
     * @return 验证结果
     */
    public boolean validateRolePermissions(Long[] menuIds);
}
