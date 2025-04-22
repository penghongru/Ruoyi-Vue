package com.ruoyi.framework.web.service;

import com.alibaba.fastjson2.JSONObject;
import com.google.common.collect.ImmutableMap;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.framework.config.WechatConfig;
import com.ruoyi.framework.web.domain.WxProgramSessionResponse;
import com.ruoyi.framework.web.domain.WxWebAccessTokenResponse;
import com.ruoyi.framework.web.domain.WxWebUserInfoResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import javax.annotation.Resource;

@Service
public class WxService {
    @Resource
    private WechatConfig wechatConfig;

    @Resource
    private RestTemplate restTemplate;

    /**
     * 通过微信网页授权码获取用户的accessToken;
     *
     * @param code 微信网页授权码
     * @return 返回信息
     */
    public WxWebAccessTokenResponse getAccessTokenByWebCode(String code) {
        String url = "https://api.weixin.qq.com/sns/oauth2/access_token?appid={appId}&secret={appSecret}&code={code}&grant_type=authorization_code";
        String result = restTemplate.getForObject(url, String.class, ImmutableMap.of(
                "appId", wechatConfig.getMp().getAppId(),
                "appSecret", wechatConfig.getMp().getSecret(),
                "code", code
        ));
        return JSONObject.parseObject(result, WxWebAccessTokenResponse.class);
    }

    /**
     * 通过微信返回的accessToken获取用户信息
     *
     * @param response 微信网页授权返回的数据
     * @return 用户信息
     */
    public WxWebUserInfoResponse getWxWebUserInfoByWebAccessToken(WxWebAccessTokenResponse response) {
        String url = "https://api.weixin.qq.com/sns/userinfo?access_token={accessToken}&openid={openId}&lang=zh_CN";
        String result = restTemplate.getForObject(url, String.class, ImmutableMap.of(
                "accessToken", response.getAccessToken(),
                "openId", response.getOpenId()
        ));
        return JSONObject.parseObject(result, WxWebUserInfoResponse.class);
    }

    /**
     * 方法整合, 一次通过微信网页授权码获取用户信息
     *
     * @param code 网页授权码
     * @return 用户信息
     */
    public WxWebUserInfoResponse getWxWebUserInfoByWebCode(String code) {
        WxWebAccessTokenResponse tokenByWebCode = getAccessTokenByWebCode(code);
        if (StringUtils.isNotEmpty(tokenByWebCode.getErrorCode())) {
            throw new ServiceException(String.format("获取accessToken失败: errorCode: %s, errorMsg: %s", tokenByWebCode.getErrorCode(), tokenByWebCode.getErrorMsg()));
        }
        WxWebUserInfoResponse infoByAccessToken = getWxWebUserInfoByWebAccessToken(tokenByWebCode);
        if (StringUtils.isNotEmpty(infoByAccessToken.getErrorCode())) {
            throw new ServiceException(String.format("获取用户信息失败: errorCode: %s, errorMsg: %s", infoByAccessToken.getErrorCode(), infoByAccessToken.getErrorMsg()));
        }
        return infoByAccessToken;
    }

    /**
     * 方法整合, 一次通过微信网页授权码获取用户信息
     *
     * @param code 网页授权码
     * @return 用户信息
     */
    public WxWebUserInfoResponse getWxWebUserInfoBySliceWebCode(String code) {
        WxWebAccessTokenResponse tokenByWebCode = getAccessTokenByWebCode(code);
        if (StringUtils.isNotEmpty(tokenByWebCode.getErrorCode())) {
            throw new ServiceException(String.format("获取accessToken失败: errorCode: %s, errorMsg: %s", tokenByWebCode.getErrorCode(), tokenByWebCode.getErrorMsg()));
        }
        WxWebUserInfoResponse infoByAccessToken = new WxWebUserInfoResponse();
        infoByAccessToken.setOpenId(tokenByWebCode.getOpenId());
        return infoByAccessToken;
    }


    public WxProgramSessionResponse getSessionByProgramCode(String code) {
        String url = "https://api.weixin.qq.com/sns/jscode2session?appid={appId}&secret={appSecret}&js_code={code}&grant_type=authorization_code";
        String result = restTemplate.getForObject(url, String.class, ImmutableMap.of(
                "appId", wechatConfig.getMa().getAppId(),
                "appSecret", wechatConfig.getMa().getSecret(),
                "code", code
        ));
        return JSONObject.parseObject(result, WxProgramSessionResponse.class);

    }


}