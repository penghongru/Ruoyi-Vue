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
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

@Service
@ConfigurationProperties("adapter.gd")
public class GDPlatformService {

    @Resource
    private IHwPlatformConfigService hwPlatformConfigService;

    private Map<String, String> urlMap;
    private String token;
    private String key;


    public String getWasteList() {
        HttpResponse<String> response = null;
        try {
            TreeMap<String, String> header = new TreeMap<>();
            header.put("token", token);
            header.put("key", key);
            header.put("sctype", "qypost");
            Map<String,String> body= new HashMap<>();
            int year = Calendar.getInstance().get(Calendar.YEAR);
            body.put("year", String.valueOf(year));
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("gljhWfcsgkxxQueryService"))
                    .headers(header)
                    .body(JSONObject.toJSONString(body))
                    .asString();
        } catch (UnirestException e) {
            throw new ServiceException("获取废物列表失败");
        }
        return response.getBody();
    }


    /**
     * 危险出库/自行利用处置废物信息
     * @return
     */
    public Object wasteDealInfo() {
        HttpResponse<String> response = null;
        try {
            TreeMap<String, String> header = new TreeMap<>();
            header.put("token", token);
            header.put("key", key);
            header.put("sctype", "qypost");
            Map<String,String> body= new HashMap<>();
            body.put("sid", "");
            body.put("msid", "");
            body.put("lx", "");
            body.put("zjxtid", "");
            body.put("cspch", "");
            body.put("rkpch", "");
            body.put("ckpch", "");
            body.put("create_user_id", "");
            body.put("update_user_id", "");
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("tzCkZxlyFwxxService"))
                    .headers(header)
                    .body(JSONObject.toJSONString(body))
                    .asString();
        } catch (UnirestException e) {
            throw new ServiceException("获取废物列表失败");
        }
        return response.getBody();
    }
    /**
     * 危废出库/自行利用处置基本信息
     * @return
     */
    public Object wasteDeal() {
        HttpResponse<String> response = null;
        try {
            TreeMap<String, String> header = new TreeMap<>();
            header.put("token", token);
            header.put("key", key);
            header.put("sctype", "qypost");
            Map<String,String> body= new HashMap<>();
            body.put("sid", "");
            body.put("lx", "");
            body.put("zjxtid", "");
            body.put("ssbm", "");
            body.put("ssmc", "");
            body.put("sslx", "");
            body.put("lyczfs", "");
            body.put("lyczfsxl", "");
            body.put("ckjbr", "");
            body.put("ysjbr", "");
            body.put("zxlyczjbr", "");
            body.put("zxlyczpcbm", "");
            body.put("zxlyczsj", "");
            body.put("zxlyczwbsj", "");
            body.put("create_user_id", "");
            body.put("update_user_id", "");
            body.put("lyczlx", "");
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("tzCkZxlyJbxxService"))
                    .headers(header)
                    .body(JSONObject.toJSONString(body))
                    .asString();
        } catch (UnirestException e) {
            throw new ServiceException("获取废物列表失败");
        }
        return response.getBody();
    }

    /**
     * 危废出库台账废物信息
     * @return
     */
    public Object wasteOutboundInfo() {
        HttpResponse<String> response = null;
        try {
            TreeMap<String, String> header = new TreeMap<>();
            header.put("token", token);
            header.put("key", key);
            header.put("sctype", "qypost");
            Map<String,String> body= new HashMap<>();
            body.put("sid", "");
            body.put("msid", "");
            body.put("lx", "");
            body.put("zjxtid", "");
            body.put("rkpch", "");
            body.put("create_user_id", "");
            body.put("update_user_id", "");
            body.put("ckpch", "");
            body.put("rkfwid", "");
            body.put("ckl", "");
            body.put("cyl", "");
            body.put("cspch", "");
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("tzCkFwxxService"))
                    .headers(header)
                    .body(JSONObject.toJSONString(body))
                    .asString();
        } catch (UnirestException e) {
            throw new ServiceException("获取废物列表失败");
        }
        return response.getBody();
    }

    /**
     * 危废出库台账基本信息
     * @return
     */
    public Object wasteOutbound() {
        HttpResponse<String> response = null;
        try {
            TreeMap<String, String> header = new TreeMap<>();
            header.put("token", token);
            header.put("key", key);
            header.put("sctype", "qypost");
            Map<String,String> body= new HashMap<>();
            body.put("sid", "");
            body.put("lx", "");
            body.put("zjxtid", "");
            body.put("ckpch", "");
            body.put("cksj", "");
            body.put("ckjbr", "");
            body.put("ysjbr", "");
            body.put("qx", "");
            body.put("create_user_id", "");
            body.put("update_user_id", "");
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("tzCkJbxxService"))
                    .headers(header)
                    .body(JSONObject.toJSONString(body))
                    .asString();
        } catch (UnirestException e) {
            throw new ServiceException("获取废物列表失败");
        }
        return response.getBody();
    }

    /**
     * 危险废物入库台账废物信息
     * @return
     */
    public Object wasteStorageInfo() {
        HttpResponse<String> response = null;
        try {
            TreeMap<String, String> header = new TreeMap<>();
            header.put("token", token);
            header.put("key", key);
            header.put("sctype", "qypost");
            Map<String,String> body= new HashMap<>();
            body.put("sid", "");
            body.put("msid", "");
            body.put("lx", "");
            body.put("zjxtid", "");
            body.put("cspch", "");
            body.put("create_user_id", "");
            body.put("update_user_id", "");
            body.put("rkl", "");
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("rkTzFwxxService"))
                    .headers(header)
                    .body(JSONObject.toJSONString(body))
                    .asString();
        } catch (UnirestException e) {
            throw new ServiceException("获取废物列表失败");
        }
        return response.getBody();
    }

    /**
     * 危险废物入库
     * @return
     */
    public String wasteStorage() {
        HttpResponse<String> response = null;
        try {
            TreeMap<String, String> header = new TreeMap<>();
            header.put("token", token);
            header.put("key", key);
            header.put("sctype", "qypost");
            Map<String,String> body= new HashMap<>();
            body.put("sid", "");
            body.put("zjxtid", "");
            body.put("lx", "");
            body.put("rkpch", "");
            body.put("rksj", "");
            body.put("zcssbm", "");
            body.put("zcsslx", "");
            body.put("ysjbr", "");
            body.put("zcjbr", "");
            body.put("create_user_id", "");
            body.put("update_user_id", "");
            body.put("ssmc", "");
            body.put("sjzcnl", "");
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("rkTzJbxxService"))
                    .headers(header)
                    .body(JSONObject.toJSONString(body))
                    .asString();
        } catch (UnirestException e) {
            throw new ServiceException("获取废物列表失败");
        }
        return response.getBody();
    }

    /**
     * 危险废物产生
     * @return
     */
    public Object wasteCreate() {
        HttpResponse<String> response = null;
        try {
            TreeMap<String, String> header = new TreeMap<>();
            header.put("token", token);
            header.put("key", key);
            header.put("sctype", "qypost");
            Map<String,String> body= new HashMap<>();
            body.put("sid", "");
            body.put("zjxtid", "");
            body.put("lx", "");
            body.put("cspch", "");
            body.put("gljhid", "");
            body.put("fwdlbh", "");
            body.put("fwdlmc", "");
            body.put("fwxlbh", "");
            body.put("fwxlmc", "");
            body.put("fwxxmc", "");
            body.put("wlxz", "");
            body.put("cssj", "");
            body.put("csl", "");
            body.put("jldw", "");
            body.put("csssbm", "");
            body.put("scssmc", "");
            body.put("rqbzlx", "");
            body.put("rqbzcz", "");
            body.put("rqbzbm", "");
            body.put("rqbzsl", "");
            body.put("jbr", "");
            body.put("qx", "");
            body.put("mlnf", "");
            body.put("fwtx", "");
            body.put("wxcf", "");
            body.put("zycf", "");
            body.put("zysx", "");
            body.put("remark", "");
            body.put("create_user_id", "");
            body.put("update_user_id", "");
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("csTzService"))
                    .headers(header)
                    .body(JSONObject.toJSONString(body))
                    .asString();
        } catch (UnirestException e) {
            throw new ServiceException("废物产生同步失败");
        }
        return response.getBody();
    }

    /**
     * 贮存设施列表
     * @return
     */
    public String storageList() {
        HttpResponse<String> response = null;
        try {
            TreeMap<String, String> header = new TreeMap<>();
            header.put("token", token);
            header.put("key", key);
            header.put("sctype", "qypost");
            Map<String,String> body= new HashMap<>();
            body.put("sslx", "贮存");
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("wrfzssQueryService"))
                    .headers(header)
                    .body(JSONObject.toJSONString(body))
                    .asString();
        } catch (UnirestException e) {
            throw new ServiceException("废物产生同步失败");
        }
        return response.getBody();
    }


    @PostConstruct
    public void init() {
        HwPlatformConfig hwPlatformConfig = hwPlatformConfigService.selectHwPlatformConfigById(4L);
        JSONObject jsonObject = JSONObject.parseObject(hwPlatformConfig.getContent());
        token = jsonObject.getString("token");
        key = jsonObject.getString("key");
    }


    public void setToken(String token) {
        this.token = token;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public void setUrlMap(Map<String, String> urlMap) {
        this.urlMap = urlMap;
    }

}
