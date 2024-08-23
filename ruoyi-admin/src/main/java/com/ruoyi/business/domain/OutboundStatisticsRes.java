package com.ruoyi.business.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.storage.domain.Outbound;
import com.ruoyi.storage.domain.Storage;
import io.swagger.annotations.ApiModelProperty;

public class OutboundStatisticsRes extends Outbound {


    @Excel(name = "sku")
    @ApiModelProperty(value = "sku")
    private String sku;
    @Excel(name = "店铺sku")
    @ApiModelProperty(value = "店铺sku")
    private String storeSku;
    @Excel(name = "商品编号")
    @ApiModelProperty(value = "商品编号")
    private String productNo;
    @Excel(name = "正规JAN")
    @ApiModelProperty(value = "正规JAN")
    private String jan;
    @Excel(name = "数量")
    private Integer count;

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getProductNo() {
        return productNo;
    }

    public void setProductNo(String productNo) {
        this.productNo = productNo;
    }

    public String getJan() {
        return jan;
    }

    public void setJan(String jan) {
        this.jan = jan;
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public String getStoreSku() {
        return storeSku;
    }

    public void setStoreSku(String storeSku) {
        this.storeSku = storeSku;
    }
}
