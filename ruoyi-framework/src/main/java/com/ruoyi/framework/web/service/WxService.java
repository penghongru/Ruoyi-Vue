package com.ruoyi.framework.web.service;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.google.common.collect.ImmutableMap;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.framework.utils.Digests;
import com.ruoyi.framework.utils.WechatToken;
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
import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

@Service
public class WxService {
    public static final Logger LOGGER = LoggerFactory.getLogger(WxService.class);
    @Resource
    private RestTemplate restTemplate;
    @Resource
    private ISysConfigService configService;
    @Resource
    private RedisCache redisCache;

    public PublicSettle getPublicSettle() {
        return JSONObject.parseObject(configService.selectConfigById(102L).getConfigValue(), PublicSettle.class);
    }

    public Map<String,Object> getWechatJSShare(String url) {
        Map<String,Object> cache =  redisCache.getCacheObject("wechat_js_share_" + url);
        if (cache != null) {
            return cache;
        }
        try {
            PublicSettle publicSettle = getPublicSettle();
            String token = WechatToken.getAccessToken(publicSettle.getAppId(), publicSettle.getAppSecret());
            LOGGER.info("微信H5页面分享 当次获得到的 token={}",token);
            String jsapiTicket = WechatToken.getJsapiTicket(token);
            LOGGER.info("微信H5页面分享 当次获得到的 jsapiTicket={}",jsapiTicket);
            UUID uuid = UUID.randomUUID();
            String nonceStr = String.valueOf(uuid);
            long timeMillis = System.currentTimeMillis()/1000;

            ConcurrentHashMap objectObjectConcurrentHashMap = new ConcurrentHashMap<>(4);
            objectObjectConcurrentHashMap.put("noncestr", nonceStr);
            objectObjectConcurrentHashMap.put("timestamp", timeMillis);
            objectObjectConcurrentHashMap.put("jsapi_ticket", jsapiTicket);
            objectObjectConcurrentHashMap.put("url",url);
            TreeMap stringObjectTreeMap = new TreeMap<>();
            stringObjectTreeMap.putAll(objectObjectConcurrentHashMap);

            Iterator iterator = stringObjectTreeMap.entrySet().iterator();
            StringBuilder stringBuilder = new StringBuilder();
            while (iterator.hasNext() == true) {
                Map.Entry mapMiddle = (Map.Entry) iterator.next();
                stringBuilder.append(mapMiddle.getKey());
                stringBuilder.append("=");
                stringBuilder.append(mapMiddle.getValue());
                stringBuilder.append("&");
            }
            String str = stringBuilder.toString();
            str = str.substring(0, str.length() - 1);
            System.out.println("str = " + str);
            byte[] bytes = Digests.sha1(str.getBytes("UTF-8"));
            String signature = Digests.byteToHex(bytes);
            ImmutableMap<String, Object> result = ImmutableMap.of("appId", publicSettle.getAppId(), "timestamp", timeMillis, "nonceStr", nonceStr, "signature", signature);
            redisCache.setCacheObject("wechat_js_share_" + url,result,1, TimeUnit.HOURS);
            return result;
        } catch (Exception e) {
            LOGGER.info("微信H5页面分享 获取参数失败 e={}",e.getMessage());
            throw new ServiceException("获取参数失败");
        }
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
        WxWebUserInfoResponse infoByAccessToken =  new WxWebUserInfoResponse();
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
