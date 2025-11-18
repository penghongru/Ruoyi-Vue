package com.ruoyi.business.android.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * 设备类型字段配置(混合硬件属性与产品属性)
 * 数据来源: bs_hardware_property + bs_product_property + bs_product_alarm
 * 
 * @author ruoyi
 * @date 2025-01-07
 */
@ApiModel("设备类型字段配置")
public class DeviceTypeField
{
    /** 字段ID (bs_hardware_property.id) */
    @ApiModelProperty(value = "字段ID", required = true)
    private Long id;

    /** 设备类型ID (bs_hardware_property.hardware_id) */
    @ApiModelProperty(value = "设备类型ID", required = true)
    private Long deviceTypeId;

    /** 字段定义ID (bs_product_property.id) */
    @ApiModelProperty(value = "字段定义ID", required = true)
    private Long deviceTypeFieldId;

    /** 字段编号 (bs_product_property.code) */
    @ApiModelProperty(value = "字段编号", required = true)
    private String deviceTypeFieldCode;

    /** 字段名称 (bs_product_property.name) */
    @ApiModelProperty(value = "字段名称", required = true)
    private String deviceTypeFieldName;

    /** 字段单位 (bs_product_property.unit) */
    @ApiModelProperty(value = "字段单位", required = true)
    private String deviceTypeFieldUnit;

    /** 字段标志 (bs_product_property.field_flag) - 继电器控制标志 - App期望boolean类型 */
    @ApiModelProperty(value = "字段标志(0=单继电器,1=双继电器)", required = true)
    private Boolean deviceTypeFieldFlag;

    /** 是否显示 (bs_product_property.is_show) */
    @ApiModelProperty(value = "是否显示", required = true)
    private Boolean deviceTypeFieldIsHave;

    /** 是否可设置 (bs_product_property.is_setter) */
    @ApiModelProperty(value = "是否可设置", required = true)
    private Boolean deviceTypeFieldIsSetting;

    /** 系数 (bs_hardware_property.coefficient) */
    @ApiModelProperty(value = "系数", required = true)
    private Double deviceTypeFieldRate;

    /** 读取加数 (bs_hardware_property.offset_value) */
    @ApiModelProperty(value = "读取加数", required = true)
    private Double deviceTypeFieldRateAdd;

    /** 默认值 (bs_product_property.default_value) */
    @ApiModelProperty(value = "默认值", required = true)
    private String deviceTypeFieldValue;

    /** 值标志 (bs_product_property.type) - App期望boolean类型 */
    @ApiModelProperty(value = "值标志(数据类型)", required = true)
    private Boolean deviceTypeFieldValueFlag;

    /** 值选项配置 (bs_product_property.value_option) - JSON格式 */
    @ApiModelProperty(value = "值选项配置(JSON格式)", required = true)
    private String deviceTypeFieldValueOption;

    /** 值类型 (bs_hardware_property.data_type) */
    @ApiModelProperty(value = "值类型", required = true)
    private String deviceTypeFieldValueType;

    /** 值序号 (bs_hardware_property.seqno) */
    @ApiModelProperty(value = "值序号", required = true)
    private Integer deviceTypeFieldValueSeqno;

    /** 字段长度 (bs_hardware_property.length) */
    @ApiModelProperty(value = "字段长度", required = true)
    private Integer deviceTypeFieldLength;

    /** 字段起始位置 (bs_hardware_property.start_position) */
    @ApiModelProperty(value = "字段起始位置", required = true)
    private Integer deviceTypeFieldStart;

    /** 读取索引 (bs_hardware_property.read_index) */
    @ApiModelProperty(value = "读取索引", required = true)
    private Integer deviceTypeAtReadIndex;

    /** 序号 (bs_hardware_property.seqno) */
    @ApiModelProperty(value = "序号", required = true)
    private Integer deviceTypeAtSeqno;

    /** 是否告警 (bs_product_property.is_alarm) */
    @ApiModelProperty(value = "是否告警", required = true)
    private Boolean productFieldWarnFlag;

    /** 告警级别1 (bs_product_property.alarm_1) - App期望String类型 */
    @ApiModelProperty(value = "告警级别1", required = true)
    private String productFieldWarnLevel1;

    /** 告警级别2 (bs_product_property.alarm_2) - App期望String类型 */
    @ApiModelProperty(value = "告警级别2", required = true)
    private String productFieldWarnLevel2;

