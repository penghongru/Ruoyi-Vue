package com.ruoyi.stock.domain.wrapper;

import com.ruoyi.common.utils.bean.BeanUtils;
import io.swagger.annotations.ApiModel;
import com.ruoyi.stock.domain.InventoryStock;

/**
 * 现货库存对象包装类 cy_inventory_stock
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@ApiModel(value = "现货库存")
public class InventoryStockWrapper extends InventoryStock {
    public InventoryStockWrapper() {
    }

    public InventoryStockWrapper(InventoryStock inventoryStock) {
        if (inventoryStock == null) {
            return;
        }
        BeanUtils.copyProperties(inventoryStock, this);
    }
}
