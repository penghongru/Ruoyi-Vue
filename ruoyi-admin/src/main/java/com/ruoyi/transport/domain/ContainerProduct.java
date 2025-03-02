package com.ruoyi.transport.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 集装箱商品对象 jyh_container_product
 * 
 * @author hongru
 * @date 2025-03-02
 */
@ApiModel(value = "集装箱商品")
public class ContainerProduct extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "集装箱商品编号")
    private Long id;

    @Excel(name = "集装箱编号")
    @ApiModelProperty(value = "集装箱编号")
    private Long containerId;

    @Excel(name = "商品编号")
    @ApiModelProperty(value = "商品编号")
    private Long productId;

    @Excel(name = "商品名称")
    @ApiModelProperty(value = "商品名称")
    private String productName;

    @Excel(name = "商品数量")
    @ApiModelProperty(value = "商品数量")
    private Double count;

    @Excel(name = "单位")
    @ApiModelProperty(value = "单位")
    private String unit;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setContainerId(Long containerId) {
        this.containerId = containerId;
    }

    public Long getContainerId() {
        return containerId;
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
    public void setCount(Double count) {
        this.count = count;
    }

    public Double getCount() {
        return count;
    }
    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getUnit() {
        return unit;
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
            .append("containerId", getContainerId())
            .append("productId", getProductId())
            .append("productName", getProductName())
            .append("count", getCount())
            .append("unit", getUnit())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
