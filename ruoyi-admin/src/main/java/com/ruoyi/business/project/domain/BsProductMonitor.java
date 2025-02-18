package com.ruoyi.business.project.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 生产管理对象 bs_product_monitor
 * 
 * @author hongru
 * @date 2025-02-18
 */
@ApiModel(value = "生产管理")
public class BsProductMonitor extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "客户编号")
    @ApiModelProperty(value = "客户编号")
    private Long customerId;

    @Excel(name = "客户名称")
    @ApiModelProperty(value = "客户名称")
    private String customerName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "生产日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "生产日期")
    private Date productionDate;

    @Excel(name = "产品编号")
    @ApiModelProperty(value = "产品编号")
    private Long productId;

    @Excel(name = "产品名称")
    @ApiModelProperty(value = "产品名称")
    private String productName;

    @Excel(name = "产品单位")
    @ApiModelProperty(value = "产品单位")
    private String productUnit;

    @Excel(name = "合格数量")
    @ApiModelProperty(value = "合格数量")
    private Long qualifiedCount;

    @Excel(name = "不合格数量")
    @ApiModelProperty(value = "不合格数量")
    private Long unqualifiedCount;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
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
    public void setProductionDate(Date productionDate) {
        this.productionDate = productionDate;
    }

    public Date getProductionDate() {
        return productionDate;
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
    public void setProductUnit(String productUnit) {
        this.productUnit = productUnit;
    }

    public String getProductUnit() {
        return productUnit;
    }
    public void setQualifiedCount(Long qualifiedCount) {
        this.qualifiedCount = qualifiedCount;
    }

    public Long getQualifiedCount() {
        return qualifiedCount;
    }
    public void setUnqualifiedCount(Long unqualifiedCount) {
        this.unqualifiedCount = unqualifiedCount;
    }

    public Long getUnqualifiedCount() {
        return unqualifiedCount;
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
            .append("customerId", getCustomerId())
            .append("customerName", getCustomerName())
            .append("productionDate", getProductionDate())
            .append("productId", getProductId())
            .append("productName", getProductName())
            .append("productUnit", getProductUnit())
            .append("qualifiedCount", getQualifiedCount())
            .append("unqualifiedCount", getUnqualifiedCount())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
