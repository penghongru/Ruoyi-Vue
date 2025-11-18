package com.subei.subei_ui.IotUI.Entity;


import com.subei.subei_ui.IotUI.Enum.EnumHexType;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;


/**
 * 定义注解类,用于注解某个类或方法
 *
 * @author Administrator
 */
@Target(ElementType.FIELD)//表示用于标识方法
@Retention(RetentionPolicy.RUNTIME)//表示运行时保留
public @interface EntityFieldHex {

    /**
     * 字段编号
     *
     * @return
     */
    String code() default "";

    /**
     * 字段数值
     *
     * @return
     */
    String value() default "";

    /**
     * 字段分类
     *
     * @return
     */
    EnumHexType type() default EnumHexType.Str;

    /**
     * 数据开始
     *
     * @return
     */
    int hexStart() default 0;

    /**
     * 数据长度
     *
     * @return
     */
    int hexLength() default 0;

    /**
     * 是否小端
     *
     * @return
     */
    boolean hexIsLb() default false;

    /**
     * 数据缩放
     *
     * @return
     */
    double hexValueRate() default 1;

    /**
     * 数据加减
     *
     * @return
     */
    double hexValueRateAdd() default 0;

    /**
     * 数据加减
     *
     * @return
     */
    int hexValueDigit() default 2;

}