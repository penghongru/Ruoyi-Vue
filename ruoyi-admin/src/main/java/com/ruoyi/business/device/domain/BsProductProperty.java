package com.ruoyi.business.device.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 产品属性对象 bs_product_property
 *
 * @author hongru
 * @date 2025-06-21
 */
@ApiModel(value = "产品属性")
public class BsProductProperty extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "产品编号")
    @ApiModelProperty(value = "产品编号")
    private Long productId;

    @Excel(name = "属性编号")
    @ApiModelProperty(value = "属性编号")
    private String code;

    @Excel(name = "属性名称")
    @ApiModelProperty(value = "属性名称")
    private String name;

    @Excel(name = "属性单位")
    @ApiModelProperty(value = "属性单位")
    private String unit;

    @Excel(name = "最大值")
    @ApiModelProperty(value = "最大值")
    private Long max;

    @Excel(name = "最小值")
    @ApiModelProperty(value = "最小值")
    private Long min;

    @Excel(name = "属性图标")
    @ApiModelProperty(value = "属性图标")
    private String icon;

    @Excel(name = "属性分组")
    @ApiModelProperty(value = "属性分组")
    private String gro;

    @Excel(name = "属性类型")
    @ApiModelProperty(value = "属性类型")
    private String type;

    @Excel(name = "字段默认值")
    @ApiModelProperty(value = "字段默认值/初始值 - 在数据解析前使用")
    private String defaultValue;

    @ApiModelProperty(value = "值选项配置(JSON格式) - 用于将数值转换为可读文本")
    private String valueOption;

    @Excel(name = "字段标志")
    @ApiModelProperty(value = "字段标志 - 继电器控制标志(0=单继电器,1=双继电器)")
    private Integer fieldFlag;

    @Excel(name = "是否累计")
    @ApiModelProperty(value = "是否累计")
    private String isAccumulate;

    @Excel(name = "是否显示")
    @ApiModelProperty(value = "是否显示")
    private String isShow;

    @Excel(name = "是否图表")
    @ApiModelProperty(value = "是否图表")
    private String isChart;

    @Excel(name = "是否设置值")
    @ApiModelProperty(value = "是否设置值")
    private String isSetter;

    @Excel(name = "是否组态显示")
    @ApiModelProperty(value = "是否组态显示")
    private String isGroup;

    @Excel(name = "是否报警")
    @ApiModelProperty(value = "是否报警")
    private String isAlarm;

    @Excel(name = "1级报警值")
    @ApiModelProperty(value = "1级报警值")
    private String alarm1;

    @Excel(name = "2级报警值")
    @ApiModelProperty(value = "2级报警值")
    private String alarm2;

    @Excel(name = "3级报警值")
    @ApiModelProperty(value = "3级报警值")
    private String alarm3;

    @Excel(name = "报警标识")
    @ApiModelProperty(value = "报警标识")
    private String errorFlag;

    @Excel(name = "是否允许客户配置报警")
    @ApiModelProperty(value = "是否允许客户配置报警")
    private String allowCustomerAlarm;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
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
    public void setDefaultValue(String defaultValue) {
        this.defaultValue = defaultValue;
    }

    public String getDefaultValue() {
        return defaultValue;
    }
    public void setValueOption(String valueOption) {
        this.valueOption = valueOption;
    }

    public String getValueOption() {
        return valueOption;
    }
    public void setFieldFlag(Integer fieldFlag) {
        this.fieldFlag = fieldFlag;
    }

    public Integer getFieldFlag() {
        return fieldFlag;
    }
    public void setIsAccumulate(String isAccumulate) {
        this.isAccumulate = isAccumulate;
    }

    public String getIsAccumulate() {
        return isAccumulate;
    }
    public void setIsShow(String isShow) {
        this.isShow = isShow;
    }

    public String getIsShow() {
        return isShow;
    }
    public void setIsChart(String isChart) {
        this.isChart = isChart;
    }

    public String getIsChart() {
        return isChart;
    }
    public void setIsSetter(String isSetter) {
        this.isSetter = isSetter;
    }

    public String getIsSetter() {
        return isSetter;
    }
    public void setIsGroup(String isGroup) {
        this.isGroup = isGroup;
    }

    public String getIsGroup() {
        return isGroup;
    }
    public void setIsAlarm(String isAlarm) {
        this.isAlarm = isAlarm;
    }

    public String getIsAlarm() {
        return isAlarm;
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
    public void setAllowCustomerAlarm(String allowCustomerAlarm) {
        this.allowCustomerAlarm = allowCustomerAlarm;
    }

    public String getAllowCustomerAlarm() {
        return allowCustomerAlarm;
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
                .append("code", getCode())
                .append("name", getName())
                .append("unit", getUnit())
                .append("max", getMax())
                .append("min", getMin())
                .append("icon", getIcon())
                .append("gro", getGro())
                .append("type", getType())
                .append("isAccumulate", getIsAccumulate())
                .append("isShow", getIsShow())
                .append("isChart", getIsChart())
                .append("isSetter", getIsSetter())
                .append("isGroup", getIsGroup())
                .append("isAlarm", getIsAlarm())
                .append("alarm1", getAlarm1())
                .append("alarm2", getAlarm2())
                .append("alarm3", getAlarm3())
                .append("errorFlag", getErrorFlag())
                .append("allowCustomerAlarm", getAllowCustomerAlarm())
                .append("delFlag", getDelFlag())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
