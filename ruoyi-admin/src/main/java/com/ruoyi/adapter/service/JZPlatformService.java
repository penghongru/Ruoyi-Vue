package com.ruoyi.adapter.service;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mashape.unirest.http.HttpResponse;
import com.mashape.unirest.http.Unirest;
import com.mashape.unirest.http.exceptions.UnirestException;
import com.ruoyi.adapter.domail.jz.GatherListQuery;
import com.ruoyi.basic.domain.HwPlatformConfig;
import com.ruoyi.basic.service.IHwPlatformConfigService;
import com.ruoyi.business.domain.Storage;
import com.ruoyi.business.domain.WarehouseRecord;
import com.ruoyi.business.domain.Waste;
import com.ruoyi.business.domain.WasteSource;
import com.ruoyi.business.service.IStorageService;
import com.ruoyi.business.service.IWarehouseRecordService;
import com.ruoyi.business.service.IWasteService;
import com.ruoyi.business.service.IWasteSourceService;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.sign.Md5Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;

@Service
@ConfigurationProperties("adapter.jz")
public class JZPlatformService {

    private static final Logger LOGGER = LoggerFactory.getLogger(JZPlatformService.class);

    @Resource
    private IHwPlatformConfigService hwPlatformConfigService;
    @Resource
    private IWasteService wasteService;
    @Resource
    private IStorageService storageService;
    @Resource
    private IWasteSourceService wasteSourceService;
    @Resource
    private IWarehouseRecordService warehouseRecordService;

    private String tpOpenId;
    private String tpwUserName;
    private String bciOpenId;
    private String bciName;
    private String bciId;
    // 贮存部门经办人ID
    private String zcjbr;
    // 运送部分经办人ID
    private String ysjbr;
    private Map<String, String> urlMap;
    private String deptId;

    public void init() {
        HwPlatformConfig hwPlatformConfig = hwPlatformConfigService.getDefaultPlatformConfig(SecurityUtils.getUserId().toString());
        JSONObject jsonObject = JSONObject.parseObject(hwPlatformConfig.getContent());
        tpOpenId = jsonObject.getString("tpOpenId");
        tpwUserName = jsonObject.getString("tpwUserName");
        bciOpenId = jsonObject.getString("bciOpenId");
        bciName = jsonObject.getString("bciName");
        zcjbr = jsonObject.getString("zcjbr");
        ysjbr = jsonObject.getString("ysjbr");
    }


    public Object printLabel(WarehouseRecord data) {
        JSONObject jsonObject = JSONObject.parseObject(data.getUploadInfo());
        Map uploadInfo = jsonObject.getJSONObject("data");
        if (uploadInfo == null) {
            throw new ServiceException(data.getUploadInfo());
        }
        TreeMap<String, Object> body = new TreeMap<>();
        Waste waste = wasteService.selectWasteById(data.getWasteId());
        if (waste == null) {
            throw new ServiceException("废物不存在");
        }
        body.put("bciId", getBciId());
        body.put("ysDepartmentId", ysjbr);
        body.put("zcDepartmentId", zcjbr);
        body.put("wlpgId", getRecordId(waste));
        body.put("wldbEndFrom", "1");
        body.put("wlerComponents", waste.getName());
        body.put("wlerHarmfulIngredient", waste.getDangerous());
        body.put("wlerMattersNeedingAttention", "密封保存");
        Storage storage = storageService.selectStorageById(data.getStorageId());
        if (storage == null) {
            throw new ServiceException("贮存设施不存在");
        }
        body.put("palnStroageId", storage.getPlatformId());
        body.put("wlerAddress", "");
        body.put("wlerCreator", SecurityUtils.getUsername());
        WasteSource wasteSource = wasteSourceService.selectWasteSourceById(data.getWasteSourceId());
        if (wasteSource == null) {
            throw new ServiceException("产废源不存在");
        }
        Long registrationId = Optional.of(data)
                .map(WarehouseRecord::getUploadInfo)
                .map(JSONObject::parseObject)
                .map(obj -> obj.getJSONObject("data"))
                .map(obj -> obj.getLong("id"))
                .orElse(0L);
        body.put("produceRegistrationList", ImmutableList.of(ImmutableMap.of("id", registrationId)));
        Map<String, String> headers = generateHeader(body);
        Unirest.setTimeouts(0, 0);
        HttpResponse<String> response = null;
        try {
            response = Unirest.post(urlMap.get("addEntryRegistration"))
                    .headers(headers)
                    .body(JSONObject.toJSONString(body))
                    .asString();
            JSONObject object = JSONObject.parseObject(response.getBody());
            Map res = object.getJSONObject("data");
            uploadInfo.putAll(res);
            data.setUploadInfo(jsonObject.toJSONString(uploadInfo));
            warehouseRecordService.updateWarehouseRecord(data);
        } catch (UnirestException e) {
            throw new ServiceException("入库失败");
        }
        return response.getBody();
    }


