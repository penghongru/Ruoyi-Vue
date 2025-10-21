package com.ruoyi.web.controller.system;

import com.ruoyi.business.basic.service.IRoleManageService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.mapper.SysUserMapper;
import com.ruoyi.system.service.ISysDeptService;
import com.ruoyi.system.service.ISysPostService;
import com.ruoyi.system.service.ISysRoleService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.utils.BelongUtil;
import org.apache.commons.lang3.ArrayUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 用户信息
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/system/user")
public class SysUserController extends BaseController {
    @Autowired
    private ISysUserService userService;

    @Autowired
    private ISysRoleService roleService;

    @Autowired
    private ISysDeptService deptService;

    @Autowired
    private ISysPostService postService;
    @Autowired
    private IRoleManageService roleManageService;
    @Resource
    private BelongUtil belongUtil;

    @Autowired
    private SysUserMapper userMapper;

    /**
     * 获取用户列表
     */
    @GetMapping("/list")
    public TableDataInfo list(SysUser user) {
        startPage();
        List<SysUser> list = userService.selectUserList(user);
        return getDataTable(list);
    }

    @Log(title = "用户管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysUser user) {
        List<SysUser> list = userService.selectUserList(user);
        ExcelUtil<SysUser> util = new ExcelUtil<SysUser>(SysUser.class);
        util.exportExcel(response, list, "用户数据");
    }

    @Log(title = "用户管理", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception {
        ExcelUtil<SysUser> util = new ExcelUtil<SysUser>(SysUser.class);
        List<SysUser> userList = util.importExcel(file.getInputStream());
        String operName = getUsername();
        String message = userService.importUser(userList, updateSupport, operName);
        return success(message);
    }

    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil<SysUser> util = new ExcelUtil<SysUser>(SysUser.class);
        util.importTemplateExcel(response, "用户数据");
    }

    /**
     * 根据用户编号获取详细信息
     */
    @GetMapping(value = {"/", "/{userId}"})
    public AjaxResult getInfo(@PathVariable(value = "userId", required = false) Long userId) {
        // 只有在userId不为null时才进行数据权限检查
//        if (StringUtils.isNotNull(userId)) {
//            userService.checkUserDataScope(userId);
//        }

        AjaxResult ajax = AjaxResult.success();
        List<SysRole> roles = roleService.selectRoleAll();

        // 检查是否为多租户用户，过滤角色列表
        Long currentDeptId = SecurityUtils.getDeptId();
        if (currentDeptId != null && !SysUser.isAdmin(SecurityUtils.getUserId())) {
            SysRole role = new SysRole();
            BelongUtil.belongSet(role, belongUtil.getBelong());
            roles = roleManageService.selectRoleList(role);
        }

        ajax.put("roles", SysUser.isAdmin(userId) ? roles : roles.stream().filter(r -> !r.isAdmin()).collect(Collectors.toList()));
        ajax.put("posts", postService.selectPostAll());
        if (StringUtils.isNotNull(userId)) {
            SysUser sysUser = userService.selectUserById(userId);
            ajax.put(AjaxResult.DATA_TAG, sysUser);
            ajax.put("postIds", postService.selectPostListByUserId(userId));
            ajax.put("roleIds", sysUser.getRoles().stream().map(SysRole::getRoleId).collect(Collectors.toList()));
        }
        return ajax;
    }

    /**
     * 新增用户
     */
    @Log(title = "用户管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody SysUser user) {
        deptService.checkDeptDataScope(user.getDeptId());
        roleService.checkRoleDataScope(user.getRoleIds());
        if (!userService.checkUserNameUnique(user)) {
            return error("新增用户'" + user.getUserName() + "'失败，登录账号已存在");
        } else if (StringUtils.isNotEmpty(user.getPhonenumber()) && !userService.checkPhoneUnique(user)) {
            return error("新增用户'" + user.getUserName() + "'失败，手机号码已存在");
        } else if (StringUtils.isNotEmpty(user.getEmail()) && !userService.checkEmailUnique(user)) {
            return error("新增用户'" + user.getUserName() + "'失败，邮箱账号已存在");
        }
        user.setCreateBy(getUsername());
        user.setPassword(SecurityUtils.encryptPassword(user.getPassword()));
        int affect = userService.insertUser(user);
        return AjaxResult.success(user);
    }

    /**
     * 修改用户
     */
    @Log(title = "用户管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody SysUser user) {
        // userService.checkUserAllowed(user);
        // userService.checkUserDataScope(user.getUserId());
        // deptService.checkDeptDataScope(user.getDeptId());
        // roleService.checkRoleDataScope(user.getRoleIds());
        if (!userService.checkUserNameUnique(user)) {
            return error("修改用户'" + user.getUserName() + "'失败，登录账号已存在");
        } else if (StringUtils.isNotEmpty(user.getPhonenumber()) && !userService.checkPhoneUnique(user)) {
            return error("修改用户'" + user.getUserName() + "'失败，手机号码已存在");
        } else if (StringUtils.isNotEmpty(user.getEmail()) && !userService.checkEmailUnique(user)) {
            return error("修改用户'" + user.getUserName() + "'失败，邮箱账号已存在");
        }
        user.setUpdateBy(getUsername());
        return toAjax(userService.updateUser(user));
    }

