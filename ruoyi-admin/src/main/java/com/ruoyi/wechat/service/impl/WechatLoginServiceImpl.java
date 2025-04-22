package com.ruoyi.wechat.service.impl;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.framework.web.domain.WxProgramSessionResponse;
import com.ruoyi.framework.web.domain.WxWebUserInfoResponse;
import com.ruoyi.framework.web.service.TokenService;
import com.ruoyi.framework.web.service.WxService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.wechat.service.WechatLoginService;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Objects;

@Service
public class WechatLoginServiceImpl implements WechatLoginService {
    @Resource
    private ISysUserService userService;
    @Resource
    private TokenService tokenService;
    @Resource
    private WxService wxService;


    /**
     * 微信公众号登录
     *
     * @param code 微信公众号授权码
     * @return token
     */
    @Transactional
    @Override
    public String wxPublicLogin(String code) {
        WxWebUserInfoResponse wxUserInfo = wxService.getWxWebUserInfoByWebCode(code);
        SysUser sysUser = userService.findUserByWxOpenId(wxUserInfo.getOpenId());
        if (Objects.isNull(sysUser)) {
            sysUser = new SysUser();
            sysUser.setWxOpenId(wxUserInfo.getOpenId());
            sysUser.setUserName("公众号用户_" + System.currentTimeMillis());
            sysUser.setPassword(String.valueOf(System.currentTimeMillis()));
            sysUser.setNickName(wxUserInfo.getNickname());
            sysUser.setUserType(Constants.USER_CUSTOMER_TYPE);
            sysUser.setAvatar(wxUserInfo.getHeadImgUrl());
            int count = userService.insertUser(sysUser);
            if (count <= 0) {
                throw new ServiceException("注册用户失败");
            }
        }
        LoginUser loginUser = new LoginUser(sysUser, SetUtils.emptySet());
        return tokenService.createToken(loginUser);
    }

    @Override
    public String wxPublicSliceLogin(String code) {
        WxWebUserInfoResponse wxUserInfo = wxService.getWxWebUserInfoByWebCode(code);
        SysUser sysUser = userService.findUserByWxOpenId(wxUserInfo.getOpenId());
        if (Objects.isNull(sysUser)) {
            sysUser = new SysUser();
            sysUser.setWxOpenId(wxUserInfo.getOpenId());
            sysUser.setUserName("公众号用户_" + System.currentTimeMillis());
            sysUser.setPassword(String.valueOf(System.currentTimeMillis()));
            sysUser.setNickName("公众号用户_" + System.currentTimeMillis());
            sysUser.setUserType(Constants.USER_CUSTOMER_TYPE);
            int count = userService.insertUser(sysUser);
            if (count <= 0) {
                throw new ServiceException("注册用户失败");
            }
        }
        LoginUser loginUser = new LoginUser(sysUser, SetUtils.emptySet());
        return tokenService.createToken(loginUser);
    }

    @Override
    public String wxProgramLogin(String code) {
        WxProgramSessionResponse session = wxService.getSessionByProgramCode(code);
        SysUser sysUser = userService.findUserByWxOpenId(session.getOpenId());
        if (Objects.isNull(sysUser)) {
            sysUser = new SysUser();
            sysUser.setUserName("小程序_" + System.currentTimeMillis());
            sysUser.setPassword(String.valueOf(System.currentTimeMillis()));
            sysUser.setUserType(Constants.USER_CUSTOMER_TYPE);
            int count = userService.insertUser(sysUser);
            if (count <= 0) {
                throw new ServiceException("注册用户失败");
            }
        }
        LoginUser loginUser = new LoginUser(sysUser, SetUtils.emptySet());
        return tokenService.createToken(loginUser);
    }
}
