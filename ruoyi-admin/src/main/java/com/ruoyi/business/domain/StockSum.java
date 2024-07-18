package com.ruoyi.business.domain;

import com.ruoyi.doc.domain.Product;
import io.swagger.annotations.ApiModel;

@ApiModel("商品库存")
public class StockSum extends Product {
    private Integer stock;

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }
}