    /** 告警级别3 (bs_product_property.alarm_3) - App期望String类型 */
    @ApiModelProperty(value = "告警级别3", required = true)
    private String productFieldWarnLevel3;

    /** 小数位数 */
    @ApiModelProperty(value = "小数位数")
    private Integer deviceTypeFieldDecimalDigits;

    /** 字段类型 */
    @ApiModelProperty(value = "字段类型")
    private String deviceTypeFieldType;

    /** 告警使能 */
    @ApiModelProperty(value = "告警使能")
    private String deviceTypeFieldAlarmEnable;

    /** 告警类型 */
    @ApiModelProperty(value = "告警类型")
    private String deviceTypeFieldAlarmType;

    /** 告警值 */
    @ApiModelProperty(value = "告警值")
    private String deviceTypeFieldAlarmValue;

    /** 告警最大值 */
    @ApiModelProperty(value = "告警最大值")
    private String deviceTypeFieldAlarmValueMax;

    /** 告警最小值 */
    @ApiModelProperty(value = "告警最小值")
    private String deviceTypeFieldAlarmValueMin;

    /** 读取类型 */
    @ApiModelProperty(value = "读取类型")
    private String deviceTypeFieldReadType;

    /** 读取类型值 */
    @ApiModelProperty(value = "读取类型值")
    private String deviceTypeFieldReadTypeValue;

    /** 读取类型名称 */
    @ApiModelProperty(value = "读取类型名称")
    private String deviceTypeFieldReadTypeName;

    /** 数据类型 */
    @ApiModelProperty(value = "数据类型")
    private String deviceTypeFieldDataType;

    /** 数据类型名称 */
    @ApiModelProperty(value = "数据类型名称")
    private String deviceTypeFieldDataTypeName;

    /** 控制使能 */
    @ApiModelProperty(value = "控制使能")
    private String deviceTypeFieldControlEnable;

    /** 控制类型 */
    @ApiModelProperty(value = "控制类型")
    private String deviceTypeFieldControlType;

    /** 控制值 */
    @ApiModelProperty(value = "控制值")
    private String deviceTypeFieldControlValue;

    // Getters and Setters

