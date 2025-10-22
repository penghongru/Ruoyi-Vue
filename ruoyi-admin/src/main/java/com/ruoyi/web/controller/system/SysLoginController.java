package com.ruoyi.web.controller.system;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysMenu;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginBody;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.framework.web.service.SysLoginService;
import com.ruoyi.framework.web.service.SysPermissionService;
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
        SysUser user = SecurityUtils.getLoginUser().getUser();

        // 如果用户的 dashboardFlag 为空，自动继承租户管理员的配置
        if (StringUtils.isEmpty(user.getDashboardFlag())) {
            try {
                Long deptId = user.getDeptId();
                // 只有非系统管理员且有部门ID的用户才需要继承配置
                if (deptId != null && !SysUser.isAdmin(user.getUserId())) {
                    // 查询该部门下的第一个用户（管理员）
                    SysUser queryUser = new SysUser();
                    queryUser.setDeptId(deptId);
                    queryUser.setStatus("0"); // 只查询正常状态的用户
                    List<SysUser> userList = userService.selectUserList(queryUser);

                    if (userList != null && !userList.isEmpty()) {
                        SysUser adminUser = userList.get(0);
                        String adminDashboardFlag = adminUser.getDashboardFlag();

                        // 如果管理员有配置，则继承
                        if (StringUtils.isNotEmpty(adminDashboardFlag)) {
                            user.setDashboardFlag(adminDashboardFlag);
                            // 更新数据库中的用户配置
                            SysUser updateUser = new SysUser();
                            updateUser.setUserId(user.getUserId());
                            updateUser.setDashboardFlag(adminDashboardFlag);
                            userService.updateUser(updateUser);

                            log.info("用户 {} 自动继承管理员 {} 的大屏配置: {}",
                                    user.getUserName(), adminUser.getUserName(), adminDashboardFlag);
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
        AjaxResult ajax = AjaxResult.success();
        ajax.put("user", user);
        ajax.put("roles", roles);
        ajax.put("permissions", permissions);
        return ajax;
    }

    @ApiOperation("获取路由信息")
    @GetMapping("getRouters")
    public AjaxResult getRouters() {
        Long userId = SecurityUtils.getUserId();
        List<SysMenu> menus = menuService.selectMenuTreeByUserId(userId);
        return AjaxResult.success(menuService.buildMenus(menus));
    }
}
