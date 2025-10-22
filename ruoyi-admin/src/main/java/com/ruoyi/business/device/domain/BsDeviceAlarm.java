package com.ruoyi.business.device.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 设备告警对象 bs_device_alarm
 *
 * @author hongru
 * @date 2025-06-21
 */
public class BsDeviceAlarm extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /** 编号 */
    private Long id;

    /** 产品编号 */
    @Excel(name = "产品编号")
    private Long productId;

    /** 产品属性编号 */
    @Excel(name = "产品属性编号")
    private Long productPropertyId;

    /** 设备编号 */
    @Excel(name = "设备编号")
    private Long deviceId;

    /** 属性编号 */
    @Excel(name = "属性编号")
    private String code;

    /** 属性名称 */
    @Excel(name = "属性名称")
    private String name;

    /** 属性单位 */
    @Excel(name = "属性单位")
    private String unit;

    /** 最大值 */
    @Excel(name = "最大值")
    private Long max;

    /** 最小值 */
    @Excel(name = "最小值")
    private Long min;

    /** 属性图标 */
    @Excel(name = "属性图标")
    private String icon;

    /** 属性分组 */
    @Excel(name = "属性分组")
    private String gro;

    /** 属性类型 */
    @Excel(name = "属性类型")
    private String type;

    /** 1级报警值 */
    @Excel(name = "1级报警值")
    private String alarm1;

    /** 2级报警值 */
    @Excel(name = "2级报警值")
    private String alarm2;

    /** 3级报警值 */
    @Excel(name = "3级报警值")
    private String alarm3;

    /** 报警标识 */
    @Excel(name = "报警标识")
    private String errorFlag;

    /** 是否报警 */
    @Excel(name = "是否报警")
    private String isAlarm;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Long getProductId() {
        return productId;
    }
    public void setProductPropertyId(Long productPropertyId) {
        this.productPropertyId = productPropertyId;
    }

    public Long getProductPropertyId() {
        return productPropertyId;
    }
    public void setDeviceId(Long deviceId) {
        this.deviceId = deviceId;
    }

    public Long getDeviceId() {
        return deviceId;
    }
    public void setCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getUnit() {
        return unit;
    }
    public void setMax(Long max) {
        this.max = max;
    }

    public Long getMax() {
        return max;
    }
    public void setMin(Long min) {
        this.min = min;
    }

    public Long getMin() {
        return min;
    }
    public void setIcon(String icon) {
        this.icon = icon;
    }

    public String getIcon() {
        return icon;
    }
    public void setGro(String gro) {
        this.gro = gro;
    }

    public String getGro() {
        return gro;
    }
    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
    public void setAlarm1(String alarm1) {
        this.alarm1 = alarm1;
    }

    public String getAlarm1() {
        return alarm1;
    }
    public void setAlarm2(String alarm2) {
        this.alarm2 = alarm2;
    }

    public String getAlarm2() {
        return alarm2;
    }
    public void setAlarm3(String alarm3) {
        this.alarm3 = alarm3;
    }

    public String getAlarm3() {
        return alarm3;
    }
    public void setErrorFlag(String errorFlag) {
        this.errorFlag = errorFlag;
    }

    public String getErrorFlag() {
        return errorFlag;
    }
    public void setIsAlarm(String isAlarm) {
        this.isAlarm = isAlarm;
    }

    public String getIsAlarm() {
        return isAlarm;
    }
    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("productId", getProductId())
            .append("productPropertyId", getProductPropertyId())
            .append("deviceId", getDeviceId())
            .append("code", getCode())
            .append("name", getName())
            .append("unit", getUnit())
            .append("max", getMax())
            .append("min", getMin())
            .append("icon", getIcon())
            .append("gro", getGro())
            .append("type", getType())
            .append("alarm1", getAlarm1())
            .append("alarm2", getAlarm2())
            .append("alarm3", getAlarm3())
            .append("errorFlag", getErrorFlag())
            .append("isAlarm", getIsAlarm())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
