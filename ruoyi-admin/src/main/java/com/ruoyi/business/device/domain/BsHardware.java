package com.ruoyi.business.device.domain;

import java.util.List;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 硬件管理对象 bs_hardware
 * 
 * @author hongru
 * @date 2025-02-18
 */
@ApiModel(value = "硬件管理")
public class BsHardware extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "硬件编号")
    @ApiModelProperty(value = "硬件编号")
    private String code;

    @Excel(name = "硬件名称")
    @ApiModelProperty(value = "硬件名称")
    private String name;

    @Excel(name = "产品编号")
    @ApiModelProperty(value = "产品编号")
    private Long productId;

    @Excel(name = "产品名称")
    @ApiModelProperty(value = "产品名称")
    private String productName;

    @Excel(name = "厂商编号")
    @ApiModelProperty(value = "厂商编号")
    private Long factoryId;

    @Excel(name = "厂商名称")
    @ApiModelProperty(value = "厂商名称")
    private String factoryName;

    @Excel(name = "硬件描述")
    @ApiModelProperty(value = "硬件描述")
    private String description;

    @Excel(name = "硬件图片")
    @ApiModelProperty(value = "硬件图片")
    private String hardwareImg;

    @Excel(name = "在线图片")
    @ApiModelProperty(value = "在线图片")
    private String onlineImg;

    @Excel(name = "离线图片")
    @ApiModelProperty(value = "离线图片")
    private String offlineImg;

    @Excel(name = "报警图片")
    @ApiModelProperty(value = "报警图片")
    private String alarmImg;

    @Excel(name = "运行图片")
    @ApiModelProperty(value = "运行图片")
    private String runningImg;

    @Excel(name = "读取命令")
    @ApiModelProperty(value = "读取命令")
    private String readCommand;

    @Excel(name = "校验方式")
    @ApiModelProperty(value = "校验方式")
    private String checkMethod;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    @ApiModelProperty(value = "硬件属性")
    private List<BsHardwareProperty> bsHardwarePropertyList;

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
    public void setFactoryId(Long factoryId) {
        this.factoryId = factoryId;
    }

    public Long getFactoryId() {
        return factoryId;
    }
    public void setFactoryName(String factoryName) {
        this.factoryName = factoryName;
    }

    public String getFactoryName() {
        return factoryName;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
    public void setHardwareImg(String hardwareImg) {
        this.hardwareImg = hardwareImg;
    }

    public String getHardwareImg() {
        return hardwareImg;
    }
    public void setOnlineImg(String onlineImg) {
        this.onlineImg = onlineImg;
    }

    public String getOnlineImg() {
        return onlineImg;
    }
    public void setOfflineImg(String offlineImg) {
        this.offlineImg = offlineImg;
    }

    public String getOfflineImg() {
        return offlineImg;
    }
    public void setAlarmImg(String alarmImg) {
        this.alarmImg = alarmImg;
    }

    public String getAlarmImg() {
        return alarmImg;
    }
    public void setRunningImg(String runningImg) {
        this.runningImg = runningImg;
    }

    public String getRunningImg() {
        return runningImg;
    }
    public void setReadCommand(String readCommand) {
        this.readCommand = readCommand;
    }

    public String getReadCommand() {
        return readCommand;
    }
    public void setCheckMethod(String checkMethod) {
        this.checkMethod = checkMethod;
    }

    public String getCheckMethod() {
        return checkMethod;
    }
    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    public List<BsHardwareProperty> getBsHardwarePropertyList() {
        return bsHardwarePropertyList;
    }

    public void setBsHardwarePropertyList(List<BsHardwareProperty> bsHardwarePropertyList) {
        this.bsHardwarePropertyList = bsHardwarePropertyList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("code", getCode())
            .append("name", getName())
            .append("productId", getProductId())
            .append("productName", getProductName())
            .append("factoryId", getFactoryId())
            .append("factoryName", getFactoryName())
            .append("description", getDescription())
            .append("hardwareImg", getHardwareImg())
            .append("onlineImg", getOnlineImg())
            .append("offlineImg", getOfflineImg())
            .append("alarmImg", getAlarmImg())
            .append("runningImg", getRunningImg())
            .append("readCommand", getReadCommand())
            .append("checkMethod", getCheckMethod())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("bsHardwarePropertyList", getBsHardwarePropertyList())
            .toString();
    }
}
