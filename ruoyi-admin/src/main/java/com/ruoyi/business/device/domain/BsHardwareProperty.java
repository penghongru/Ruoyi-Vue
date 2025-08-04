package com.ruoyi.business.device.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 硬件属性对象 bs_hardware_property
 *
 * @author hongru
 * @date 2025-04-15
 */
public class BsHardwareProperty extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /** 编号 */
    private Long id;

    /** 硬件编号 */
    @Excel(name = "硬件编号")
    private Long hardwareId;

    /** 属性编号 */
    @Excel(name = "属性编号")
    private String code;

    /** 属性名称 */
    @Excel(name = "属性名称")
    private String name;

    /** 属性单位 */
    @Excel(name = "属性单位")
    private String unit;

    /** 参数设置地址 */
    @Excel(name = "参数设置地址")
    private String settleAddress;

    /** 指令序号 */
    @Excel(name = "指令序号")
    private String instructNum;

    /** 读取位置 */
    @Excel(name = "读取位置")
    private Long readLocation;

    /** 读取长度 */
    @Excel(name = "读取长度")
    private Long readLength;

    /** 扩大系数 */
    @Excel(name = "扩大系数")
    private Double expandFactor;

    /** 偏移量 */
    @Excel(name = "偏移量")
    private Double offsetValue;

    /** 是否小端 */
    @Excel(name = "是否小端")
    private String isLittleEnd;

    /** 数据类型 */
    @Excel(name = "数据类型")
    private String type;

    /** 数据序号 */
    @Excel(name = "数据序号")
    private Long serialNumber;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setHardwareId(Long hardwareId) {
        this.hardwareId = hardwareId;
    }

    public Long getHardwareId() {
        return hardwareId;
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
    public void setSettleAddress(String settleAddress) {
        this.settleAddress = settleAddress;
    }

    public String getSettleAddress() {
        return settleAddress;
    }
    public void setInstructNum(String instructNum) {
        this.instructNum = instructNum;
    }

    public String getInstructNum() {
        return instructNum;
    }
    public void setReadLocation(Long readLocation) {
        this.readLocation = readLocation;
    }

    public Long getReadLocation() {
        return readLocation;
    }
    public void setReadLength(Long readLength) {
        this.readLength = readLength;
    }

    public Long getReadLength() {
        return readLength;
    }
    public void setExpandFactor(Double expandFactor) {
        this.expandFactor = expandFactor;
    }

    public Double getExpandFactor() {
        return expandFactor;
    }
    public void setOffsetValue(Double offsetValue) {
        this.offsetValue = offsetValue;
    }

    public Double getOffsetValue() {
        return offsetValue;
    }
    public void setIsLittleEnd(String isLittleEnd) {
        this.isLittleEnd = isLittleEnd;
    }

    public String getIsLittleEnd() {
        return isLittleEnd;
    }
    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
    public void setSerialNumber(Long serialNumber) {
        this.serialNumber = serialNumber;
    }

    public Long getSerialNumber() {
        return serialNumber;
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
                .append("hardwareId", getHardwareId())
                .append("code", getCode())
                .append("name", getName())
                .append("unit", getUnit())
                .append("settleAddress", getSettleAddress())
                .append("instructNum", getInstructNum())
                .append("readLocation", getReadLocation())
                .append("readLength", getReadLength())
                .append("expandFactor", getExpandFactor())
                .append("offsetValue", getOffsetValue())
                .append("isLittleEnd", getIsLittleEnd())
                .append("type", getType())
                .append("serialNumber", getSerialNumber())
                .append("delFlag", getDelFlag())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
