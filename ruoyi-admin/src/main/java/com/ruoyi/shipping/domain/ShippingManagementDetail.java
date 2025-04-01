package com.ruoyi.shipping.domain;

import java.math.BigDecimal;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 出货管理明细对象 cy_shipping_management_detail
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@ApiModel(value = "出货管理明细")
public class ShippingManagementDetail extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "主表ID")
    @ApiModelProperty(value = "主表ID")
    private Long managementId;

    @Excel(name = "出货单号")
    @ApiModelProperty(value = "出货单号")
    private String shippingOrderCode;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "接单时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "接单时间")
    private Date receiveTime;

    @Excel(name = "转单信息")
    @ApiModelProperty(value = "转单信息")
    private String transferInfo;

    @Excel(name = "暂停计时")
    @ApiModelProperty(value = "暂停计时")
    private Long pauseTimer;

    @Excel(name = "出货方式")
    @ApiModelProperty(value = "出货方式")
    private String shippingMethod;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "出货时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "出货时间")
    private Date shippingTime;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "完成时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "完成时间")
    private Date completeTime;

    @Excel(name = "是否确认完成")
    @ApiModelProperty(value = "是否确认完成")
    private Integer isConfirmed;

    @Excel(name = "重量")
    @ApiModelProperty(value = "重量")
    private BigDecimal weight;

    @Excel(name = "金额")
    @ApiModelProperty(value = "金额")
    private BigDecimal amount;

    @ApiModelProperty(value = "拓展元数据")
    private String metadata;

    @ApiModelProperty(value = "租户id")
    private String tenantId;

    @ApiModelProperty(value = "乐观锁版本号")
    private Long version;

    @ApiModelProperty(value = "删除标记")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setManagementId(Long managementId) {
        this.managementId = managementId;
    }

    public Long getManagementId() {
        return managementId;
    }

    public void setShippingOrderCode(String shippingOrderCode) {
        this.shippingOrderCode = shippingOrderCode;
    }

    public String getShippingOrderCode() {
        return shippingOrderCode;
    }

    public void setReceiveTime(Date receiveTime) {
        this.receiveTime = receiveTime;
    }

    public Date getReceiveTime() {
        return receiveTime;
    }

    public void setTransferInfo(String transferInfo) {
        this.transferInfo = transferInfo;
    }

    public String getTransferInfo() {
        return transferInfo;
    }

    public void setPauseTimer(Long pauseTimer) {
        this.pauseTimer = pauseTimer;
    }

    public Long getPauseTimer() {
        return pauseTimer;
    }

    public void setShippingMethod(String shippingMethod) {
        this.shippingMethod = shippingMethod;
    }

    public String getShippingMethod() {
        return shippingMethod;
    }

    public void setShippingTime(Date shippingTime) {
        this.shippingTime = shippingTime;
    }

    public Date getShippingTime() {
        return shippingTime;
    }

    public void setCompleteTime(Date completeTime) {
        this.completeTime = completeTime;
    }

    public Date getCompleteTime() {
        return completeTime;
    }

    public void setIsConfirmed(Integer isConfirmed) {
        this.isConfirmed = isConfirmed;
    }

    public Integer getIsConfirmed() {
        return isConfirmed;
    }

    public void setWeight(BigDecimal weight) {
        this.weight = weight;
    }

    public BigDecimal getWeight() {
        return weight;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setMetadata(String metadata) {
        this.metadata = metadata;
    }

    public String getMetadata() {
        return metadata;
    }

    public void setTenantId(String tenantId) {
        this.tenantId = tenantId;
    }

    public String getTenantId() {
        return tenantId;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    public Long getVersion() {
        return version;
    }

    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("managementId", getManagementId())
                .append("shippingOrderCode", getShippingOrderCode())
                .append("receiveTime", getReceiveTime())
                .append("transferInfo", getTransferInfo())
                .append("pauseTimer", getPauseTimer())
                .append("shippingMethod", getShippingMethod())
                .append("shippingTime", getShippingTime())
                .append("completeTime", getCompleteTime())
                .append("isConfirmed", getIsConfirmed())
                .append("weight", getWeight())
                .append("amount", getAmount())
                .append("remark", getRemark())
                .append("metadata", getMetadata())
                .append("tenantId", getTenantId())
                .append("version", getVersion())
                .append("delFlag", getDelFlag())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
