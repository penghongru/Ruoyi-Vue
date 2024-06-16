package com.ruoyi.framework.web.service;

import com.google.common.collect.ImmutableMap;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.framework.web.domain.WxProgramSessionResponse;
import com.ruoyi.framework.web.domain.WxWebAccessTokenResponse;
import com.ruoyi.framework.web.domain.WxWebUserInfoResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import javax.annotation.Resource;

@Service
public class WxService {

    @Value("${wx.appId}")
    private String wxAppId;
    @Value("${wx.appSecret}")
    private String wxAppSecret;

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
        return restTemplate.getForObject(url, WxWebAccessTokenResponse.class, ImmutableMap.of(
                "appId", wxAppId,
                "appSecret", wxAppSecret,
                "code", code
        ));
    }

    /**
     * 通过微信返回的accessToken获取用户信息
     *
     * @param response 微信网页授权返回的数据
     * @return 用户信息
     */
    public WxWebUserInfoResponse getWxWebUserInfoByWebAccessToken(WxWebAccessTokenResponse response) {
        String url = "https://api.weixin.qq.com/sns/userinfo?access_token={accessToken}&openid={openId}&lang=zh_CN";
        return restTemplate.getForObject(url, WxWebUserInfoResponse.class, ImmutableMap.of(
                "accessToken", response.getAccessToken(),
                "openId", response.getOpenId()
        ));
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


    public WxProgramSessionResponse getSessionByProgramCode(String code) {
        String url = "https://api.weixin.qq.com/sns/jscode2session?appid={appId}&secret={appSecret}&js_code={code}&grant_type=authorization_code";
        return restTemplate.getForObject(url, WxProgramSessionResponse.class, ImmutableMap.of(
                "appId", wxAppId,
                "appSecret", wxAppSecret,
                "code", code
        ));

    }


}
