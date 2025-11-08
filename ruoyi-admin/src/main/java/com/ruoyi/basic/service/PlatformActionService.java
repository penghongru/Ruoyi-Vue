package com.ruoyi.basic.service;

import com.ruoyi.adapter.service.*;
import com.ruoyi.basic.domain.HwPlatformConfig;
import com.ruoyi.business.domain.OutboundRecord;
import com.ruoyi.business.domain.WarehouseRecord;
import com.ruoyi.business.domain.WarehouseRecordWrapper;
import com.ruoyi.business.service.IOutboundRecordService;
import com.ruoyi.business.service.IWarehouseRecordService;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.SecurityUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class PlatformActionService {

    @Resource
    private IHwPlatformConfigService platformConfigService;
    @Resource
    private IWarehouseRecordService warehouseRecordService;
    @Resource
    private IOutboundRecordService outboundRecordService;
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
    private SDPlatformService sdPlatformService;
    @Resource
    private SXPlatformService sxPlatformService;
    @Resource
    private NMGPlatformService nmgPlatformService;

    public String uploadWeightInfo(long recordId) {
        HwPlatformConfig currentConfig = getCurrentPlatformConfig();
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
            case "内蒙古":
                return uploadNMGWeightInfo(warehouseRecord);
            case "安徽":
                return uploadAHWeightInfo(warehouseRecord);
            case "上海":
                return uploadSHWeightInfo(warehouseRecord);
            case "湖北":
                return uploadHBWeightInfo(warehouseRecord);
            case "山东":
                return uploadSDWeightInfo(warehouseRecord);
            case "山西":
                return uploadSXWeightInfo(warehouseRecord);
            default:
                throw new ServiceException("平台标识不正确");
        }
    }

    private String uploadSXWeightInfo(WarehouseRecord warehouseRecord) {
        sxPlatformService.init();
        sxPlatformService.reportWeight(warehouseRecord);
        warehouseRecordService.updateWarehouseRecord(warehouseRecord);
        return "success";
    }

    private String uploadSDWeightInfo(WarehouseRecord warehouseRecord) {
        sdPlatformService.init();
        sdPlatformService.reportWeight(warehouseRecord);
        warehouseRecordService.updateWarehouseRecord(warehouseRecord);
        return "success";
    }

    private String uploadHBWeightInfo(WarehouseRecord warehouseRecord) {
        hbPlatformService.init();
        hbPlatformService.reportWeight(warehouseRecord);
        warehouseRecordService.updateWarehouseRecord(warehouseRecord);
        return "success";
    }

    private String uploadSHWeightInfo(WarehouseRecord warehouseRecord) {
        shPlatformService.init();
        shPlatformService.reportWeight(warehouseRecord);
        warehouseRecordService.updateWarehouseRecord(warehouseRecord);
        return "success";
    }

    private String uploadAHWeightInfo(WarehouseRecord warehouseRecord) {
        ahPlatformService.init();
        ahPlatformService.reportWeight(warehouseRecord);
        warehouseRecordService.updateWarehouseRecord(warehouseRecord);
        return "success";
    }

    private String uploadHNWeightInfo(WarehouseRecord warehouseRecord) {
        hnPlatformService.init();
        hnPlatformService.reportWeight(warehouseRecord);
        warehouseRecordService.updateWarehouseRecord(warehouseRecord);
        return "success";
    }

    private String uploadNMGWeightInfo(WarehouseRecord warehouseRecord) {
        nmgPlatformService.init();
        nmgPlatformService.reportWeight(warehouseRecord);
        warehouseRecordService.updateWarehouseRecord(warehouseRecord);
        return "success";
    }

    private String uploadJXWeightInfo(WarehouseRecord warehouseRecord) {
        jxPlatformService.init();
        jxPlatformService.reportWeight(warehouseRecord);
        warehouseRecordService.updateWarehouseRecord(warehouseRecord);
        return "success";
    }

    private String uploadGDWeightInfo(WarehouseRecord warehouseRecord) {
        gdPlatformService.init();
        gdPlatformService.wasteCreate(warehouseRecord);
        warehouseRecordService.updateWarehouseRecord(warehouseRecord);
        return "success";
    }

    private String uploadJZWeightInfo(WarehouseRecord warehouseRecord) {
        jzPlatformService.init();
        jzPlatformService.weightReport(warehouseRecord);
        warehouseRecordService.updateWarehouseRecord(warehouseRecord);
        jzPlatformService.printLabel(warehouseRecord);
        return "success";
    }

    public String cancelWeightInfo(long recordId) {
        HwPlatformConfig currentConfig = getCurrentPlatformConfig();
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
            case "内蒙古":
                return cancelNMGWeightInfo(warehouseRecord);
            case "安徽":
                return cancelAHWeightInfo(warehouseRecord);
            case "上海":
                return cancelSHWeightInfo(warehouseRecord);
            case "湖北":
                return cancelHBWeightInfo(warehouseRecord);
            case "山东":
                return cancelSDWeightInfo(warehouseRecord);
            default:
                throw new ServiceException("平台标识不正确");
        }
    }

    private String cancelSDWeightInfo(WarehouseRecord warehouseRecord) {
        sdPlatformService.init();
        sdPlatformService.cancelWeight(warehouseRecord);
        return "success";
    }

    private String cancelHBWeightInfo(WarehouseRecord warehouseRecord) {
        hbPlatformService.init();
        hbPlatformService.cancel(warehouseRecord);
        return "success";
    }

    private String cancelSHWeightInfo(WarehouseRecord warehouseRecord) {
        shPlatformService.init();
        shPlatformService.cancelWeight(warehouseRecord);
        return "success";
    }

    private String cancelAHWeightInfo(WarehouseRecord warehouseRecord) {
        ahPlatformService.init();
        ahPlatformService.cancelWeight(warehouseRecord);
        return "success";
    }

    private String cancelHNWeightInfo(WarehouseRecord warehouseRecord) {
        hnPlatformService.init();
        hnPlatformService.cancelWeight(warehouseRecord);
        return "success";
    }

    private String cancelNMGWeightInfo(WarehouseRecord warehouseRecord) {
        nmgPlatformService.init();
        nmgPlatformService.cancelWeight(warehouseRecord);
        return "success";
    }

    private String cancelJXWeightInfo(WarehouseRecord warehouseRecord) {
        jxPlatformService.init();
        jxPlatformService.cancelWeight(warehouseRecord);
        return "success";
    }

    private String cancelJZWeightInfo(WarehouseRecord warehouseRecord) {
        jzPlatformService.init();
        jzPlatformService.cancelWeight(warehouseRecord);
        return "success";
    }

    public String uploadStorageInfo() {
        HwPlatformConfig currentConfig = getCurrentPlatformConfig();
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
        HwPlatformConfig currentConfig = getCurrentPlatformConfig();
        if (currentConfig == null) {
            throw new ServiceException("未配置当前省平台");
        }
        WarehouseRecord warehouseRecord = warehouseRecordService.selectWarehouseRecordById(recordId);
        if (warehouseRecord == null) {
            throw new ServiceException("当前入库记录不存在");
        }
        switch (currentConfig.getFlag()) {
            case "浙江":
                return jzPrintLabel(warehouseRecord);
            case "广东":
                throw new ServiceException("该接口不支持广东平台");
            case "江西":
                return jxPrintLabel(warehouseRecord);
            case "湖南":
                return hnPrintLabel(warehouseRecord);
            case "内蒙古":
                return nmgPrintLabel(warehouseRecord);
            case "安徽":
                return ahPrintLabel(warehouseRecord);
            case "上海":
                return shPrintLabel(warehouseRecord);
            case "山东":
                return sdPrintLabel(warehouseRecord);
            default:
                throw new ServiceException("平台标识不正确");
        }
    }

    private Object sdPrintLabel(WarehouseRecord warehouseRecord) {
        sdPlatformService.init();
        return sdPlatformService.printLabel(warehouseRecord);
    }

    private Object jzPrintLabel(WarehouseRecord warehouseRecord) {
        jzPlatformService.init();
        return jzPlatformService.printLabel(warehouseRecord);
    }

    private Object shPrintLabel(WarehouseRecord warehouseRecord) {
        shPlatformService.init();
        return shPlatformService.printLabel(warehouseRecord);
    }

    private Object ahPrintLabel(WarehouseRecord warehouseRecord) {
        ahPlatformService.init();
        return ahPlatformService.printLabel(warehouseRecord);
    }

    private Object hnPrintLabel(WarehouseRecord warehouseRecord) {
        hnPlatformService.init();
        return hnPlatformService.printLabel(warehouseRecord);
    }

    private Object nmgPrintLabel(WarehouseRecord warehouseRecord) {
        nmgPlatformService.init();
        return nmgPlatformService.printLabel(warehouseRecord);
    }

    private Object jxPrintLabel(WarehouseRecord warehouseRecord) {
        jxPlatformService.init();
        return jxPlatformService.printLabel(warehouseRecord);
    }


    public Object outbound(Long outboundId) {
        HwPlatformConfig currentConfig = getCurrentPlatformConfig();
        if (currentConfig == null) {
            throw new ServiceException("未配置当前省平台");
        }
        OutboundRecord outboundRecord = outboundRecordService.selectOutboundRecordById(outboundId);
        if (outboundRecord == null) {
            throw new ServiceException("当前出库记录不存在");
        }
        switch (currentConfig.getFlag()) {
            case "浙江":
                return null;
            case "广东":
                return gdOutBound(outboundId);
            case "江西":
                return null;
            case "湖南":
                return null;
            case "安徽":
                return null;
            case "湖北":
                return hbOutBound(outboundId);
            case "上海":
                return shOutBound(outboundId);
            case "内蒙古":
                return nmgOutBound(outboundId);
            case "山西":
                return sxOutBound(outboundId);
            default:
                throw new ServiceException("平台标识不正确");
        }
    }

    private Object sxOutBound(Long outboundId) {
        OutboundRecord outboundRecord = outboundRecordService.selectOutboundRecordById(outboundId);
        WarehouseRecordWrapper warehouseRecord = warehouseRecordService.selectWarehouseRecordById(outboundRecord.getRecordId());
        sxPlatformService.init();
        return sxPlatformService.wasteOutbound(warehouseRecord, outboundRecord);
    }

    private Object hbOutBound(Long outboundId) {
        OutboundRecord outboundRecord = outboundRecordService.selectOutboundRecordById(outboundId);
        WarehouseRecordWrapper warehouseRecord = warehouseRecordService.selectWarehouseRecordById(outboundRecord.getRecordId());
        hbPlatformService.init();
        return hbPlatformService.wasteOutbound(warehouseRecord, outboundRecord);
    }

    private Object shOutBound(Long outboundId) {
        OutboundRecord outboundRecord = outboundRecordService.selectOutboundRecordById(outboundId);
        WarehouseRecordWrapper warehouseRecord = warehouseRecordService.selectWarehouseRecordById(outboundRecord.getRecordId());
        shPlatformService.init();
        return shPlatformService.wasteOutbound(warehouseRecord, outboundRecord);
    }

    private Object nmgOutBound(Long outboundId) {
        OutboundRecord outboundRecord = outboundRecordService.selectOutboundRecordById(outboundId);
        WarehouseRecordWrapper warehouseRecord = warehouseRecordService.selectWarehouseRecordById(outboundRecord.getRecordId());
        nmgPlatformService.init();
        return nmgPlatformService.wasteOutbound(warehouseRecord, outboundRecord);
    }

    private Object gdOutBound(Long outboundId) {
        OutboundRecord outboundRecord = outboundRecordService.selectOutboundRecordById(outboundId);
        WarehouseRecordWrapper warehouseRecord = warehouseRecordService.selectWarehouseRecordById(outboundRecord.getRecordId());
        gdPlatformService.init();
        return gdPlatformService.wasteOutbound(warehouseRecord, outboundRecord);
    }


    private HwPlatformConfig getCurrentPlatformConfig() {
        return platformConfigService.getDefaultPlatformConfig(SecurityUtils.getUserId().toString());
    }


    public String wasteStorage(long recordId) {
        HwPlatformConfig currentConfig = getCurrentPlatformConfig();
        if (currentConfig == null) {
            throw new ServiceException("未配置当前省平台");
        }
        WarehouseRecord warehouseRecord = warehouseRecordService.selectWarehouseRecordById(recordId);
        if (warehouseRecord == null) {
            throw new ServiceException("当前入库记录不存在");
        }
        switch (currentConfig.getFlag()) {
            case "山西":
                return storageSXWeight(warehouseRecord);
            default:
                throw new ServiceException("平台标识不正确");
        }
    }

    private String storageSXWeight(WarehouseRecord warehouseRecord) {
        sxPlatformService.init();
        sxPlatformService.wasteStorage(warehouseRecord);
        warehouseRecordService.updateWarehouseRecord(warehouseRecord);
        return "success";
    }
}
