package com.ruoyi.business.domain;

import com.ruoyi.common.utils.bean.BeanUtils;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel("入库记录包装类")
public class WarehouseRecordWrapper extends WarehouseRecord {

    public WarehouseRecordWrapper(WarehouseRecord warehouseRecord) {
        BeanUtils.copyProperties(warehouseRecord, this);
    }

    @ApiModelProperty("是否已出库")
    private boolean outbound;

    public boolean isOutbound() {
        return outbound;
    }

    public void setOutbound(boolean outbound) {
        this.outbound = outbound;
    }
}
