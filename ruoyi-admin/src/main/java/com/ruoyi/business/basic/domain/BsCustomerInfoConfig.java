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
 * 客户信息配置对象 bs_customer_info_config
 * 
 * @author hongru
 * @date 2025-06-27
 */
@ApiModel(value = "客户信息配置")
public class BsCustomerInfoConfig extends BaseEntity implements IDataBelong {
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

    @Excel(name = "系统名称")
    @ApiModelProperty(value = "系统名称")
    private String systemName;

    @Excel(name = "logo")
    @ApiModelProperty(value = "logo")
    private String logo;

    @Excel(name = "能源利用率标准")
    @ApiModelProperty(value = "能源利用率标准")
    private BigDecimal energyUseStand;

    @Excel(name = "材料损耗率标准")
    @ApiModelProperty(value = "材料损耗率标准")
    private BigDecimal metrialCostStand;

    @Excel(name = "设备利用率标准")
    @ApiModelProperty(value = "设备利用率标准")
    private BigDecimal equipmentUtilizationStand;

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
    public void setSystemName(String systemName) {
        this.systemName = systemName;
    }

    public String getSystemName() {
        return systemName;
    }
    public void setLogo(String logo) {
        this.logo = logo;
    }

    public String getLogo() {
        return logo;
    }
    public void setEnergyUseStand(BigDecimal energyUseStand) {
        this.energyUseStand = energyUseStand;
    }

    public BigDecimal getEnergyUseStand() {
        return energyUseStand;
    }
    public void setMetrialCostStand(BigDecimal metrialCostStand) {
        this.metrialCostStand = metrialCostStand;
    }

    public BigDecimal getMetrialCostStand() {
        return metrialCostStand;
    }
    public void setEquipmentUtilizationStand(BigDecimal equipmentUtilizationStand) {
        this.equipmentUtilizationStand = equipmentUtilizationStand;
    }

    public BigDecimal getEquipmentUtilizationStand() {
        return equipmentUtilizationStand;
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
            .append("systemName", getSystemName())
            .append("logo", getLogo())
            .append("energyUseStand", getEnergyUseStand())
            .append("metrialCostStand", getMetrialCostStand())
            .append("equipmentUtilizationStand", getEquipmentUtilizationStand())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
