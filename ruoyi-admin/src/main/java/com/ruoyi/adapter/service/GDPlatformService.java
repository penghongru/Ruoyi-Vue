package com.ruoyi.adapter.service;

import com.alibaba.fastjson2.JSONObject;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mashape.unirest.http.HttpResponse;
import com.mashape.unirest.http.Unirest;
import com.mashape.unirest.http.exceptions.UnirestException;
import com.ruoyi.adapter.encrypt.Sm4util;
import com.ruoyi.basic.domain.HwPlatformConfig;
import com.ruoyi.basic.service.IHwPlatformConfigService;
import com.ruoyi.business.domain.OutboundRecord;
import com.ruoyi.business.domain.Storage;
import com.ruoyi.business.domain.WarehouseRecord;
import com.ruoyi.business.domain.Waste;
import com.ruoyi.business.service.IStorageService;
import com.ruoyi.business.service.IWarehouseRecordService;
import com.ruoyi.business.service.IWasteService;
import com.ruoyi.business.service.IWasteSourceService;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.device.rsport.RS485Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;

@Service
@ConfigurationProperties("adapter.gd")
public class GDPlatformService {
    private static final Logger LOGGER = LoggerFactory.getLogger(GDPlatformService.class);

    @Resource
    private IHwPlatformConfigService hwPlatformConfigService;
    @Resource
    private IWasteService wasteService;
    @Resource
    private IWasteSourceService wasteSourceService;
    @Resource
    private IStorageService storageService;
    @Resource
    private IWarehouseRecordService warehouseRecordService;

    private Map<String, String> urlMap;
    private String token;
    private String key;
    private String ysjbr;
    private String zcjbr;
    private String ckjbr;

