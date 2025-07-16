package com.subei.subei_ui.IotUI.Entity;

import com.subei.subei_ui.IotUI.UtilsSwitch.Enum.EnumHexType;
import com.subei.subei_ui.IotUI.UtilsSwitch.Enum.EnumSwitchFlag;
import com.subei.subei_ui.IotUI.UtilsSwitch.Enum.EnumSwitchType;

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
public @interface EntityField {


    /**
     * 字段分组
     *
     * @return
     */
    String group() default "";

    /**
     * 字段编号
     *
     * @return
     */
    String code() default "";

    /**
     * 字段名称
     *
     * @return
     */
    String name() default "";

    /**
     * 字段数值
     *
     * @return
     */
    String value() default "";

    /**
     * 字段单位
     *
     * @return
     */
    String unit() default "";

    /**
     * 字段描述
     *
     * @return
     */
    String intro() default "";

    /**
     * 字段名称
     *
     * @return
     */
    int order() default 0;

    /**
     * 字段分类
     *
     * @return
     */
    String type() default "string";

    /**
     * 字段单位
     *
     * @return
     */
    boolean isShow() default true;

    /**
     * 开关编号
     *
     * @return
     */
    int switchNo() default 0;

    /**
     * 开关标识
     *
     * @return
     */
    EnumSwitchFlag switchFlag() default EnumSwitchFlag.Flag1;

    /**
     * 开关类型
     *
     * @return
     */
    EnumSwitchType switchType() default EnumSwitchType.Normal;

    /**
     * 数据长度
     *
     * @return
     */
    int hexLength() default 0;

    /**
     * 数据长度
     *
     * @return
     */
    EnumHexType hexType() default EnumHexType.String;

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