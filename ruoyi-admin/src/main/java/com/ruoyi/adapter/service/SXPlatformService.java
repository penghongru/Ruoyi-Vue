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
    @Resource
    private com.ruoyi.business.service.IOutboundRecordService outboundRecordService;

    private Map<String, String> urlMap;
    private String token;
    private String qyid;
    private String wlwsbtybh;
    private String csbmjbr;
    private String ysbmjbr;
    private String zcbmjbr;


    /**
     * 废物出库（山西平台）
     * @param warehouseRecord 入库记录
     * @param outboundRecord 出库记录
     * @return 响应结果
     */
    public Object wasteOutbound(WarehouseRecordWrapper warehouseRecord, OutboundRecord outboundRecord) {
        HttpResponse<String> response = null;
        try {
            // 获取贮存设施信息
            Storage storage = storageService.selectStorageById(outboundRecord.getStorageId());
            if (storage == null) {
                throw new ServiceException("贮存设施不存在");
            }

            // 从入库记录的uploadInfo中解析szsbm（数字识别码）
            String szsbm = parseSzsbmFromUploadInfo(warehouseRecord.getUploadInfo());
            if (szsbm == null || szsbm.isEmpty()) {
                throw new ServiceException("入库记录未包含数字识别码，请确认入库时已成功上报省平台");
            }

            // 构建出库接口入参
            Map<String, Object> data = new HashMap<>();
            // 数据唯一键：使用出库记录ID
            data.put("sjwyj", UUID.randomUUID().toString());
            // 物联网设备统一编号：从平台配置获取
            data.put("wlwsbtybh", wlwsbtybh);
            // 企业ID：从平台配置获取
            data.put("qyid", qyid);
            // 贮存设施统一编号：贮存设施的平台ID
            data.put("zcsstybh", storage.getPlatformId());
            // 数字识别码：从入库记录的uploadInfo中解析
            data.put("szsbm", szsbm);
            // 出库时间：使用出库记录的创建时间，往前挪1分钟
            Date outboundTime = DateUtils.addMinutes(outboundRecord.getCreateTime(), -1);
            data.put("cksj", DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", outboundTime));
            // 去向：根据处置方式映射
            data.put("qx", "wwlycz");
            // 扩展字段：可选，传空字符串
            data.put("kzzd", "");

            // 使用和IOT接口一样的调用逻辑
            String jsonBody = JSONUtil.toJsonStr(generateParam(data));

            // 设置请求头
            Map<String, String> headers = new HashMap<>();
            headers.put("Content-Type", "application/json");
            headers.put("token", token);

            // 发送请求
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("outStorage"))
                    .headers(headers)
                    .body(jsonBody)
                    .asString();

            // 验证响应结果
            validatePlatformResponse(response.getBody(), "出库上报");

            // 保存响应结果到出库记录的备注中
            outboundRecord.setRemark("出库上报响应：" + response.getBody());
            outboundRecordService.updateOutboundRecord(outboundRecord);

            LOGGER.info("山西平台出库上报成功，响应：{}", response.getBody());
        } catch (Exception e) {
            LOGGER.error("山西平台出库上报失败", e);
            throw new ServiceException("出库失败: " + e.getMessage());
        }
        return response.getBody();
    }

    /**
     * 验证山西省平台响应结果
     * @param responseBody 响应体
     * @param operationName 操作名称（用于日志）
     * @throws ServiceException 如果响应失败
     */
    private void validatePlatformResponse(String responseBody, String operationName) {
        try {
            if (responseBody == null || responseBody.isEmpty()) {
                throw new ServiceException(operationName + "失败：响应为空");
            }

            // 解析响应JSON
            JSONObject responseJson = JSONObject.parseObject(responseBody);

            // 检查code字段
            String code = responseJson.getString("code");
            if (!"1000".equals(code)) {
                // 获取错误信息
                String message = responseJson.getString("message");
                String errorMsg = operationName + "失败：" + (message != null ? message : "未知错误(code=" + code + ")");
                LOGGER.error("山西省平台{}失败，响应：{}", operationName, responseBody);
                throw new ServiceException(errorMsg);
            }
        } catch (ServiceException e) {
            // 直接抛出ServiceException
            throw e;
        } catch (Exception e) {
            LOGGER.error("解析山西省平台响应失败", e);
            throw new ServiceException(operationName + "失败：响应解析异常");
        }
    }

    /**
     * 从入库记录的uploadInfo中解析szsbm（数字识别码）
     * @param uploadInfo 上报信息JSON字符串
     * @return 数字识别码
     */
    private String parseSzsbmFromUploadInfo(String uploadInfo) {
        try {
            if (uploadInfo == null || uploadInfo.isEmpty()) {
                return null;
            }
            // 解析uploadInfo JSON
            JSONObject uploadInfoJson = JSONObject.parseObject(uploadInfo);

            // 检查是否有code字段，判断是否成功
            String code = uploadInfoJson.getString("code");
            if (!"1000".equals(code)) {
                LOGGER.warn("入库记录上报未成功，code: {}", code);
                return null;
            }

            // 从data字段中解析szsbm
            String dataStr = uploadInfoJson.getString("data");
            if (dataStr != null && !dataStr.isEmpty()) {
                JSONObject dataJson = JSONObject.parseObject(dataStr);
                return dataJson.getString("szsbm");
            }

            return null;
        } catch (Exception e) {
            LOGGER.error("解析uploadInfo失败", e);
            return null;
        }
    }

    /**
     * 将处置方式映射为山西平台的去向编码
     * @param dealMethod 处置方式
     * @return 去向编码
     */
    private String mapDealMethodToQx(String dealMethod) {
        if (dealMethod == null || dealMethod.isEmpty()) {
            // 默认返回委外利用处置
            return "zxlycz";
        }

        // 根据处置方式映射到山西平台的去向编码
        // zxlycz - 自行利用处置
        // lycz - 利用处置
        // wwlycz - 委外利用处置
        switch (dealMethod) {
            case "自行利用":
            case "自行处置":
            case "自行利用处置":
                return "zxlycz";
            case "利用":
            case "处置":
            case "利用处置":
                return "lycz";
            case "委外利用":
            case "委外处置":
            case "委外利用处置":
            default:
                return "wwlycz";
        }
    }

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
            // 数据唯一键：使用UUID生成
            data.put("sjwyj", UUID.randomUUID().toString());
            // 物联网设备统一编号：从平台配置获取
            data.put("wlwsbtybh", wlwsbtybh);
            // 企业ID：从平台配置获取
            data.put("qyid", qyid);
            // 生产设施统一编号：产废源的平台ID，如果为空则传"NO_PRODUCE"
            String scsstybh = wasteSource.getPlatformId();
            data.put("scsstybh", (scsstybh != null && !scsstybh.isEmpty()) ? scsstybh : "NO_PRODUCE");
            // 产废信息统一编号：废物的平台ID
            data.put("cfxxtybh", waste.getPlatformId());
            // 产生量：入库记录的重量
            data.put("csl", warehouseRecord.getWeight().toString());
