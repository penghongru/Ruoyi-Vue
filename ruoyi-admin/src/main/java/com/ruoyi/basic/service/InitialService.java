package com.ruoyi.basic.service;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.adapter.service.*;
import com.ruoyi.basic.domain.HwPlatformConfig;
import com.ruoyi.business.domain.Storage;
import com.ruoyi.business.domain.Waste;
import com.ruoyi.business.domain.WasteSource;
import com.ruoyi.business.service.IStorageService;
import com.ruoyi.business.service.IWasteService;
import com.ruoyi.business.service.IWasteSourceService;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.SecurityUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class InitialService {
    private static final Logger LOGGER = LoggerFactory.getLogger(InitialService.class);
    @Resource
    private IHwPlatformConfigService platformConfigService;
    @Resource
    private IWasteService wasteService;
    @Resource
    private IWasteSourceService wasteSourceService;
    @Resource
    private IStorageService storageService;
    @Resource
    private JZPlatformService jzPlatformService;
    @Resource
    private GDPlatformService gdPlatformService;
    @Resource
    private JXPlatformService jxPlatformService;
    @Resource
    private HNPlatformService hnPlatformService;
    @Resource
    private AHPlatformService ahPlatformService;
    @Resource
    private SHPlatformService shPlatformService;
    @Resource
    private HBPlatformService hbPlatformService;
    @Resource
    private SXPlatformService sxPlatformService;
    @Resource
    private NMGPlatformService nmgPlatformService;

    @Transactional
    public int initialWaste() {
        HwPlatformConfig currentConfig = platformConfigService.getDefaultPlatformConfig(SecurityUtils.getUserId().toString());
        if (currentConfig == null) {
            throw new ServiceException("未配置当前省平台");
        }
        switch (currentConfig.getFlag()) {
            case "浙江":
                return initialJZWaste();
            case "广东":
                return initialGDWaste();
            case "江西":
                return initialJXWaste();
            case "湖南":
                return initialHNWaste();
            case "内蒙古":
                return initialNMGWaste();
            case "安徽":
                return initialAHWaste();
            case "上海":
                return initialSHWaste();
            case "湖北":
                return initialHBWaste();
            case "山西":
                return initialSXWaste();
            default:
                throw new ServiceException("平台标识不正确");
        }
    }

    private int initialSXWaste() {
        sxPlatformService.init();
        String response = sxPlatformService.getWasteList();
        JSONObject jsonObject = JSONObject.parseObject(response);
        JSONArray data = jsonObject.getJSONArray("data");
        if (data == null) {
            return 0;
        }
        List<Waste> wastes = new ArrayList<>();
        for (Object waste : data) {
            JSONObject from = JSONObject.from(waste);
            Waste item = new Waste();
            item.setPlatformId(from.getString("cfxxtybh"));      // 产废信息统一编号
            item.setName(from.getString("fwmc"));                // 废物名称
            item.setType(from.getString("fwlx"));                // 废物类型
            item.setBigNo(from.getString("fwlb"));               // 废物类别 → 大类编码
            item.setLittleNo(from.getString("fwdm"));            // 废物代码 → 小类编码
            item.setDangerous(from.getString("yhcf"));           // 有害成分
            item.setDangerFeature(from.getString("wxtx"));       // 危险特性
            item.setPattern(from.getString("fwxt"));             // 废物形态
            item.setUnit(from.getString("jldw"));                // 计量单位
            item.setMainComponents(from.getString("zycf"));      // 主要成分
            item.setDangerSituation(from.getString("wxqk"));     // 危险情况
            item.setEmergencyMeasure(from.getString("zysx"));    // 注意事项
            item.setContainerType(from.getString("rqlx"));       // 容器类型
            item.setContainerMaterial(from.getString("rqcz"));   // 容器材质
            item.setContainerSize(from.getString("rqrl"));       // 容器容量
            item.setPlatformInfo(JSONObject.toJSONString(from)); // 完整JSON数据
            item.setFlag("山西");
            item.setPlatformInfo(JSONObject.toJSONString(from));
            item.setPlatformConfigId(platformConfigService.getCurrentPlatformId());
            item.setAvailable("Y");
            if (Optional.of(item)
                    .map(wasteService::selectWasteList)
                    .map(List::size)
                    .map(size -> size == 0)
                    .orElse(false)) {
                wastes.add(item);
            }
        }
        return wasteService.insertWasteBatch(wastes);

    }

    private int initialHBWaste() {
        hbPlatformService.init();
        String response = hbPlatformService.getWasteList();
        JSONObject jsonObject = JSONObject.parseObject(response);
        JSONArray data = jsonObject.getJSONArray("data");
        if (data == null) {
            return 0;
        }
        List<Waste> wastes = new ArrayList<>();
        for (Object waste : data) {
            JSONObject from = JSONObject.from(waste);
            Waste item = new Waste();
            item.setPlatformId(from.getString("wasteId"));
            item.setName(from.getString("wasteName"));
            item.setDangerous(from.getString("dangerousChar"));
            item.setDangerFeature(from.getString("waste"));
            item.setType(from.getString("wasteType"));
            item.setLittleNo(from.getString("wasteCode"));
            item.setContainerSize(from.getString("filings"));
            item.setDangerSituation(from.getString("hazardousName"));
            item.setPattern(from.getString("physical"));
            item.setMainComponents(from.getString("situation"));
            item.setEmergencyMeasure(from.getString("safetyMeasure"));
            item.setFlag("湖北");
            item.setPlatformInfo(JSONObject.toJSONString(from));
            item.setPlatformConfigId(platformConfigService.getCurrentPlatformId());
            if (Optional.of(item)
                    .map(wasteService::selectWasteList)
                    .map(List::size)
                    .map(size -> size == 0)
                    .orElse(false)) {
                wastes.add(item);
            }
        }
        return wasteService.insertWasteBatch(wastes);
    }

    private int initialSHWaste() {
        shPlatformService.init();
        String response = shPlatformService.wasteList();
        JSONArray data = Optional.of(response)
                .map(JSONObject::parseObject)
                .map(obj -> obj.getJSONObject("msg"))
                .map(obj -> obj.getJSONArray("data"))
                .orElse(null);
        LOGGER.info("解析危废：{}",JSONObject.toJSONString(data));
        if (data == null) {
            return 0;
        }
        List<Waste> wastes = new ArrayList<>();
        for (Object waste : data) {
            JSONObject from = JSONObject.from(waste);
            Waste item = new Waste();
            item.setPlatformId(from.getString("id"));
            item.setName(from.getString("wasteName"));
            item.setType(from.getString("wasteType"));
            item.setDangerous(from.getString("harmfulComponents"));
            item.setDangerFeature(from.getString("features"));
            item.setBigNo(from.getString("productType"));
            item.setLittleNo(from.getString("wasteCode"));
            item.setPattern(from.getString("pattern"));
            item.setUnit(from.getString("unit"));
            item.setMainComponents(from.getString("mainComponents"));
            item.setEmergencyMeasure(from.getString("emergencyMeasure"));
            item.setContainerType(from.getString("containerType"));
            item.setContainerMaterial(from.getString("containerMaterial"));
            item.setContainerSize(from.getString("containerSize"));
            item.setFlag("上海");
            item.setPlatformInfo(JSONObject.toJSONString(from));
            item.setPlatformConfigId(platformConfigService.getCurrentPlatformId());
            if (Optional.of(item)
                    .map(wasteService::selectWasteList)
                    .map(List::size)
                    .map(size -> size == 0)
                    .orElse(false)) {
                wastes.add(item);
            }
        }
        return wasteService.insertWasteBatch(wastes);
    }

    @Transactional
    public int initialAHWaste() {
        ahPlatformService.init();
        String response = ahPlatformService.wasteList();
        JSONObject jsonObject = JSONObject.parseObject(response);
        JSONArray data = jsonObject.getJSONArray("data");
        if (data == null) {
            return 0;
        }
        List<Waste> wastes = new ArrayList<>();
        for (Object waste : data) {
            JSONObject from = JSONObject.from(waste);
            Waste item = new Waste();
            item.setPlatformId(from.getString("id"));
            item.setName(from.getString("wasteName"));
            item.setType(from.getString("wasteType"));
            item.setDangerous(from.getString("harmfulComponents"));
            item.setDangerFeature(from.getString("features"));
            item.setBigNo(from.getString("productType"));
            item.setLittleNo(from.getString("wasteCode"));
            item.setPattern(from.getString("pattern"));
            item.setUnit(from.getString("unit"));
            item.setMainComponents(from.getString("mainComponents"));
            item.setEmergencyMeasure(from.getString("emergencyMeasure"));
            item.setContainerType(from.getString("containerType"));
            item.setContainerMaterial(from.getString("containerMaterial"));
            item.setContainerSize(from.getString("containerSize"));
            item.setFlag("安徽");
            item.setPlatformInfo(JSONObject.toJSONString(from));
            item.setPlatformConfigId(platformConfigService.getCurrentPlatformId());
            if (Optional.of(item)
                    .map(wasteService::selectWasteList)
                    .map(List::size)
                    .map(size -> size == 0)
                    .orElse(false)) {
                wastes.add(item);
            }
        }
        return wasteService.insertWasteBatch(wastes);
    }

    @Transactional
    public int initialHNWaste() {
        hnPlatformService.init();
        String response = hnPlatformService.wasteList();
        JSONObject jsonObject = JSONObject.parseObject(response);
        JSONArray data = jsonObject.getJSONArray("data");
        if (data == null) {
            return 0;
        }
        List<Waste> wastes = new ArrayList<>();
        for (Object waste : data) {
            JSONObject from = JSONObject.from(waste);
            Waste item = new Waste();
            item.setPlatformId(from.getString("id"));
            item.setName(from.getString("wasteName"));
            item.setType(from.getString("wasteType"));
            item.setDangerous(from.getString("harmfulComponents"));
            item.setDangerFeature(from.getString("features"));
            item.setBigNo(from.getString("productType"));
            item.setLittleNo(from.getString("wasteCode"));
            item.setPattern(from.getString("pattern"));
            item.setUnit(from.getString("unit"));
            item.setMainComponents(from.getString("mainComponents"));
            item.setEmergencyMeasure(from.getString("emergencyMeasure"));
            item.setContainerType(from.getString("containerType"));
            item.setContainerMaterial(from.getString("containerMaterial"));
            item.setContainerSize(from.getString("containerSize"));
            item.setFlag("湖南");
            item.setPlatformInfo(JSONObject.toJSONString(from));
            item.setPlatformConfigId(platformConfigService.getCurrentPlatformId());
            if (Optional.of(item)
                    .map(wasteService::selectWasteList)
                    .map(List::size)
                    .map(size -> size == 0)
                    .orElse(false)) {
                wastes.add(item);
            }
        }
        return wasteService.insertWasteBatch(wastes);
    }
    @Transactional
    public int initialNMGWaste() {
        nmgPlatformService.init();
        String response = nmgPlatformService.wasteList();
        JSONArray data = Optional.of(response)
                .map(JSONObject::parseObject)
                .map(obj -> obj.getJSONObject("msg"))
                .map(obj -> obj.getJSONArray("data"))
                .orElse(null);
        LOGGER.info("解析危废：{}",JSONObject.toJSONString(data));
        if (data == null) {
            return 0;
        }
        List<Waste> wastes = new ArrayList<>();
        for (Object waste : data) {
            JSONObject from = JSONObject.from(waste);
            Waste item = new Waste();
            item.setPlatformId(from.getString("id"));
            item.setName(from.getString("wasteName"));
            item.setType(from.getString("wasteType"));
            item.setDangerous(from.getString("harmfulComponents"));
            item.setDangerFeature(from.getString("features"));
            item.setBigNo(from.getString("productType"));
            item.setLittleNo(from.getString("wasteCode"));
            item.setPattern(from.getString("pattern"));
            item.setUnit(from.getString("unit"));
            item.setMainComponents(from.getString("mainComponents"));
            item.setEmergencyMeasure(from.getString("emergencyMeasure"));
            item.setContainerType(from.getString("containerType"));
            item.setContainerMaterial(from.getString("containerMaterial"));
            item.setContainerSize(from.getString("containerSize"));
            item.setFlag("内蒙古");
            item.setPlatformInfo(JSONObject.toJSONString(from));
            item.setPlatformConfigId(platformConfigService.getCurrentPlatformId());
            if (Optional.of(item)
                    .map(wasteService::selectWasteList)
                    .map(List::size)
                    .map(size -> size == 0)
                    .orElse(false)) {
                wastes.add(item);
            }
        }
        return wasteService.insertWasteBatch(wastes);
    }

    @Transactional
    public int initialJXWaste() {
        jxPlatformService.init();
        String response = jxPlatformService.getWasteList();
        JSONObject jsonObject = JSONObject.parseObject(response);
        JSONArray data = jsonObject.getJSONArray("data");
        if (data == null) {
            return 0;
        }
        List<Waste> wastes = new ArrayList<>();
        for (Object waste : data) {
            JSONObject from = JSONObject.from(waste);
            Waste item = new Waste();
            item.setPlatformId(from.getString("id"));
            item.setName(from.getString("wasteName"));
            item.setType(from.getString("wasteType"));
            item.setDangerous(from.getString("harmfulComponents"));
            item.setDangerFeature(from.getString("features"));
            item.setBigNo(from.getString("productType"));
            item.setLittleNo(from.getString("wasteCode"));
            item.setPattern(from.getString("pattern"));
            item.setUnit(from.getString("unit"));
            item.setMainComponents(from.getString("mainComponents"));
            item.setEmergencyMeasure(from.getString("emergencyMeasure"));
            item.setContainerType(from.getString("containerType"));
            item.setContainerMaterial(from.getString("containerMaterial"));
            item.setContainerSize(from.getString("containerSize"));
            item.setFlag("江西");
            item.setPlatformInfo(JSONObject.toJSONString(from));
            item.setPlatformConfigId(platformConfigService.getCurrentPlatformId());
            if (Optional.of(item)
                    .map(wasteService::selectWasteList)
                    .map(List::size)
                    .map(size -> size == 0)
                    .orElse(false)) {
                wastes.add(item);
            }
        }
        return wasteService.insertWasteBatch(wastes);
    }

    @Transactional
    public int initialGDWaste() {
        gdPlatformService.init();
        String response = gdPlatformService.getWasteList();
        JSONObject jsonObject = JSONObject.parseObject(response);
        JSONArray data = jsonObject.getJSONArray("data");
        if (data == null) {
            return 0;
        }
        List<Waste> wastes = new ArrayList<>();
        for (Object waste : data) {
            JSONObject from = JSONObject.from(waste);
            Waste item = new Waste();
            item.setType(from.getString("fwdlmc"));
            item.setName(from.getString("fwxxmc"));
            item.setDangerous(from.getString("fwxlmc"));
            item.setDangerFeature(from.getString("fwtx"));
            item.setBigNo(from.getString("fwdldm"));
            item.setLittleNo(from.getString("fwxldm"));
            item.setPattern(from.getString("fwxz"));
            item.setFlag("广东");
            item.setPlatformInfo(JSONObject.toJSONString(from));
            item.setPlatformConfigId(platformConfigService.getCurrentPlatformId());
            if (Optional.of(item)
                    .map(wasteService::selectWasteList)
                    .map(List::size)
                    .map(size -> size == 0)
                    .orElse(false)) {
                wastes.add(item);
            }
        }
        return wasteService.insertWasteBatch(wastes);
    }

    @Transactional
    public int initialJZWaste() {
        jzPlatformService.init();
        String response = jzPlatformService.getWasteList();
        LOGGER.info(response);
        JSONObject jsonObject = JSONObject.parseObject(response);
        JSONArray data = jsonObject.getJSONArray("data");
        if (data == null) {
            return 0;
        }
        List<Waste> wastes = new ArrayList<>();
        for (Object waste : data) {
            JSONObject from = JSONObject.from(waste);
            Waste item = new Waste();
            item.setName(from.getString("wpdName"));
            item.setDangerous(from.getString("wpdHarmful"));
            item.setDangerFeature(from.getString("wpdFeature"));
            item.setBigNo(from.getString("wpdBcode"));
            item.setLittleNo(from.getString("wpdScode"));
            item.setType(from.getString("wpdType"));
            item.setPlanId(from.getString("wpiId"));
            item.setLedgerId(from.getString("wlpgId"));
            item.setFlag("浙江");
            item.setPlatformInfo(JSONObject.toJSONString(from));
            item.setPlatformConfigId(platformConfigService.getCurrentPlatformId());
            if (Optional.of(item)
                    .map(wasteService::selectWasteList)
                    .map(List::size)
                    .map(size -> size == 0)
                    .orElse(false)) {
                wastes.add(item);
            }
        }
        return wasteService.insertWasteBatch(wastes);
    }

    @Transactional
    public int initialWasteSource() {
        HwPlatformConfig currentConfig = platformConfigService.getDefaultPlatformConfig(SecurityUtils.getUserId().toString());
        if (currentConfig == null) {
            throw new ServiceException("未配置当前省平台");
        }
        switch (currentConfig.getFlag()) {
            case "浙江":
                return initialJZWasteSource();
            case "广东":
                return 0;
            case "江西":
                return initialJXWasteSource();
            case "湖南":
                return initialHNWasteSource();
            case "内蒙古":
                return initialNMGWasteSource();
            case "安徽":
                return initialAHWasteSource();
            case "上海":
                return initialSHWasteSource();
            case "湖北":
                return initialHBWasteSource();
            case "山西":
                return initialSXWasteSource();
            default:
                throw new ServiceException("平台标识不正确");
        }
    }

    private int initialSXWasteSource() {
        sxPlatformService.init();
        String response = sxPlatformService.productionsList();
        JSONObject jsonObject = JSONObject.parseObject(response);
        JSONArray data = jsonObject.getJSONArray("data");
        if (data == null) {
            return 0;
        }
        List<WasteSource> sources = new ArrayList<>();
        for (Object waste : data) {
            JSONObject from = JSONObject.from(waste);
            WasteSource item = new WasteSource();
            item.setPlatformId(from.getString("cfsstybh"));      // 产废设施统一编号
            item.setFacilityName(from.getString("ssmc"));        // 设施名称
            item.setFacilityCode(from.getString("ssbm"));        // 设施编码
            item.setProduceCount(from.getString("yjcsl"));       // 预计产生量
            item.setCapacityUnit(from.getString("jldw"));        // 计量单位
            item.setFlag("山西");
            item.setPlatformInfo(JSONObject.toJSONString(from));
            item.setPlatformConfigId(platformConfigService.getCurrentPlatformId());
            if (Optional.of(item)
                    .map(wasteSourceService::selectWasteSourceList)
                    .map(List::size)
                    .map(size -> size == 0)
                    .orElse(false)) {
                sources.add(item);
            }
        }
        return wasteSourceService.insertWasteSourceBatch(sources);
    }

    private int initialHBWasteSource() {
        hbPlatformService.init();
        String response = hbPlatformService.getProductionList();
        JSONObject jsonObject = JSONObject.parseObject(response);
        JSONArray data = jsonObject.getJSONArray("data");
        if (data == null) {
            return 0;
        }
        List<WasteSource> sources = new ArrayList<>();
        for (Object waste : data) {
            JSONObject from = JSONObject.from(waste);
            WasteSource item = new WasteSource();
            item.setPlatformId(from.getString("produceId"));
            item.setFacilityCode(from.getString("facilityNo"));
            item.setFacilityName(from.getString("facilityName"));
            item.setCapacity(from.getString("capacity"));
            item.setCapacityUnit(from.getString("units"));
            item.setFlag("湖北");
            item.setPlatformInfo(JSONObject.toJSONString(from));
            item.setPlatformConfigId(platformConfigService.getCurrentPlatformId());
            if (Optional.of(item)
                    .map(wasteSourceService::selectWasteSourceList)
                    .map(List::size)
                    .map(size -> size == 0)
                    .orElse(false)) {
                sources.add(item);
            }
        }
        return wasteSourceService.insertWasteSourceBatch(sources);
    }

    private int initialSHWasteSource() {
        shPlatformService.init();
        String response = shPlatformService.facilityList();
        JSONArray data = Optional.of(response)
                .map(JSONObject::parseObject)
                .map(obj -> obj.getJSONObject("msg"))
                .map(obj -> obj.getJSONArray("data"))
                .orElse(null);
        if (data == null) {
            return 0;
        }
        List<WasteSource> sources = new ArrayList<>();
        for (Object waste : data) {
            JSONObject from = JSONObject.from(waste);
            WasteSource item = new WasteSource();
            item.setPlatformId(from.getString("id"));
            item.setFacilityCode(from.getString("facilityCode"));
            item.setFacilityName(from.getString("facilityName"));
            item.setCapacity(from.getString("capacity"));
            item.setCapacityUnit(from.getString("capacityUnit"));
            item.setFlag("上海");
            item.setPlatformInfo(JSONObject.toJSONString(from));
            item.setPlatformConfigId(platformConfigService.getCurrentPlatformId());
            if (Optional.of(item)
                    .map(wasteSourceService::selectWasteSourceList)
                    .map(List::size)
                    .map(size -> size == 0)
                    .orElse(false)) {
                sources.add(item);
            }
        }
        return wasteSourceService.insertWasteSourceBatch(sources);
    }

    private int initialAHWasteSource() {
        ahPlatformService.init();
        String response = ahPlatformService.facilityList();
        JSONObject jsonObject = JSONObject.parseObject(response);
        JSONArray data = jsonObject.getJSONArray("data");
        if (data == null) {
            return 0;
        }
        List<WasteSource> sources = new ArrayList<>();
        for (Object waste : data) {
            JSONObject from = JSONObject.from(waste);
            WasteSource item = new WasteSource();
            item.setPlatformId(from.getString("id"));
            item.setFacilityCode(from.getString("facilityCode"));
            item.setFacilityName(from.getString("facilityName"));
            item.setCapacity(from.getString("capacity"));
            item.setCapacityUnit(from.getString("capacityUnit"));
            item.setFlag("安徽");
            item.setPlatformInfo(JSONObject.toJSONString(from));
            item.setPlatformConfigId(platformConfigService.getCurrentPlatformId());
            if (Optional.of(item)
                    .map(wasteSourceService::selectWasteSourceList)
                    .map(List::size)
                    .map(size -> size == 0)
                    .orElse(false)) {
                sources.add(item);
            }
        }
        return wasteSourceService.insertWasteSourceBatch(sources);
    }

    private int initialHNWasteSource() {
        hnPlatformService.init();
        String response = hnPlatformService.facilityList();
        JSONObject jsonObject = JSONObject.parseObject(response);
        JSONArray data = jsonObject.getJSONArray("data");
        if (data == null) {
            return 0;
        }
        List<WasteSource> sources = new ArrayList<>();
        for (Object waste : data) {
            JSONObject from = JSONObject.from(waste);
            WasteSource item = new WasteSource();
            item.setPlatformId(from.getString("id"));
            item.setFacilityCode(from.getString("facilityCode"));
            item.setFacilityName(from.getString("facilityName"));
            item.setCapacity(from.getString("capacity"));
            item.setCapacityUnit(from.getString("capacityUnit"));
            item.setFlag("湖南");
            item.setPlatformInfo(JSONObject.toJSONString(from));
            item.setPlatformConfigId(platformConfigService.getCurrentPlatformId());
            if (Optional.of(item)
                    .map(wasteSourceService::selectWasteSourceList)
                    .map(List::size)
                    .map(size -> size == 0)
                    .orElse(false)) {
                sources.add(item);
            }
        }
        return wasteSourceService.insertWasteSourceBatch(sources);
    }

    private int initialNMGWasteSource() {
        nmgPlatformService.init();
        String response = nmgPlatformService.facilityList();
        JSONArray data = Optional.of(response)
                .map(JSONObject::parseObject)
                .map(obj -> obj.getJSONObject("msg"))
                .map(obj -> obj.getJSONArray("data"))
                .orElse(null);
        if (data == null) {
            return 0;
        }
        List<WasteSource> sources = new ArrayList<>();
        for (Object waste : data) {
            JSONObject from = JSONObject.from(waste);
            WasteSource item = new WasteSource();
            item.setPlatformId(from.getString("id"));
            item.setFacilityCode(from.getString("facilityCode"));
            item.setFacilityName(from.getString("facilityName"));
            item.setCapacity(from.getString("capacity"));
            item.setCapacityUnit(from.getString("capacityUnit"));
            item.setFlag("上海");
            item.setPlatformInfo(JSONObject.toJSONString(from));
            item.setPlatformConfigId(platformConfigService.getCurrentPlatformId());
            if (Optional.of(item)
                    .map(wasteSourceService::selectWasteSourceList)
                    .map(List::size)
                    .map(size -> size == 0)
                    .orElse(false)) {
                sources.add(item);
            }
        }
        return wasteSourceService.insertWasteSourceBatch(sources);
    }

    private int initialJXWasteSource() {
        jxPlatformService.init();
        String response = jxPlatformService.facilityList();
        JSONObject jsonObject = JSONObject.parseObject(response);
        JSONArray data = jsonObject.getJSONArray("data");
        if (data == null) {
            return 0;
        }
        List<WasteSource> sources = new ArrayList<>();
        for (Object waste : data) {
            JSONObject from = JSONObject.from(waste);
            WasteSource item = new WasteSource();
            item.setPlatformId(from.getString("id"));
            item.setFacilityCode(from.getString("facilityCode"));
            item.setFacilityName(from.getString("facilityName"));
            item.setCapacity(from.getString("capacity"));
            item.setCapacityUnit(from.getString("capacityUnit"));
            item.setFlag("江西");
            item.setPlatformInfo(JSONObject.toJSONString(from));
            item.setPlatformConfigId(platformConfigService.getCurrentPlatformId());
            if (Optional.of(item)
                    .map(wasteSourceService::selectWasteSourceList)
                    .map(List::size)
                    .map(size -> size == 0)
                    .orElse(false)) {
                sources.add(item);
            }
        }
        return wasteSourceService.insertWasteSourceBatch(sources);
    }

    private int initialJZWasteSource() {
        jzPlatformService.init();
        String response = jzPlatformService.getFacilitiesInfo();
        JSONObject jsonObject = JSONObject.parseObject(response);
        JSONArray data = jsonObject.getJSONArray("data");
        if (data == null) {
            return 0;
        }
        List<WasteSource> sources = new ArrayList<>();
        for (Object waste : data) {
            JSONObject from = JSONObject.from(waste);
            WasteSource item = new WasteSource();
            item.setPlatformId(from.getString("id"));
            item.setFacilityCode(from.getString("wpdfSsbm"));
            item.setFacilityName(from.getString("wpdfSsmc"));
            item.setProduction(from.getString("wpdfDycfhjmc"));
            item.setProduceCount(from.getString("wpdfProduce"));
            item.setFlag("浙江");
            item.setPlatformInfo(JSONObject.toJSONString(from));
            item.setPlatformConfigId(platformConfigService.getCurrentPlatformId());
            if (Optional.of(item)
                    .map(wasteSourceService::selectWasteSourceList)
                    .map(List::size)
                    .map(size -> size == 0)
                    .orElse(false)) {
                sources.add(item);
            }
        }
        return wasteSourceService.insertWasteSourceBatch(sources);
    }

    @Transactional
    public int initialWasteStorage() {
        HwPlatformConfig currentConfig = platformConfigService.getDefaultPlatformConfig(SecurityUtils.getUserId().toString());
        if (currentConfig == null) {
            throw new ServiceException("未配置当前省平台");
        }
        switch (currentConfig.getFlag()) {
            case "浙江":
                return initialJZWasteStorage();
            case "广东":
                return initialGDWasteStorage();
            case "江西":
                return initialJXWasteStorage();
            case "湖南":
                return initialHNWasteStorage();
            case "内蒙古":
                return initialNMGWasteStorage();
            case "安徽":
                return initialAHWasteStorage();
            case "上海":
                return initialSHWasteStorage();
            case "湖北":
                return initialSHBasteStorage();
            case "山西":
                return initialSXWasteStorage();
            default:
                throw new ServiceException("平台标识不正确");
        }
    }

    private int initialSXWasteStorage() {
        sxPlatformService.init();
        String response = sxPlatformService.storageList();
        JSONObject jsonObject = JSONObject.parseObject(response);
        JSONArray data = jsonObject.getJSONArray("data");
        if (data == null) {
            return 0;
        }
        List<Storage> storages = new ArrayList<>();
        for (Object waste : data) {
            JSONObject from = JSONObject.from(waste);
            Storage item = new Storage();
            item.setPlatformId(from.getString("zcsstybh"));      // 贮存设施统一编号
            item.setStorageName(from.getString("ssmc"));         // 设施名称
            item.setFacilityCode(from.getString("ssbm"));        // 设施编码
            item.setStorageType(from.getString("sslx"));         // 设施类型
            item.setPersonLiable(from.getString("fzr"));         // 负责人
            item.setTelephone(from.getString("lxdh"));           // 联系电话
            item.setSize(from.getString("ssdx"));                // 设施大小
            item.setCapacity(from.getString("zcnl"));            // 贮存能力
            item.setFlag("山西");
            item.setPlatformInfo(JSONObject.toJSONString(from));
            item.setPlatformConfigId(platformConfigService.getCurrentPlatformId());
            if (Optional.of(item)
                    .map(storageService::selectStorageList)
                    .map(List::size)
                    .map(size -> size == 0)
                    .orElse(false)) {
                storages.add(item);
            }
        }
        return storageService.insertStorageBatch(storages);
    }

    private int initialSHBasteStorage() {
        hbPlatformService.init();
        String response = hbPlatformService.getStorageList();
        JSONObject jsonObject = JSONObject.parseObject(response);
        JSONArray data = jsonObject.getJSONArray("data");
        if (data == null) {
            return 0;
        }
        List<Storage> storages = new ArrayList<>();
        for (Object waste : data) {
            JSONObject from = JSONObject.from(waste);
            Storage item = new Storage();
            item.setPlatformId(from.getString("storageId"));
            item.setFacilityCode(from.getString("facilityNo"));
            item.setStorageName(from.getString("facilityName"));
            item.setStorageType(from.getString("storageType"));
            item.setSize(from.getString("storageCapacity"));
            item.setFlag("湖北");
            item.setPlatformInfo(JSONObject.toJSONString(from));
            item.setPlatformConfigId(platformConfigService.getCurrentPlatformId());
            if (Optional.of(item)
                    .map(storageService::selectStorageList)
                    .map(List::size)
                    .map(size -> size == 0)
                    .orElse(false)) {
                storages.add(item);
            }
        }
        return storageService.insertStorageBatch(storages);
    }

    private int initialSHWasteStorage() {
        shPlatformService.init();
        String response = shPlatformService.storageList();
        JSONArray data = Optional.of(response)
                .map(JSONObject::parseObject)
                .map(obj -> obj.getJSONObject("msg"))
                .map(obj -> obj.getJSONArray("data"))
                .orElse(null);
        if (data == null) {
            return 0;
        }
        List<Storage> storages = new ArrayList<>();
        for (Object waste : data) {
            JSONObject from = JSONObject.from(waste);
            Storage item = new Storage();
            item.setPlatformId(from.getString("id"));
            item.setStorageName(from.getString("storageName"));
            item.setStorageType(from.getString("storageType"));
            item.setPersonLiable(from.getString("personLiable"));
            item.setTelephone(from.getString("telephone"));
            item.setFacilityCode(from.getString("facilityCode"));
            item.setCapacity(from.getString("capacity"));
            item.setCapacityUnit(from.getString("capacityUnit"));
            item.setSize(from.getString("size"));
            item.setSizeUnit(from.getString("sizeUnit"));
            item.setFlag("上海");
            item.setPlatformInfo(JSONObject.toJSONString(from));
            item.setPlatformConfigId(platformConfigService.getCurrentPlatformId());
            if (Optional.of(item)
                    .map(storageService::selectStorageList)
                    .map(List::size)
                    .map(size -> size == 0)
                    .orElse(false)) {
                storages.add(item);
            }
        }
        return storageService.insertStorageBatch(storages);
    }

    private int initialAHWasteStorage() {
        ahPlatformService.init();
        String response = ahPlatformService.storageList();
        JSONObject jsonObject = JSONObject.parseObject(response);
        JSONArray data = jsonObject.getJSONArray("data");
        if (data == null) {
            return 0;
        }
        List<Storage> storages = new ArrayList<>();
        for (Object waste : data) {
            JSONObject from = JSONObject.from(waste);
            Storage item = new Storage();
            item.setPlatformId(from.getString("id"));
            item.setStorageName(from.getString("storageName"));
            item.setStorageType(from.getString("storageType"));
            item.setPersonLiable(from.getString("personLiable"));
            item.setTelephone(from.getString("telephone"));
            item.setFacilityCode(from.getString("facilityCode"));
            item.setCapacity(from.getString("capacity"));
            item.setCapacityUnit(from.getString("capacityUnit"));
            item.setSize(from.getString("size"));
            item.setSizeUnit(from.getString("sizeUnit"));
            item.setFlag("安徽");
            item.setPlatformInfo(JSONObject.toJSONString(from));
            item.setPlatformConfigId(platformConfigService.getCurrentPlatformId());
            if (Optional.of(item)
                    .map(storageService::selectStorageList)
                    .map(List::size)
                    .map(size -> size == 0)
                    .orElse(false)) {
                storages.add(item);
            }
        }
        return storageService.insertStorageBatch(storages);
    }

    private int initialHNWasteStorage() {
        hnPlatformService.init();
        String response = hnPlatformService.storageList();
        JSONObject jsonObject = JSONObject.parseObject(response);
        JSONArray data = jsonObject.getJSONArray("data");
        if (data == null) {
            return 0;
        }
        List<Storage> storages = new ArrayList<>();
        for (Object waste : data) {
            JSONObject from = JSONObject.from(waste);
            Storage item = new Storage();
            item.setPlatformId(from.getString("id"));
            item.setStorageName(from.getString("storageName"));
            item.setStorageType(from.getString("storageType"));
            item.setPersonLiable(from.getString("personLiable"));
            item.setTelephone(from.getString("telephone"));
            item.setFacilityCode(from.getString("facilityCode"));
            item.setCapacity(from.getString("capacity"));
            item.setCapacityUnit(from.getString("capacityUnit"));
            item.setSize(from.getString("size"));
            item.setSizeUnit(from.getString("sizeUnit"));
            item.setFlag("湖南");
            item.setPlatformInfo(JSONObject.toJSONString(from));
            item.setPlatformConfigId(platformConfigService.getCurrentPlatformId());
            if (Optional.of(item)
                    .map(storageService::selectStorageList)
                    .map(List::size)
                    .map(size -> size == 0)
                    .orElse(false)) {
                storages.add(item);
            }
        }
        return storageService.insertStorageBatch(storages);
    }

    private int initialNMGWasteStorage() {
        shPlatformService.init();
        String response = shPlatformService.storageList();
        JSONArray data = Optional.of(response)
                .map(JSONObject::parseObject)
                .map(obj -> obj.getJSONObject("msg"))
                .map(obj -> obj.getJSONArray("data"))
                .orElse(null);
        if (data == null) {
            return 0;
        }
        List<Storage> storages = new ArrayList<>();
        for (Object waste : data) {
            JSONObject from = JSONObject.from(waste);
            Storage item = new Storage();
            item.setPlatformId(from.getString("id"));
            item.setStorageName(from.getString("storageName"));
            item.setStorageType(from.getString("storageType"));
            item.setPersonLiable(from.getString("personLiable"));
            item.setTelephone(from.getString("telephone"));
            item.setFacilityCode(from.getString("facilityCode"));
            item.setCapacity(from.getString("capacity"));
            item.setCapacityUnit(from.getString("capacityUnit"));
            item.setSize(from.getString("size"));
            item.setSizeUnit(from.getString("sizeUnit"));
            item.setFlag("内蒙古");
            item.setPlatformInfo(JSONObject.toJSONString(from));
            item.setPlatformConfigId(platformConfigService.getCurrentPlatformId());
            if (Optional.of(item)
                    .map(storageService::selectStorageList)
                    .map(List::size)
                    .map(size -> size == 0)
                    .orElse(false)) {
                storages.add(item);
            }
        }
        return storageService.insertStorageBatch(storages);
    }

    private int initialJXWasteStorage() {
        jxPlatformService.init();
        String response = jxPlatformService.storageList();
        JSONObject jsonObject = JSONObject.parseObject(response);
        JSONArray data = jsonObject.getJSONArray("data");
        if (data == null) {
            return 0;
        }
        List<Storage> storages = new ArrayList<>();
        for (Object waste : data) {
            JSONObject from = JSONObject.from(waste);
            Storage item = new Storage();
            item.setPlatformId(from.getString("id"));
            item.setStorageName(from.getString("storageName"));
            item.setStorageType(from.getString("storageType"));
            item.setPersonLiable(from.getString("personLiable"));
            item.setTelephone(from.getString("telephone"));
            item.setFacilityCode(from.getString("facilityCode"));
            item.setCapacity(from.getString("capacity"));
            item.setCapacityUnit(from.getString("capacityUnit"));
            item.setSize(from.getString("size"));
            item.setSizeUnit(from.getString("sizeUnit"));
            item.setFlag("江西");
            item.setPlatformInfo(JSONObject.toJSONString(from));
            item.setPlatformConfigId(platformConfigService.getCurrentPlatformId());
            if (Optional.of(item)
                    .map(storageService::selectStorageList)
                    .map(List::size)
                    .map(size -> size == 0)
                    .orElse(false)) {
                storages.add(item);
            }
        }
        return storageService.insertStorageBatch(storages);
    }

    private int initialGDWasteStorage() {
        gdPlatformService.init();
        String response = gdPlatformService.storageList();
        JSONObject jsonObject = JSONObject.parseObject(response);
        JSONArray data = jsonObject.getJSONArray("data");
        if (data == null) {
            return 0;
        }
        List<Storage> storages = new ArrayList<>();
        for (Object waste : data) {
            JSONObject from = JSONObject.from(waste);
            Storage item = new Storage();
            item.setStorageName(from.getString("scssmc"));
            item.setFacilityCode(from.getString("scssbh"));
            item.setAbility(from.getString("scnl"));
            item.setBigDealMethod(from.getString("lyczfsxl"));
            item.setLittleDealMethod(from.getString("lyczfsdl"));
            item.setFlag("广东");
            item.setPlatformInfo(JSONObject.toJSONString(from));
            item.setPlatformConfigId(platformConfigService.getCurrentPlatformId());
            if (Optional.of(item)
                    .map(storageService::selectStorageList)
                    .map(List::size)
                    .map(size -> size == 0)
                    .orElse(false)) {
                storages.add(item);
            }
        }
        return storageService.insertStorageBatch(storages);
    }

    private int initialJZWasteStorage() {
        jzPlatformService.init();
        String response = jzPlatformService.getStorageInfo();
        JSONObject jsonObject = JSONObject.parseObject(response);
        JSONArray data = jsonObject.getJSONArray("data");
        if (data == null) {
            return 0;
        }
        List<Storage> storages = new ArrayList<>();
        for (Object waste : data) {
            JSONObject from = JSONObject.from(waste);
            Storage item = new Storage();
            item.setPlatformId(from.getString("id"));
            item.setFacilityCode(from.getString("wpsSsbm"));
            item.setStorageName(from.getString("wpsSsmc"));
            item.setStorageType(from.getString("wpsZcsslx"));
            item.setFlag("浙江");
            item.setPlatformInfo(JSONObject.toJSONString(from));
            item.setPlatformConfigId(platformConfigService.getCurrentPlatformId());
            if (Optional.of(item)
                    .map(storageService::selectStorageList)
                    .map(List::size)
                    .map(size -> size == 0)
                    .orElse(false)) {
                storages.add(item);
            }
        }
        return storageService.insertStorageBatch(storages);
    }
}
