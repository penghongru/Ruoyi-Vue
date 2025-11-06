package com.ruoyi.adapter.service;

import com.alibaba.fastjson2.JSONObject;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mashape.unirest.http.HttpResponse;
import com.mashape.unirest.http.Unirest;
import com.mashape.unirest.http.exceptions.UnirestException;
import com.ruoyi.adapter.encrypt.TestEncrypt;
import com.ruoyi.basic.domain.HwPlatformConfig;
import com.ruoyi.basic.service.IHwPlatformConfigService;
import com.ruoyi.business.domain.*;
import com.ruoyi.business.service.IStorageService;
import com.ruoyi.business.service.IWasteService;
import com.ruoyi.business.service.IWasteSourceService;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
@ConfigurationProperties("adapter.nmg")
public class NMGPlatformService {
    private static Logger LOGGER = LoggerFactory.getLogger(NMGPlatformService.class);

    @Resource
    private IHwPlatformConfigService hwPlatformConfigService;
    @Resource
    private IWasteService wasteService;
    @Resource
    private IWasteSourceService wasteSourceService;
    @Resource
    private IStorageService storageService;

    private TestEncrypt encrypt = new TestEncrypt();

    private Map<String, String> urlMap;
    private String token;
    private String entId;


    /**
     * 产废设施信息查询接口
     *
     * @return
     */
    public String facilityList() {
        HttpResponse<String> response = null;
        try {
            Map<String, String> body = new HashMap<>();
            body.put("token", token);
            ImmutableMap<String, String> data = ImmutableMap.<String, String>builder()
                    .put("entId", entId)
                    .build();
            body.put("data", encodeData(JSONObject.toJSONString(data)));
            body.put("apiName", "/listProduceFacilities");
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("url"))
                    .header("Content-Type", "application/json")
                    .body(JSONObject.toJSONString(body))
                    .asString();
            LOGGER.info("上海-获取产废设施列表：{}", response.getBody());
        } catch (UnirestException e) {
            throw new ServiceException("获取产废设施数据失败：" + e.getMessage());
        }
        return response.getBody();
    }

    /**
     * 贮存设施信息查询接口
     *
     * @return
     */
    public String storageList() {
        HttpResponse<String> response = null;
        try {
            Map<String, String> body = new HashMap<>();
            body.put("token", token);
            ImmutableMap<String, String> data = ImmutableMap.<String, String>builder()
                    .put("entId", entId)
                    .build();
            body.put("data", encodeData(JSONObject.toJSONString(data)));
            body.put("apiName", "/listStorageInfo");
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("url"))
                    .header("Content-Type", "application/json")
                    .body(JSONObject.toJSONString(body))
                    .asString();
            LOGGER.info("上海-获取贮存列表：{}", response.getBody());
        } catch (UnirestException e) {
            throw new ServiceException("获取贮存设备数据失败：" + e.getMessage());
        }
        return response.getBody();
    }

    /**
     * 危废信息查询接口
     *
     * @return
     */
    public String wasteList() {
        HttpResponse<String> response = null;
        try {
            Map<String, String> body = new HashMap<>();
            body.put("token", token);
            ImmutableMap<String, String> data = ImmutableMap.<String, String>builder()
                    .put("entId", entId)
                    .build();
            body.put("data", encodeData(JSONObject.toJSONString(data)));
            body.put("apiName", "/listWasteInfo");
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("url"))
                    .header("Content-Type", "application/json")
                    .body(JSONObject.toJSONString(body))
                    .asString();
            LOGGER.info("上海-获取危废列表：{}", response.getBody());
        } catch (UnirestException e) {
            throw new ServiceException("获取危废数据失败：" + e.getMessage());
        }
        return response.getBody();
    }

    /**
     * 数字化标签打印接口
     *
     * @return
     */
    public String printLabel(WarehouseRecord warehouseRecord) {
        String packageCode = Optional.of(warehouseRecord)
                .map(WarehouseRecord::getUploadInfo)
                .map(JSONObject::parseObject)
                .map(obj -> obj.getJSONObject("data"))
                .map(obj -> obj.getString("packageCode"))
                .orElse(null);
        if (StringUtils.isBlank(packageCode)) {
            throw new ServiceException("当前入库记录packageCode为空，请确认该记录是否成功上报省平台");
        }
        HttpResponse<String> response = null;
        try {
            Map<String, String> body = new HashMap<>();
            body.put("token", token);
            ImmutableMap<String, String> data = ImmutableMap.<String, String>builder()
                    .put("entId", entId)
                    .put("packageCode", packageCode)
                    .build();
            body.put("data", encodeData(JSONObject.toJSONString(data)));
            body.put("apiName", "/package/label");
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("url"))
                    .header("Content-Type", "application/json")
                    .body(JSONObject.toJSONString(body))
                    .asString();
        } catch (UnirestException e) {
            throw new ServiceException("获取标签信息失败");
        }
        return response.getBody();
    }

    /**
     * 取消称重接口
     *
     * @return
     */
    public void cancelWeight(WarehouseRecord warehouseRecord) {
        String packageCode = Optional.of(warehouseRecord)
                .map(WarehouseRecord::getUploadInfo)
                .map(JSONObject::parseObject)
                .map(obj -> obj.getJSONObject("data"))
                .map(obj -> obj.getString("packageCode"))
                .orElse(null);
        if (StringUtils.isBlank(packageCode)) {
            throw new ServiceException("当前入库记录packageCode为空，请确认该记录是否成功上报省平台");
        }
        HttpResponse<String> response = null;
        try {
            Map<String, String> body = new HashMap<>();
            body.put("token", token);
            ImmutableMap<String, String> data = ImmutableMap.<String, String>builder()
                    .put("entId", entId)
                    .put("packageCode", packageCode)
                    .build();
            body.put("data", encodeData(JSONObject.toJSONString(data)));
            body.put("apiName", "/cancelweight");
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("url"))
                    .header("Content-Type", "application/json")
                    .body(JSONObject.toJSONString(body))
                    .asString();
        } catch (UnirestException e) {
            throw new ServiceException("取消称重失败");
        }
    }

    /**
     * 危废产生称重申报接口
     *
     * @return
     */
    public void reportWeight(WarehouseRecord warehouseRecord) {
        HttpResponse<String> response = null;
        Storage storage = storageService.selectStorageById(warehouseRecord.getStorageId());
        if (storage == null) {
            throw new ServiceException("贮存设施不存在");
        }
        Waste waste = wasteService.selectWasteById(warehouseRecord.getWasteId());
        if (waste == null) {
            throw new ServiceException("废物不存在");
        }
        WasteSource wasteSource = wasteSourceService.selectWasteSourceById(warehouseRecord.getWasteSourceId());
        if (wasteSource == null) {
            throw new ServiceException("产废源不存在");
        }
        try {
            Map<String, String> body = new HashMap<>();
            body.put("token", token);
            ImmutableMap<String, String> data = ImmutableMap.<String, String>builder()
                    .put("entId", entId)
                    .put("storageId", storage.getPlatformId())
                    .put("wasteId", waste.getPlatformId())
                    .put("productFacilityId", wasteSource.getFacilityCode())
                    .put("quantity", warehouseRecord.getWeight().toString())
//                    .put("quantity", "0.01")
                    .put("unit", warehouseRecord.getUnit())
                    .put("produceDate", DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", warehouseRecord.getGenerateDate()))
                    .put("remark", "称重入库")
                    .build();
            body.put("data", encodeData(JSONObject.toJSONString(data)));
            body.put("apiName", "/weight");
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("url"))
                    .header("Content-Type", "application/json")
                    .body(JSONObject.toJSONString(body))
                    .asString();
            warehouseRecord.setUploadInfo(Optional.of(response)
                    .map(HttpResponse::getBody)
                    .map(JSONObject::parseObject)
                    .map(obj -> obj.getJSONObject("msg"))
                    .map(obj -> JSONObject.toJSONString(obj))
                    .orElse(null));
        } catch (UnirestException e) {
            throw new ServiceException("上报称重失败");
        }
    }


    /**
     * 出库申报接口
     *
     * @return
     */
    public Object wasteOutbound(WarehouseRecord warehouseRecord,OutboundRecord outboundRecord) {
        String packageCode = Optional.of(warehouseRecord)
                .map(WarehouseRecord::getUploadInfo)
                .map(JSONObject::parseObject)
                .map(obj -> obj.getJSONObject("data"))
                .map(obj -> obj.getString("packageCode"))
                .orElse(null);
        if (StringUtils.isBlank(packageCode)) {
            throw new ServiceException("当前入库记录packageCode为空，请确认该记录是否成功上报省平台");
        }
        HttpResponse<String> response = null;
        try {
            Map<String, String> body = new HashMap<>();
            body.put("token", token);
            ImmutableMap<String, String> data = ImmutableMap.<String, String>builder()
                    .put("entId", entId)
                    .put("packageCodes", JSONObject.toJSONString(ImmutableList.of(packageCode)))
                    .build();
            body.put("data", encodeData(JSONObject.toJSONString(data)));
            body.put("apiName", "/outInventory");
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("url"))
                    .header("Content-Type", "application/json")
                    .body(JSONObject.toJSONString(body))
                    .asString();
        } catch (UnirestException e) {
            throw new ServiceException("出库申报失败：" + e.getMessage());
        }
        return response.getBody();
    }


    public void init() {
        HwPlatformConfig hwPlatformConfig = hwPlatformConfigService.getDefaultPlatformConfig(SecurityUtils.getUserId().toString());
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
