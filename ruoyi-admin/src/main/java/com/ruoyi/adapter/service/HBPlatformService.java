package com.ruoyi.adapter.service;

import com.alibaba.fastjson2.JSONObject;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mashape.unirest.http.HttpResponse;
import com.mashape.unirest.http.Unirest;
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
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Stream;

@Service
@ConfigurationProperties("adapter.hb")
public class HBPlatformService {

    private static final Logger LOGGER = LoggerFactory.getLogger(HBPlatformService.class);

    @Resource
    private IHwPlatformConfigService hwPlatformConfigService;
    @Resource
    private IWasteService wasteService;
    @Resource
    private IStorageService storageService;
    @Resource
    private IWasteSourceService wasteSourceService;

    private String enterId;
    private String creditCode;
    private String compName;
    private String account;
    private String key;
    private String iv;
    private String csssjbr;
    private String zcssjbr;
    private String ysbmjbr;

    private Map<String, String> urlMap;

    public void init() {
        HwPlatformConfig hwPlatformConfig = hwPlatformConfigService.getDefaultPlatformConfig(SecurityUtils.getUserId().toString());
        JSONObject jsonObject = JSONObject.parseObject(hwPlatformConfig.getContent());
        key = jsonObject.getString("key");
        iv = jsonObject.getString("iv");
        account = jsonObject.getString("account");
        compName = jsonObject.getString("compName");
        creditCode = jsonObject.getString("creditCode");
        csssjbr = jsonObject.getString("csssjbr");
        zcssjbr = jsonObject.getString("zcssjbr");
        ysbmjbr = jsonObject.getString("ysbmjbr");
    }


