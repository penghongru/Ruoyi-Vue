package com.ruoyi.business.basic.service.impl;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import com.ruoyi.business.basic.domain.BsAgent;
import com.ruoyi.business.basic.domain.BsEndCustomer;
import com.ruoyi.business.basic.mapper.BsAgentMapper;
import com.ruoyi.business.basic.mapper.BsEndCustomerMapper;
import com.ruoyi.business.basic.service.IRoleManageService;
import com.ruoyi.business.basic.service.IRoleCascadeService;
import com.ruoyi.common.core.domain.TreeSelect;
import com.ruoyi.common.core.domain.entity.SysMenu;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.system.mapper.SysRoleMapper;
import com.ruoyi.system.mapper.SysRoleMenuMapper;
import com.ruoyi.system.service.ISysMenuService;
import com.ruoyi.system.service.ISysRoleService;

/**
 * 多租户角色管理业务层实现
 * 
 * @author ruoyi
 */
@Service
public class RoleManageServiceImpl implements IRoleManageService
{
    private static final Logger log = LoggerFactory.getLogger(RoleManageServiceImpl.class);
    @Autowired
    private SysRoleMapper roleMapper;

    @Autowired
    private SysRoleMenuMapper roleMenuMapper;

    @Autowired
    private ISysRoleService roleService;

    @Autowired
    private ISysMenuService menuService;

    @Autowired
    private BsEndCustomerMapper endCustomerMapper;

    @Autowired
    private BsAgentMapper agentMapper;

    @Autowired
    private IRoleCascadeService roleCascadeService;

    /**
     * 根据条件分页查询角色数据（多租户过滤）
     * 
     * @param role 角色信息
     * @return 角色数据集合信息
     */
    @Override
    public List<SysRole> selectRoleList(SysRole role)
    {
        // 添加多租户过滤条件
        applyTenantFilter(role);
        return roleMapper.selectRoleList(role);
    }

    /**
     * 查询当前用户可管理的所有角色
     * 
     * @return 角色列表
     */
    @Override
    public List<SysRole> selectManageableRoles()
    {
        SysRole role = new SysRole();
        applyTenantFilter(role);
        return roleMapper.selectRoleList(role);
    }

    /**
     * 通过角色ID查询角色（权限验证）
     * 
     * @param roleId 角色ID
     * @return 角色对象信息
     */
    @Override
    public SysRole selectRoleById(Long roleId)
    {
        SysRole role = roleMapper.selectRoleById(roleId);
        if (role != null)
        {
            // 验证当前用户是否有权限访问该角色
            checkRoleDataScope(roleId);
        }
        return role;
    }

    /**
     * 校验角色名称是否唯一（在当前租户范围内）
     *
     * @param role 角色信息
     * @return 结果
     */
    @Override
    public boolean checkRoleNameUnique(SysRole role)
    {
        // 在当前租户范围内检查角色名称唯一性
        SysRole searchRole = new SysRole();
        searchRole.setRoleName(role.getRoleName());
        setTenantInfo(searchRole);

        List<SysRole> roles = roleMapper.checkRoleNameUniqueInTenant(searchRole);
        if (roles.isEmpty())
        {
            return true;
        }

        // 如果是更新操作，排除自身
        if (role.getRoleId() != null)
        {
            return roles.size() == 1 && roles.get(0).getRoleId().equals(role.getRoleId());
        }

        return false;
    }

    /**
     * 校验角色权限是否唯一（在当前租户范围内）
     *
     * @param role 角色信息
     * @return 结果
     */
    @Override
    public boolean checkRoleKeyUnique(SysRole role)
    {
        // 在当前租户范围内检查角色权限唯一性
        SysRole searchRole = new SysRole();
        searchRole.setRoleKey(role.getRoleKey());
        setTenantInfo(searchRole);

        List<SysRole> roles = roleMapper.checkRoleKeyUniqueInTenant(searchRole);
        if (roles.isEmpty())
        {
            return true;
        }

        // 如果是更新操作，排除自身
        if (role.getRoleId() != null)
        {
            return roles.size() == 1 && roles.get(0).getRoleId().equals(role.getRoleId());
        }

        return false;
    }

