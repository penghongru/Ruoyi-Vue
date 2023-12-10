package com.ruoyi.transport.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 运输面板对象 jiayuhua_transport_panel
 * 
 * @author hongru
 * @date 2023-12-10
 */
public class TransportPanel extends BaseEntity{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 采购单id */
    @Excel(name = "采购单id")
    private Long purchaseOrderId;

    /** 销售单id */
    @Excel(name = "销售单id")
    private Long salesOrderId;

    /** 起点仓库id */
    @Excel(name = "起点仓库id")
    private Long outsetId;

    /** 目的地类型 */
    @Excel(name = "目的地类型")
    private String destinationType;

    /** 目的地id */
    @Excel(name = "目的地id")
    private Long destinationId;

    /** 商品 */
    @Excel(name = "商品")
    private Long productId;

    /** 商品数量 */
    @Excel(name = "商品数量")
    private Long productCount;

    /** 运输状态 */
    @Excel(name = "运输状态")
    private String transportStatus;

    /** 当前归属 */
    @Excel(name = "当前归属")
    private String belong;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setPurchaseOrderId(Long purchaseOrderId){
        this.purchaseOrderId = purchaseOrderId;
    }

    public Long getPurchaseOrderId(){
        return purchaseOrderId;
    }
    public void setSalesOrderId(Long salesOrderId){
        this.salesOrderId = salesOrderId;
    }

    public Long getSalesOrderId(){
        return salesOrderId;
    }
    public void setOutsetId(Long outsetId){
        this.outsetId = outsetId;
    }

    public Long getOutsetId(){
        return outsetId;
    }
    public void setDestinationType(String destinationType){
        this.destinationType = destinationType;
    }

    public String getDestinationType(){
        return destinationType;
    }
    public void setDestinationId(Long destinationId){
        this.destinationId = destinationId;
    }

    public Long getDestinationId(){
        return destinationId;
    }
    public void setProductId(Long productId){
        this.productId = productId;
    }

    public Long getProductId(){
        return productId;
    }
    public void setProductCount(Long productCount){
        this.productCount = productCount;
    }

    public Long getProductCount(){
        return productCount;
    }
    public void setTransportStatus(String transportStatus){
        this.transportStatus = transportStatus;
    }

    public String getTransportStatus(){
        return transportStatus;
    }
    public void setBelong(String belong){
        this.belong = belong;
    }

    public String getBelong(){
        return belong;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("purchaseOrderId", getPurchaseOrderId())
            .append("salesOrderId", getSalesOrderId())
            .append("outsetId", getOutsetId())
            .append("destinationType", getDestinationType())
            .append("destinationId", getDestinationId())
            .append("productId", getProductId())
            .append("productCount", getProductCount())
            .append("transportStatus", getTransportStatus())
            .append("belong", getBelong())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
