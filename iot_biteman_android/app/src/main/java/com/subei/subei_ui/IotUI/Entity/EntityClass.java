package com.subei.subei_ui.IotUI.Entity;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;


/**
 * 定义注解类,用于注解某个类或方法
 *
 * @author Administrator
 */
@Target(ElementType.TYPE)//表示用于标识方法
@Retention(RetentionPolicy.RUNTIME)//表示运行时保留
public @interface EntityClass {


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


}