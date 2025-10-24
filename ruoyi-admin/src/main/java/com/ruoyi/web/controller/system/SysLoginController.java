package com.ruoyi.web.controller.system;

import com.ruoyi.business.basic.domain.BsAgent;
import com.ruoyi.business.basic.domain.BsEndCustomer;
import com.ruoyi.business.basic.mapper.BsAgentMapper;
import com.ruoyi.business.basic.mapper.BsEndCustomerMapper;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysMenu;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginBody;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.framework.web.service.SysLoginService;
import com.ruoyi.framework.web.service.SysPermissionService;
import com.ruoyi.framework.web.service.TokenService;
import com.ruoyi.system.service.ISysMenuService;
import com.ruoyi.system.service.ISysUserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;
import java.util.Set;

/**
 * 登录验证
 * 参考文章:https://www.cnblogs.com/HumorChen/p/18039415
 * @author ruoyi
 */
@Api(tags = "用户登录")
@RestController
public class SysLoginController {
    private static final Logger log = LoggerFactory.getLogger(SysLoginController.class);

    @Resource
    private SysLoginService loginService;
    @Resource
    private ISysMenuService menuService;
    @Resource
    private SysPermissionService permissionService;
    @Resource
    private ISysUserService userService;
    @Resource
    private TokenService tokenService;
    @Resource
    private BsEndCustomerMapper endCustomerMapper;
    @Resource
    private BsAgentMapper agentMapper;

    @ApiOperation("登录方法")
    @PostMapping("/login")
    public AjaxResult login(@RequestBody LoginBody loginBody) {
        AjaxResult ajax = AjaxResult.success();
        // 生成令牌
        String token = loginService.login(loginBody.getUsername(), loginBody.getPassword(), loginBody.getCode(),
                loginBody.getUuid());
        ajax.put(Constants.TOKEN, token);
        return ajax;
    }

    @ApiOperation("微信公众号授权登录")
    @PostMapping("/wx/public/login/{code}")
    public AjaxResult wxPublicLogin(@ApiParam("微信网页授权码") @PathVariable("code") String code) {
        AjaxResult ajax = AjaxResult.success();
        // 生成令牌
        String token = loginService.wxPublicLogin(code);
        ajax.put(Constants.TOKEN, token);
        return ajax;
    }
    @ApiOperation("微信公众号授权登录")
    @PostMapping("/wx/public/slice/login/{code}")
    public AjaxResult wxPublicSliceLogin(@ApiParam("微信网页授权码") @PathVariable("code") String code) {
        AjaxResult ajax = AjaxResult.success();
        // 生成令牌
        String token = loginService.wxPublicSliceLogin(code);
        ajax.put(Constants.TOKEN, token);
        return ajax;
    }

    @ApiOperation("微信小程序授权登录")
    @PostMapping("/wx/program/login/{code}")
    public AjaxResult wxProgramLogin(@ApiParam("微信小程序授权码") @PathVariable("code") String code) {
        AjaxResult ajax = AjaxResult.success();
        // 生成令牌
        String token = loginService.wxProgramLogin(code);
        ajax.put(Constants.TOKEN, token);
        return ajax;
    }

