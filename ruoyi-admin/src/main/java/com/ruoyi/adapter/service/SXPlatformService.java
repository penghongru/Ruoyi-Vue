package com.ruoyi.adapter.service;

import cn.hutool.core.util.HexUtil;
import cn.hutool.crypto.SmUtil;
import cn.hutool.crypto.symmetric.SM4;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson2.JSONObject;
import com.mashape.unirest.http.HttpResponse;
import com.mashape.unirest.http.Unirest;
import com.ruoyi.basic.domain.HwPlatformConfig;
import com.ruoyi.basic.service.IHwPlatformConfigService;
import com.ruoyi.business.domain.*;
import com.ruoyi.business.service.IStorageService;
import com.ruoyi.business.service.IWarehouseRecordService;
import com.ruoyi.business.service.IWasteService;
import com.ruoyi.business.service.IWasteSourceService;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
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
    private String qyid;
    private String wlwsbtybh;
    private String csbmjbr;
    private String ysbmjbr;
    private String zcbmjbr;


    /**
     * 称重上报（使用和IOT接口一样的调用逻辑）
     * @param warehouseRecord 入库记录
     */
    public void reportWeight(WarehouseRecord warehouseRecord) {
        HttpResponse<String> response = null;
        try {
            // 获取关联数据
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

            // 构建业务数据
            Map<String, Object> data = new HashMap<>();
            // 数据唯一键：使用入库记录ID
            data.put("sjwyj", warehouseRecord.getId().toString());
            // 物联网设备统一编号：从平台配置获取
            data.put("wlwsbtybh", wlwsbtybh);
            // 企业ID：从平台配置获取
            data.put("qyid", qyid);
            // 生产设施统一编号：产废源的平台ID
            data.put("scsstybh", wasteSource.getPlatformId());
            // 产废信息统一编号：废物的平台ID
            data.put("cfxxtybh", waste.getPlatformId());
            // 贮存设施统一编号：贮存设施的平台ID
            data.put("zcsstybh", storage.getPlatformId());
            // 产生量：入库记录的重量
            data.put("csl", warehouseRecord.getWeight().toString());
//            data.put("csl", "0.01");
            // 产生时间：入库记录的产生时间
            data.put("cssj", DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", new Date()));
//            data.put("cssj", "2025-10-28 15:30:00");
            // 计量单位：入库记录的计量单位
            data.put("jldw", warehouseRecord.getUnit());
            // 产生部门经办人：从平台配置获取
            data.put("csbmjbr", csbmjbr);
            // 贮存部门经办人：从平台配置获取
            data.put("zcbmjbr", zcbmjbr);
            // 运送部门经办人：从平台配置获取
            data.put("ysbmjbr", ysbmjbr);
            // 备注：入库记录的备注
            data.put("bz", warehouseRecord.getRemark() != null ? warehouseRecord.getRemark() : "");
            // 扩展字段：可选，传空字符串
            data.put("kzzd", "");
            // 虚拟标签类型：固定值"1"
            data.put("xnbqlx", "1");
            // 密度和流量：可选，传空字符串
            data.put("mdhll", "");
            // 车辆类型，规格和载重量：可选，传空字符串
            data.put("cllxgghzzl", "");

            // 使用和IOT接口一样的调用逻辑
            String jsonBody = JSONUtil.toJsonStr(generateParam(data));

            // 设置请求头
            Map<String, String> headers = new HashMap<>();
            headers.put("Content-Type", "application/json");
            headers.put("token", token);

            // 发送请求
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("reportWeight"))
                    .headers(headers)
                    .body(jsonBody)
                    .asString();

            // 保存响应结果
            warehouseRecord.setUploadInfo(response.getBody());
            warehouseRecordService.updateWarehouseRecord(warehouseRecord);

            LOGGER.info("山西平台称重上报成功，响应：{}", response.getBody());
        } catch (Exception e) {
            LOGGER.error("上报省平台产废信息失败", e);
            throw new ServiceException("上报省平台产废信息失败：" + e.getMessage());
        }
    }

    /**
     * 产废设施列表
     * @return
     */
    public String productionsList() {
        HttpResponse<String> response = null;
        try {
            // 发送POST请求
            Map headers = new HashMap<>();
            headers.put("Content-Type", "application/json");
            headers.put("token", token);
            String jsonBody = JSONUtil.toJsonStr(generateParam(new HashMap<>()));
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("productionList"))
                    .headers(headers)
                    .body(jsonBody)
                    .asString();
        } catch (Exception e) {
            throw new ServiceException("获取省平台产废设施列表失败");
        }
        return response.getBody();
    }

    /**
     * 贮存设施列表
     *
     * @return
     */
    public String storageList() {
        HttpResponse<String> response = null;
        try {
            // 发送POST请求
            Map headers = new HashMap<>();
            headers.put("Content-Type", "application/json");
            headers.put("token", token);
            String jsonBody = JSONUtil.toJsonStr(generateParam(new HashMap<>()));
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("storageList"))
                    .headers(headers)
                    .body(jsonBody)
                    .asString();
        } catch (Exception e) {
            throw new ServiceException("获取省平台贮存设施列表失败");
        }
        return response.getBody();
    }


    /**
     * 危废列表
     * @return
     */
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

    public void init() {
        HwPlatformConfig hwPlatformConfig = hwPlatformConfigService.getDefaultPlatformConfig(SecurityUtils.getUserId().toString());
        JSONObject jsonObject = JSONObject.parseObject(hwPlatformConfig.getContent());
        token = jsonObject.getString("token");
        qyid = jsonObject.getString("qyid");
        wlwsbtybh = jsonObject.getString("wlwsbtybh");
        csbmjbr = jsonObject.getString("csbmjbr");
        ysbmjbr = jsonObject.getString("ysbmjbr");
        zcbmjbr = jsonObject.getString("zcbmjbr");
    }


    public void setToken(String token) {
        this.token = token;
    }

    public void setUrlMap(Map<String, String> urlMap) {
        this.urlMap = urlMap;
    }

    public String getCsbmjbr() {
        return csbmjbr;
    }

    public void setCsbmjbr(String csbmjbr) {
        this.csbmjbr = csbmjbr;
    }

    public String getYsbmjbr() {
        return ysbmjbr;
    }

    public void setYsbmjbr(String ysbmjbr) {
        this.ysbmjbr = ysbmjbr;
    }

    public String getZcbmjbr() {
        return zcbmjbr;
    }

    public void setZcbmjbr(String zcbmjbr) {
        this.zcbmjbr = zcbmjbr;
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
}
