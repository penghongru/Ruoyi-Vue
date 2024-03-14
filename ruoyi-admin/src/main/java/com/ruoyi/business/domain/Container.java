package com.ruoyi.business.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 集装箱对象 jiayuhua_container
 *
 * @author hongru
 * @date 2024-03-14
 */
@ApiModel(value = "集装箱")
public class Container extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "集装箱ID")
    private Long containerId;

    @Excel(name = "集装箱编号")
    @ApiModelProperty(value = "集装箱编号")
    private String containerNo;

    @Excel(name = "商品id")
    @ApiModelProperty(value = "商品id")
    private Long productId;

    @Excel(name = "商品名称")
    @ApiModelProperty(value = "商品名称")
    private String productName;

    @Excel(name = "商品数量")
    @ApiModelProperty(value = "商品数量")
    private Long productCount;

    @Excel(name = "商品采购价")
    @ApiModelProperty(value = "商品采购价")
    private Long productPurchasePrice;

    @Excel(name = "商品销售价")
    @ApiModelProperty(value = "商品销售价")
    private Long productSalesPrice;

    public Long getContainerId() {
        return containerId;
    }

    public void setContainerId(Long containerId) {
        this.containerId = containerId;
    }

    public String getContainerNo() {
        return containerNo;
    }

    public void setContainerNo(String containerNo) {
        this.containerNo = containerNo;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Long getProductCount() {
        return productCount;
    }

    public void setProductCount(Long productCount) {
        this.productCount = productCount;
    }

    public Long getProductPurchasePrice() {
        return productPurchasePrice;
    }

    public void setProductPurchasePrice(Long productPurchasePrice) {
        this.productPurchasePrice = productPurchasePrice;
    }

    public Long getProductSalesPrice() {
        return productSalesPrice;
    }

    public void setProductSalesPrice(Long productSalesPrice) {
        this.productSalesPrice = productSalesPrice;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("containerId", getContainerId())
                .append("containerNo", getContainerNo())
                .append("productId", getProductId())
                .append("productName", getProductName())
                .append("productCount", getProductCount())
                .append("productPurchasePrice", getProductPurchasePrice())
                .append("productSalesPrice", getProductSalesPrice())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
