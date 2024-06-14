package com.ruoyi.app.controller;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginBody;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.framework.web.service.SysLoginService;
import com.ruoyi.framework.web.service.TokenService;
import com.ruoyi.system.service.ISysConfigService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.system.service.impl.SysUserServiceImpl;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import javax.annotation.Resource;
import java.util.Objects;

@Api("用户控制器")
@RequestMapping("/user")
@RestController
public class UserController extends BaseController {
    private static final Logger LOGGER = LoggerFactory.getLogger(UserController.class);

    @Resource
    private SysLoginService loginService;
    @Resource
    private ISysUserService userService;
    @Autowired
    private TokenService tokenService;
    @Autowired
    private SysUserServiceImpl sysUserServiceImpl;


    @ApiOperation("获取当前用户信息")
    @GetMapping("/user/current")
    public AjaxResult getUserInfo() {
        return AjaxResult.success(getLoginUser());
    }

    @ApiOperation("微信用户手机号码登录")
//    @PostMapping("/wx/login/phone")
    public AjaxResult wxLoginByPhone(@RequestBody LoginBody loginBody) {
        AjaxResult ajax = AjaxResult.success();
        String token = loginService.loginByWxPhone(loginBody);
        ajax.put(Constants.TOKEN, token);
        return ajax;
    }

    @ApiOperation("微信公众号登录")
//    @PostMapping("/wx/public/login")
    @PostMapping("/wx/login/phone")
    public AjaxResult wxPublicLogin(@RequestBody LoginBody loginBody) {
        AjaxResult ajax = AjaxResult.success();
        String token = loginService.loginByPublic(loginBody);
        ajax.put(Constants.TOKEN, token);
        return ajax;
    }


    @ApiOperation("更新用户信息")
    @PostMapping("/update")
    public AjaxResult updateUserInfo(@RequestBody SysUser user) {
        if (!Objects.equals(user.getUserId(), getUserId())) {
            return error("只能修改用户本人的信息");
        }
        if (!userService.checkUserNameUnique(user)) {
            return error("修改用户'" + user.getUserName() + "'失败，登录账号已存在");
        } else if (StringUtils.isNotEmpty(user.getPhonenumber()) && !userService.checkPhoneUnique(user)) {
            return error("修改用户'" + user.getUserName() + "'失败，手机号码已存在");
        } else if (StringUtils.isNotEmpty(user.getEmail()) && !userService.checkEmailUnique(user)) {
            return error("修改用户'" + user.getUserName() + "'失败，邮箱账号已存在");
        }
        user.setUpdateBy(getUsername());
        int result = userService.updateUser(user);
        LoginUser loginUser = getLoginUser();
        loginUser.setUser(sysUserServiceImpl.selectUserById(user.getUserId()));
        tokenService.refreshToken(getLoginUser());
        return toAjax(result);
    }

}
