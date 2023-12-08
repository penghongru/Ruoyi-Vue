package com.ruoyi.store.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 出库详情对象 jiayuhua_store_outbound_detail
 * 
 * @author hongru
 * @date 2023-12-08
 */
public class StoreOutboundDetail extends BaseEntity{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 出库单id */
    @Excel(name = "出库单id")
    private Long storeOutboundId;

    /** 入库单id */
    @Excel(name = "入库单id")
    private Long storeStorageId;

    /** 仓库id */
    @Excel(name = "仓库id")
    private Long storeUnitId;

    /** 出库日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "出库日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date outboundDate;

    /** 商品id */
    @Excel(name = "商品id")
    private Long productId;

    /** 商品数量 */
    @Excel(name = "商品数量")
    private String productCount;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setStoreOutboundId(Long storeOutboundId){
        this.storeOutboundId = storeOutboundId;
    }

    public Long getStoreOutboundId(){
        return storeOutboundId;
    }
    public void setStoreStorageId(Long storeStorageId){
        this.storeStorageId = storeStorageId;
    }

    public Long getStoreStorageId(){
        return storeStorageId;
    }
    public void setStoreUnitId(Long storeUnitId){
        this.storeUnitId = storeUnitId;
    }

    public Long getStoreUnitId(){
        return storeUnitId;
    }
    public void setOutboundDate(Date outboundDate){
        this.outboundDate = outboundDate;
    }

    public Date getOutboundDate(){
        return outboundDate;
    }
    public void setProductId(Long productId){
        this.productId = productId;
    }

    public Long getProductId(){
        return productId;
    }
    public void setProductCount(String productCount){
        this.productCount = productCount;
    }

    public String getProductCount(){
        return productCount;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("storeOutboundId", getStoreOutboundId())
            .append("storeStorageId", getStoreStorageId())
            .append("storeUnitId", getStoreUnitId())
            .append("outboundDate", getOutboundDate())
            .append("productId", getProductId())
            .append("productCount", getProductCount())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
