package com.ruoyi.business.iot.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 设备上报数据对象 bs_device_data
 *
 * @author hongru
 * @date 2025-03-12
 */
@ApiModel(value = "设备上报数据")
public class BsDeviceData extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "网关编号")
    @ApiModelProperty(value = "网关编号")
    private Long gatewayId;

    @Excel(name = "网关编码")
    @ApiModelProperty(value = "网关编码")
    private String gatewayCode;

    @Excel(name = "网关名称")
    @ApiModelProperty(value = "网关名称")
    private String gatewayName;

    @Excel(name = "设备编号")
    @ApiModelProperty(value = "设备编号")
    private Long deviceId;

    @Excel(name = "设备编码")
    @ApiModelProperty(value = "设备编码")
    private String deviceCode;

    @Excel(name = "设备名称")
    @ApiModelProperty(value = "设备名称")
    private String deviceName;

    @Excel(name = "硬件编号")
    @ApiModelProperty(value = "硬件编号")
    private Long hardwareId;

    @Excel(name = "硬件编码")
    @ApiModelProperty(value = "硬件编码")
    private String hardwareCode;

    @Excel(name = "硬件名称")
    @ApiModelProperty(value = "硬件名称")
    private String hardwareName;

    @Excel(name = "属性编号")
    @ApiModelProperty(value = "属性编号")
    private Long propertyId;

    @Excel(name = "属性编码")
    @ApiModelProperty(value = "属性编码")
    private String propertyCode;

    @Excel(name = "属性名称")
    @ApiModelProperty(value = "属性名称")
    private String propertyName;

    @Excel(name = "属性单位")
    @ApiModelProperty(value = "属性单位")
    private String propertyUnit;

    @Excel(name = "属性值")
    @ApiModelProperty(value = "属性值")
    private String value;

    @Excel(name = "初始数据")
    @ApiModelProperty(value = "初始数据")
    private String originValue;

    @Excel(name = "批次号")
    @ApiModelProperty(value = "批次号")
    private String batchNo;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "上报时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "上报时间")
    private Date loadDate;

    private String formattedDate;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setGatewayId(Long gatewayId) {
        this.gatewayId = gatewayId;
    }

    public Long getGatewayId() {
        return gatewayId;
    }
    public void setGatewayCode(String gatewayCode) {
        this.gatewayCode = gatewayCode;
    }

    public String getGatewayCode() {
        return gatewayCode;
    }
    public void setGatewayName(String gatewayName) {
        this.gatewayName = gatewayName;
    }

    public String getGatewayName() {
        return gatewayName;
    }
    public void setDeviceId(Long deviceId) {
        this.deviceId = deviceId;
    }

    public Long getDeviceId() {
        return deviceId;
    }
    public void setDeviceCode(String deviceCode) {
        this.deviceCode = deviceCode;
    }

    public String getDeviceCode() {
        return deviceCode;
    }
    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public String getDeviceName() {
        return deviceName;
    }
    public void setHardwareId(Long hardwareId) {
        this.hardwareId = hardwareId;
    }

    public Long getHardwareId() {
        return hardwareId;
    }
    public void setHardwareCode(String hardwareCode) {
        this.hardwareCode = hardwareCode;
    }

    public String getHardwareCode() {
        return hardwareCode;
    }
    public void setHardwareName(String hardwareName) {
        this.hardwareName = hardwareName;
    }

    public String getHardwareName() {
        return hardwareName;
    }
    public void setPropertyId(Long propertyId) {
        this.propertyId = propertyId;
    }

    public Long getPropertyId() {
        return propertyId;
    }
    public void setPropertyCode(String propertyCode) {
        this.propertyCode = propertyCode;
    }

    public String getPropertyCode() {
        return propertyCode;
    }
    public void setPropertyName(String propertyName) {
        this.propertyName = propertyName;
    }

    public String getPropertyName() {
        return propertyName;
    }
    public void setPropertyUnit(String propertyUnit) {
        this.propertyUnit = propertyUnit;
    }

    public String getPropertyUnit() {
        return propertyUnit;
    }
    public void setValue(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
    public void setOriginValue(String originValue) {
        this.originValue = originValue;
    }

    public String getOriginValue() {
        return originValue;
    }
    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public String getBatchNo() {
        return batchNo;
    }
    public void setLoadDate(Date loadDate) {
        this.loadDate = loadDate;
    }

    public Date getLoadDate() {
        return loadDate;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("gatewayId", getGatewayId())
                .append("gatewayCode", getGatewayCode())
                .append("gatewayName", getGatewayName())
                .append("deviceId", getDeviceId())
                .append("deviceCode", getDeviceCode())
                .append("deviceName", getDeviceName())
                .append("hardwareId", getHardwareId())
                .append("hardwareCode", getHardwareCode())
                .append("hardwareName", getHardwareName())
                .append("propertyId", getPropertyId())
                .append("propertyCode", getPropertyCode())
                .append("propertyName", getPropertyName())
                .append("propertyUnit", getPropertyUnit())
                .append("value", getValue())
                .append("originValue", getOriginValue())
                .append("batchNo", getBatchNo())
                .append("loadDate", getLoadDate())
                .toString();
    }

    public String getFormattedDate() {
        return formattedDate;
    }

    public void setFormattedDate(String formattedDate) {
        this.formattedDate = formattedDate;
    }
}