    /**
     * 删除用户
     */
    @Log(title = "用户管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{userIds}")
    public AjaxResult remove(@PathVariable Long[] userIds) {
        if (ArrayUtils.contains(userIds, getUserId())) {
            return error("当前用户不能删除");
        }
        return toAjax(userService.deleteUserByIds(userIds));
    }

    /**
     * 重置密码
     */
    @Log(title = "用户管理", businessType = BusinessType.UPDATE)
    @PutMapping("/resetPwd")
    public AjaxResult resetPwd(@RequestBody SysUser user) {
        userService.checkUserAllowed(user);
        userService.checkUserDataScope(user.getUserId());
        user.setPassword(SecurityUtils.encryptPassword(user.getPassword()));
        user.setUpdateBy(getUsername());
        return toAjax(userService.resetPwd(user));
    }

    /**
     * 状态修改
     */
    @Log(title = "用户管理", businessType = BusinessType.UPDATE)
    @PutMapping("/changeStatus")
    public AjaxResult changeStatus(@RequestBody SysUser user) {
        userService.checkUserAllowed(user);
        userService.checkUserDataScope(user.getUserId());
        user.setUpdateBy(getUsername());
        return toAjax(userService.updateUserStatus(user));
    }

    /**
     * 根据用户编号获取授权角色
     */
    @GetMapping("/authRole/{userId}")
    public AjaxResult authRole(@PathVariable("userId") Long userId) {
        AjaxResult ajax = AjaxResult.success();
        SysUser user = userService.selectUserById(userId);
        List<SysRole> roles = roleService.selectRolesByUserId(userId);
        ajax.put("user", user);
        ajax.put("roles", SysUser.isAdmin(userId) ? roles : roles.stream().filter(r -> !r.isAdmin()).collect(Collectors.toList()));
        return ajax;
    }

    /**
     * 用户授权角色
     */
    @Log(title = "用户管理", businessType = BusinessType.GRANT)
    @PutMapping("/authRole")
    public AjaxResult insertAuthRole(Long userId, Long[] roleIds) {
        userService.checkUserDataScope(userId);
        roleService.checkRoleDataScope(roleIds);
        userService.insertUserAuth(userId, roleIds);
        return success();
    }

    /**
     * 获取部门树列表
     */
    @GetMapping("/deptTree")
    public AjaxResult deptTree(SysDept dept) {
        // 检查是否为多租户用户（通过部门ID判断）
        Long currentDeptId = SecurityUtils.getDeptId();
        if (currentDeptId != null && !SysUser.isAdmin(SecurityUtils.getUserId())) {
            // 多租户用户：只返回自己的部门
            dept.setDeptId(currentDeptId);
            List<SysDept> deptList = deptService.selectDeptList(dept);
            return success(deptService.buildDeptTreeSelect(deptList));
        }

        // 系统用户：返回完整的部门树
        return success(deptService.selectDeptTreeList(dept));
    }

    /**
     * 获取当前用户租户信息（调试用）
     */
    @GetMapping("/tenantInfo")
    public AjaxResult getTenantInfo() {
        AjaxResult ajax = AjaxResult.success();
        Long currentDeptId = SecurityUtils.getDeptId();
        Long currentUserId = SecurityUtils.getUserId();

        ajax.put("currentUserId", currentUserId);
        ajax.put("currentDeptId", currentDeptId);
        ajax.put("isAdmin", SysUser.isAdmin(currentUserId));
        ajax.put("isTenantUser", currentDeptId != null && !SysUser.isAdmin(currentUserId));

        return ajax;
    }

    /**
     * 获取租户管理员的大屏配置
     * 用于员工新增时默认继承管理员的大屏配置
     */
    @GetMapping("/getAdminDashboardFlag")
    public AjaxResult getAdminDashboardFlag() {
        try {
            // 获取当前用户的部门ID（租户ID）
            Long currentDeptId = SecurityUtils.getDeptId();
            if (currentDeptId == null) {
                return error("无法获取当前用户部门信息");
            }

            // 查询该部门下的管理员用户（通常是第一个创建的用户或userId最小的用户）
            // 直接使用 Mapper 查询，绕过数据权限过滤
            SysUser queryUser = new SysUser();
            queryUser.setDeptId(currentDeptId);
            queryUser.setStatus("0"); // 只查询正常状态的用户
            List<SysUser> userList = userMapper.selectUserList(queryUser);

            if (userList == null || userList.isEmpty()) {
                return error("未找到租户管理员用户");
            }

            // 获取第一个用户（管理员）的大屏配置
            SysUser adminUser = userList.get(0);
            String dashboardFlag = adminUser.getDashboardFlag();

            AjaxResult ajax = AjaxResult.success();
            ajax.put("dashboardFlag", dashboardFlag != null ? dashboardFlag : "");
            ajax.put("adminUserName", adminUser.getNickName());
            return ajax;
        } catch (Exception e) {
            logger.error("获取租户管理员大屏配置失败", e);
            return error("获取租户管理员大屏配置失败：" + e.getMessage());
        }
    }
}
