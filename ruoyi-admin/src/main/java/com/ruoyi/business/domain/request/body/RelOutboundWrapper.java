package com.ruoyi.business.domain.request.body;

import com.ruoyi.business.domain.OutboundOrder;
import com.ruoyi.business.utils.impl.IWrapper;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel("入库单关联的出库单模型")
public class RelOutboundWrapper extends OutboundOrder implements IWrapper<OutboundOrder> {

    @ApiModelProperty("出库产品数量")
    private Double productCount;

    public Double getProductCount() {
        return productCount;
    }

    public void setProductCount(Double productCount) {
        this.productCount = productCount;
    }
}
