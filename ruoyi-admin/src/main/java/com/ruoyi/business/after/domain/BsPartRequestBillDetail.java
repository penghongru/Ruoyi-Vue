package com.ruoyi.business.after.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 配件申请单明细对象 bs_part_request_bill_detail
 * 
 * @author ruoyi
 * @date 2025-01-15
 */
@ApiModel(value = "配件申请单明细")
public class BsPartRequestBillDetail extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "主键ID")
    private Long id;

    @Excel(name = "配件申请单ID")
    @ApiModelProperty(value = "配件申请单ID")
    private Long partRequestBillId;

    @Excel(name = "配件编码")
    @ApiModelProperty(value = "配件编码")
    private String partCode;

    @Excel(name = "配件名称")
    @ApiModelProperty(value = "配件名称")
    private String partName;

    @Excel(name = "配件型号")
    @ApiModelProperty(value = "配件型号")
    private String partModel;

    @Excel(name = "配件品牌")
    @ApiModelProperty(value = "配件品牌")
    private String partBrand;

    @Excel(name = "申请数量")
    @ApiModelProperty(value = "申请数量")
    private Integer quantity;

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

    public void setPartRequestBillId(Long partRequestBillId) {
        this.partRequestBillId = partRequestBillId;
    }

    public Long getPartRequestBillId() {
        return partRequestBillId;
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

    public void setPartModel(String partModel) {
        this.partModel = partModel;
    }

    public String getPartModel() {
        return partModel;
    }

    public void setPartBrand(String partBrand) {
        this.partBrand = partBrand;
    }

    public String getPartBrand() {
        return partBrand;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Integer getQuantity() {
        return quantity;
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
            .append("partRequestBillId", getPartRequestBillId())
            .append("partCode", getPartCode())
            .append("partName", getPartName())
            .append("partModel", getPartModel())
            .append("partBrand", getPartBrand())
            .append("quantity", getQuantity())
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
