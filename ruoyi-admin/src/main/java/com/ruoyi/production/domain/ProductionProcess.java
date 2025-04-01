package com.ruoyi.production.domain;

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
 * 生产工序对象 cy_production_process
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@ApiModel(value = "生产工序")
public class ProductionProcess extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "工序单号")
    @ApiModelProperty(value = "工序单号")
    private String code;

    @Excel(name = "状态")
    @ApiModelProperty(value = "状态")
    private String status;

    @Excel(name = "工序类型")
    @ApiModelProperty(value = "工序类型")
    private String processType;

    @Excel(name = "生产单号")
    @ApiModelProperty(value = "生产单号")
    private String productionOrderNo;

    @Excel(name = "生产工单工序编号")
    @ApiModelProperty(value = "生产工单工序编号")
    private String processSerial;

    @Excel(name = "产品名称")
    @ApiModelProperty(value = "产品名称")
    private String productName;

    @Excel(name = "产品参数")
    @ApiModelProperty(value = "产品参数")
    private String productParams;

    @Excel(name = "产品总量")
    @ApiModelProperty(value = "产品总量")
    private Long totalQuantity;

    @Excel(name = "生产中数量")
    @ApiModelProperty(value = "生产中数量")
    private Long producingQuantity;

    @Excel(name = "完成数量")
    @ApiModelProperty(value = "完成数量")
    private Long completedQuantity;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "开始日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "开始日期")
    private Date startDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "完成日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "完成日期")
    private Date endDate;

    @Excel(name = "接单人")
    @ApiModelProperty(value = "接单人")
    private String receiver;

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

    @Excel(name = "是否完成确认")
    @ApiModelProperty(value = "是否完成确认")
    private String isConfirmed;

    @Excel(name = "面积")
    @ApiModelProperty(value = "面积")
    private BigDecimal area;

    @Excel(name = "单价")
    @ApiModelProperty(value = "单价")
    private BigDecimal unitPrice;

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

    public void setCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setProcessType(String processType) {
        this.processType = processType;
    }

    public String getProcessType() {
        return processType;
    }

    public void setProductionOrderNo(String productionOrderNo) {
        this.productionOrderNo = productionOrderNo;
    }

    public String getProductionOrderNo() {
        return productionOrderNo;
    }

    public void setProcessSerial(String processSerial) {
        this.processSerial = processSerial;
    }

    public String getProcessSerial() {
        return processSerial;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductParams(String productParams) {
        this.productParams = productParams;
    }

    public String getProductParams() {
        return productParams;
    }

    public void setTotalQuantity(Long totalQuantity) {
        this.totalQuantity = totalQuantity;
    }

    public Long getTotalQuantity() {
        return totalQuantity;
    }

    public void setProducingQuantity(Long producingQuantity) {
        this.producingQuantity = producingQuantity;
    }

    public Long getProducingQuantity() {
        return producingQuantity;
    }

    public void setCompletedQuantity(Long completedQuantity) {
        this.completedQuantity = completedQuantity;
    }

    public Long getCompletedQuantity() {
        return completedQuantity;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }

    public String getReceiver() {
        return receiver;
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

    public void setIsConfirmed(String isConfirmed) {
        this.isConfirmed = isConfirmed;
    }

    public String getIsConfirmed() {
        return isConfirmed;
    }

    public void setArea(BigDecimal area) {
        this.area = area;
    }

    public BigDecimal getArea() {
        return area;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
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
                .append("code", getCode())
                .append("status", getStatus())
                .append("processType", getProcessType())
                .append("productionOrderNo", getProductionOrderNo())
                .append("processSerial", getProcessSerial())
                .append("productName", getProductName())
                .append("productParams", getProductParams())
                .append("totalQuantity", getTotalQuantity())
                .append("producingQuantity", getProducingQuantity())
                .append("completedQuantity", getCompletedQuantity())
                .append("startDate", getStartDate())
                .append("endDate", getEndDate())
                .append("receiver", getReceiver())
                .append("receiveTime", getReceiveTime())
                .append("transferInfo", getTransferInfo())
                .append("pauseTimer", getPauseTimer())
                .append("isConfirmed", getIsConfirmed())
                .append("area", getArea())
                .append("unitPrice", getUnitPrice())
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
