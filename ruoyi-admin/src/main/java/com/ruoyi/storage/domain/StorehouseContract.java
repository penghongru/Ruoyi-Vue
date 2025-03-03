package com.ruoyi.storage.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 仓库协议对象 jyh_storehouse_contract
 *
 * @author hongru
 * @date 2025-03-04
 */
@ApiModel(value = "仓库协议")
public class StorehouseContract extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "仓库编号")
    @ApiModelProperty(value = "仓库编号")
    private Long storehouseId;

    @Excel(name = "仓库名称")
    @ApiModelProperty(value = "仓库名称")
    private String storehouseName;

    @Excel(name = "协议编码")
    @ApiModelProperty(value = "协议编码")
    private String code;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "协议有效期开始时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "协议有效期开始时间")
    private Date startTime;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "协议有效期结束时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "协议有效期结束时间")
    private Date endTime;

    @Excel(name = "协议是否过期")
    @ApiModelProperty(value = "协议是否过期")
    private String available;

    @Excel(name = "合作形式")
    @ApiModelProperty(value = "合作形式")
    private String contractType;

    @Excel(name = "容量")
    @ApiModelProperty(value = "容量")
    private String capacity;

    @Excel(name = "附件")
    @ApiModelProperty(value = "附件")
    private String appendix;

    @Excel(name = "位置")
    @ApiModelProperty(value = "位置")
    private String location;

    @Excel(name = "是否包到港")
    @ApiModelProperty(value = "是否包到港")
    private String isArrivePort;

    @Excel(name = "收费标准")
    @ApiModelProperty(value = "收费标准")
    private String feeInfo;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setStorehouseId(Long storehouseId) {
        this.storehouseId = storehouseId;
    }

    public Long getStorehouseId() {
        return storehouseId;
    }
    public void setStorehouseName(String storehouseName) {
        this.storehouseName = storehouseName;
    }

    public String getStorehouseName() {
        return storehouseName;
    }
    public void setCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public Date getStartTime() {
        return startTime;
    }
    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }

    public Date getEndTime() {
        return endTime;
    }
    public void setAvailable(String available) {
        this.available = available;
    }

    public String getAvailable() {
        return available;
    }
    public void setContractType(String contractType) {
        this.contractType = contractType;
    }

    public String getContractType() {
        return contractType;
    }
    public void setCapacity(String capacity) {
        this.capacity = capacity;
    }

    public String getCapacity() {
        return capacity;
    }
    public void setAppendix(String appendix) {
        this.appendix = appendix;
    }

    public String getAppendix() {
        return appendix;
    }
    public void setLocation(String location) {
        this.location = location;
    }

    public String getLocation() {
        return location;
    }
    public void setIsArrivePort(String isArrivePort) {
        this.isArrivePort = isArrivePort;
    }

    public String getIsArrivePort() {
        return isArrivePort;
    }
    public void setFeeInfo(String feeInfo) {
        this.feeInfo = feeInfo;
    }

    public String getFeeInfo() {
        return feeInfo;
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
                .append("storehouseId", getStorehouseId())
                .append("storehouseName", getStorehouseName())
                .append("code", getCode())
                .append("startTime", getStartTime())
                .append("endTime", getEndTime())
                .append("available", getAvailable())
                .append("contractType", getContractType())
                .append("capacity", getCapacity())
                .append("appendix", getAppendix())
                .append("location", getLocation())
                .append("isArrivePort", getIsArrivePort())
                .append("feeInfo", getFeeInfo())
                .append("remark", getRemark())
                .append("delFlag", getDelFlag())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
