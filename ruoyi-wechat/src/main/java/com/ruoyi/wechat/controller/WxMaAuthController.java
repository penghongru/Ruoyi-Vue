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

import cn.binarywang.wx.miniapp.api.WxMaService;
import cn.binarywang.wx.miniapp.bean.WxMaJscode2SessionResult;

/**
 * 微信小程序登录授权处理
 */
@RestController
@RequestMapping("/wechat/ma/auth")
public class WxMaAuthController {
    @Autowired
    private WxMaService wxMaService;
    
    @Autowired
    private IWxUserService wxUserService;
    
    @Autowired
    private ISysUserService userService;
    
    @Autowired
    private TokenService tokenService;
    
    /**
     * 小程序登录
     */
    @GetMapping("/login")
    public AjaxResult login(@RequestParam String code) {
        try {
            WxMaJscode2SessionResult session = wxMaService.getUserService().getSessionInfo(code);
            String openid = session.getOpenid();
            String unionid = session.getUnionid();
            
            // 查询是否存在该微信用户
            WxUser wxUser = wxUserService.selectWxUserByOpenid(openid);
            
            if (wxUser == null) {
                // 不存在则保存微信用户信息
                wxUser = new WxUser();
                wxUser.setOpenid(openid);
                wxUser.setUnionid(unionid);
                wxUser.setSource(1); // 来源：小程序
                wxUser.setBindStatus(0); // 未绑定系统用户
                wxUserService.insertWxUser(wxUser);
            }
            
            Map<String, Object> data = new HashMap<>();
            data.put("openid", openid);
            data.put("bindStatus", wxUser.getBindStatus());
            
            if (wxUser.getBindStatus() == 1 && wxUser.getUserId() != null) {
                // 已绑定系统用户，返回系统登录凭证
                LoginUser loginUser = new LoginUser();
                loginUser.setUserId(wxUser.getUserId());
                String token = tokenService.createToken(loginUser);
                data.put("token", token);
            }
            
            return AjaxResult.success("登录成功", data);
        } catch (Exception e) {
            return AjaxResult.error("登录失败：" + e.getMessage());
        }
    }
    
    /**
     * 更新用户信息
     */
    @PostMapping("/update")
    public AjaxResult updateUserInfo(@RequestParam String openid, 
                                     @RequestParam(required = false) String nickname,
                                     @RequestParam(required = false) String avatarUrl,
                                     @RequestParam(required = false) String gender,
                                     @RequestParam(required = false) String country,
                                     @RequestParam(required = false) String province,
                                     @RequestParam(required = false) String city) {
        try {
            WxUser wxUser = wxUserService.selectWxUserByOpenid(openid);
            
            if (wxUser == null) {
                return AjaxResult.error("用户不存在");
            }
            
            wxUser.setNickname(nickname);
            wxUser.setHeadimgurl(avatarUrl);
            wxUser.setSex(gender != null ? Integer.parseInt(gender) : 0);
            wxUser.setCountry(country);
            wxUser.setProvince(province);
            wxUser.setCity(city);
            
            wxUserService.updateWxUser(wxUser);
            
            return AjaxResult.success("更新成功");
        } catch (Exception e) {
            return AjaxResult.error("更新失败：" + e.getMessage());
        }
    }
    
    /**
     * 绑定系统用户
     */
    @PostMapping("/bind")
    public AjaxResult bindUser(@RequestParam String openid, @RequestParam String username, @RequestParam String password) {
        try {
            // 验证用户名密码是否正确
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