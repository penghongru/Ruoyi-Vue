package com.ruoyi.stock.domain.wrapper;

import com.ruoyi.common.utils.bean.BeanUtils;
import io.swagger.annotations.ApiModel;
import com.ruoyi.stock.domain.MaterialList;

/**
 * 材料清单对象包装类 cy_material_list
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@ApiModel(value = "材料清单")
public class MaterialListWrapper extends MaterialList {
    public MaterialListWrapper() {
    }

    public MaterialListWrapper(MaterialList materialList) {
        if (materialList == null) {
            return;
        }
        BeanUtils.copyProperties(materialList, this);
    }
}
