package com.ruoyi.business.basic.service;

import com.ruoyi.adapter.service.*;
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
    @Resource
    private GDPlatformService gdPlatformService;
    @Resource
    private JXPlatformService jxPlatformService;
    @Resource
    private HNPlatformService hnPlatformService;
    @Resource
    private AHPlatformService ahPlatformService;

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
                return uploadGDWeightInfo(warehouseRecord);
            case "江西":
                return uploadJXWeightInfo(warehouseRecord);
            case "湖南":
                return uploadHNWeightInfo(warehouseRecord);
            case "安徽":
                return uploadAHWeightInfo(warehouseRecord);
            default:
                throw new ServiceException("平台标识不正确");
        }
    }

    private String uploadAHWeightInfo(WarehouseRecord warehouseRecord) {
        ahPlatformService.reportWeight(warehouseRecord);
        warehouseRecordService.updateWarehouseRecord(warehouseRecord);
        return "success";
    }

    private String uploadHNWeightInfo(WarehouseRecord warehouseRecord) {
        hnPlatformService.reportWeight(warehouseRecord);
        warehouseRecordService.updateWarehouseRecord(warehouseRecord);
        return "success";
    }

    private String uploadJXWeightInfo(WarehouseRecord warehouseRecord) {
        jxPlatformService.reportWeight(warehouseRecord);
        warehouseRecordService.updateWarehouseRecord(warehouseRecord);
        return "success";
    }

    private String uploadGDWeightInfo(WarehouseRecord warehouseRecord) {
        gdPlatformService.wasteCreate(warehouseRecord);
        warehouseRecordService.updateWarehouseRecord(warehouseRecord);
        return "success";
    }

    private String uploadJZWeightInfo(WarehouseRecord warehouseRecord) {
        jzPlatformService.weightReport(warehouseRecord);
        warehouseRecordService.updateWarehouseRecord(warehouseRecord);
        return "success";
    }

    public String cancelWeightInfo(long recordId) {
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
                return cancelJZWeightInfo(warehouseRecord);
            case "广东":
                throw new ServiceException("广东平台无法取消上报");
            case "江西":
                return cancelJXWeightInfo(warehouseRecord);
            case "湖南":
                return cancelHNWeightInfo(warehouseRecord);
            case "安徽":
                return cancelAHWeightInfo(warehouseRecord);
            default:
                throw new ServiceException("平台标识不正确");
        }
    }

    private String cancelAHWeightInfo(WarehouseRecord warehouseRecord) {
        ahPlatformService.cancelWeight(warehouseRecord);
        return "success";
    }

    private String cancelHNWeightInfo(WarehouseRecord warehouseRecord) {
        hnPlatformService.cancelWeight(warehouseRecord);
        return "success";
    }

    private String cancelJXWeightInfo(WarehouseRecord warehouseRecord) {
        jxPlatformService.cancelWeight(warehouseRecord);
        return "success";
    }

    private String cancelJZWeightInfo(WarehouseRecord warehouseRecord) {
        jzPlatformService.cancelWeight(warehouseRecord);
        return "success";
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
//                return uploadJZWeightInfo(warehouseRecord);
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

    public Object printLabel(long recordId) {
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
                throw new ServiceException("该接口不支持浙江平台");
            case "广东":
                throw new ServiceException("该接口不支持广东平台");
            case "江西":
                return jxPrintLabel(warehouseRecord);
            case "湖南":
                return hnPrintLabel(warehouseRecord);
            case "安徽":
                return ahPrintLabel(warehouseRecord);
            default:
                throw new ServiceException("平台标识不正确");
        }
    }

    private Object ahPrintLabel(WarehouseRecord warehouseRecord) {
        return hnPlatformService.printLabel(warehouseRecord);
    }

    private Object hnPrintLabel(WarehouseRecord warehouseRecord) {
        return hnPlatformService.printLabel(warehouseRecord);
    }

    private Object jxPrintLabel(WarehouseRecord warehouseRecord) {
        return jxPlatformService.printLabel(warehouseRecord);

    }
}