    public synchronized String getRecordId(Waste waste) {
        String recordId = null;
        HttpResponse<String> response = null;
        try {
            TreeMap<String, Object> body = new TreeMap<>();
            body.put("page", ImmutableMap.of(
                    "current", "1", "size", "10"
            ));
            body.put("bciId", getBciId());
            body.put("wlpgBcode", waste.getBigNo());
            body.put("wlpgScode", waste.getLittleNo());
            body.put("wlpgName", waste.getName());
            body.put("wlpgYear", DateUtils.parseDateToStr("yyyy", DateUtils.getNowDate()));
            body.put("type", "11");
            Map<String, String> headers = generateHeader(body);
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("gather"))
                    .headers(headers)
                    .body(JSONObject.toJSONString(body))
                    .asString();
            JSONObject jsonObject = JSONObject.parseObject(response.getBody());
            JSONObject data = jsonObject.getJSONObject("data");
            JSONArray records = data.getJSONArray("records");
            JSONObject record = JSONObject.from(records.get(0));
            recordId = record.getString("id");
            return recordId;
        } catch (UnirestException e) {
            throw new ServiceException("获取台账部门列表失败");
        }
    }

    public synchronized String requestDeptId() {
        if (StringUtils.isNotBlank(deptId)) {
            return deptId;
        }
        HttpResponse<String> response = null;
        try {
            TreeMap<String, String> body = new TreeMap<>();
            body.put("bciId", getBciId());
            body.put("wldType", "1");
            Map<String, String> headers = generateHeader(body);
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("dept"))
                    .headers(headers)
                    .body(JSONObject.toJSONString(body))
                    .asString();
            JSONObject jsonObject = JSONObject.parseObject(response.getBody());
            JSONArray data = jsonObject.getJSONArray("data");
            deptId = JSONObject.from(data.get(0)).getString("id");
            return deptId;
        } catch (UnirestException e) {
            throw new ServiceException("获取台账部门列表失败");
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
            TreeMap<String, String> body = new TreeMap<>();
            body.put("bciId", getBciId());
            Map<String, String> headers = generateHeader(body);
            Unirest.setTimeouts(0, 0);
            response = Unirest.post(urlMap.get("danger"))
                    .headers(headers)
                    .body(JSONObject.toJSONString(body))
                    .asString();
            LOGGER.info("获取产废废物: {}", response.getBody());
        } catch (UnirestException e) {
            throw new ServiceException("获取废物列表失败");
        }
        return response.getBody();
    }

    /**
     * 称重上报
     *
     * @param data
     * @return
     */
    public void weightReport(WarehouseRecord data) {
        TreeMap<String, String> body = new TreeMap<>();
        Waste waste = wasteService.selectWasteById(data.getWasteId());
        if (waste == null) {
            throw new ServiceException("废物不存在");
        }
        body.put("bciId", getBciId());
        body.put("wlpgId", getRecordId(waste));
        body.put("wlprQx", "1");
        String shape = waste.getPattern();
        if (StringUtils.isEmpty(shape)) {
            shape = "S";
        }
        body.put("wlprShape", shape);
        body.put("wlprProduce", Optional.of(data).map(WarehouseRecord::getWeight).map(String::valueOf).orElse(""));
        body.put("wlprPackNum", "1");
        Storage storage = storageService.selectStorageById(data.getStorageId());
        if (storage == null) {
            throw new ServiceException("贮存设施不存在");
        }
        body.put("wlprPackType", storage.getStorageType());
        body.put("wlprRqbzbm", storage.getFacilityCode());
        WasteSource wasteSource = wasteSourceService.selectWasteSourceById(data.getWasteSourceId());
        if (wasteSource == null) {
            throw new ServiceException("产废源不存在");
        }
        body.put("facilitiesId", wasteSource.getPlatformId());
        body.put("departmentId", requestDeptId());
        body.put("wldbEndFrom", "3");
        body.put("wlprCreator", SecurityUtils.getUsername());
        Map<String, String> headers = generateHeader(body);
        Unirest.setTimeouts(0, 0);
        HttpResponse<String> response = null;
        try {
            response = Unirest.post(urlMap.get("report"))
                    .headers(headers)
                    .body(JSONObject.toJSONString(body))
                    .asString();
            data.setUploadInfo(response.getBody());
        } catch (UnirestException e) {
            throw new ServiceException("称重上报失败");
        }
    }


    public void cancelWeight(WarehouseRecord data) {
        TreeMap<String, String> body = new TreeMap<>();
        String uploadInfo = data.getUploadInfo();
        JSONObject jsonObject = JSONObject.parseObject(uploadInfo);
        JSONObject val = jsonObject.getJSONObject("data");
        String id = val.getString("id");
        body.put("id", id);
        body.put("wlprZxyy", "终端注销");
        body.put("wlprCreator", SecurityUtils.getUsername());
        body.put("bciId", getBciId());
        Map<String, String> headers = generateHeader(body);
        Unirest.setTimeouts(0, 0);
        HttpResponse<String> response = null;
        try {
            response = Unirest.post(urlMap.get("cancelWeight"))
                    .headers(headers)
                    .body(JSONObject.toJSONString(body))
                    .asString();
        } catch (UnirestException e) {
            throw new ServiceException("取消称重失败");
        }

    }

    /**
     * 查询产生台账列表
     *
     * @return
     * @throws UnirestException
     */
    public Object getGatherList(GatherListQuery query) {
        TreeMap<String, String> body = new TreeMap<>();
        query.setBciId(getBciId());
        Map<String, String> headers = generateHeader(body);
        Unirest.setTimeouts(0, 0);
        HttpResponse<String> response = null;
        try {
            response = Unirest.post(urlMap.get("gather"))
                    .headers(headers)
                    .body(JSONObject.toJSONString(body))
                    .asString();
            LOGGER.info("获取产生台账: {}", response.getBody());
        } catch (UnirestException e) {
            throw new ServiceException("获取台账列表失败");
        }
        return response.getBody();
    }


    /**
     * 获取本企业当年管理计划获取申报的贮存设施数组
     *
     * @return
     */
    public String getStorageInfo() {
        Unirest.setTimeouts(0, 0);
        HttpResponse<String> response = null;
        try {
            TreeMap<String, String> body = new TreeMap<>();
            body.put("bciId", getBciId());
            Map<String, String> headers = generateHeader(body);
            response = Unirest.post(urlMap.get("storage"))
                    .headers(headers)
                    .body(JSONObject.toJSONString(body))
                    .asString();
            LOGGER.info("获取贮存设置: {}", response.getBody());
        } catch (UnirestException e) {
            throw new ServiceException("获取存储设施集合失败");
        }
        return response.getBody();
    }

    /**
     * 获取本企业当年管理计划申报的产废设施数组
     *
     * @return
     */
    public String getFacilitiesInfo() {
        Unirest.setTimeouts(0, 0);
        HttpResponse<String> response = null;
        try {
            TreeMap<String, String> body = new TreeMap<>();
            body.put("bciId", getBciId());
            Map<String, String> headers = generateHeader(body);
            response = Unirest.post(urlMap.get("facilities"))
                    .headers(headers)
                    .body(JSONObject.toJSONString(body))
                    .asString();
            LOGGER.info("获取产废设施: {}", response.getBody());
        } catch (UnirestException e) {
            throw new ServiceException("获取产废设施集合失败");
        }
        return response.getBody();
    }

    /**
     * 查询企业信息
     *
     * @return
     */
    public String getEnter() {
        TreeMap<String, String> body = new TreeMap<>();
        body.put("bciName", bciName);
        body.put("tpwUserName", tpwUserName);
        body.put("bciOpenId", bciOpenId);
        LOGGER.info("获取 enter 参数: {}", body);
        Map<String, String> headers = generateHeader(body);
        Unirest.setTimeouts(0, 0);
        HttpResponse<String> response = null;
        try {
            response = Unirest.post(urlMap.get("platforms"))
                    .headers(headers)
                    .body(JSONObject.toJSONString(body))
                    .asString();
        } catch (UnirestException e) {
            throw new ServiceException("获取企业信息失败");
        }
        return response.getBody();
    }

    public synchronized String getBciId() {
        if (StringUtils.isEmpty(bciId)) {
            String result = getEnter();
            LOGGER.info("获取enter: {}", result);
            JSONObject jsonObject = JSONObject.parseObject(result);
            JSONObject data = jsonObject.getJSONObject("data");
            if (data == null) {
                throw new ServiceException(jsonObject.getString("message"));
            }
            bciId = data.getString("bciId");
        }
        return bciId;
    }

    private Map<String, String> generateHeader(TreeMap<String, ? extends Object> data) {
        String timestamp = String.valueOf(System.currentTimeMillis());
        String randomNumber = String.valueOf((int) (Math.random() * 10000000));
        String signature = Md5Utils.hash("timestamp=" + timestamp + "&" +
                "randomNumber=" + randomNumber + "&" +
                "data=" + JSONObject.toJSONString(data)).toUpperCase();
        LOGGER.info("signature: {}", "timestamp=" + timestamp + "&" +
                "randomNumber=" + randomNumber + "&" +
                "data=" + JSONObject.toJSONString(data));
        Map<String, String> result = new HashMap<>();
        result.put("randomNumber", randomNumber);
        result.put("timestamp", timestamp);
        result.put("signature", signature);
        result.put("tpOpenId", tpOpenId);
        result.put("bciOpenId", bciOpenId);
        result.put("Content-Type", "application/json");
        result.put("Accept", "*/*");
        result.put("Connection", "keep-alive");
        return result;
    }

    public void setUrlMap(Map<String, String> urlMap) {
        this.urlMap = urlMap;
    }

    public String getDeptId() {
        return deptId;
    }

    public void setDeptId(String deptId) {
        this.deptId = deptId;
    }
}