    public synchronized String getEnterId() {
        if (StringUtils.isNotEmpty(enterId)) {
            return enterId;
        }
        HttpResponse<String> response = null;
        try {
            ImmutableMap<Object, Object> params = ImmutableMap.builder()
                    .put("creditCode", creditCode)
                    .put("compName", compName)
                    .put("account", account)
                    .build();
            TreeMap<String, Object> body = new TreeMap<>();
            body.put("key", key);
            body.put("json", encrypt(JSONObject.toJSONString(params)));
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("getEnter"))
                    .header("Content-Type", "application/json")
                    .body(JSONObject.toJSONString(body))
                    .asString();
            LOGGER.info("获取企业信息平台返回: {}", response.getBody());
            JSONObject res = JSONObject.parseObject(response.getBody());
            JSONObject data = res.getJSONObject("data");
            enterId = data.getString("enterId");
            return enterId;
        } catch (Exception e) {
            throw new ServiceException("获取enterId失败: " + e.getMessage());
        }
    }


    /**
     * 过企业申报的当年产废计划或产废台账获取企业产废废物代码数组
     *
     * @return
     */
    public String getWasteList() {
        HttpResponse<String> response = null;
        try {
            ImmutableMap<Object, Object> params = ImmutableMap.builder()
                    .put("enterId", getEnterId())
                    .build();
            TreeMap<String, Object> body = new TreeMap<>();
            body.put("key", key);
            body.put("json", encrypt(JSONObject.toJSONString(params)));
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("getWaste"))
                    .header("Content-Type", "application/json")
                    .body(JSONObject.toJSONString(body))
                    .asString();
            LOGGER.info("获取产废废物: {}", response.getBody());
        } catch (Exception e) {
            throw new ServiceException("获取废物列表失败: " + e.getMessage());
        }
        return response.getBody();
    }


    /**
     * 过企业申报的当年产废计划或产废台账获取企业产废废物代码数组
     *
     * @return
     */
    public String getStorageList() {
        HttpResponse<String> response = null;
        try {
            ImmutableMap<Object, Object> params = ImmutableMap.builder()
                    .put("enterId", getEnterId())
                    .build();
            TreeMap<String, Object> body = new TreeMap<>();
            body.put("key", key);
            body.put("json", encrypt(JSONObject.toJSONString(params)));
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("getStorageFacility"))
                    .header("Content-Type", "application/json")
                    .body(JSONObject.toJSONString(body))
                    .asString();
            LOGGER.info("获取贮存设施: {}", response.getBody());
        } catch (Exception e) {
            throw new ServiceException("获取贮存设施失败: " + e.getMessage());
        }
        return response.getBody();
    }


    public String getProductionList() {
        HttpResponse<String> response = null;
        try {
            ImmutableMap<Object, Object> params = ImmutableMap.builder()
                    .put("enterId", getEnterId())
                    .build();
            TreeMap<String, Object> body = new TreeMap<>();
            body.put("key", key);
            body.put("json", encrypt(JSONObject.toJSONString(params)));
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("getProduceFacility"))
                    .header("Content-Type", "application/json")
                    .body(JSONObject.toJSONString(body))
                    .asString();
            LOGGER.info("获取产废设施: {}", response.getBody());
        } catch (Exception e) {
            throw new ServiceException("获取产废设施失败: " + e.getMessage());
        }
        return response.getBody();
    }


    public String getQRCode(WarehouseRecord warehouseRecord) {
        HttpResponse<String> response = null;
        try {
            HashMap<String, Object> params = new HashMap<>();
            params.put("dataId", UUID.randomUUID().toString());
            params.put("enterId", getEnterId());
            Date now = new Date();
            params.put("intime", DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", now));
            Waste waste = wasteService.selectWasteById(warehouseRecord.getWasteId());
            if (waste == null) {
                throw new ServiceException("当前入库记录危废信息为空");
            }
            params.put("wasteName", waste.getName());
            params.put("wasteCode", waste.getLittleNo());
            params.put("physical", waste.getPattern());
            params.put("dangerousChar", waste.getDangerous());
            params.put("situation", waste.getMainComponents());
            params.put("hazardousName", waste.getDangerSituation());
            params.put("safetyMeasure", waste.getEmergencyMeasure());
            params.put("inboundNum", warehouseRecord.getWeight());
//            params.put("inboundNum", "20");
            params.put("regainQrcodeFlag", "0");
            TreeMap<String, Object> body = new TreeMap<>();
            body.put("key", key);
            body.put("json", encrypt(JSONObject.toJSONString(params)));
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("getQrcode"))
                    .header("Content-Type", "application/json")
                    .body(JSONObject.toJSONString(body))
                    .asString();
            LOGGER.info("获取标签二维码: {}", response.getBody());
        } catch (Exception e) {
            throw new ServiceException("获取标签二维码失败: " + e.getMessage());
        }
        return response.getBody();

    }

    public Object wasteOutbound(WarehouseRecordWrapper warehouseRecord, OutboundRecord outboundRecord) {
        HttpResponse<String> response = null;
        try {
            HashMap<String, Object> params = new HashMap<>();
            params.put("dataId", UUID.randomUUID().toString());
            params.put("enterId", getEnterId());
            params.put("outboundType", "1");
            Date now = new Date();
            params.put("outTime", DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", now));

            params.put("inboundArrays", "贮存入库");
            String accountId = Optional.of(warehouseRecord)
                    .map(WarehouseRecord::getUploadInfo)
                    .map(JSONObject::parseObject)
                    .map(job -> job.getString("accountId"))
                    .orElse(null);
            if (accountId == null) {
                throw new ServiceException("当前入库记录未上报省平台");
            }
            params.put("accountId", accountId);
            TreeMap<String, Object> body = new TreeMap<>();
            body.put("key", key);
            body.put("json", encrypt(JSONObject.toJSONString(params)));
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("outbound"))
                    .header("Content-Type", "application/json")
                    .body(JSONObject.toJSONString(body))
                    .asString();
        } catch (Exception e) {
            throw new ServiceException("获取标签二维码失败: " + e.getMessage());
        }
        return response.getBody();
    }


    public String reportWeight(WarehouseRecord warehouseRecord) {
        HttpResponse<String> response = null;
        try {
            HashMap<String, Object> params = new HashMap<>();
            params.put("enterId", getEnterId());
            params.put("accountType", "1");
            Waste waste = wasteService.selectWasteById(warehouseRecord.getWasteId());
            if (waste == null) {
                throw new ServiceException("当前入库记录危废信息为空");
            }
            params.put("wasteId", waste.getPlatformId());
            Storage storage = storageService.selectStorageById(warehouseRecord.getStorageId());
            if (storage == null) {
                throw new ServiceException("当前入库记录贮存设施信息为空");
            }
            params.put("storageId", storage.getPlatformId());
            WasteSource wasteSource = wasteSourceService.selectWasteSourceById(warehouseRecord.getWasteSourceId());
            if (wasteSource == null) {
                throw new ServiceException("当前入库记录产废设施信息为空");
            }
            params.put("produceId", wasteSource.getPlatformId());
            params.put("inboundNum", warehouseRecord.getWeight());
//            params.put("inboundNum", "0.01");
            Date now = new Date();
            params.put("createDate", DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", now));
            params.put("intime", DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", now));
            params.put("produePerson", csssjbr);
            params.put("storagePerson", zcssjbr);
            params.put("transportPerson", ysbmjbr);
            params.put("packageNum", "1");
            params.put("packageType", "4");
            String qrCodeResponse = getQRCode(warehouseRecord);
            JSONObject qrCodeRes = JSONObject.parseObject(qrCodeResponse);
            JSONObject qrCodeData = qrCodeRes.getJSONObject("data");
            if (qrCodeData == null) {
                throw new ServiceException("获取数字识别码失败：" + qrCodeResponse);
            }
            String identifyCode = qrCodeData.getString("identifyCode");
            String qrcode = qrCodeData.getString("qrcode");
            params.put("identifyCode", identifyCode);
            params.put("qrcode", qrcode);
            TreeMap<String, Object> body = new TreeMap<>();
            body.put("key", key);
            body.put("json", encrypt(JSONObject.toJSONString(params)));
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("inbound"))
                    .header("Content-Type", "application/json")
                    .body(JSONObject.toJSONString(body))
                    .asString();
            LOGGER.info("产废上报结果: {}", response.getBody());
            JSONObject reportResponse = JSONObject.parseObject(response.getBody());
            JSONObject reportData = reportResponse.getJSONObject("data");
            String accountId = reportData.getString("accountId");
            String batchNo = reportData.getString("batchNo");
            warehouseRecord.setUploadInfo(JSONObject.toJSONString(ImmutableMap.of(
                    "identifyCode", identifyCode,
                    "qrcode", qrcode,
                    "accountId", accountId,
                    "batchNo", batchNo
            )));
        } catch (Exception e) {
            throw new ServiceException("产废上报失败: " + response.getBody());
        }
        return response.getBody();
    }


    public String cancel(WarehouseRecord warehouseRecord) {
        HttpResponse<String> response = null;
        try {
            HashMap<String, Object> params = new HashMap<>();
            params.put("enterId", getEnterId());
            params.put("cancelType", "1");
            String accountId = Optional.of(warehouseRecord)
                    .map(WarehouseRecord::getUploadInfo)
                    .map(JSONObject::parseObject)
                    .map(job -> job.getString("accountId"))
                    .orElse(null);
            if (accountId == null) {
                throw new ServiceException("当前入库记录未上报省频台");
            }
            params.put("accountId", accountId);
            params.put("inboundArrays", JSONObject.toJSONString(ImmutableList.of()));
            TreeMap<String, Object> body = new TreeMap<>();
            body.put("key", key);
            body.put("json", encrypt(JSONObject.toJSONString(params)));
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("inbound"))
                    .header("Content-Type", "application/json")
                    .body(JSONObject.toJSONString(body))
                    .asString();
            LOGGER.info("撤销产废上报结果: {}", response.getBody());
        } catch (Exception e) {
            throw new ServiceException("撤销产废上报失败: " + e.getMessage());
        }
        return response.getBody();
    }


    private Cipher cipher;

    private synchronized Cipher getCipher() throws Exception {
        if (cipher != null) {
            return cipher;
        }
        cipher = Cipher.getInstance("AES/CBC/ZeroBytePadding", "BC");
        SecretKeySpec keySpec = new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "AES");
        IvParameterSpec ivSpec = new IvParameterSpec(iv.getBytes(StandardCharsets.UTF_8));
        cipher.init(Cipher.ENCRYPT_MODE, keySpec, ivSpec);
        return cipher;
    }


    public String encrypt(String encryptData) throws Exception {
        byte[] dataBytes = encryptData.getBytes(StandardCharsets.UTF_8);
        byte[] encrypted = getCipher().doFinal(dataBytes);
        Base64.Encoder encoder = Base64.getEncoder();
        return encoder.encodeToString(encrypted);
    }

    public void setUrlMap(Map<String, String> urlMap) {
        this.urlMap = urlMap;
    }
}
