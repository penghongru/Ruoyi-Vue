package com.ruoyi.business.device.domain;

import java.math.BigDecimal;
import java.util.List;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.utils.IDataBelong;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 设备管理对象 bs_device
 * 
 * @author hongru
 * @date 2025-06-21
 */
@ApiModel(value = "设备管理")
public class BsDevice extends BaseEntity implements IDataBelong {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "设备编号")
    @ApiModelProperty(value = "设备编号")
    private String code;

    @Excel(name = "设备名称")
    @ApiModelProperty(value = "设备名称")
    private String name;

    @Excel(name = "显示名称")
    @ApiModelProperty(value = "显示名称")
    private String displayName;

    @Excel(name = "铭牌型号")
    @ApiModelProperty(value = "铭牌型号")
    private String nameplate;

    @Excel(name = "总公司名称")
    @ApiModelProperty(value = "总公司名称")
    private String rootCompanyName;

    @Excel(name = "设备型号")
    @ApiModelProperty(value = "设备型号")
    private String model;

    @Excel(name = "硬件编号")
    @ApiModelProperty(value = "硬件编号")
    private Long hardwareId;

    @Excel(name = "硬件名称")
    @ApiModelProperty(value = "硬件名称")
    private String hardwareName;

    @Excel(name = "网关编号")
    @ApiModelProperty(value = "网关编号")
    private String gatewayId;

    @Excel(name = "网关名称")
    @ApiModelProperty(value = "网关名称")
    private String gatewayName;

    @Excel(name = "产品编号")
    @ApiModelProperty(value = "产品编号")
    private Long productId;

    @Excel(name = "产品名称")
    @ApiModelProperty(value = "产品名称")
    private String productName;

    @Excel(name = "子网关编号")
    @ApiModelProperty(value = "子网关编号")
    private String subGatewayCode;

    @Excel(name = "客户编号")
    @ApiModelProperty(value = "客户编号")
    private Long customerId;

    @Excel(name = "客户名称")
    @ApiModelProperty(value = "客户名称")
    private String customerName;

    @Excel(name = "行业")
    @ApiModelProperty(value = "行业")
    private String industry;

    @Excel(name = "代理商编号")
    @ApiModelProperty(value = "代理商编号")
    private Long agentId;

    @Excel(name = "代理商名称")
    @ApiModelProperty(value = "代理商名称")
    private String agentName;

    @Excel(name = "项目编号")
    @ApiModelProperty(value = "项目编号")
    private Long projectId;

    @Excel(name = "项目名称")
    @ApiModelProperty(value = "项目名称")
    private String projectName;

    @Excel(name = "负责人名称")
    @ApiModelProperty(value = "负责人名称")
    private String chargerName;

    @Excel(name = "负责人电话")
    @ApiModelProperty(value = "负责人电话")
    private String chargerPhone;

    @Excel(name = "设备描述")
    @ApiModelProperty(value = "设备描述")
    private String description;

    @Excel(name = "485编号")
    @ApiModelProperty(value = "485编号")
    private String cmdCode;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "更换日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "更换日期")
    private Date replaceDate;

    @Excel(name = "更换单位")
    @ApiModelProperty(value = "更换单位")
    private String replaceCompany;

    @Excel(name = "更换人")
    @ApiModelProperty(value = "更换人")
    private String replacerName;

    @Excel(name = "更换人电话")
    @ApiModelProperty(value = "更换人电话")
    private String replacerPhone;

    @Excel(name = "设备图片")
    @ApiModelProperty(value = "设备图片")
    private String deviceImg;

    @Excel(name = "额定流量")
    @ApiModelProperty(value = "额定流量")
    private String rateFlow;

    @Excel(name = "省市区")
    @ApiModelProperty(value = "省市区")
    private String areaData;

    @Excel(name = "坐标")
    @ApiModelProperty(value = "坐标")
    private String coordinate;

    @Excel(name = "详细地址")
    @ApiModelProperty(value = "详细地址")
    private String detailAddress;

    @Excel(name = "销售员编号")
    @ApiModelProperty(value = "销售员编号")
    private Long salesId;

    @Excel(name = "销售员名称")
    @ApiModelProperty(value = "销售员名称")
    private String salesName;

    @Excel(name = "销售员电话")
    @ApiModelProperty(value = "销售员电话")
    private String salesPhone;

    @Excel(name = "销售订单编号")
    @ApiModelProperty(value = "销售订单编号")
    private String salesOrderCode;

    @Excel(name = "销售类型")
    @ApiModelProperty(value = "销售类型")
    private String salesType;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "读取日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "读取日期")
    private Date readDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "激活日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "激活日期")
    private Date activeDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "销售日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "销售日期")
    private Date salesDate;

    @Excel(name = "授权用户")
    @ApiModelProperty(value = "授权用户")
    private String authorizeUser;

    @Excel(name = "用电类型")
    @ApiModelProperty(value = "用电类型")
    private String electricityType;

    @Excel(name = "直接影响设备数量")
    @ApiModelProperty(value = "直接影响设备数量")
    private Long directRelateCount;

    @Excel(name = "状态")
    @ApiModelProperty(value = "状态")
    private String status;

    @Excel(name = "是否测试")
    @ApiModelProperty(value = "是否测试")
    private String isTest;

    @Excel(name = "是否报警")
    @ApiModelProperty(value = "是否报警")
    private String isAlarm;

    @Excel(name = "是否保养中")
    @ApiModelProperty(value = "是否保养中")
    private String isMaintain;

    @Excel(name = "是否维修中")
    @ApiModelProperty(value = "是否维修中")
    private String isFix;

    @Excel(name = "是否显示压力露点")
    @ApiModelProperty(value = "是否显示压力露点")
    private String isPressurePoint;

    @Excel(name = "是否显示压差")
    @ApiModelProperty(value = "是否显示压差")
    private String isPressureDiff;

    @Excel(name = "是否显示再生气耗")
    @ApiModelProperty(value = "是否显示再生气耗")
    private String isGasRegenerate;

    @Excel(name = "是否总电耗统计")
    @ApiModelProperty(value = "是否总电耗统计")
    private String isTotalPowerCost;

    @Excel(name = "是否总流量统计")
    @ApiModelProperty(value = "是否总流量统计")
    private String isTotalFlow;

    @Excel(name = "是否空压机电耗统计")
    @ApiModelProperty(value = "是否空压机电耗统计")
    private String isAirPowerCost;

    @Excel(name = "是否干燥机电耗统计")
    @ApiModelProperty(value = "是否干燥机电耗统计")
    private String isDryerFlow;

    @Excel(name = "是否压力露点统计")
    @ApiModelProperty(value = "是否压力露点统计")
    private String isDewPointStat;

    @Excel(name = "关联电表id")
    @ApiModelProperty(value = "关联电表id")
    private Long relatedMeterId;

    @Excel(name = "关联电表编号")
    @ApiModelProperty(value = "关联电表编号")
    private String relatedMeterCode;

    @Excel(name = "关联干燥机id")
    @ApiModelProperty(value = "关联干燥机id")
    private Long relatedDryerId;

    @Excel(name = "关联干燥机编号")
    @ApiModelProperty(value = "关联干燥机编号")
    private String relatedDryerCode;

    @Excel(name = "关联工作压力系数")
    @ApiModelProperty(value = "关联工作压力系数")
    private BigDecimal workPressureCoefficient;

    @Excel(name = "关联进气温度系数")
    @ApiModelProperty(value = "关联进气温度系数")
    private BigDecimal inletTempCoefficient;

    @Excel(name = "关联油温系数")
    @ApiModelProperty(value = "关联油温系数")
    private BigDecimal oilTempCoefficient;

    @Excel(name = "是否关联设备")
    @ApiModelProperty(value = "是否关联设备(0否 1是)")
    private String isDeviceRelated;

    @Excel(name = "是否排气压力")
    @ApiModelProperty(value = "是否排气压力(0否 1是)")
    private String isExhaustPressure;

    @Excel(name = "是否末端压力")
    @ApiModelProperty(value = "是否末端压力(0否 1是)")
    private String isTerminalPressure;

    @Excel(name = "设备状态")
    @ApiModelProperty(value = "设备状态(运行/离线)")
    private String deviceStatus;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "最后数据时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "最后数据接收时间")
    private Date lastDataTime;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    /** 搜索关键词（用于同时搜索设备名称和设备编号） */
    @ApiModelProperty(value = "搜索关键词")
    private String keyword;

    @ApiModelProperty(value = "设备告警")
    private List<BsDeviceAlarm> bsDeviceAlarmList;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
    public void setNameplate(String nameplate) {
        this.nameplate = nameplate;
    }

    public String getNameplate() {
        return nameplate;
    }
    public void setRootCompanyName(String rootCompanyName) {
        this.rootCompanyName = rootCompanyName;
    }

    public String getRootCompanyName() {
        return rootCompanyName;
    }
    public void setModel(String model) {
        this.model = model;
    }

    public String getModel() {
        return model;
    }
    public void setHardwareId(Long hardwareId) {
        this.hardwareId = hardwareId;
    }

    public Long getHardwareId() {
        return hardwareId;
    }
    public void setHardwareName(String hardwareName) {
        this.hardwareName = hardwareName;
    }

    public String getHardwareName() {
        return hardwareName;
    }
    public void setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
    }

    public String getGatewayId() {
        return gatewayId;
    }
    public void setGatewayName(String gatewayName) {
        this.gatewayName = gatewayName;
    }

    public String getGatewayName() {
        return gatewayName;
    }
    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Long getProductId() {
        return productId;
    }
    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductName() {
        return productName;
    }
    public void setSubGatewayCode(String subGatewayCode) {
        this.subGatewayCode = subGatewayCode;
    }

    public String getSubGatewayCode() {
        return subGatewayCode;
    }
    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public Long getCustomerId() {
        return customerId;
    }
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerName() {
        return customerName;
    }
    public void setIndustry(String industry) {
        this.industry = industry;
    }

    public String getIndustry() {
        return industry;
    }
    public void setAgentId(Long agentId) {
        this.agentId = agentId;
    }

    public Long getAgentId() {
        return agentId;
    }
    public void setAgentName(String agentName) {
        this.agentName = agentName;
    }

    public String getAgentName() {
        return agentName;
    }
    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public Long getProjectId() {
        return projectId;
    }
    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getProjectName() {
        return projectName;
    }
    public void setChargerName(String chargerName) {
        this.chargerName = chargerName;
    }

    public String getChargerName() {
        return chargerName;
    }
    public void setChargerPhone(String chargerPhone) {
        this.chargerPhone = chargerPhone;
    }

    public String getChargerPhone() {
        return chargerPhone;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
    public void setCmdCode(String cmdCode) {
        this.cmdCode = cmdCode;
    }

    public String getCmdCode() {
        return cmdCode;
    }
    public void setReplaceDate(Date replaceDate) {
        this.replaceDate = replaceDate;
    }

    public Date getReplaceDate() {
        return replaceDate;
    }
    public void setReplaceCompany(String replaceCompany) {
        this.replaceCompany = replaceCompany;
    }

    public String getReplaceCompany() {
        return replaceCompany;
    }
    public void setReplacerName(String replacerName) {
        this.replacerName = replacerName;
    }

    public String getReplacerName() {
        return replacerName;
    }
    public void setReplacerPhone(String replacerPhone) {
        this.replacerPhone = replacerPhone;
    }

    public String getReplacerPhone() {
        return replacerPhone;
    }
    public void setDeviceImg(String deviceImg) {
        this.deviceImg = deviceImg;
    }

    public String getDeviceImg() {
        return deviceImg;
    }
    public void setRateFlow(String rateFlow) {
        this.rateFlow = rateFlow;
    }

    public String getRateFlow() {
        return rateFlow;
    }
    public void setAreaData(String areaData) {
        this.areaData = areaData;
    }

    public String getAreaData() {
        return areaData;
    }
    public void setCoordinate(String coordinate) {
        this.coordinate = coordinate;
    }

    public String getCoordinate() {
        return coordinate;
    }
    public void setDetailAddress(String detailAddress) {
        this.detailAddress = detailAddress;
    }

    public String getDetailAddress() {
        return detailAddress;
    }
    public void setSalesId(Long salesId) {
        this.salesId = salesId;
    }

    public Long getSalesId() {
        return salesId;
    }
    public void setSalesName(String salesName) {
        this.salesName = salesName;
    }

    public String getSalesName() {
        return salesName;
    }
    public void setSalesPhone(String salesPhone) {
        this.salesPhone = salesPhone;
    }

    public String getSalesPhone() {
        return salesPhone;
    }
    public void setSalesOrderCode(String salesOrderCode) {
        this.salesOrderCode = salesOrderCode;
    }

    public String getSalesOrderCode() {
        return salesOrderCode;
    }
    public void setSalesType(String salesType) {
        this.salesType = salesType;
    }

    public String getSalesType() {
        return salesType;
    }
    public void setReadDate(Date readDate) {
        this.readDate = readDate;
    }

    public Date getReadDate() {
        return readDate;
    }
    public void setActiveDate(Date activeDate) {
        this.activeDate = activeDate;
    }

    public Date getActiveDate() {
        return activeDate;
    }
    public void setSalesDate(Date salesDate) {
        this.salesDate = salesDate;
    }

    public Date getSalesDate() {
        return salesDate;
    }
    public void setAuthorizeUser(String authorizeUser) {
        this.authorizeUser = authorizeUser;
    }

    public String getAuthorizeUser() {
        return authorizeUser;
    }
    public void setElectricityType(String electricityType) {
        this.electricityType = electricityType;
    }

    public String getElectricityType() {
        return electricityType;
    }
    public void setDirectRelateCount(Long directRelateCount) {
        this.directRelateCount = directRelateCount;
    }

    public Long getDirectRelateCount() {
        return directRelateCount;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
    public void setIsTest(String isTest) {
        this.isTest = isTest;
    }

    public String getIsTest() {
        return isTest;
    }
    public void setIsAlarm(String isAlarm) {
        this.isAlarm = isAlarm;
    }

    public String getIsAlarm() {
        return isAlarm;
    }
    public void setIsMaintain(String isMaintain) {
        this.isMaintain = isMaintain;
    }

    public String getIsMaintain() {
        return isMaintain;
    }
    public void setIsFix(String isFix) {
        this.isFix = isFix;
    }

    public String getIsFix() {
        return isFix;
    }
    public void setIsPressurePoint(String isPressurePoint) {
        this.isPressurePoint = isPressurePoint;
    }

    public String getIsPressurePoint() {
        return isPressurePoint;
    }
    public void setIsPressureDiff(String isPressureDiff) {
        this.isPressureDiff = isPressureDiff;
    }

    public String getIsPressureDiff() {
        return isPressureDiff;
    }
    public void setIsGasRegenerate(String isGasRegenerate) {
        this.isGasRegenerate = isGasRegenerate;
    }

    public String getIsGasRegenerate() {
        return isGasRegenerate;
    }
    public void setIsTotalPowerCost(String isTotalPowerCost) {
        this.isTotalPowerCost = isTotalPowerCost;
    }

    public String getIsTotalPowerCost() {
        return isTotalPowerCost;
    }
    public void setIsTotalFlow(String isTotalFlow) {
        this.isTotalFlow = isTotalFlow;
    }

    public String getIsTotalFlow() {
        return isTotalFlow;
    }
    public void setIsAirPowerCost(String isAirPowerCost) {
        this.isAirPowerCost = isAirPowerCost;
    }

    public String getIsAirPowerCost() {
        return isAirPowerCost;
    }
    public void setIsDryerFlow(String isDryerFlow) {
        this.isDryerFlow = isDryerFlow;
    }

    public String getIsDryerFlow() {
        return isDryerFlow;
    }

    public void setIsDewPointStat(String isDewPointStat) {
        this.isDewPointStat = isDewPointStat;
    }

    public String getIsDewPointStat() {
        return isDewPointStat;
    }

    public void setRelatedMeterId(Long relatedMeterId) {
        this.relatedMeterId = relatedMeterId;
    }

    public Long getRelatedMeterId() {
        return relatedMeterId;
    }

    public void setRelatedMeterCode(String relatedMeterCode) {
        this.relatedMeterCode = relatedMeterCode;
    }

    public String getRelatedMeterCode() {
        return relatedMeterCode;
    }

    public void setRelatedDryerId(Long relatedDryerId) {
        this.relatedDryerId = relatedDryerId;
    }

    public Long getRelatedDryerId() {
        return relatedDryerId;
    }

    public void setRelatedDryerCode(String relatedDryerCode) {
        this.relatedDryerCode = relatedDryerCode;
    }

    public String getRelatedDryerCode() {
        return relatedDryerCode;
    }

    public void setWorkPressureCoefficient(BigDecimal workPressureCoefficient) {
        this.workPressureCoefficient = workPressureCoefficient;
    }

    public BigDecimal getWorkPressureCoefficient() {
        return workPressureCoefficient;
    }

    public void setInletTempCoefficient(BigDecimal inletTempCoefficient) {
        this.inletTempCoefficient = inletTempCoefficient;
    }

    public BigDecimal getInletTempCoefficient() {
        return inletTempCoefficient;
    }

    public void setOilTempCoefficient(BigDecimal oilTempCoefficient) {
        this.oilTempCoefficient = oilTempCoefficient;
    }

    public BigDecimal getOilTempCoefficient() {
        return oilTempCoefficient;
    }

    public void setIsDeviceRelated(String isDeviceRelated) {
        this.isDeviceRelated = isDeviceRelated;
    }

    public String getIsDeviceRelated() {
        return isDeviceRelated;
    }

    public void setIsExhaustPressure(String isExhaustPressure) {
        this.isExhaustPressure = isExhaustPressure;
    }

    public String getIsExhaustPressure() {
        return isExhaustPressure;
    }

    public void setIsTerminalPressure(String isTerminalPressure) {
        this.isTerminalPressure = isTerminalPressure;
    }

    public String getIsTerminalPressure() {
        return isTerminalPressure;
    }

    public void setDeviceStatus(String deviceStatus) {
        this.deviceStatus = deviceStatus;
    }

    public String getDeviceStatus() {
        return deviceStatus;
    }

    public void setLastDataTime(Date lastDataTime) {
        this.lastDataTime = lastDataTime;
    }

    public Date getLastDataTime() {
        return lastDataTime;
    }

    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public String getKeyword() {
        return keyword;
    }

    public List<BsDeviceAlarm> getBsDeviceAlarmList() {
        return bsDeviceAlarmList;
    }

    public void setBsDeviceAlarmList(List<BsDeviceAlarm> bsDeviceAlarmList) {
        this.bsDeviceAlarmList = bsDeviceAlarmList;
    }

    /** 销售人员用户ID（查询参数，不持久化到数据库） */
    private Long salesUserId;

    @Override
    public void setSalesUserId(Long salesUserId) {
        this.salesUserId = salesUserId;
    }

    @Override
    public Long getSalesUserId() {
        return salesUserId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("code", getCode())
            .append("name", getName())
            .append("displayName", getDisplayName())
            .append("nameplate", getNameplate())
            .append("rootCompanyName", getRootCompanyName())
            .append("model", getModel())
            .append("hardwareId", getHardwareId())
            .append("hardwareName", getHardwareName())
            .append("gatewayId", getGatewayId())
            .append("gatewayName", getGatewayName())
            .append("productId", getProductId())
            .append("productName", getProductName())
            .append("subGatewayCode", getSubGatewayCode())
            .append("customerId", getCustomerId())
            .append("customerName", getCustomerName())
            .append("industry", getIndustry())
            .append("agentId", getAgentId())
            .append("agentName", getAgentName())
            .append("projectId", getProjectId())
            .append("projectName", getProjectName())
            .append("chargerName", getChargerName())
            .append("chargerPhone", getChargerPhone())
            .append("description", getDescription())
            .append("cmdCode", getCmdCode())
            .append("replaceDate", getReplaceDate())
            .append("replaceCompany", getReplaceCompany())
            .append("replacerName", getReplacerName())
            .append("replacerPhone", getReplacerPhone())
            .append("deviceImg", getDeviceImg())
            .append("rateFlow", getRateFlow())
            .append("areaData", getAreaData())
            .append("coordinate", getCoordinate())
            .append("detailAddress", getDetailAddress())
            .append("salesId", getSalesId())
            .append("salesName", getSalesName())
            .append("salesPhone", getSalesPhone())
            .append("salesOrderCode", getSalesOrderCode())
            .append("salesType", getSalesType())
            .append("readDate", getReadDate())
            .append("activeDate", getActiveDate())
            .append("salesDate", getSalesDate())
            .append("authorizeUser", getAuthorizeUser())
            .append("electricityType", getElectricityType())
            .append("directRelateCount", getDirectRelateCount())
            .append("status", getStatus())
            .append("isTest", getIsTest())
            .append("isAlarm", getIsAlarm())
            .append("isMaintain", getIsMaintain())
            .append("isFix", getIsFix())
            .append("isPressurePoint", getIsPressurePoint())
            .append("isPressureDiff", getIsPressureDiff())
            .append("isGasRegenerate", getIsGasRegenerate())
            .append("isTotalPowerCost", getIsTotalPowerCost())
            .append("isTotalFlow", getIsTotalFlow())
            .append("isAirPowerCost", getIsAirPowerCost())
            .append("isDryerFlow", getIsDryerFlow())
            .append("isDewPointStat", getIsDewPointStat())
            .append("isDeviceRelated", getIsDeviceRelated())
            .append("isExhaustPressure", getIsExhaustPressure())
            .append("isTerminalPressure", getIsTerminalPressure())
            .append("deviceStatus", getDeviceStatus())
            .append("lastDataTime", getLastDataTime())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("bsDeviceAlarmList", getBsDeviceAlarmList())
            .toString();
    }
}
