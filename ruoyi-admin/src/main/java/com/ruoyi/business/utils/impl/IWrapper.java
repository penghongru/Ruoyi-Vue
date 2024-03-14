package com.ruoyi.business.utils.impl;

import com.ruoyi.common.utils.bean.BeanUtils;

public interface IWrapper<T> {

    default void copySource(T source) {
        BeanUtils.copyBeanProp(this, source);
    }

}