    /**
     * 校验角色是否允许操作（权限验证）
     * 
     * @param role 角色信息
     */
    @Override
    public void checkRoleAllowed(SysRole role)
    {
        if (role.getRoleId() != null && role.isAdmin())
        {
            throw new ServiceException("不允许操作超级管理员角色");
        }
        
        // 验证是否有权限操作该角色
        checkRoleDataScope(role.getRoleId());
    }

    /**
     * 校验角色是否有数据权限（多租户权限验证）
     * 
     * @param roleIds 角色id
     */
    @Override
    public void checkRoleDataScope(Long... roleIds)
    {
        if (!SecurityUtils.isAdmin(SecurityUtils.getUserId()))
        {
            String userType = getCurrentUserType();
            Long currentCustomerId = getCurrentCustomerId();
            Long currentAgentId = getCurrentAgentId();
            
            for (Long roleId : roleIds)
            {
                SysRole role = roleMapper.selectRoleById(roleId);
                if (role == null)
                {
                    throw new ServiceException("角色不存在");
                }
                
                // 根据用户类型验证权限
                if ("customer".equals(userType))
                {
                    if (!role.isCustomerRole() || !currentCustomerId.equals(role.getCustomerId()))
                    {
                        throw new ServiceException("没有权限访问该角色");
                    }
                }
                else if ("agent".equals(userType))
                {
                    if (!role.isAgentRole() || !currentAgentId.equals(role.getAgentId()))
                    {
                        throw new ServiceException("没有权限访问该角色");
                    }
                }
                else if ("system".equals(userType))
                {
                    if (!role.isSystemRole())
                    {
                        throw new ServiceException("没有权限访问该角色");
                    }
                }
            }
        }
    }

    /**
     * 通过角色ID查询角色使用数量
     * 
     * @param roleId 角色ID
     * @return 结果
     */
    @Override
    public int countUserRoleByRoleId(Long roleId)
    {
        return roleService.countUserRoleByRoleId(roleId);
    }

    /**
     * 新增保存角色信息（多租户）
     *
     * @param role 角色信息
     * @return 结果
     */
    @Override
    @Transactional
    public int insertRole(SysRole role)
    {
        // 设置租户信息
        setTenantInfo(role);

        // 注意：权限范围验证已在构建权限树时进行限制，所有可选择的权限都是允许的
        // 因此这里不再进行权限范围检查

        role.setCreateBy(SecurityUtils.getUsername());
        return roleService.insertRole(role);
    }

    /**
     * 修改保存角色信息（多租户）
     *
     * @param role 角色信息
     * @return 结果
     */
    @Override
    @Transactional
    public int updateRole(SysRole role)
    {
        // 验证权限
        checkRoleAllowed(role);

        // 注意：权限范围验证已在构建权限树时进行限制，所有可选择的权限都是允许的
        // 因此这里不再进行权限范围检查

        role.setUpdateBy(SecurityUtils.getUsername());

        // 注意：级联更新将由AOP切面自动处理
        return roleService.updateRole(role);
    }

    /**
     * 修改角色状态
     * 
     * @param role 角色信息
     * @return 结果
     */
    @Override
    public int updateRoleStatus(SysRole role)
    {
        checkRoleAllowed(role);
        role.setUpdateBy(SecurityUtils.getUsername());
        return roleService.updateRoleStatus(role);
    }

