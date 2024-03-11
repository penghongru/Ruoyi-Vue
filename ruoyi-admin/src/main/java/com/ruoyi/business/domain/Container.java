package com.ruoyi.business.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 集装箱对象 jiayuhua_container
 * 
 * @author hongru
 * @date 2024-03-12
 */
public class Container extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /** 集装箱ID */
    private Long containerId;

    /** 集装箱编号 */
    @Excel(name = "集装箱编号")
    private String containerNo;

    /** 商品id */
    @Excel(name = "商品id")
    private Long productId;

    /** 商品名称 */
    @Excel(name = "商品名称")
    private String productName;

    /** 商品数量 */
    @Excel(name = "商品数量")
    private Long productCount;

    /** 商品采购价 */
    @Excel(name = "商品采购价")
    private Long productPurchasePrice;

    /** 商品销售价 */
    @Excel(name = "商品销售价")
    private Long productSalesPrice;

    public void setContainerId(Long containerId) {
        this.containerId = containerId;
    }

    public Long getContainerId() {
        return containerId;
    }
    public void setContainerNo(String containerNo) {
        this.containerNo = containerNo;
    }

    public String getContainerNo() {
        return containerNo;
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
    public void setProductCount(Long productCount) {
        this.productCount = productCount;
    }

    public Long getProductCount() {
        return productCount;
    }
    public void setProductPurchasePrice(Long productPurchasePrice) {
        this.productPurchasePrice = productPurchasePrice;
    }

    public Long getProductPurchasePrice() {
        return productPurchasePrice;
    }
    public void setProductSalesPrice(Long productSalesPrice) {
        this.productSalesPrice = productSalesPrice;
    }

    public Long getProductSalesPrice() {
        return productSalesPrice;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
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
