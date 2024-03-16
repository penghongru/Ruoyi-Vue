package com.ruoyi.business.domain.request.body;

import com.ruoyi.business.domain.StorageOrder;
import com.ruoyi.business.utils.impl.IWrapper;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel("出库单关联的入库单模型")
public class RelStorageWrapper extends StorageOrder implements IWrapper<StorageOrder> {

    @ApiModelProperty("出库产品数量")
    private Double productCount;

    public Double getProductCount() {
        return productCount;
    }

    public void setProductCount(Double productCount) {
        this.productCount = productCount;
    }
}