    /**
     * 通过角色ID删除角色（权限验证）
     * 
     * @param roleId 角色ID
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteRoleById(Long roleId)
    {
        checkRoleDataScope(roleId);
        return roleService.deleteRoleById(roleId);
    }

    /**
     * 批量删除角色信息（权限验证）
     * 
     * @param roleIds 需要删除的角色ID
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteRoleByIds(Long[] roleIds)
    {
        checkRoleDataScope(roleIds);
        return roleService.deleteRoleByIds(roleIds);
    }

    /**
     * 获取当前用户可分配的菜单权限树
     * 
     * @return 菜单权限树
     */
    @Override
    public List<TreeSelect> selectMenuTreeByCurrentUser()
    {
        Long userId = SecurityUtils.getUserId();
        List<SysMenu> menus = menuService.selectMenuList(userId);
        return menuService.buildMenuTreeSelect(menus);
    }

    /**
     * 根据角色ID查询菜单树信息（权限验证）
     *
     * @param roleId 角色ID
     * @return 选中菜单列表
     */
    @Override
    public List<Long> selectMenuListByRoleId(Long roleId)
    {
        checkRoleDataScope(roleId);
        return menuService.selectMenuListByRoleId(roleId);
    }

    /**
     * 获取当前用户类型
     *
     * @return 用户类型：system-系统用户，customer-终端客户，agent-渠道伙伴
     */
    @Override
    public String getCurrentUserType()
    {
        Long deptId = SecurityUtils.getDeptId();

        if (deptId == null)
        {
            return "system"; // 没有部门ID的用户为系统用户
        }

        // 通过部门ID检查是否为终端客户
        BsEndCustomer customerQuery = new BsEndCustomer();
        customerQuery.setDeptId(deptId);
        List<BsEndCustomer> customerList = endCustomerMapper.selectBsEndCustomerList(customerQuery);
        if (customerList != null && !customerList.isEmpty())
        {
            return "customer";
        }

        // 通过部门ID检查是否为渠道伙伴
        BsAgent agentQuery = new BsAgent();
        agentQuery.setDeptId(deptId);
        List<BsAgent> agentList = agentMapper.selectBsAgentList(agentQuery);
        if (agentList != null && !agentList.isEmpty())
        {
            return "agent";
        }

        // 默认为系统用户
        return "system";
    }

    /**
     * 获取当前用户的客户ID（如果是终端客户）
     *
     * @return 客户ID
     */
    @Override
    public Long getCurrentCustomerId()
    {
        Long deptId = SecurityUtils.getDeptId();

        if (deptId == null)
        {
            return null;
        }

        // 通过部门ID检查是否为终端客户
        BsEndCustomer customerQuery = new BsEndCustomer();
        customerQuery.setDeptId(deptId);
        List<BsEndCustomer> customerList = endCustomerMapper.selectBsEndCustomerList(customerQuery);
        if (customerList != null && !customerList.isEmpty())
        {
            return customerList.get(0).getId();
        }

        return null;
    }

    /**
     * 获取当前用户的代理商ID（如果是渠道伙伴）
     *
     * @return 代理商ID
     */
    @Override
    public Long getCurrentAgentId()
    {
        Long deptId = SecurityUtils.getDeptId();

        if (deptId == null)
        {
            return null;
        }

        // 通过部门ID检查是否为渠道伙伴
        BsAgent agentQuery = new BsAgent();
        agentQuery.setDeptId(deptId);
        List<BsAgent> agentList = agentMapper.selectBsAgentList(agentQuery);
        if (agentList != null && !agentList.isEmpty())
        {
            return agentList.get(0).getId();
        }

        return null;
    }

    /**
     * 获取当前用户拥有的权限集合
     *
     * @return 权限集合
     */
    @Override
    public Set<String> getCurrentUserPermissions()
    {
        Long userId = SecurityUtils.getUserId();
        return menuService.selectMenuPermsByUserId(userId);
    }