//            data.put("csl", "0.01");
            // 产生部门经办人：从平台配置获取
            data.put("csbmjbr", csbmjbr);
            // 产生时间：入库记录的产生时间，往前挪1分钟
            Date createTime = DateUtils.addMinutes(warehouseRecord.getCreateTime(), -1);
            data.put("cssj", DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", createTime));
            // 计量单位：入库记录的计量单位（传中文，如：吨、千克、克）
            data.put("jldw", warehouseRecord.getUnit());
            // 容器类型：从废物信息获取（0-桶；1-槽罐；2-箱；3-编织袋；4-散装；5-其他）
            data.put("rqlx", "5");
            // 容器材质：从废物信息获取（1-金属；2-塑料；3-塑料复合；9-其他）
            data.put("rqcz", "9");
            // 容器容量：从废物信息获取（1-0-25L；2-25-50L；3-50-200L；4-200-1000L；9-其他）
            data.put("rqrl",  "9");
            // 备注：入库记录的备注
            data.put("bz", warehouseRecord.getRemark() != null ? warehouseRecord.getRemark() : "");
            // 扩展字段：可选，传空字符串
            data.put("kzzd", "");

            LOGGER.info("称重上报数据：{}", JSONUtil.toJsonStr(data));
            // 使用和IOT接口一样的调用逻辑
            String jsonBody = JSONUtil.toJsonStr(generateParam(data));

            // 设置请求头
            Map<String, String> headers = new HashMap<>();
            headers.put("Content-Type", "application/json");
            headers.put("token", token);

            // 发送请求
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("production"))
                    .headers(headers)
                    .body(jsonBody)
                    .asString();

            // 验证响应结果
            validatePlatformResponse(response.getBody(), "称重上报");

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
     * 扫码入库
     * @param warehouseRecord 入库记录
     */
    public void wasteStorage(WarehouseRecord warehouseRecord) {
        HttpResponse<String> response = null;
        try {
            // 获取关联数据
            Storage storage = storageService.selectStorageById(warehouseRecord.getStorageId());
            if (storage == null) {
                throw new ServiceException("贮存设施不存在");
            }

            // 从称重上报返回的数据中提取数字识别码
            String uploadInfo = warehouseRecord.getUploadInfo();
            if (uploadInfo == null || uploadInfo.isEmpty()) {
                throw new ServiceException("入库记录缺少称重上报信息，请先进行称重上报");
            }

            JSONObject uploadInfoJson = JSONObject.parseObject(uploadInfo);
            JSONObject uploadData = uploadInfoJson.getJSONObject("data");
            if (uploadData == null) {
                throw new ServiceException("称重上报数据格式错误");
            }

            String szsbm = uploadData.getString("szsbm");
            if (szsbm == null || szsbm.isEmpty()) {
                throw new ServiceException("称重上报数据中缺少数字识别码");
            }

            // 构建业务数据
            Map<String, Object> data = new HashMap<>();
            // 数据唯一键：使用UUID生成
            data.put("sjwyj", UUID.randomUUID().toString());
            // 物联网设备统一编号：从平台配置获取
            data.put("wlwsbtybh", wlwsbtybh);
            // 企业ID：从平台配置获取
            data.put("qyid", qyid);
            // 贮存设施统一编号：贮存设施的平台ID
            data.put("zcsstybh", storage.getPlatformId());
            // 入库时间：入库记录的创建时间，往前挪1分钟
            Date storageTime = DateUtils.addMinutes(warehouseRecord.getCreateTime(), -1);
            data.put("rksj", DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", storageTime));
            // 数字识别码：从称重上报返回数据中获取
            data.put("szsbm", szsbm);
            // 贮存部门经办人：从平台配置获取
            data.put("zcbmjbr", zcbmjbr);
            // 运送部门经办人：从平台配置获取
            data.put("ysbmjbr", ysbmjbr);
            // 扩展字段：可选，传空字符串
            data.put("kzzd", "");

            LOGGER.info("扫码入库数据：{}", JSONUtil.toJsonStr(data));
            // 使用和IOT接口一样的调用逻辑
            String jsonBody = JSONUtil.toJsonStr(generateParam(data));

            // 设置请求头
            Map<String, String> headers = new HashMap<>();
            headers.put("Content-Type", "application/json");
            headers.put("token", token);

            // 发送请求
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("storage"))
                    .headers(headers)
                    .body(jsonBody)
                    .asString();

            // 验证响应结果
            validatePlatformResponse(response.getBody(), "扫码入库");

            // 解析扫码入库返回数据
            JSONObject storageResponse = JSONObject.parseObject(response.getBody());
            JSONObject storageData = storageResponse.getJSONObject("data");

            // 将扫码入库返回的数据合并到原有的uploadInfo中
            if (storageData != null) {
                String rktzbm = storageData.getString("rktzbm");
                if (rktzbm != null) {
                    // 将入库台账编码添加到原有数据中
                    uploadData.put("rktzbm", rktzbm);
                    uploadInfoJson.put("data", uploadData);

                    // 保存合并后的响应结果
                    warehouseRecord.setUploadInfo(uploadInfoJson.toJSONString());
                    warehouseRecordService.updateWarehouseRecord(warehouseRecord);

                    LOGGER.info("山西平台扫码入库成功，合并后的数据：{}", uploadInfoJson.toJSONString());
                }
            }

            LOGGER.info("山西平台扫码入库成功，响应：{}", response.getBody());
        } catch (Exception e) {
            LOGGER.error("上报省平台扫码入库失败", e);
            throw new ServiceException("上报省平台扫码入库失败：" + e.getMessage());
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
