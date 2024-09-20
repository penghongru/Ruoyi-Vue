package com.ruoyi.business.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.doc.domain.Product;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel("商品库存")
public class StockSumExport {

    public StockSumExport(StockSum stockSum) {
        if (stockSum == null) {
            return;
        }
        BeanUtils.copyProperties(stockSum, this);
    }

    @Excel(name = "图片")
    private String img;

    @Excel(name = "产品编号")
    private String productNo;

    @Excel(name = "sku")
    private String sku;

    @Excel(name = "店铺SKU")
    private String storeSku;

    @Excel(name = "jan")
    private String jan;

    @Excel(name = "单价")
    private Double unitPrice;

    @Excel(name = "库存数量")
    private Integer stock;

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public String getProductNo() {
        return productNo;
    }

    public void setProductNo(String productNo) {
        this.productNo = productNo;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getStoreSku() {
        return storeSku;
    }

    public void setStoreSku(String storeSku) {
        this.storeSku = storeSku;
    }

    public String getJan() {
        return jan;
    }

    public void setJan(String jan) {
        this.jan = jan;
    }

    public Double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(Double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }
}
