package com.ruoyi.business.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 集装箱对象 jiayuhua_container
 *
 * @author hongru
 * @date 2024-04-25
 */
@ApiModel(value = "集装箱")
public class Container extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "目的港口id")
    private Long targetId;

    @ApiModelProperty(value = "目的港口名称")
    private String targetName;

    @ApiModelProperty(value = "集装箱ID")
    private Long containerId;

    @Excel(name = "集装箱编号")
    @ApiModelProperty(value = "集装箱编号")
    private String containerNo;

    @Excel(name = "集装箱状态: 0-待装箱;1-运输;2-异常;3-废弃;4-结束")
    @ApiModelProperty(value = "集装箱状态: 0-待装箱;1-运输;2-异常;3-废弃;4-结束")
    private String containerType;

    @Excel(name = "封号")
    @ApiModelProperty(value = "封号")
    private String sealNumber;

    @Excel(name = "监装人")
    @ApiModelProperty(value = "监装人")
    private String packingSupervisor;

    @Excel(name = "监装人ID")
    @ApiModelProperty(value = "监装人ID")
    private Long packingSupervisorId;

    @Excel(name = "装箱地点")
    @ApiModelProperty(value = "装箱地点")
    private String loadingSpot;

    @Excel(name = "装箱地点ID")
    @ApiModelProperty(value = "装箱地点ID")
    private Long loadingSpotId;

    @Excel(name = "商品id")
    @ApiModelProperty(value = "商品id")
    private Long productId;

    @Excel(name = "商品名称")
    @ApiModelProperty(value = "商品名称")
    private String productName;

    @Excel(name = "商品数量")
    @ApiModelProperty(value = "商品数量")
    private Double productCount;

    @Excel(name = "商品采购价")
    @ApiModelProperty(value = "商品采购价")
    private Long productPurchasePrice;

    @Excel(name = "商品销售价")
    @ApiModelProperty(value = "商品销售价")
    private Long productSalesPrice;

    @Excel(name = "费用信息")
    @ApiModelProperty(value = "费用信息")
    private String feeInfo;

    public Long getTargetId() {
        return targetId;
    }

    public void setTargetId(Long targetId) {
        this.targetId = targetId;
    }

    public String getTargetName() {
        return targetName;
    }

    public void setTargetName(String targetName) {
        this.targetName = targetName;
    }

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
    public void setContainerType(String containerType) {
        this.containerType = containerType;
    }

    public String getContainerType() {
        return containerType;
    }
    public void setSealNumber(String sealNumber) {
        this.sealNumber = sealNumber;
    }

    public String getSealNumber() {
        return sealNumber;
    }
    public void setPackingSupervisor(String packingSupervisor) {
        this.packingSupervisor = packingSupervisor;
    }

    public String getPackingSupervisor() {
        return packingSupervisor;
    }
    public void setPackingSupervisorId(Long packingSupervisorId) {
        this.packingSupervisorId = packingSupervisorId;
    }

    public Long getPackingSupervisorId() {
        return packingSupervisorId;
    }
    public void setLoadingSpot(String loadingSpot) {
        this.loadingSpot = loadingSpot;
    }

    public String getLoadingSpot() {
        return loadingSpot;
    }
    public void setLoadingSpotId(Long loadingSpotId) {
        this.loadingSpotId = loadingSpotId;
    }

    public Long getLoadingSpotId() {
        return loadingSpotId;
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
    public void setProductCount(Double productCount) {
        this.productCount = productCount;
    }

    public Double getProductCount() {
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
    public void setFeeInfo(String feeInfo) {
        this.feeInfo = feeInfo;
    }

    public String getFeeInfo() {
        return feeInfo;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("containerId", getContainerId())
                .append("containerNo", getContainerNo())
                .append("containerType", getContainerType())
                .append("sealNumber", getSealNumber())
                .append("packingSupervisor", getPackingSupervisor())
                .append("packingSupervisorId", getPackingSupervisorId())
                .append("loadingSpot", getLoadingSpot())
                .append("loadingSpotId", getLoadingSpotId())
                .append("productId", getProductId())
                .append("productName", getProductName())
                .append("productCount", getProductCount())
                .append("productPurchasePrice", getProductPurchasePrice())
                .append("productSalesPrice", getProductSalesPrice())
                .append("feeInfo", getFeeInfo())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