    private static List<String> randomChar = ImmutableList.<String>builder()
            .add("1", "2", "3", "4", "5", "6", "7", "8", "9", "0", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z")
            .build();

    public String generateCspch() {
        String code = "HWCS" + DateUtils.parseDateToStr("yyyyMMddHHmmss", DateUtils.getNowDate()) + (int) (Math.random() * 100);
        for (int row = 0; row < 8; row++) {
            code += randomChar.get((int) (Math.random() * randomChar.size()));
        }
        return code;
    }

    public String generateRkpch() {
        String code = "HWRK" + DateUtils.parseDateToStr("yyyyMMddHHmmss", DateUtils.getNowDate()) + (int) (Math.random() * 100);
        for (int row = 0; row < 8; row++) {
            code += randomChar.get((int) (Math.random() * randomChar.size()));
        }
        return code;
    }

    public String generateCkpch() {
        String code = "HWCK" + DateUtils.parseDateToStr("yyyyMMddHHmmss", DateUtils.getNowDate()) + (int) (Math.random() * 100);
        for (int row = 0; row < 8; row++) {
            code += randomChar.get((int) (Math.random() * randomChar.size()));
        }
        return code;
    }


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
    public Object wasteOutbound(WarehouseRecord warehouseRecord, OutboundRecord outboundRecord) {
        HttpResponse<String> response = null;
        try {
            TreeMap<String, String> header = new TreeMap<>();
            header.put("token", token);
            header.put("key", key);
            header.put("sctype", "qypost");
            Map<String, String> body = new HashMap<>();
            body.put("sid", "");
            body.put("lx", "0");
            body.put("zjxtid", outboundRecord.getId().toString());
            String ckpch = generateCkpch();
            body.put("ckpch", ckpch);
            body.put("cksj", DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", DateUtils.getNowDate()));
            LOGGER.info("ckjbr: {}", ckjbr);
            body.put("ckjbr", ckjbr);
            LOGGER.info("ysjbr: {}", ysjbr);
            body.put("ysjbr", ysjbr);
            body.put("qx", "2");
            body.put("create_user_id", SecurityUtils.getUsername());
            body.put("update_user_id", "");
            Unirest.setTimeouts(0, 0);
            String encryptEcb = Sm4util.encryptEcb(token, JSONObject.toJSONString(body));
            response = Unirest.post(urlMap.get("tzCkJbxxService"))
                    .headers(header)
                    .body(encryptEcb)
                    .asString();
            LOGGER.info("tzCkJbxxService: {}", response.getBody());
            JSONObject basicRes = JSONObject.parseObject(response.getBody());
            JSONObject info = basicRes.getJSONObject("info");
            String sid = info.getString("sid");


            header = new TreeMap<>();
            header.put("token", token);
            header.put("key", key);
            header.put("sctype", "qypost");
            body = new HashMap<>();
            body.put("sid", "");
            body.put("msid", sid);
            body.put("lx", "0");
            body.put("zjxtid", outboundRecord.getId().toString());
            String uploadInfo = warehouseRecord.getUploadInfo();
            JSONObject jsonObject = JSONObject.parseObject(uploadInfo);
            body.put("rkpch", jsonObject.getString("rkpch"));
            body.put("create_user_id", SecurityUtils.getUsername());
            body.put("update_user_id", "");
            body.put("ckpch", ckpch);
            body.put("rkfwid", jsonObject.getString("rkWasteSid"));
            body.put("ckl", outboundRecord.getWeight().toString());
            body.put("cyl", String.valueOf(Math.abs(outboundRecord.getWeight() - warehouseRecord.getWeight())));
            body.put("cspch", jsonObject.getString("cspch"));
            Unirest.setTimeouts(0, 0);
            encryptEcb = Sm4util.encryptEcb(token, JSONObject.toJSONString(body));
            response = Unirest.post(urlMap.get("tzCkFwxxService"))
                    .headers(header)
                    .body(encryptEcb)
                    .asString();
            LOGGER.info("tzCkFwxxService: {}", response.getBody());
        } catch (Exception e) {
            throw new ServiceException("危废平台出库失败");
        }
        return response.getBody();
    }

    /**
     * 危险废物入库台账废物信息
     *
     * @return
     */
    public Object wasteStorageInfo(WarehouseRecord warehouseRecord) {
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
    public String wasteStorage(WarehouseRecord warehouseRecord) {
        HttpResponse<String> response = null;
        try {
            TreeMap<String, String> header = new TreeMap<>();
            header.put("token", token);
            header.put("key", key);
            header.put("sctype", "qypost");
            Map<String, String> body = new HashMap<>();
            body.put("sid", "");
            body.put("zjxtid", warehouseRecord.getId().toString());
            body.put("lx", "0");
            body.put("rkpch", "");
            body.put("rksj", DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", warehouseRecord.getCreateTime()));
            Storage storage = storageService.selectStorageById(warehouseRecord.getStorageId());
            if (storage == null) {
                throw new ServiceException("贮存设施不存在");
            }
            body.put("zcssbm", storage.getFacilityCode());
            body.put("zcsslx", storage.getStorageType());
            body.put("ysjbr", "吴");
            body.put("zcjbr", "吴");
            body.put("create_user_id", SecurityUtils.getUsername());
            body.put("update_user_id", "");
            body.put("ssmc", storage.getStorageName());
            body.put("sjzcnl", storage.getSize());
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

    public Map<String, String> cspchMap = ImmutableMap.<String, String>builder()
            .build();


    public void checkUnStorageWasteCreate() {
        for (String sid : cspchMap.keySet()) {
            WarehouseRecord query = new WarehouseRecord();
            query.setUploadInfo(sid);
            List<WarehouseRecord> warehouseRecords = warehouseRecordService.selectWarehouseRecordList(query);
            if (warehouseRecords != null && !warehouseRecords.isEmpty()) {
                try {
                    fixWasteCreate(warehouseRecords.get(0));
                } catch (Exception e) {

                }
            }
        }
    }

    public void fixWasteCreate(WarehouseRecord warehouseRecord) {
        HttpResponse<String> response = null;
        Map<String, String> uploadInfo = new HashMap<>();
        try {
            TreeMap<String, String> header = new TreeMap<>();

            Map<String, String> body = new HashMap<>();
            Waste waste = wasteService.selectWasteById(warehouseRecord.getWasteId());
            if (waste == null) {
                throw new ServiceException("废物不存在");
            }
            Storage storage = storageService.selectStorageById(warehouseRecord.getStorageId());
            if (storage == null) {
                throw new ServiceException("贮存设施不存在");
            }
            String encryptEcb = "";
            JSONObject uploadRes = JSONObject.parseObject(warehouseRecord.getUploadInfo());
            JSONObject info = uploadRes.getJSONObject("info");
            if (info == null) {
                info = JSONObject.parseObject(warehouseRecord.getUploadInfo());
            }
            String sid = info.getString("sid");
            uploadInfo.put("sid", sid);
            uploadInfo.put("ewmwb", info.getString("ewmwb"));
            uploadInfo.put("szsbm", info.getString("szsbm"));
            String cspch = cspchMap.get(sid);
            uploadInfo.put("cspch", cspch);

            // 危废入库基本信息
            header = new TreeMap<>();
            header.put("token", token);
            header.put("key", key);
            header.put("sctype", "qypost");
            body = new HashMap<>();
            body.put("sid", "");
            body.put("zjxtid", warehouseRecord.getId().toString());
            body.put("lx", "0");
            String rkpch = generateRkpch();
            uploadInfo.put("rkpch", rkpch);
            body.put("rkpch", rkpch);
            body.put("rksj", DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", warehouseRecord.getCreateTime()));
            body.put("zcssbm", storage.getFacilityCode());
            body.put("zcsslx", storage.getBigDealMethod());
            body.put("ysjbr", ysjbr);
            body.put("zcjbr", zcjbr);
            body.put("create_user_id", SecurityUtils.getUsername());
            body.put("update_user_id", "");
            body.put("ssmc", storage.getStorageName());
            body.put("sjzcnl", storage.getAbility());
            Unirest.setTimeouts(0, 0);
            encryptEcb = Sm4util.encryptEcb(token, JSONObject.toJSONString(body));
            response = Unirest.post(urlMap.get("rkTzJbxxService"))
                    .headers(header)
                    .body(encryptEcb)
                    .asString();
            LOGGER.info("rkTzJbxxService: {}", response.getBody());
            String basicId = JSONObject.parseObject(response.getBody()).getJSONObject("info").getString("sid");
            uploadInfo.put("rkBasicSid", basicId);

            // 危废入库废物信息
            header = new TreeMap<>();
            header.put("token", token);
            header.put("key", key);
            header.put("sctype", "qypost");
            body = new HashMap<>();
            body.put("sid", "");
            body.put("msid", basicId);
            body.put("lx", "0");
            body.put("zjxtid", warehouseRecord.getId().toString());
            body.put("cspch", cspch);
            body.put("create_user_id", SecurityUtils.getUsername());
            body.put("update_user_id", "");
            body.put("rkl", warehouseRecord.getWeight().toString());
            Unirest.setTimeouts(0, 0);
            encryptEcb = Sm4util.encryptEcb(token, JSONObject.toJSONString(body));
            response = Unirest.post(urlMap.get("rkTzFwxxService"))
                    .headers(header)
                    .body(encryptEcb)
                    .asString();
            LOGGER.info("rkTzFwxxService: {}", response.getBody());
            uploadInfo.put("rkWasteSid", JSONObject.parseObject(response.getBody()).getJSONObject("info").getString("sid"));
            warehouseRecord.setUploadInfo(JSONObject.toJSONString(uploadInfo));
            warehouseRecordService.updateWarehouseRecord(warehouseRecord);
        } catch (Exception e) {
            LOGGER.error("省平台危险废物入库失败",e);
            throw new ServiceException("省平台危险废物入库失败");
        }
    }

    /**
     * 危险废物产生
     *
     * @return
     */
    public void wasteCreate(WarehouseRecord warehouseRecord) {
        if (StringUtils.isAnyEmpty(key, token, zcjbr, ysjbr, ckjbr)) {
            throw new ServiceException("平台配置不能为空,请完善平台配置");
        }
        HttpResponse<String> response = null;
        Map<String, String> uploadInfo = new HashMap<>();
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
            String cspch = generateCspch();
            uploadInfo.put("cspch", cspch);
            body.put("cspch", cspch);
            body.put("gljhid", "");
            body.put("fwdlbh", waste.getBigNo());
            body.put("fwdlmc", waste.getType());
            body.put("fwxlbh", waste.getLittleNo());
            body.put("fwxlmc", waste.getDangerous());
            body.put("fwxxmc", waste.getName());
            body.put("wlxz", waste.getPattern());
            body.put("cssj", DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", warehouseRecord.getCreateTime()));
            body.put("csl", warehouseRecord.getWeight().toString());
            body.put("jldw", RS485Util.getCurrentUnit());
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
            LOGGER.info("csTzService: {}", response.getBody());
            JSONObject uploadRes = JSONObject.parseObject(response.getBody());
            JSONObject info = uploadRes.getJSONObject("info");
            String sid = info.getString("sid");
            uploadInfo.put("sid", sid);
            uploadInfo.put("ewmwb", info.getString("ewmwb"));
            uploadInfo.put("szsbm", info.getString("szsbm"));


            // 危废入库基本信息
            header = new TreeMap<>();
            header.put("token", token);
            header.put("key", key);
            header.put("sctype", "qypost");
            body = new HashMap<>();
            body.put("sid", "");
            body.put("zjxtid", warehouseRecord.getId().toString());
            body.put("lx", "0");
            String rkpch = generateRkpch();
            uploadInfo.put("rkpch", rkpch);
            body.put("rkpch", rkpch);
            body.put("rksj", DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", warehouseRecord.getCreateTime()));
            body.put("zcssbm", storage.getFacilityCode());
            body.put("zcsslx", storage.getBigDealMethod());
            body.put("ysjbr", ysjbr);
            body.put("zcjbr", zcjbr);
            body.put("create_user_id", SecurityUtils.getUsername());
            body.put("update_user_id", "");
            body.put("ssmc", storage.getStorageName());
            body.put("sjzcnl", storage.getAbility());
            Unirest.setTimeouts(0, 0);
            encryptEcb = Sm4util.encryptEcb(token, JSONObject.toJSONString(body));
            response = Unirest.post(urlMap.get("rkTzJbxxService"))
                    .headers(header)
                    .body(encryptEcb)
                    .asString();
            LOGGER.info("rkTzJbxxService: {}", response.getBody());
            String basicId = JSONObject.parseObject(response.getBody()).getJSONObject("info").getString("sid");
            uploadInfo.put("rkBasicSid", basicId);

            // 危废入库废物信息
            header = new TreeMap<>();
            header.put("token", token);
            header.put("key", key);
            header.put("sctype", "qypost");
            body = new HashMap<>();
            body.put("sid", "");
            body.put("msid", basicId);
            body.put("lx", "0");
            body.put("zjxtid", warehouseRecord.getId().toString());
            body.put("cspch", cspch);
            body.put("create_user_id", SecurityUtils.getUsername());
            body.put("update_user_id", "");
            body.put("rkl", warehouseRecord.getWeight().toString());
            Unirest.setTimeouts(0, 0);
            encryptEcb = Sm4util.encryptEcb(token, JSONObject.toJSONString(body));
            response = Unirest.post(urlMap.get("rkTzFwxxService"))
                    .headers(header)
                    .body(encryptEcb)
                    .asString();
            LOGGER.info("rkTzFwxxService: {}", response.getBody());
            uploadInfo.put("rkWasteSid", JSONObject.parseObject(response.getBody()).getJSONObject("info").getString("sid"));
            warehouseRecord.setUploadInfo(JSONObject.toJSONString(uploadInfo));
        } catch (Exception e) {
            throw new ServiceException("省平台危险废物入库失败");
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
        ysjbr = jsonObject.getString("ysjbr");
        zcjbr = jsonObject.getString("zcjbr");
        ckjbr = jsonObject.getString("ckjbr");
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

    public String getYsjbr() {
        return ysjbr;
    }

    public void setYsjbr(String ysjbr) {
        this.ysjbr = ysjbr;
    }

    public String getZcjbr() {
        return zcjbr;
    }

    public void setZcjbr(String zcjbr) {
        this.zcjbr = zcjbr;
    }

    public String getCkjbr() {
        return ckjbr;
    }

    public void setCkjbr(String ckjbr) {
        this.ckjbr = ckjbr;
    }
}
