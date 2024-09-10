package com.ruoyi.business.order.domain.dict;

public interface OrderType {
    /**
     * 现货订单
     */
    String SPOT_GOODS = "spot_goods";
    /**
     * 定制订单
     */
    String CUSTOMIZED_GOODS = "customized_goods";
    /**
     * 其他定制订单
     */
    String EXTRA_CUSTOMIZED_GOODS = "extra_customized_goods";

}
