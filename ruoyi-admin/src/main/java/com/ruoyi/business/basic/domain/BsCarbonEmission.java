package com.ruoyi.business.basic.domain;

import java.math.BigDecimal;

import com.ruoyi.common.utils.IDataBelong;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 碳排放配置对象 bs_carbon_emission
 * 
 * @author hongru
 * @date 2025-04-23
 */
@ApiModel(value = "碳排放配置")
public class BsCarbonEmission extends BaseEntity implements IDataBelong {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "碳排放配置编号")
    @ApiModelProperty(value = "碳排放配置编号")
    private String code;

    @Excel(name = "客户编号")
    @ApiModelProperty(value = "客户编号")
    private Long customerId;

    @Excel(name = "客户名称")
    @ApiModelProperty(value = "客户名称")
    private String customerName;

    @Excel(name = "代理商编号")
    @ApiModelProperty(value = "代理商编号")
    private Long agentId;

    @Excel(name = "代理商名称")
    @ApiModelProperty(value = "代理商名称")
    private String agentName;

    @Excel(name = "碳排放计算比例")
    @ApiModelProperty(value = "碳排放计算比例")
    private BigDecimal calValue;

    @Excel(name = "用水系数")
    @ApiModelProperty(value = "用水系数")
    private BigDecimal waterCoefficient;

    @Excel(name = "用电系数")
    @ApiModelProperty(value = "用电系数")
    private BigDecimal electricityCoefficient;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public Long getCustomerId() {
        return customerId;
    }
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerName() {
        return customerName;
    }
    public void setAgentId(Long agentId) {
        this.agentId = agentId;
    }

    public Long getAgentId() {
        return agentId;
    }
    public void setAgentName(String agentName) {
        this.agentName = agentName;
    }

    public String getAgentName() {
        return agentName;
    }
    public void setCalValue(BigDecimal calValue) {
        this.calValue = calValue;
    }

    public BigDecimal getCalValue() {
        return calValue;
    }
    public void setWaterCoefficient(BigDecimal waterCoefficient) {
        this.waterCoefficient = waterCoefficient;
    }

    public BigDecimal getWaterCoefficient() {
        return waterCoefficient;
    }
    public void setElectricityCoefficient(BigDecimal electricityCoefficient) {
        this.electricityCoefficient = electricityCoefficient;
    }

    public BigDecimal getElectricityCoefficient() {
        return electricityCoefficient;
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
            .append("code", getCode())
            .append("customerId", getCustomerId())
            .append("customerName", getCustomerName())
            .append("agentId", getAgentId())
            .append("agentName", getAgentName())
            .append("calValue", getCalValue())
            .append("waterCoefficient", getWaterCoefficient())
            .append("electricityCoefficient", getElectricityCoefficient())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
