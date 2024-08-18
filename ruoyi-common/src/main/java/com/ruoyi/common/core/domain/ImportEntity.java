package com.ruoyi.common.core.domain;

import com.ruoyi.common.utils.bean.BeanUtils;

public abstract class ImportEntity<T> extends BaseEntity {

    public T copy2Original() {
        T origin = getOrigin();
        BeanUtils.copyProperties(this, origin);
        return origin;
    }

    public abstract T getOrigin();


}
