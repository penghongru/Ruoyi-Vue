package com.ruoyi.production.domain.wrapper;

import java.math.BigDecimal;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.utils.bean.BeanUtils;
import io.swagger.annotations.ApiModel;
import com.ruoyi.production.domain.ProductionProcess;

/**
 * 生产工序对象包装类 cy_production_process
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@ApiModel(value = "生产工序")
public class ProductionProcessWrapper extends ProductionProcess {
    public ProductionProcessWrapper() {
    }

    public ProductionProcessWrapper(ProductionProcess productionProcess) {
        if (productionProcess == null) {
            return;
        }
        BeanUtils.copyProperties(productionProcess, this);
    }
}
