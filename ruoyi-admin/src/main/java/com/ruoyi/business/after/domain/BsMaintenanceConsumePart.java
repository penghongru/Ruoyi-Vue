package com.ruoyi.business.after.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 维保耗材配件明细对象 bs_maintenance_consume_part
 * 
 * @author hongru
 * @date 2025-11-10
 */
@ApiModel(value = "维保耗材配件明细")
public class BsMaintenanceConsumePart extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "维保耗材主表ID")
    @ApiModelProperty(value = "维保耗材主表ID")
    private Long maintenanceConsumeId;

    @Excel(name = "配件编号")
    @ApiModelProperty(value = "配件编号")
    private String partCode;

    @Excel(name = "配件名称")
    @ApiModelProperty(value = "配件名称")
    private String partName;

    @Excel(name = "配件数量")
    @ApiModelProperty(value = "配件数量")
    private Integer partNum;

    @Excel(name = "单价")
    @ApiModelProperty(value = "单价")
    private BigDecimal unitPrice;

    @Excel(name = "总价")
    @ApiModelProperty(value = "总价")
    private BigDecimal totalPrice;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setMaintenanceConsumeId(Long maintenanceConsumeId) {
        this.maintenanceConsumeId = maintenanceConsumeId;
    }

    public Long getMaintenanceConsumeId() {
        return maintenanceConsumeId;
    }

    public void setPartCode(String partCode) {
        this.partCode = partCode;
    }

    public String getPartCode() {
        return partCode;
    }

    public void setPartName(String partName) {
        this.partName = partName;
    }

    public String getPartName() {
        return partName;
    }

    public void setPartNum(Integer partNum) {
        this.partNum = partNum;
    }

    public Integer getPartNum() {
        return partNum;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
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
            .append("maintenanceConsumeId", getMaintenanceConsumeId())
            .append("partCode", getPartCode())
            .append("partName", getPartName())
            .append("partNum", getPartNum())
            .append("unitPrice", getUnitPrice())
            .append("totalPrice", getTotalPrice())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}

