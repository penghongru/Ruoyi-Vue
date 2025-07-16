package com.ruoyi.common.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 供应商数据权限过滤注解
 *
 * @author ruoyi
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface SupplierDataScope {
    /**
     * 供应商表的别名
     */
    public String supplierAlias() default "";

    /**
     * 供应商ID字段名
     */
    public String supplierIdColumn() default "supplier_id";
}
