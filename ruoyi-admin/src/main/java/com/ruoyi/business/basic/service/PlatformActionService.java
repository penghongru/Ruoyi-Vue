package com.ruoyi.business.basic.service;

import com.ruoyi.adapter.service.JZPlatformService;
import com.ruoyi.business.basic.domain.HwPlatformConfig;
import com.ruoyi.business.domain.WarehouseRecord;
import com.ruoyi.business.service.IWarehouseRecordService;
import com.ruoyi.common.exception.ServiceException;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.Optional;

@Service
public class PlatformActionService {

    @Resource
    private IHwPlatformConfigService platformConfigService;
    @Resource
    private IWarehouseRecordService warehouseRecordService;
    @Resource
    private JZPlatformService jzPlatformService;

    public String uploadWeightInfo(long recordId) {
        HwPlatformConfig query = new HwPlatformConfig();
        query.setDefFlag("1");
        HwPlatformConfig currentConfig = Optional.ofNullable(platformConfigService.selectHwPlatformConfigList(query))
                .orElse(Collections.emptyList())
                .stream()
                .findFirst()
                .orElse(null);
        if (currentConfig == null) {
            throw new ServiceException("未配置当前省平台");
        }
        WarehouseRecord warehouseRecord = warehouseRecordService.selectWarehouseRecordById(recordId);
        if (warehouseRecord == null) {
            throw new ServiceException("当前入库记录不存在");
        }
        switch (currentConfig.getFlag()) {
            case "浙江":
                return uploadJZWeightInfo(warehouseRecord);
            case "广东":
//                return uploadGDWeightInfo();
            case "江西":
//                return uploadJXWeightInfo();
            case "湖南":
//                return uploadHNWeightInfo();
            case "安徽":
//                return uploadAHWeightInfo();
            default:
                throw new ServiceException("平台标识不正确");
        }
    }

    private String uploadJZWeightInfo(WarehouseRecord warehouseRecord) {
        jzPlatformService.weightReport(warehouseRecord);
        return "success";
    }

    public String cancelWeightInfo() {
        HwPlatformConfig query = new HwPlatformConfig();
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
                return uploadJZWeightInfo(warehouseRecord);
            case "广东":
//                return uploadGDWeightInfo();
            case "江西":
//                return uploadJXWeightInfo();
            case "湖南":
//                return uploadHNWeightInfo();
            case "安徽":
//                return uploadAHWeightInfo();
            default:
                throw new ServiceException("平台标识不正确");
        }
    }

    public String uploadStorageInfo() {
        HwPlatformConfig query = new HwPlatformConfig();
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
                return uploadJZWeightInfo(warehouseRecord);
            case "广东":
//                return uploadGDWeightInfo();
            case "江西":
//                return uploadJXWeightInfo();
            case "湖南":
//                return uploadHNWeightInfo();
            case "安徽":
//                return uploadAHWeightInfo();
            default:
                throw new ServiceException("平台标识不正确");
        }
    }
}
