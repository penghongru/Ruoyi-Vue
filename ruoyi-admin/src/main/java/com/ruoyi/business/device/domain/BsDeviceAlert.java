package com.ruoyi.business.device.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 设备报警记录对象 bs_device_alert
 * 
 * @author hongru
 * @date 2025-04-11
 */
@ApiModel(value = "设备报警记录")
public class BsDeviceAlert extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @ApiModelProperty(value = "报警编号")
    private String code;

    @Excel(name = "报警名称")
    @ApiModelProperty(value = "报警名称")
    private String name;

    @Excel(name = "设备编号")
    @ApiModelProperty(value = "设备编号")
    private Long deviceId;

    @Excel(name = "设备名称")
    @ApiModelProperty(value = "设备名称")
    private String deviceName;

    @Excel(name = "报警编号")
    @ApiModelProperty(value = "报警编号")
    private String alertNo;

    @Excel(name = "报警类型")
    @ApiModelProperty(value = "报警类型")
    private String alertType;

    @Excel(name = "报警描述")
    @ApiModelProperty(value = "报警描述")
    private String alertDesc;

    @Excel(name = "报警等级")
    @ApiModelProperty(value = "报警等级")
    private String alertLevel;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "报警时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "报警时间")
    private Date alertTime;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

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
    public void setDeviceId(Long deviceId) {
        this.deviceId = deviceId;
    }

    public Long getDeviceId() {
        return deviceId;
    }
    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public String getDeviceName() {
        return deviceName;
    }
    public void setAlertNo(String alertNo) {
        this.alertNo = alertNo;
    }

    public String getAlertNo() {
        return alertNo;
    }
    public void setAlertType(String alertType) {
        this.alertType = alertType;
    }

    public String getAlertType() {
        return alertType;
    }
    public void setAlertDesc(String alertDesc) {
        this.alertDesc = alertDesc;
    }

    public String getAlertDesc() {
        return alertDesc;
    }
    public void setAlertLevel(String alertLevel) {
        this.alertLevel = alertLevel;
    }

    public String getAlertLevel() {
        return alertLevel;
    }
    public void setAlertTime(Date alertTime) {
        this.alertTime = alertTime;
    }

    public Date getAlertTime() {
        return alertTime;
    }
    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("code", getCode())
            .append("name", getName())
            .append("deviceId", getDeviceId())
            .append("deviceName", getDeviceName())
            .append("alertNo", getAlertNo())
            .append("alertType", getAlertType())
            .append("alertDesc", getAlertDesc())
            .append("alertLevel", getAlertLevel())
            .append("alertTime", getAlertTime())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
