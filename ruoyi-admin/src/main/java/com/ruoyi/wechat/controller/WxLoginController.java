package com.ruoyi.wechat.controller;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.wechat.service.WechatLoginService;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/wechat/login")
public class WxLoginController {

    @Resource
    private WechatLoginService wechatLoginService;


    @ApiOperation("微信公众号授权登录")
    @PostMapping("/wx/public/{code}")
    public AjaxResult wxPublicLogin(@ApiParam("微信网页授权码") @PathVariable("code") String code) {
        AjaxResult ajax = AjaxResult.success();
        // 生成令牌
        String token = wechatLoginService.wxPublicLogin(code);
        ajax.put(Constants.TOKEN, token);
        return ajax;
    }

    @ApiOperation("微信公众号授权登录")
    @PostMapping("/wx/public/slice/{code}")
    public AjaxResult wxPublicSliceLogin(@ApiParam("微信网页授权码") @PathVariable("code") String code) {
        AjaxResult ajax = AjaxResult.success();
        // 生成令牌
        String token = wechatLoginService.wxPublicSliceLogin(code);
        ajax.put(Constants.TOKEN, token);
        return ajax;
    }

    @ApiOperation("微信小程序授权登录")
    @PostMapping("/wx/program/{code}")
    public AjaxResult wxProgramLogin(@ApiParam("微信小程序授权码") @PathVariable("code") String code) {
        AjaxResult ajax = AjaxResult.success();
        // 生成令牌
        String token = wechatLoginService.wxProgramLogin(code);
        ajax.put(Constants.TOKEN, token);
        return ajax;

    }
}