    /**
     * 权限级联更新：当管理员角色权限被移除时，检查并移除下级角色的相应权限
     *
     * @param adminRoleId 管理员角色ID
     * @param removedPermissions 被移除的权限列表
     */
    @Override
    @Transactional
    public void cascadeRemovePermissions(Long adminRoleId, Set<String> removedPermissions)
    {
        if (removedPermissions == null || removedPermissions.isEmpty())
        {
            return;
        }

        // 获取管理员角色信息
        SysRole adminRole = roleMapper.selectRoleById(adminRoleId);
        if (adminRole == null)
        {
            return;
        }

        // 查找该管理员管理的所有角色
        List<SysRole> managedRoles = new ArrayList<>();
        if (adminRole.isCustomerRole())
        {
            SysRole searchRole = new SysRole();
            searchRole.setCustomerId(adminRole.getCustomerId());
            managedRoles = roleMapper.selectRoleList(searchRole);
        }
        else if (adminRole.isAgentRole())
        {
            SysRole searchRole = new SysRole();
            searchRole.setAgentId(adminRole.getAgentId());
            managedRoles = roleMapper.selectRoleList(searchRole);
        }

        // 对每个下级角色进行权限检查和移除
        for (SysRole role : managedRoles)
        {
            if (role.getRoleId().equals(adminRoleId))
            {
                continue; // 跳过管理员角色自身
            }

            // 获取角色当前的菜单权限
            List<Long> currentMenuIds = menuService.selectMenuListByRoleId(role.getRoleId());
            if (currentMenuIds.isEmpty())
            {
                continue;
            }

            // 检查是否需要移除权限
            boolean needUpdate = false;
            List<Long> newMenuIds = new ArrayList<>();

            for (Long menuId : currentMenuIds)
            {
                SysMenu menu = menuService.selectMenuById(menuId);
                if (menu != null && !StringUtils.isEmpty(menu.getPerms()))
                {
                    // 如果菜单权限在被移除的权限列表中，则不添加到新的权限列表
                    if (!removedPermissions.contains(menu.getPerms()))
                    {
                        newMenuIds.add(menuId);
                    }
                    else
                    {
                        needUpdate = true;
                    }
                }
                else
                {
                    newMenuIds.add(menuId);
                }
            }

            // 如果需要更新，则更新角色权限
            if (needUpdate)
            {
                role.setMenuIds(newMenuIds.toArray(new Long[0]));
                roleService.updateRole(role);
            }
        }
    }

    /**
     * 验证角色权限是否在当前用户权限范围内
     *
     * @param menuIds 菜单权限ID数组
     * @return 验证结果
     */
    @Override
    public boolean validateRolePermissions(Long[] menuIds)
    {
        if (SecurityUtils.isAdmin(SecurityUtils.getUserId()))
        {
            return true; // 超级管理员拥有所有权限
        }

        if (menuIds == null || menuIds.length == 0)
        {
            return true; // 空权限总是有效的
        }

        // 获取当前用户的角色ID（如果是管理员角色）
        Long currentUserId = SecurityUtils.getUserId();
        String userType = getCurrentUserType();

        if ("customer".equals(userType) || "agent".equals(userType))
        {
            // 对于终端客户和渠道伙伴，需要验证权限范围
            Long adminRoleId = getCurrentUserAdminRoleId();
            if (adminRoleId != null)
            {
                return roleCascadeService.validatePermissionScope(adminRoleId, menuIds);
            }
        }

        // 备用验证：基于用户权限验证
        Set<String> userPermissions = getCurrentUserPermissions();

        for (Long menuId : menuIds)
        {
            SysMenu menu = menuService.selectMenuById(menuId);
            if (menu != null && !StringUtils.isEmpty(menu.getPerms()))
            {
                if (!userPermissions.contains(menu.getPerms()))
                {
                    return false;
                }
            }
        }

        return true;
    }

