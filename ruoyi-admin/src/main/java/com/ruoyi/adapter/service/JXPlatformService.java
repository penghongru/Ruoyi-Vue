package com.ruoyi.adapter.service;

import com.alibaba.fastjson2.JSONObject;
import com.google.common.collect.ImmutableMap;
import com.mashape.unirest.http.HttpResponse;
import com.mashape.unirest.http.Unirest;
import com.mashape.unirest.http.exceptions.UnirestException;
import com.ruoyi.adapter.encrypt.TestEncrypt;
import com.ruoyi.business.basic.domain.HwPlatformConfig;
import com.ruoyi.business.basic.service.IHwPlatformConfigService;
import com.ruoyi.common.exception.ServiceException;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

@Service
@ConfigurationProperties("adapter.jx")
public class JXPlatformService {

    @Resource
    private IHwPlatformConfigService hwPlatformConfigService;

    private TestEncrypt encrypt = new TestEncrypt();

    private Map<String, String> urlMap;
    private String token;
    private String entId;


    /**
     * 产废设施信息查询接口
     * @return
     */
    public String facilityList() {
        HttpResponse<String> response = null;
        try {
            Map<String,String> body = new HashMap<>();
            body.put("token", token);
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("facilityList"))
                    .body(JSONObject.toJSONString(body))
                    .asString();
        } catch (UnirestException e) {
            throw new ServiceException("取消称重失败");
        }
        return response.getBody();
    }

    /**
     * 贮存设施信息查询接口
     * @return
     */
    public String storageList() {
        HttpResponse<String> response = null;
        try {
            Map<String,String> body = new HashMap<>();
            body.put("token", token);
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("storageList"))
                    .body(JSONObject.toJSONString(body))
                    .asString();
        } catch (UnirestException e) {
            throw new ServiceException("取消称重失败");
        }
        return response.getBody();
    }

    /**
     * 危废信息查询接口
     * @return
     */
    public String getWasteList() {
        HttpResponse<String> response = null;
        try {
            Map<String,String> body = new HashMap<>();
            body.put("token", token);
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("wasteList"))
                    .body(JSONObject.toJSONString(body))
                    .asString();
        } catch (UnirestException e) {
            throw new ServiceException("取消称重失败");
        }
        return response.getBody();
    }

    /**
     * 数字化标签打印接口
     * @return
     */
    public Object printLabel() {
        HttpResponse<String> response = null;
        try {
            Map<String,String> body = new HashMap<>();
            body.put("token", token);
            ImmutableMap<String, String> data = ImmutableMap.<String,String>builder()
                    .put("entId",entId)
                    .put("packageCode","91340888MA2UY5TP6J999W8410020120221020001")
                    .build();
            body.put("data", encodeData(JSONObject.toJSONString(data)));
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("printLabel"))
                    .body(JSONObject.toJSONString(body))
                    .asString();
        } catch (UnirestException e) {
            throw new ServiceException("取消称重失败");
        }
        return response.getBody();
    }

    /**
     * 取消称重接口
     * @return
     */
    public Object cancelWeight() {
        HttpResponse<String> response = null;
        try {
            Map<String,String> body = new HashMap<>();
            body.put("token", token);
            ImmutableMap<String, String> data = ImmutableMap.<String,String>builder()
                    .put("entId",entId)
                    .put("packageCode","91340888MA2UY5TP6J999W8410020120221020001")
                    .build();
            body.put("data", encodeData(JSONObject.toJSONString(data)));
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("cancelweight"))
                    .body(JSONObject.toJSONString(body))
                    .asString();
        } catch (UnirestException e) {
            throw new ServiceException("取消称重失败");
        }
        return response.getBody();
    }

    /**
     * 危废产生称重申报接口
     * @return
     */
    public Object reportWeight() {
        HttpResponse<String> response = null;
        try {
            Map<String,String> body = new HashMap<>();
            body.put("token", token);
            ImmutableMap<String, String> data = ImmutableMap.<String,String>builder()
                    .put("entId",entId)
                    .put("storageId","40efbbb7b6334c13a88ff5f466f66021")
                    .put("wasteId","7b9e9d22ca714365a1f6a6b338fc8fa3")
                    .put("productFacilityId","14b36f5c51074c5aa4faa460a55413f3")
                    .put("quantity","0.07")
                    .put("unit","吨")
                    .put("produceDate","2022-10-20 09:20:30")
                    .put("remark","称重入库")
                    .build();
            body.put("data", encodeData(JSONObject.toJSONString(data)));
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("weight"))
                    .body(JSONObject.toJSONString(body))
                    .asString();
        } catch (UnirestException e) {
            throw new ServiceException("上报称重失败");
        }
        return response.getBody();
    }




    @PostConstruct
    public void init() {
        HwPlatformConfig hwPlatformConfig = hwPlatformConfigService.selectHwPlatformConfigById(2L);
        JSONObject jsonObject = JSONObject.parseObject(hwPlatformConfig.getContent());
        token = jsonObject.getString("token");
        entId = jsonObject.getString("entId");
    }


    public String encodeData(String data) {
        return encrypt.encodeText(data, token);
    }

    public void setToken(String token) {
        this.token = token;
    }

    public void setEntId(String entId) {
        this.entId = entId;
    }

    public void setUrlMap(Map<String, String> urlMap) {
        this.urlMap = urlMap;
    }
}
