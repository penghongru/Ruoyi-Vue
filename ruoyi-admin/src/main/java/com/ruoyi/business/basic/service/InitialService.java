package com.ruoyi.business.basic.service;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.adapter.service.*;
import com.ruoyi.business.basic.domain.HwPlatformConfig;
import com.ruoyi.business.domain.Waste;
import com.ruoyi.business.service.IWasteService;
import com.ruoyi.business.service.IWasteSourceService;
import com.ruoyi.common.exception.ServiceException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class InitialService {
    @Resource
    private IHwPlatformConfigService platformConfigService;
    @Resource
    private IWasteService wasteService;
    @Resource
    private IWasteSourceService wasteSourceService;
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


    public int initialWaste() {
        HwPlatformConfig query  = new HwPlatformConfig();
        query.setDefFlag("1");
        HwPlatformConfig currentConfig = Optional.ofNullable(platformConfigService.selectHwPlatformConfigList(query))
                .orElse(Collections.emptyList())
                .stream()
                .findFirst()
                .orElse(null);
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
            case "安徽":
                return initialAHWaste();
            default:
                throw new ServiceException("平台标识不正确");
        }
    }

    private int initialAHWaste() {
        String response = ahPlatformService.wasteList();
        JSONObject jsonObject = JSONObject.parseObject(response);
        JSONArray data = jsonObject.getJSONArray("data");
        List<Waste> wastes = new ArrayList<>();
        for (Object waste : data) {
            JSONObject from = JSONObject.from(waste);
            Waste item = new Waste();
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
            wastes.add(item);
        }
        return wasteService.insertWasteBatch(wastes);
    }

    private int initialHNWaste() {
        String response = hnPlatformService.wasteList();
        JSONObject jsonObject = JSONObject.parseObject(response);
        JSONArray data = jsonObject.getJSONArray("data");
        List<Waste> wastes = new ArrayList<>();
        for (Object waste : data) {
            JSONObject from = JSONObject.from(waste);
            Waste item = new Waste();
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
            wastes.add(item);
        }
        return wasteService.insertWasteBatch(wastes);
    }

    private int initialJXWaste() {
        String response = jxPlatformService.getWasteList();
        JSONObject jsonObject = JSONObject.parseObject(response);
        JSONArray data = jsonObject.getJSONArray("data");
        List<Waste> wastes = new ArrayList<>();
        for (Object waste : data) {
            JSONObject from = JSONObject.from(waste);
            Waste item = new Waste();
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
            wastes.add(item);
        }
        return wasteService.insertWasteBatch(wastes);
    }

    @Transactional
    public int initialGDWaste() {
        String response = gdPlatformService.getWasteList();
        JSONObject jsonObject = JSONObject.parseObject(response);
        JSONArray data = jsonObject.getJSONArray("data");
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
            wastes.add(item);
        }
        return wasteService.insertWasteBatch(wastes);
    }

    @Transactional
    public int initialJZWaste() {
        String response = jzPlatformService.getWasteList();
        JSONObject jsonObject = JSONObject.parseObject(response);
        JSONArray data = jsonObject.getJSONArray("data");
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
            wastes.add(item);
        }
        return wasteService.insertWasteBatch(wastes);
    }
}