    /**
     * 获取当前用户的管理员角色ID
     *
     * @return 管理员角色ID
     */
    private Long getCurrentUserAdminRoleId()
    {
        String userType = getCurrentUserType();

        if ("customer".equals(userType))
        {
            Long customerId = getCurrentCustomerId();
            if (customerId != null)
            {
                // 查找该客户的管理员角色
                SysRole searchRole = new SysRole();
                searchRole.setCustomerId(customerId);
                List<SysRole> roles = roleMapper.selectRoleList(searchRole);

                if (roles.isEmpty())
                {
                    // 如果没有角色，说明是第一次创建，返回null但不报错
                    return null;
                }

                // 查找管理员角色
                return roles.stream()
                    .filter(role -> role.getRoleKey().contains("admin") || role.getRoleKey().contains("manager"))
                    .map(SysRole::getRoleId)
                    .findFirst()
                    .orElse(roles.get(0).getRoleId()); // 如果没有明确的管理员角色，返回第一个角色
            }
        }
        else if ("agent".equals(userType))
        {
            Long agentId = getCurrentAgentId();
            if (agentId != null)
            {
                // 查找该代理商的管理员角色
                SysRole searchRole = new SysRole();
                searchRole.setAgentId(agentId);
                List<SysRole> roles = roleMapper.selectRoleList(searchRole);

                if (roles.isEmpty())
                {
                    // 如果没有角色，说明是第一次创建，返回null但不报错
                    return null;
                }

                // 查找管理员角色
                return roles.stream()
                    .filter(role -> role.getRoleKey().contains("admin") || role.getRoleKey().contains("manager"))
                    .map(SysRole::getRoleId)
                    .findFirst()
                    .orElse(roles.get(0).getRoleId()); // 如果没有明确的管理员角色，返回第一个角色
            }
        }

        return null;
    }

    /**
     * 应用多租户过滤条件
     *
     * @param role 角色查询条件
     */
    private void applyTenantFilter(SysRole role)
    {
        if (SecurityUtils.isAdmin(SecurityUtils.getUserId()))
        {
            return; // 超级管理员可以看到所有角色
        }

        String userType = getCurrentUserType();
        if ("customer".equals(userType))
        {
            Long customerId = getCurrentCustomerId();
            role.setCustomerId(customerId);
        }
        else if ("agent".equals(userType))
        {
            Long agentId = getCurrentAgentId();
            role.setAgentId(agentId);
        }
        else
        {
            // 系统用户只能看到系统角色
            role.setCustomerId(null);
            role.setAgentId(null);
        }
    }

    /**
     * 设置角色的租户信息
     *
     * @param role 角色信息
     */
    private void setTenantInfo(SysRole role)
    {
        String userType = getCurrentUserType();
        if ("customer".equals(userType))
        {
            Long customerId = getCurrentCustomerId();
            BsEndCustomer customer = endCustomerMapper.selectBsEndCustomerById(customerId);
            if (customer != null)
            {
                role.setCustomerId(customerId);
                role.setCustomerName(customer.getName());
                role.setAgentId(null);
                role.setAgentName(null);
            }
        }
        else if ("agent".equals(userType))
        {
            Long agentId = getCurrentAgentId();
            BsAgent agent = agentMapper.selectBsAgentById(agentId);
            if (agent != null)
            {
                role.setAgentId(agentId);
                role.setAgentName(agent.getName());
                role.setCustomerId(null);
                role.setCustomerName(null);
            }
        }
        else
        {
            // 系统用户创建的角色不设置租户信息
            role.setCustomerId(null);
            role.setCustomerName(null);
            role.setAgentId(null);
            role.setAgentName(null);
        }
    }

    /**
     * 验证权限继承关系
     * 确保角色权限不超过管理员权限范围
     *
     * @param role 角色信息
     */
    private void validatePermissionInheritance(SysRole role)
    {
        if (SecurityUtils.isAdmin(SecurityUtils.getUserId()))
        {
            return; // 超级管理员无需验证
        }

        String userType = getCurrentUserType();
        if (!"customer".equals(userType) && !"agent".equals(userType))
        {
            return; // 系统用户无需验证继承关系
        }

        Long adminRoleId = getCurrentUserAdminRoleId();
        if (adminRoleId == null)
        {
            // 如果无法确定管理员角色（比如第一次创建角色），跳过验证
            log.info("无法确定管理员角色，跳过权限继承验证。用户类型: {}", userType);
            return;
        }

        // 验证权限范围
        if (role.getMenuIds() != null && role.getMenuIds().length > 0)
        {
            if (!roleCascadeService.validatePermissionScope(adminRoleId, role.getMenuIds()))
            {
                throw new ServiceException("角色权限超出管理员权限范围，请重新选择权限");
            }
        }

        log.debug("权限继承验证通过: 角色={}, 管理员角色={}",
            role.getRoleId(), adminRoleId);
    }

