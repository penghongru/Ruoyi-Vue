package com.ruoyi.business.basic.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * FQC不良记录子表对象 bs_fqc_record_item
 *
 * @author ruoyi
 * @date 2025-09-30
 */
@ApiModel(value = "FQC不良记录子表")
public class BsFqcRecordItem extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /** 编号 */
    @ApiModelProperty(value = "编号")
    private Long id;

    /** FQC记录主表ID */
    @ApiModelProperty(value = "FQC记录主表ID")
    private Long fqcRecordId;

    /** 产成品ID */
    @ApiModelProperty(value = "产成品ID")
    private Long finishedProductId;

    /** 产成品编号 */
    @Excel(name = "产成品编号")
    @ApiModelProperty(value = "产成品编号")
    private String finishedProductCode;

    /** 产成品名称 */
    @Excel(name = "产成品名称")
    @ApiModelProperty(value = "产成品名称")
    private String finishedProductName;

    /** 规格 */
    @Excel(name = "规格")
    @ApiModelProperty(value = "规格")
    private String spec;

    /** 不良原因 */
    @Excel(name = "不良原因")
    @ApiModelProperty(value = "不良原因")
    private String defectReason;

    /** 不良数量 */
    @Excel(name = "不良数量")
    @ApiModelProperty(value = "不良数量")
    private BigDecimal quantity;

    /** 总数量 */
    @Excel(name = "总数量")
    @ApiModelProperty(value = "总数量")
    private BigDecimal totalValue;

    /** 删除标志（0代表存在 2代表删除） */
    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setFqcRecordId(Long fqcRecordId) {
        this.fqcRecordId = fqcRecordId;
    }

    public Long getFqcRecordId() {
        return fqcRecordId;
    }

    public void setFinishedProductId(Long finishedProductId) {
        this.finishedProductId = finishedProductId;
    }

    public Long getFinishedProductId() {
        return finishedProductId;
    }

    public void setFinishedProductCode(String finishedProductCode) {
        this.finishedProductCode = finishedProductCode;
    }

    public String getFinishedProductCode() {
        return finishedProductCode;
    }

    public void setFinishedProductName(String finishedProductName) {
        this.finishedProductName = finishedProductName;
    }

    public String getFinishedProductName() {
        return finishedProductName;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    public String getSpec() {
        return spec;
    }

    public void setDefectReason(String defectReason) {
        this.defectReason = defectReason;
    }

    public String getDefectReason() {
        return defectReason;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setTotalValue(BigDecimal totalValue) {
        this.totalValue = totalValue;
    }

    public BigDecimal getTotalValue() {
        return totalValue;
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
            .append("fqcRecordId", getFqcRecordId())
            .append("finishedProductId", getFinishedProductId())
            .append("finishedProductCode", getFinishedProductCode())
            .append("finishedProductName", getFinishedProductName())
            .append("spec", getSpec())
            .append("defectReason", getDefectReason())
            .append("quantity", getQuantity())
            .append("totalValue", getTotalValue())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}

