package com.ruoyi.common.utils;

@FunctionalInterface
public interface InsertFunction<T> {
    public int apply(T t);
}