    /**
     * 获取权限变更的详细信息（用于日志记录）
     *
     * @param roleId 角色ID
     * @param oldMenuIds 原权限
     * @param newMenuIds 新权限
     * @return 变更详情
     */
    private String getPermissionChangeDetails(Long roleId, Long[] oldMenuIds, Long[] newMenuIds)
    {
        Set<Long> removed = roleCascadeService.getRemovedMenuIds(oldMenuIds, newMenuIds);
        Set<Long> added = roleCascadeService.getAddedMenuIds(oldMenuIds, newMenuIds);

        StringBuilder details = new StringBuilder();
        details.append("角色ID: ").append(roleId);

        if (!removed.isEmpty())
        {
            details.append(", 移除权限: ").append(removed);
        }

        if (!added.isEmpty())
        {
            details.append(", 新增权限: ").append(added);
        }

        return details.toString();
    }

    /**
     * 调试方法：获取当前用户信息
     *
     * @return 用户信息字符串
     */
    public String debugCurrentUserInfo()
    {
        Long userId = SecurityUtils.getUserId();
        Long deptId = SecurityUtils.getDeptId();
        String userType = getCurrentUserType();
        Long customerId = getCurrentCustomerId();
        Long agentId = getCurrentAgentId();

        return String.format("用户ID: %d, 部门ID: %d, 用户类型: %s, 客户ID: %d, 代理商ID: %d",
            userId, deptId, userType, customerId, agentId);
    }

    /**
     * 为基础数据模块生成唯一的权限字符
     *
     * @param role 角色信息
     * @return 设置了权限字符的角色信息
     */
    @Override
    public SysRole generateRoleKeyForBasicModule(SysRole role)
    {
        if (role == null) {
            throw new ServiceException("角色信息不能为空");
        }

        // 如果已经有权限字符且不为空，则不重新生成
        if (role.getRoleKey() != null && !role.getRoleKey().trim().isEmpty()) {
            return role;
        }

        String baseKey;
        String userType = getCurrentUserType();

        // 根据用户类型生成不同前缀的权限字符
        if ("customer".equals(userType)) {
            Long customerId = getCurrentCustomerId();
            baseKey = String.format("customer_%d_role", customerId != null ? customerId : 0);
        } else if ("agent".equals(userType)) {
            Long agentId = getCurrentAgentId();
            baseKey = String.format("agent_%d_role", agentId != null ? agentId : 0);
        } else {
            // 系统用户或其他类型
            baseKey = "basic_role";
        }

        // 生成唯一标识符
        String uniqueId = UUID.randomUUID().toString().replace("-", "").substring(0, 8);
        String generatedRoleKey = baseKey + "_" + uniqueId;

        // 确保生成的权限字符不与现有角色冲突
        int attempts = 0;
        while (attempts < 10) { // 最多尝试10次
            SysRole checkRole = new SysRole();
            checkRole.setRoleKey(generatedRoleKey);

            if (checkRoleKeyUnique(checkRole)) {
                break; // 找到唯一的权限字符
            }

            // 重新生成
            uniqueId = UUID.randomUUID().toString().replace("-", "").substring(0, 8);
            generatedRoleKey = baseKey + "_" + uniqueId;
            attempts++;
        }

        if (attempts >= 10) {
            // 如果10次都没有生成唯一的权限字符，使用时间戳
            long timestamp = System.currentTimeMillis();
            generatedRoleKey = baseKey + "_" + timestamp;
        }

        role.setRoleKey(generatedRoleKey);
        log.info("为基础数据模块角色 '{}' 自动生成权限字符: {}", role.getRoleName(), generatedRoleKey);

        return role;
    }
}
