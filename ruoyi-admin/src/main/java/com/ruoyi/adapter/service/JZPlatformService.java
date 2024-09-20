package com.ruoyi.adapter.service;

import com.alibaba.fastjson2.JSONObject;
import com.google.common.collect.ImmutableMap;
import com.mashape.unirest.http.HttpResponse;
import com.mashape.unirest.http.Unirest;
import com.mashape.unirest.http.exceptions.UnirestException;
import com.ruoyi.common.utils.sign.Md5Utils;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import javax.annotation.Resource;
import java.util.Map;

@Service
@ConfigurationProperties("adapter.jz")
public class JZPlatformService {

    private String tpOpenId;
    private String tpwUserName;
    private String bciOpenId;
    private Map<String, String> urlMap;

    @Resource
    private RestTemplate restTemplate;


    public Object getStorageInfo() throws UnirestException {
        String timestamp = String.valueOf(System.currentTimeMillis());
        String randomNumber = String.valueOf(Math.random() * 1000000);
        Map<String, String> body = ImmutableMap.of(
                "bciId", bciOpenId
        );
        String signature = Md5Utils.hash("timestamp=" + timestamp + "&" +
                "randomNumber=" + randomNumber + "&" +
                "data=" + JSONObject.toJSONString(body)).toUpperCase();
        Unirest.setTimeouts(0, 0);
        HttpResponse<String> response = Unirest.post(urlMap.get("storage"))
                .header("randomNumber", randomNumber)
                .header("timestamp", timestamp)
                .header("signature", signature)
                .header("tpOpenId", tpOpenId)
                .header("bciOpenId", bciOpenId)
                .header("Content-Type", "application/json")
                .header("Accept", "*/*")
                .header("Connection", "keep-alive")
                .body(JSONObject.toJSONString(body))
                .asString();
        String result = response.getBody();
        return result;
    }


    public void setTpOpenId(String tpOpenId) {
        this.tpOpenId = tpOpenId;
    }

    public void setTpwUserName(String tpwUserName) {
        this.tpwUserName = tpwUserName;
    }

    public void setBciOpenId(String bciOpenId) {
        this.bciOpenId = bciOpenId;
    }

    public void setUrlMap(Map<String, String> urlMap) {
        this.urlMap = urlMap;
    }

}
