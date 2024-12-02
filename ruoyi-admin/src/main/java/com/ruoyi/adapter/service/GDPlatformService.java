package com.ruoyi.adapter.service;

import com.alibaba.fastjson2.JSONObject;
import com.mashape.unirest.http.HttpResponse;
import com.mashape.unirest.http.Unirest;
import com.mashape.unirest.http.exceptions.UnirestException;
import com.ruoyi.adapter.encrypt.Sm4util;
import com.ruoyi.basic.domain.HwPlatformConfig;
import com.ruoyi.basic.service.IHwPlatformConfigService;
import com.ruoyi.business.domain.Storage;
import com.ruoyi.business.domain.WarehouseRecord;
import com.ruoyi.business.domain.Waste;
import com.ruoyi.business.service.IStorageService;
import com.ruoyi.business.service.IWasteService;
import com.ruoyi.business.service.IWasteSourceService;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.device.rsport.RS485Util;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.util.*;

@Service
@ConfigurationProperties("adapter.gd")
public class GDPlatformService {

    @Resource
    private IHwPlatformConfigService hwPlatformConfigService;
    @Resource
    private IWasteService wasteService;
    @Resource
    private IWasteSourceService wasteSourceService;
    @Resource
    private IStorageService storageService;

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
            Map<String, String> body = new HashMap<>();
            int year = Calendar.getInstance().get(Calendar.YEAR);
            body.put("year", String.valueOf(year));
            String encryptEcb = Sm4util.encryptEcb(token, JSONObject.toJSONString(body));
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("gljhWfcsgkxxQueryService"))
                    .headers(header)
                    .body(encryptEcb)
                    .asString();
        } catch (Exception e) {
            throw new ServiceException("获取省平台废物列表失败");
        }
        return response.getBody();
    }


    /**
     * 危险出库/自行利用处置废物信息
     *
     * @return
     */
    public Object wasteDealInfo() {
        HttpResponse<String> response = null;
        try {
            TreeMap<String, String> header = new TreeMap<>();
            header.put("token", token);
            header.put("key", key);
            header.put("sctype", "qypost");
            Map<String, String> body = new HashMap<>();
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
            throw new ServiceException("获取省平台危险出库/自行利用处置废物信息失败");
        }
        return response.getBody();
    }

    /**
     * 危废出库/自行利用处置基本信息
     *
     * @return
     */
    public Object wasteDeal() {
        HttpResponse<String> response = null;
        try {
            TreeMap<String, String> header = new TreeMap<>();
            header.put("token", token);
            header.put("key", key);
            header.put("sctype", "qypost");
            Map<String, String> body = new HashMap<>();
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
            throw new ServiceException("获取省平台危废出库/自行利用处置基本信息失败");
        }
        return response.getBody();
    }

    /**
     * 危废出库台账废物信息
     *
     * @return
     */
    public Object wasteOutboundInfo() {
        HttpResponse<String> response = null;
        try {
            TreeMap<String, String> header = new TreeMap<>();
            header.put("token", token);
            header.put("key", key);
            header.put("sctype", "qypost");
            Map<String, String> body = new HashMap<>();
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
            throw new ServiceException("获取省平台危废出库台账废物信息失败");
        }
        return response.getBody();
    }

    /**
     * 危废出库台账基本信息
     *
     * @return
     */
    public Object wasteOutbound() {
        HttpResponse<String> response = null;
        try {
            TreeMap<String, String> header = new TreeMap<>();
            header.put("token", token);
            header.put("key", key);
            header.put("sctype", "qypost");
            Map<String, String> body = new HashMap<>();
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
            throw new ServiceException("获取省平台危废出库台账基本信息失败");
        }
        return response.getBody();
    }

    /**
     * 危险废物入库台账废物信息
     *
     * @return
     */
    public Object wasteStorageInfo() {
        HttpResponse<String> response = null;
        try {
            TreeMap<String, String> header = new TreeMap<>();
            header.put("token", token);
            header.put("key", key);
            header.put("sctype", "qypost");
            Map<String, String> body = new HashMap<>();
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
            throw new ServiceException("获取省平台危险废物入库台账废物信息失败");
        }
        return response.getBody();
    }

    /**
     * 危险废物入库
     *
     * @return
     */
    public String wasteStorage() {
        HttpResponse<String> response = null;
        try {
            TreeMap<String, String> header = new TreeMap<>();
            header.put("token", token);
            header.put("key", key);
            header.put("sctype", "qypost");
            Map<String, String> body = new HashMap<>();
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
            throw new ServiceException("省平台危险废物入库失败");
        }
        return response.getBody();
    }

    /**
     * 危险废物产生
     *
     * @return
     */
    public void wasteCreate(WarehouseRecord warehouseRecord) {
        HttpResponse<String> response = null;
        try {
            TreeMap<String, String> header = new TreeMap<>();
            header.put("token", token);
            header.put("key", key);
            header.put("sctype", "qypost");
            Map<String, String> body = new HashMap<>();
            body.put("zjxtid", warehouseRecord.getId().toString());
            body.put("lx", "0");
            Waste waste = wasteService.selectWasteById(warehouseRecord.getWasteId());
            if (waste == null) {
                throw new ServiceException("废物不存在");
            }
            body.put("cspch", UUID.randomUUID().toString());
            body.put("gljhid", "");
            body.put("fwdlbh", waste.getBigNo());
            body.put("fwdlmc", waste.getType());
            body.put("fwxlbh", waste.getLittleNo());
            body.put("fwxlmc", waste.getDangerous());
            body.put("fwxxmc", waste.getName());
            body.put("wlxz", waste.getPattern());
            body.put("cssj", DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss",warehouseRecord.getCreateTime()));
            if ("kg".equals(RS485Util.getCurrentUnit())) {
                body.put("csl", String.valueOf(warehouseRecord.getWeight() / 1000.0f));
            } else if ("lb".equals(RS485Util.getCurrentUnit())) {
                body.put("csl", String.valueOf(warehouseRecord.getWeight() / 2.2046f / 1000.0f));
            }
            body.put("jldw", "吨");
            body.put("csssbm", waste.getProductionNo());
            body.put("scssmc", waste.getProductionName());
            body.put("rqbzlx", waste.getContainerType());
            body.put("rqbzcz", waste.getContainerMaterial());
            body.put("rqbzgg", waste.getContainerSize());
            Storage storage = storageService.selectStorageById(warehouseRecord.getStorageId());
            if (storage == null) {
                throw new ServiceException("贮存设施不存在");
            }
            body.put("rqbzbm", waste.getContainerSize() + waste.getContainerMaterial() + waste.getContainerType());
            body.put("rqbzsl", "1");
            body.put("jbr", SecurityUtils.getUsername());
            body.put("qx", "1");
            body.put("mlnf", "2021");
            body.put("fwtx", waste.getDangerFeature());
            body.put("wxcf", waste.getDangerous());
            body.put("zycf", waste.getMainComponents());
            body.put("zysx", waste.getEmergencyMeasure());
            body.put("remark", "");
            body.put("create_user_id", SecurityUtils.getUsername());
            body.put("update_user_id", "");
            Unirest.setTimeouts(0, 0);
            String encryptEcb = Sm4util.encryptEcb(token, JSONObject.toJSONString(body));
            response = Unirest.post(urlMap.get("csTzService"))
                    .headers(header)
                    .body(encryptEcb)
                    .asString();
            warehouseRecord.setUploadInfo(response.getBody());
        } catch (Exception e) {
            throw new ServiceException("省平台危险废物产生失败");
        }
    }

    /**
     * 贮存设施列表
     *
     * @return
     */
    public String storageList() {
        HttpResponse<String> response = null;
        try {
            TreeMap<String, String> header = new TreeMap<>();
            header.put("token", token);
            header.put("key", key);
            header.put("sctype", "qypost");
            Map<String, String> body = new HashMap<>();
            body.put("sslx", "贮存");
            Unirest.setTimeouts(0, 0);
            String encryptEcb = Sm4util.encryptEcb(token, JSONObject.toJSONString(body));
            response = Unirest.post(urlMap.get("wrfzssQueryService"))
                    .headers(header)
                    .body(encryptEcb)
                    .asString();
        } catch (Exception e) {
            throw new ServiceException("获取省平台贮存设施列表失败");
        }
        return response.getBody();
    }

    public void init() {
        HwPlatformConfig hwPlatformConfig = hwPlatformConfigService.getDefaultPlatformConfig(SecurityUtils.getUserId().toString());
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
