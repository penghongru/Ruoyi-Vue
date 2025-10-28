package com.ruoyi.adapter.service;

import cn.hutool.core.util.HexUtil;
import cn.hutool.crypto.SmUtil;
import cn.hutool.crypto.symmetric.SM4;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson2.JSONObject;
import com.google.common.collect.ImmutableList;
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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;

@Service
@ConfigurationProperties("adapter.sx")
public class SXPlatformService {
    private static final Logger LOGGER = LoggerFactory.getLogger(SXPlatformService.class);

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
            // 发送POST请求
            Map headers = new HashMap<>();
            headers.put("Content-Type", "application/json");
            headers.put("token", token);
            String jsonBody = JSONUtil.toJsonStr(generateParam(new HashMap<>()));
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("wasteList"))
                    .headers(headers)
                    .body(jsonBody)
                    .asString();
        } catch (Exception e) {
            throw new ServiceException("获取省平台废物列表失败");
        }
        return response.getBody();
    }


    public Map<String, Object> generateParam(Map<String,Object> params) {
        // 第一步：获取token凭证
        // token凭证（此为示例，需替换为实际凭证）
        // 接口入参
        // 使用SM4加密请求数据
        String data = encrypt(JSONUtil.toJsonStr(params), token);

        // 第二步：生成签名
        // 随机字符串（最大不超过36位）
        String nonce = UUID.randomUUID().toString().replace("-", "");
        // 当前时间戳（10位整数；单位：秒）
        String timestamp = String.valueOf((int) (System.currentTimeMillis() / 1000));

        // 生成签名
        String sign = createOpenSign(data, nonce, timestamp);

        // 第三步：调用请求体
        // 调用请求体
        Map param = new HashMap<>();
        param.put("data", data);
        param.put("nonce", nonce);
        param.put("timestamp", timestamp);
        param.put("sign", sign);

        return param;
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
            body.put("ysjbr", ysjbr);
            body.put("zcjbr", zcjbr);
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


    public void checkUnStorageWasteCreate() {
//        fixWasteCreate("1733318996039XUWQC89M","HWCS2024120421295339I3GFWB5","TS001","S02-贮存仓库","A4危废仓","80","0.01");
    }

    public String getRandomId() {
        return String.valueOf((int) (Math.random() * 100000));
    }

    public void fixWasteCreate(String sid, String cspch, String zcssbm, String zcsslx, String ssmc, String sjzcnl, String rkl) {
        HttpResponse<String> response = null;
        Map<String, String> uploadInfo = new HashMap<>();
        try {
            TreeMap<String, String> header = new TreeMap<>();
            Map<String, String> body = new HashMap<>();
            String encryptEcb = "";
            uploadInfo.put("sid", sid);
            uploadInfo.put("cspch", cspch);

            // 危废入库基本信息
            header = new TreeMap<>();
            header.put("token", token);
            header.put("sctype", "qypost");
            body = new HashMap<>();
            body.put("sid", "");
            body.put("zjxtid", getRandomId());
            body.put("lx", "0");
            String rkpch = generateRkpch();
            uploadInfo.put("rkpch", rkpch);
            body.put("rkpch", rkpch);
            body.put("rksj", DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", DateUtils.getNowDate()));
            body.put("zcssbm", zcssbm);
            body.put("zcsslx", zcsslx);
            body.put("ysjbr", ysjbr);
            body.put("zcjbr", zcjbr);
            body.put("create_user_id", SecurityUtils.getUsername());
            body.put("update_user_id", "");
            body.put("ssmc", ssmc);
            body.put("sjzcnl", sjzcnl);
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
            header.put("sctype", "qypost");
            body = new HashMap<>();
            body.put("sid", "");
            body.put("msid", basicId);
            body.put("lx", "0");
            body.put("zjxtid", getRandomId());
            body.put("cspch", cspch);
            body.put("create_user_id", SecurityUtils.getUsername());
            body.put("update_user_id", "");
            body.put("rkl", rkl);
            Unirest.setTimeouts(0, 0);
            encryptEcb = Sm4util.encryptEcb(token, JSONObject.toJSONString(body));
            response = Unirest.post(urlMap.get("rkTzFwxxService"))
                    .headers(header)
                    .body(encryptEcb)
                    .asString();
            LOGGER.info("rkTzFwxxService: {}", response.getBody());
            uploadInfo.put("rkWasteSid", JSONObject.parseObject(response.getBody()).getJSONObject("info").getString("sid"));
        } catch (Exception e) {
            LOGGER.error("省平台危险废物入库失败", e);
            throw new ServiceException("省平台危险废物入库失败");
        }
    }

    /**
     * 危险废物产生
     *
     * @return
     */
    public void wasteCreate(WarehouseRecord warehouseRecord) {
        if (StringUtils.isAnyEmpty(token, zcjbr, ysjbr, ckjbr)) {
            throw new ServiceException("平台配置不能为空,请完善平台配置");
        }
        HttpResponse<String> response = null;
        Map<String, String> uploadInfo = new HashMap<>();
        try {
            TreeMap<String, String> header = new TreeMap<>();
            header.put("token", token);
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
            body.put("wxcf", waste.getDangerFeature());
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

            // 增强JSON解析的异常处理
            try {
                JSONObject responseJson = JSONObject.parseObject(response.getBody());
                if (responseJson != null && responseJson.getJSONObject("info") != null) {
                    uploadInfo.put("rkWasteSid", responseJson.getJSONObject("info").getString("sid"));
                } else {
                    LOGGER.warn("省平台返回数据格式异常: {}", response.getBody());
                    uploadInfo.put("rkWasteSid", "PARSE_ERROR");
                    uploadInfo.put("error", "省平台返回数据格式异常");
                }
            } catch (Exception parseEx) {
                LOGGER.error("解析省平台返回数据失败: {}", response.getBody(), parseEx);
                uploadInfo.put("rkWasteSid", "PARSE_ERROR");
                uploadInfo.put("error", "解析省平台返回数据失败: " + parseEx.getMessage());
            }

            warehouseRecord.setUploadInfo(JSONObject.toJSONString(uploadInfo));
        } catch (Exception e) {
            LOGGER.error("省平台危险废物入库失败", e);
            // 设置失败状态，但不抛出异常，让调用方处理
            Map<String, String> errorInfo = new HashMap<>();
            errorInfo.put("error", e.getMessage());
            errorInfo.put("timestamp", DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", DateUtils.getNowDate()));
            errorInfo.put("status", "UPLOAD_FAILED");
            warehouseRecord.setUploadInfo(JSONObject.toJSONString(errorInfo));
            // 抛出异常，让调用方决定如何处理
            throw new ServiceException("省平台危险废物入库失败: " + e.getMessage());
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
        ysjbr = jsonObject.getString("ysjbr");
        zcjbr = jsonObject.getString("zcjbr");
        ckjbr = jsonObject.getString("ckjbr");
    }


    public void setToken(String token) {
        this.token = token;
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


    public String encrypt(String content, String sm4Key) {
        SM4 sm4 = new SM4(HexUtil.decodeHex(sm4Key));
        return sm4.encryptHex(content);
    }

    public String createOpenSign(String data, String nonce, String timestamp) {
        StringBuilder sb = new StringBuilder();
        sb.append("data=").append(data)
                .append("&").append("nonce=").append(nonce)
                .append("&").append("timestamp=").append(timestamp);
        String signStr = sb.toString();
        return SmUtil.sm3(signStr).toUpperCase();
    }


}
