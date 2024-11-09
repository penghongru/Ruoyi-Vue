package com.ruoyi.business.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.order.domain.Order;
import io.swagger.annotations.ApiModelProperty;

public class OrderStatisticsRes extends Order {


    @Excel(name = "storeSku")
    @ApiModelProperty(value = "storeSku")
    private String storeSku;

    @Excel(name = "商品编号")
    @ApiModelProperty(value = "商品编号")
    private String productNo;

    @Excel(name = "正规JAN")
    @ApiModelProperty(value = "正规JAN")
    private String jan;

    @Excel(name = "数量")
    private Integer count;
    @Excel(name = "冲销数量")
    private Integer writeOffCount;
    @Excel(name = "待出库数量")
    private Integer preOutCount;


    public String getStoreSku() {
        return storeSku;
    }

    public void setStoreSku(String storeSku) {
        this.storeSku = storeSku;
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

    public Integer getWriteOffCount() {
        return writeOffCount;
    }

    public void setWriteOffCount(Integer writeOffCount) {
        this.writeOffCount = writeOffCount;
    }

    public Integer getPreOutCount() {
        return preOutCount;
    }

    public void setPreOutCount(Integer preOutCount) {
        this.preOutCount = preOutCount;
    }
}