    public Long getId()
    {
        return id;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getDeviceTypeId()
    {
        return deviceTypeId;
    }

    public void setDeviceTypeId(Long deviceTypeId)
    {
        this.deviceTypeId = deviceTypeId;
    }

    public Long getDeviceTypeFieldId()
    {
        return deviceTypeFieldId;
    }

    public void setDeviceTypeFieldId(Long deviceTypeFieldId)
    {
        this.deviceTypeFieldId = deviceTypeFieldId;
    }

    public String getDeviceTypeFieldCode()
    {
        return deviceTypeFieldCode;
    }

    public void setDeviceTypeFieldCode(String deviceTypeFieldCode)
    {
        this.deviceTypeFieldCode = deviceTypeFieldCode;
    }

    public String getDeviceTypeFieldName()
    {
        return deviceTypeFieldName;
    }

    public void setDeviceTypeFieldName(String deviceTypeFieldName)
    {
        this.deviceTypeFieldName = deviceTypeFieldName;
    }

    public String getDeviceTypeFieldUnit()
    {
        return deviceTypeFieldUnit;
    }

    public void setDeviceTypeFieldUnit(String deviceTypeFieldUnit)
    {
        this.deviceTypeFieldUnit = deviceTypeFieldUnit;
    }

    public Boolean getDeviceTypeFieldFlag()
    {
        return deviceTypeFieldFlag;
    }

    public void setDeviceTypeFieldFlag(Boolean deviceTypeFieldFlag)
    {
        this.deviceTypeFieldFlag = deviceTypeFieldFlag;
    }

    public Boolean getDeviceTypeFieldIsHave()
    {
        return deviceTypeFieldIsHave;
    }

    public void setDeviceTypeFieldIsHave(Boolean deviceTypeFieldIsHave)
    {
        this.deviceTypeFieldIsHave = deviceTypeFieldIsHave;
    }

    public Boolean getDeviceTypeFieldIsSetting()
    {
        return deviceTypeFieldIsSetting;
    }

    public void setDeviceTypeFieldIsSetting(Boolean deviceTypeFieldIsSetting)
    {
        this.deviceTypeFieldIsSetting = deviceTypeFieldIsSetting;
    }

    public Double getDeviceTypeFieldRate()
    {
        return deviceTypeFieldRate;
    }

    public void setDeviceTypeFieldRate(Double deviceTypeFieldRate)
    {
        this.deviceTypeFieldRate = deviceTypeFieldRate;
    }

    public Double getDeviceTypeFieldRateAdd()
    {
        return deviceTypeFieldRateAdd;
    }

    public void setDeviceTypeFieldRateAdd(Double deviceTypeFieldRateAdd)
    {
        this.deviceTypeFieldRateAdd = deviceTypeFieldRateAdd;
    }

    public String getDeviceTypeFieldValue()
    {
        return deviceTypeFieldValue;
    }

    public void setDeviceTypeFieldValue(String deviceTypeFieldValue)
    {
        this.deviceTypeFieldValue = deviceTypeFieldValue;
    }

    public Boolean getDeviceTypeFieldValueFlag()
    {
        return deviceTypeFieldValueFlag;
    }

    public void setDeviceTypeFieldValueFlag(Boolean deviceTypeFieldValueFlag)
    {
        this.deviceTypeFieldValueFlag = deviceTypeFieldValueFlag;
    }

    public String getDeviceTypeFieldValueOption()
    {
        return deviceTypeFieldValueOption;
    }

    public void setDeviceTypeFieldValueOption(String deviceTypeFieldValueOption)
    {
        this.deviceTypeFieldValueOption = deviceTypeFieldValueOption;
    }

    public String getDeviceTypeFieldValueType()
    {
        return deviceTypeFieldValueType;
    }

    public void setDeviceTypeFieldValueType(String deviceTypeFieldValueType)
    {
        this.deviceTypeFieldValueType = deviceTypeFieldValueType;
    }

    public Integer getDeviceTypeFieldValueSeqno()
    {
        return deviceTypeFieldValueSeqno;
    }

    public void setDeviceTypeFieldValueSeqno(Integer deviceTypeFieldValueSeqno)
    {
        this.deviceTypeFieldValueSeqno = deviceTypeFieldValueSeqno;
    }

    public Integer getDeviceTypeFieldLength()
    {
        return deviceTypeFieldLength;
    }

    public void setDeviceTypeFieldLength(Integer deviceTypeFieldLength)
    {
        this.deviceTypeFieldLength = deviceTypeFieldLength;
    }

    public Integer getDeviceTypeFieldStart()
    {
        return deviceTypeFieldStart;
    }

    public void setDeviceTypeFieldStart(Integer deviceTypeFieldStart)
    {
        this.deviceTypeFieldStart = deviceTypeFieldStart;
    }

    public Integer getDeviceTypeAtReadIndex()
    {
        return deviceTypeAtReadIndex;
    }

    public void setDeviceTypeAtReadIndex(Integer deviceTypeAtReadIndex)
    {
        this.deviceTypeAtReadIndex = deviceTypeAtReadIndex;
    }

    public Integer getDeviceTypeAtSeqno()
    {
        return deviceTypeAtSeqno;
    }

    public void setDeviceTypeAtSeqno(Integer deviceTypeAtSeqno)
    {
        this.deviceTypeAtSeqno = deviceTypeAtSeqno;
    }

    public Boolean getProductFieldWarnFlag()
    {
        return productFieldWarnFlag;
    }

    public void setProductFieldWarnFlag(Boolean productFieldWarnFlag)
    {
        this.productFieldWarnFlag = productFieldWarnFlag;
    }

    public String getProductFieldWarnLevel1()
    {
        return productFieldWarnLevel1;
    }

    public void setProductFieldWarnLevel1(String productFieldWarnLevel1)
    {
        this.productFieldWarnLevel1 = productFieldWarnLevel1;
    }

    public String getProductFieldWarnLevel2()
    {
        return productFieldWarnLevel2;
    }

    public void setProductFieldWarnLevel2(String productFieldWarnLevel2)
    {
        this.productFieldWarnLevel2 = productFieldWarnLevel2;
    }

    public String getProductFieldWarnLevel3()
    {
        return productFieldWarnLevel3;
    }

    public void setProductFieldWarnLevel3(String productFieldWarnLevel3)
    {
        this.productFieldWarnLevel3 = productFieldWarnLevel3;
    }

    public Integer getDeviceTypeFieldDecimalDigits()
    {
        return deviceTypeFieldDecimalDigits;
    }

    public void setDeviceTypeFieldDecimalDigits(Integer deviceTypeFieldDecimalDigits)
    {
        this.deviceTypeFieldDecimalDigits = deviceTypeFieldDecimalDigits;
    }

    public String getDeviceTypeFieldType()
    {
        return deviceTypeFieldType;
    }

    public void setDeviceTypeFieldType(String deviceTypeFieldType)
    {
        this.deviceTypeFieldType = deviceTypeFieldType;
    }

    public String getDeviceTypeFieldAlarmEnable()
    {
        return deviceTypeFieldAlarmEnable;
    }

    public void setDeviceTypeFieldAlarmEnable(String deviceTypeFieldAlarmEnable)
    {
        this.deviceTypeFieldAlarmEnable = deviceTypeFieldAlarmEnable;
    }

    public String getDeviceTypeFieldAlarmType()
    {
        return deviceTypeFieldAlarmType;
    }

    public void setDeviceTypeFieldAlarmType(String deviceTypeFieldAlarmType)
    {
        this.deviceTypeFieldAlarmType = deviceTypeFieldAlarmType;
    }

    public String getDeviceTypeFieldAlarmValue()
    {
        return deviceTypeFieldAlarmValue;
    }

    public void setDeviceTypeFieldAlarmValue(String deviceTypeFieldAlarmValue)
    {
        this.deviceTypeFieldAlarmValue = deviceTypeFieldAlarmValue;
    }

    public String getDeviceTypeFieldAlarmValueMax()
    {
        return deviceTypeFieldAlarmValueMax;
    }

    public void setDeviceTypeFieldAlarmValueMax(String deviceTypeFieldAlarmValueMax)
    {
        this.deviceTypeFieldAlarmValueMax = deviceTypeFieldAlarmValueMax;
    }

    public String getDeviceTypeFieldAlarmValueMin()
    {
        return deviceTypeFieldAlarmValueMin;
    }

    public void setDeviceTypeFieldAlarmValueMin(String deviceTypeFieldAlarmValueMin)
    {
        this.deviceTypeFieldAlarmValueMin = deviceTypeFieldAlarmValueMin;
    }

    public String getDeviceTypeFieldReadType()
    {
        return deviceTypeFieldReadType;
    }

    public void setDeviceTypeFieldReadType(String deviceTypeFieldReadType)
    {
        this.deviceTypeFieldReadType = deviceTypeFieldReadType;
    }

    public String getDeviceTypeFieldReadTypeValue()
    {
        return deviceTypeFieldReadTypeValue;
    }

    public void setDeviceTypeFieldReadTypeValue(String deviceTypeFieldReadTypeValue)
    {
        this.deviceTypeFieldReadTypeValue = deviceTypeFieldReadTypeValue;
    }

    public String getDeviceTypeFieldReadTypeName()
    {
        return deviceTypeFieldReadTypeName;
    }

    public void setDeviceTypeFieldReadTypeName(String deviceTypeFieldReadTypeName)
    {
        this.deviceTypeFieldReadTypeName = deviceTypeFieldReadTypeName;
    }

    public String getDeviceTypeFieldDataType()
    {
        return deviceTypeFieldDataType;
    }

    public void setDeviceTypeFieldDataType(String deviceTypeFieldDataType)
    {
        this.deviceTypeFieldDataType = deviceTypeFieldDataType;
    }

    public String getDeviceTypeFieldDataTypeName()
    {
        return deviceTypeFieldDataTypeName;
    }

    public void setDeviceTypeFieldDataTypeName(String deviceTypeFieldDataTypeName)
    {
        this.deviceTypeFieldDataTypeName = deviceTypeFieldDataTypeName;
    }

    public String getDeviceTypeFieldControlEnable()
    {
        return deviceTypeFieldControlEnable;
    }

    public void setDeviceTypeFieldControlEnable(String deviceTypeFieldControlEnable)
    {
        this.deviceTypeFieldControlEnable = deviceTypeFieldControlEnable;
    }

    public String getDeviceTypeFieldControlType()
    {
        return deviceTypeFieldControlType;
    }

    public void setDeviceTypeFieldControlType(String deviceTypeFieldControlType)
    {
        this.deviceTypeFieldControlType = deviceTypeFieldControlType;
    }

    public String getDeviceTypeFieldControlValue()
    {
        return deviceTypeFieldControlValue;
    }

    public void setDeviceTypeFieldControlValue(String deviceTypeFieldControlValue)
    {
        this.deviceTypeFieldControlValue = deviceTypeFieldControlValue;
    }
}

