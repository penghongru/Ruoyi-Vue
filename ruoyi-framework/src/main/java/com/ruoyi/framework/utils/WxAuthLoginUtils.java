package com.ruoyi.framework.utils;

import com.alibaba.fastjson2.JSONObject;
import org.apache.commons.lang3.StringUtils;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/**
 * 微信小程序登录工具类
 *
 * @author liu xiang ming
 */
public class WxAuthLoginUtils {


    /**
     * 用户微信用户临时凭证code获取微信用户在小程序中的openid(未加密)
     *
     * @return
     */
    public String getWxUserOpenIdByCode(String appId, String appSecret, String code) {
        RestTemplate restTemplate = SpringContextUtils.getBean(RestTemplate.class);
        //小程序唯一标识   (在微信小程序管理后台获取)
//        String wxspAppid = appId;
        //小程序的 app secret (在微信小程序管理后台获取)
//        String wxspSecret = appSecret;
        //授权（必填）
        String grant_type = "authorization_code";
        //发送请求
        String sessionUrl = "https://api.weixin.qq.com/sns/jscode2session?appid={appId}&&secret={secret}&js_code={code}&grant_type={grant_type}";
        Map<String, Object> params1 = new HashMap<>();
        //注入参数1
        params1.put("appId", appId);
        params1.put("secret", appSecret);
        params1.put("code", code);
        params1.put("grant_type", grant_type);
        //请求
        String sr = restTemplate.getForObject(sessionUrl, String.class, params1);
        //用户信息String解析成JSON对象
        JSONObject userJSON = JSONObject.parseObject(sr);
        if (userJSON != null && !userJSON.containsKey("openid")) {
            return "error";
        }
        //获取小程序用户的session_key
//        String session_key = userJSON.getString("session_key");
        //获取用户的openId
        return String.valueOf(userJSON.get("openid"));
    }


    /**
     * 获取微信小程序用户访问access_token
     *
     * @return
     */
    public String getWxAccessToken(String appId, String appSecret) {
        RestTemplate restTemplate = SpringContextUtils.getBean(RestTemplate.class);
        //首次登录，获取微信用户的access_token
        String tokenUrl = "https://api.weixin.qq.com/cgi-bin/token?appid={appId}&&secret={secret}&grant_type={grant_type}";
        Map<String, Object> params2 = new HashMap<>();
        params2.put("appId", appId);
        params2.put("secret", appSecret);
        params2.put("grant_type", "client_credential");
        String tokenResponse = restTemplate.getForObject(tokenUrl, String.class, params2);
        JSONObject tokenJSON = JSONObject.parseObject(tokenResponse);

        if (StringUtils.isNotEmpty(tokenJSON.getString("access_token"))) {
            return tokenJSON.getString("access_token");
        }

        return "error";

    }


    /**
     * 通过微信用户在小程序中的openId获取用户信息（openId已加密）
     *
     * @param appId
     * @param appSecret
     * @param code
     * @return
     */
    public WxUserInfo getWxUserInfoByOpenId(String appId, String appSecret, String code) {
        try {
            String openid = getWxUserOpenIdByCode(appId, appSecret, code);
            String access_token = getWxAccessToken(appId, appSecret);
            RestTemplate restTemplate = SpringContextUtils.getBean(RestTemplate.class);
            //通过access_token请求微信小程序服务器获取用户信息
            String userInfoUrl = "https://api.weixin.qq.com/sns/userinfo?access_token={access_token}&openid={openid}&lang={lang}";
//        String userInfoUrl = "https://api.weixin.qq.com/cgi-bin/user/info?access_token={access_token}&openid={openid}&lang=zh_CN";  //微信公众号获取用户信息
            Map<String, Object> params3 = new HashMap<>();
            params3.put("access_token", access_token);
            params3.put("openid", openid);
            params3.put("lang", "zh_CN");
            String userInfo = restTemplate.getForObject(userInfoUrl, String.class, params3);
            JSONObject userInfoJSON = JSONObject.parseObject(userInfo);
            //省份
            String province = new String(String.valueOf(userInfoJSON.get("province")).getBytes("ISO8859-1"), StandardCharsets.UTF_8);
            //微信昵称
            String nickname = new String(String.valueOf(userInfoJSON.get("nickname")).getBytes("ISO8859-1"), StandardCharsets.UTF_8);
            //微信头像地址
            String avatarUrl = String.valueOf(userInfoJSON.get("avatarUrl"));
            //城市
            String city = new String(String.valueOf(userInfoJSON.get("city")).getBytes("ISO8859-1"), StandardCharsets.UTF_8);
            //国家
            String country = new String(String.valueOf(userInfoJSON.get("country")).getBytes("ISO8859-1"), StandardCharsets.UTF_8);
            //性别
            String gender = String.valueOf(userInfoJSON.get("gender"));
            //语言
            String language = String.valueOf(userInfoJSON.get("language"));
            return new WxUserInfo(MD5Util.string2MD5(openid), province, nickname, avatarUrl, city, country, gender, language, "");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 微信用户手机号授权登录
     *
     * @param code
     * @return
     */
    public String getWxUserPhone(String accessToken, String code) {
        try {

            RestTemplate restTemplate = SpringContextUtils.getBean(RestTemplate.class);
            //通过access_token请求微信小程序服务器获取用户信息
//            LinkedMultiValueMap<String, String> requestParames = new LinkedMultiValueMap<>();
//            requestParames.add("code",code);
            //定义请求头
            HttpHeaders headers = new HttpHeaders();
            //请求头定义请求参数类型
            MediaType type = MediaType.parseMediaType("application/json");
            headers.setContentType(type);
            Map<String, String> body = new HashMap<>();
            body.put("code", code);
            String rquestBody = JSONObject.toJSONString(body);
            //构建请求体
            HttpEntity<String> stringHttpEntity = new HttpEntity<>(rquestBody, headers);

            ResponseEntity<String> exchange = restTemplate.exchange("https://api.weixin.qq.com/wxa/business/getuserphonenumber?access_token=" + accessToken, HttpMethod.POST, stringHttpEntity, String.class);
            String body1 = exchange.getBody();

            //JSON解析，响应结果
            JSONObject jsonObject = JSONObject.parseObject(body1);
            Integer errcode = jsonObject.getInteger("errcode");
            if (errcode.equals(0)) {
                String phone = jsonObject.getString("phone_info");
                JSONObject phoneObject = JSONObject.parseObject(phone);

                return phoneObject.getString("phoneNumber");
            }
            return "error";

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
