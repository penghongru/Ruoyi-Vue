package com.ruoyi.wechat.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.wechat.domain.WxUser;
import com.ruoyi.wechat.service.IWxUserService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.framework.web.service.TokenService;

import me.chanjar.weixin.common.bean.WxOAuth2UserInfo;
import me.chanjar.weixin.common.bean.oauth2.WxOAuth2AccessToken;
import me.chanjar.weixin.mp.api.WxMpService;

/**
 * 微信公众号登录授权处理
 */
@RestController
@RequestMapping("/wechat/mp/auth")
public class WxMpAuthController {
    @Autowired
    private WxMpService wxMpService;
    
    @Autowired
    private IWxUserService wxUserService;
    
    @Autowired
    private ISysUserService userService;
    
    @Autowired
    private TokenService tokenService;
    
    /**
     * 获取授权链接
     */
    @GetMapping("/url")
    public AjaxResult getAuthUrl(@RequestParam String redirectUrl) {
        try {
            String authorizationUrl = wxMpService.getOAuth2Service().buildAuthorizationUrl(redirectUrl, "snsapi_userinfo", "STATE");
            return AjaxResult.success("获取成功", authorizationUrl);
        } catch (Exception e) {
            return AjaxResult.error("获取授权链接失败：" + e.getMessage());
        }
    }
    
    /**
     * 通过code获取用户信息
     */
    @GetMapping("/info")
    public AjaxResult getUserInfo(@RequestParam String code) {
        try {
            WxOAuth2AccessToken accessToken = wxMpService.getOAuth2Service().getAccessToken(code);
            WxOAuth2UserInfo userInfo = wxMpService.getOAuth2Service().getUserInfo(accessToken, null);
            
            // 查询是否存在该微信用户
            WxUser wxUser = wxUserService.selectWxUserByOpenid(userInfo.getOpenid());
            
            if (wxUser == null) {
                // 不存在则保存微信用户信息
                wxUser = new WxUser();
                wxUser.setOpenid(userInfo.getOpenid());
                wxUser.setUnionid(userInfo.getUnionid());
                wxUser.setNickname(userInfo.getNickname());
                wxUser.setSex(userInfo.getSex());
                wxUser.setHeadimgurl(userInfo.getHeadimgUrl());
                wxUser.setCountry(userInfo.getCountry());
                wxUser.setProvince(userInfo.getProvince());
                wxUser.setCity(userInfo.getCity());
                wxUser.setLanguage(userInfo.getLanguage());
                wxUser.setSource(0); // 来源：公众号
                wxUser.setSubscribe(1); // 已关注
                wxUser.setSubscribeTime(System.currentTimeMillis() / 1000);
                wxUser.setBindStatus(0); // 未绑定系统用户
                wxUserService.insertWxUser(wxUser);
            } else {
                // 更新微信用户信息
                wxUser.setNickname(userInfo.getNickname());
                wxUser.setSex(userInfo.getSex());
                wxUser.setHeadimgurl(userInfo.getHeadimgUrl());
                wxUser.setCountry(userInfo.getCountry());
                wxUser.setProvince(userInfo.getProvince());
                wxUser.setCity(userInfo.getCity());
                wxUser.setLanguage(userInfo.getLanguage());
                wxUserService.updateWxUser(wxUser);
            }
            
            Map<String, Object> data = new HashMap<>();
            data.put("openid", userInfo.getOpenid());
            data.put("nickname", userInfo.getNickname());
            data.put("headimgurl", userInfo.getHeadimgUrl());
            data.put("bindStatus", wxUser.getBindStatus());
            
            if (wxUser.getBindStatus() == 1 && wxUser.getUserId() != null) {
                // 已绑定系统用户，返回系统登录凭证
                LoginUser loginUser = new LoginUser();
                loginUser.setUserId(wxUser.getUserId());
                String token = tokenService.createToken(loginUser);
                data.put("token", token);
            }
            
            return AjaxResult.success("获取成功", data);
        } catch (Exception e) {
            return AjaxResult.error("获取用户信息失败：" + e.getMessage());
        }
    }
    
    /**
     * 绑定系统用户
     */
    @PostMapping("/bind")
    public AjaxResult bindUser(@RequestParam String openid, @RequestParam String username, @RequestParam String password) {
        try {
            // 验证用户名密码
            LoginUser loginUser = userService.login(username, password);
            
            if (loginUser == null) {
                return AjaxResult.error("用户名或密码错误");
            }
            
            // 绑定微信用户到系统用户
            wxUserService.bindWxUser(loginUser.getUserId(), openid);
            
            // 生成token
            String token = tokenService.createToken(loginUser);
            
            Map<String, Object> data = new HashMap<>();
            data.put("token", token);
            
            return AjaxResult.success("绑定成功", data);
        } catch (Exception e) {
            return AjaxResult.error("绑定失败：" + e.getMessage());
        }
    }
} 