    @ApiOperation("获取用户信息")
    @GetMapping("getInfo")
    public AjaxResult getInfo() {
        LoginUser loginUser = SecurityUtils.getLoginUser();
        SysUser user = loginUser.getUser();

        // 如果用户的 dashboardFlag 为空或为"-1"(继承管理员配置)，自动继承租户管理员的配置
        if (StringUtils.isEmpty(user.getDashboardFlag()) || "-1".equals(user.getDashboardFlag())) {
            try {
                Long deptId = user.getDeptId();
                // 只有非系统管理员且有部门ID的用户才需要继承配置
                if (deptId != null && !SysUser.isAdmin(user.getUserId())) {
                    // 获取租户管理员的用户ID
                    Long adminUserId = getAdminUserIdByDeptId(deptId);

                    if (adminUserId != null) {
                        // 查询管理员用户信息
                        SysUser adminUser = userService.selectUserById(adminUserId);

                        if (adminUser != null) {
                            String adminDashboardFlag = adminUser.getDashboardFlag();

                            // 如果管理员有配置且不是"-1"(避免循环继承)，则继承
                            if (StringUtils.isNotEmpty(adminDashboardFlag) && !"-1".equals(adminDashboardFlag)) {
                                user.setDashboardFlag(adminDashboardFlag);
                                // 更新Redis缓存中的LoginUser对象，确保前端能获取到最新的dashboardFlag
                                tokenService.setLoginUser(loginUser);

                                log.info("用户 {} 动态继承管理员 {} 的大屏配置: {}",
                                        user.getUserName(), adminUser.getUserName(), adminDashboardFlag);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                log.error("自动继承管理员大屏配置失败", e);
                // 继承失败不影响登录，继续返回用户信息
            }
        }

        // 角色集合
        Set<String> roles = permissionService.getRolePermission(user);
        // 权限集合
        Set<String> permissions = permissionService.getMenuPermission(user);

        // 获取用户类型(终端客户/渠道伙伴/系统管理员)
        String userType = getUserType(user);

        AjaxResult ajax = AjaxResult.success();
        ajax.put("user", user);
        ajax.put("roles", roles);
        ajax.put("permissions", permissions);
        ajax.put("userType", userType);  // 添加用户类型字段
        return ajax;
    }

    /**
     * 根据部门ID获取租户管理员的用户ID
     * 优先查询终端客户，如果没有则查询渠道伙伴
     * 注意: deptId 等于终端客户/渠道伙伴的 id
     *
     * @param deptId 部门ID
     * @return 管理员用户ID
     */
    private Long getAdminUserIdByDeptId(Long deptId) {
        // 先查询终端客户 (deptId 就是终端客户的 id)
        BsEndCustomer endCustomer = endCustomerMapper.selectBsEndCustomerById(deptId);
        if (endCustomer != null && endCustomer.getUserId() != null) {
            return endCustomer.getUserId();
        }

        // 如果不是终端客户，查询渠道伙伴 (deptId 就是渠道伙伴的 id)
        BsAgent agent = agentMapper.selectBsAgentById(deptId);
        if (agent != null && agent.getUserId() != null) {
            return agent.getUserId();
        }

        return null;
    }

    /**
     * 获取用户类型
     * 判断当前用户是终端客户、渠道伙伴还是系统管理员
     *
     * @param user 用户对象
     * @return 用户类型: "end_customer"(终端客户) / "agent"(渠道伙伴) / "admin"(系统管理员)
     */
    private String getUserType(SysUser user) {
        // 系统管理员判断
        if (SysUser.isAdmin(user.getUserId())) {
            return "admin";
        }

        Long deptId = user.getDeptId();
        if (deptId == null) {
            return "admin";  // 没有部门ID的用户视为系统管理员
        }

        // 先查询是否为终端客户 (deptId 等于终端客户的 id)
        BsEndCustomer endCustomer = endCustomerMapper.selectBsEndCustomerById(deptId);
        if (endCustomer != null) {
            return "end_customer";
        }

        // 如果不是终端客户，查询是否为渠道伙伴 (deptId 等于渠道伙伴的 id)
        BsAgent agent = agentMapper.selectBsAgentById(deptId);
        if (agent != null) {
            return "agent";
        }

        // 默认返回系统管理员
        return "admin";
    }

    @ApiOperation("获取路由信息")
    @GetMapping("getRouters")
    public AjaxResult getRouters() {
        Long userId = SecurityUtils.getUserId();
        List<SysMenu> menus = menuService.selectMenuTreeByUserId(userId);
        return AjaxResult.success(menuService.buildMenus(menus));
    }
}
