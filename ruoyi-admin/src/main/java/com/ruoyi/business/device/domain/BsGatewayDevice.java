package com.ruoyi.business.device.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 网关设备对象 bs_gateway_device
 *
 * @author hongru
 * @date 2025-03-11
 */
public class BsGatewayDevice extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /** 编号 */
    private Long id;

    /** 网关编号 */
    @Excel(name = "网关编号")
    private Long gatewayId;

    /** 子网关编号 */
    @Excel(name = "子网关编号")
    private String subnetCoed;

    /** 设备编号 */
    @Excel(name = "设备编号")
    private String code;

    /** 设备名称 */
    @Excel(name = "设备名称")
    private String name;

    /** 硬件编号 */
    @Excel(name = "硬件编号")
    private Long hardwareId;

    /** 硬件名称 */
    @Excel(name = "硬件名称")
    private String hardwareName;

    /** 型号编号 */
    @Excel(name = "型号编号")
    private Long modelId;

    /** 型号名称 */
    @Excel(name = "型号名称")
    private String modelName;

    /** 485编号 */
    @Excel(name = "485编号")
    private String cmdCode;

    /** 是否测试 */
    @Excel(name = "是否测试")
    private String isTest;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setGatewayId(Long gatewayId) {
        this.gatewayId = gatewayId;
    }

    public Long getGatewayId() {
        return gatewayId;
    }
    public void setSubnetCoed(String subnetCoed) {
        this.subnetCoed = subnetCoed;
    }

    public String getSubnetCoed() {
        return subnetCoed;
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
    public void setHardwareId(Long hardwareId) {
        this.hardwareId = hardwareId;
    }

    public Long getHardwareId() {
        return hardwareId;
    }
    public void setHardwareName(String hardwareName) {
        this.hardwareName = hardwareName;
    }

    public String getHardwareName() {
        return hardwareName;
    }
    public void setModelId(Long modelId) {
        this.modelId = modelId;
    }

    public Long getModelId() {
        return modelId;
    }
    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public String getModelName() {
        return modelName;
    }
    public void setCmdCode(String cmdCode) {
        this.cmdCode = cmdCode;
    }

    public String getCmdCode() {
        return cmdCode;
    }
    public void setIsTest(String isTest) {
        this.isTest = isTest;
    }

    public String getIsTest() {
        return isTest;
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
                .append("gatewayId", getGatewayId())
                .append("subnetCoed", getSubnetCoed())
                .append("code", getCode())
                .append("name", getName())
                .append("hardwareId", getHardwareId())
                .append("hardwareName", getHardwareName())
                .append("modelId", getModelId())
                .append("modelName", getModelName())
                .append("cmdCode", getCmdCode())
                .append("isTest", getIsTest())
                .append("delFlag", getDelFlag())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
