package com.ruoyi.production.domain.wrapper;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.utils.bean.BeanUtils;
import io.swagger.annotations.ApiModel;
import com.ruoyi.production.domain.ProductionRecord;

/**
 * 生产记录对象包装类 cy_production_record
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@ApiModel(value = "生产记录")
public class ProductionRecordWrapper extends ProductionRecord {
    public ProductionRecordWrapper() {
    }

    public ProductionRecordWrapper(ProductionRecord productionRecord) {
        if (productionRecord == null) {
            return;
        }
        BeanUtils.copyProperties(productionRecord, this);
    }
}
