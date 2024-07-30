package com.ruoyi.framework.web.service;

import com.alibaba.fastjson2.JSONObject;
import com.google.common.collect.ImmutableMap;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.framework.web.domain.PublicSettle;
import com.ruoyi.framework.web.domain.WxProgramSessionResponse;
import com.ruoyi.framework.web.domain.WxWebAccessTokenResponse;
import com.ruoyi.framework.web.domain.WxWebUserInfoResponse;
import com.ruoyi.system.service.ISysConfigService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import javax.annotation.Resource;

@Service
public class WxService {
    public static final Logger LOGGER = LoggerFactory.getLogger(WxService.class);
    @Resource
    private RestTemplate restTemplate;
    @Resource
    private ISysConfigService configService;

    public PublicSettle getPublicSettle() {
        return JSONObject.parseObject(configService.selectConfigById(102L).getConfigValue(), PublicSettle.class);
    }

    /**
     * 通过微信网页授权码获取用户的accessToken;
     *
     * @param code 微信网页授权码
     * @return 返回信息
     */
    public WxWebAccessTokenResponse getAccessTokenByWebCode(String code) {
        PublicSettle publicSettle = getPublicSettle();
        String url = "https://api.weixin.qq.com/sns/oauth2/access_token?appid={appId}&secret={appSecret}&code={code}&grant_type=authorization_code";
        String forObject = restTemplate.getForObject(url, String.class, ImmutableMap.of(
                "appId", publicSettle.getAppId(),
                "appSecret", publicSettle.getAppSecret(),
                "code", code
        ));
        LOGGER.info("获取 accessToken: {}",forObject);
        return JSONObject.parseObject(forObject, WxWebAccessTokenResponse.class);
    }

    /**
     * 通过微信返回的accessToken获取用户信息
     *
     * @param response 微信网页授权返回的数据
     * @return 用户信息
     */
    public WxWebUserInfoResponse getWxWebUserInfoByWebAccessToken(WxWebAccessTokenResponse response) {
        String url = "https://api.weixin.qq.com/sns/userinfo?access_token={accessToken}&openid={openId}&lang=zh_CN";
        String forObject = restTemplate.getForObject(url, String.class, ImmutableMap.of(
                "accessToken", response.getAccess_token(),
                "openId", response.getOpenid()
        ));
        return JSONObject.parseObject(forObject, WxWebUserInfoResponse.class);
    }

    /**
     * 方法整合, 一次通过微信网页授权码获取用户信息
     *
     * @param code 网页授权码
     * @return 用户信息
     */
    public WxWebUserInfoResponse getWxWebUserInfoByWebCode(String code) {
        WxWebAccessTokenResponse tokenByWebCode = getAccessTokenByWebCode(code);
        if (StringUtils.isNotEmpty(tokenByWebCode.getErrcode())) {
            throw new ServiceException(String.format("获取accessToken失败: errorCode: %s, errorMsg: %s", tokenByWebCode.getErrcode(), tokenByWebCode.getErrmsg()));
        }
        WxWebUserInfoResponse infoByAccessToken = getWxWebUserInfoByWebAccessToken(tokenByWebCode);
        if (StringUtils.isNotEmpty(infoByAccessToken.getErrcode())) {
            throw new ServiceException(String.format("获取用户信息失败: errorCode: %s, errorMsg: %s", infoByAccessToken.getErrcode(), infoByAccessToken.getErrmsg()));
        }
        infoByAccessToken.setOpenid(tokenByWebCode.getOpenid());
        return infoByAccessToken;
    }


    public WxProgramSessionResponse getSessionByProgramCode(String code) {
        PublicSettle publicSettle = getPublicSettle();
        String url = "https://api.weixin.qq.com/sns/jscode2session?appid={appId}&secret={appSecret}&js_code={code}&grant_type=authorization_code";
        return restTemplate.getForObject(url, WxProgramSessionResponse.class, ImmutableMap.of(
                "appId", publicSettle.getAppId(),
                "appSecret", publicSettle.getAppSecret(),
                "code", code
        ));

    }


}
