package com.ruoyi.business.statistic.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 销售趋势统计报表对象 bs_statistic_sales_trend
 * 
 * @author hongru
 * @date 2025-02-19
 */
@ApiModel(value = "销售趋势统计报表")
public class BsStatisticSalesTrend extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "销售单号")
    @ApiModelProperty(value = "销售单号")
    private String code;

    @Excel(name = "设备编号")
    @ApiModelProperty(value = "设备编号")
    private Long deviceId;

    @Excel(name = "设备名称")
    @ApiModelProperty(value = "设备名称")
    private String deviceName;

    @Excel(name = "设备型号")
    @ApiModelProperty(value = "设备型号")
    private String deviceModel;

    @Excel(name = "设备地址")
    @ApiModelProperty(value = "设备地址")
    private String deviceAddress;

    @Excel(name = "销售类型")
    @ApiModelProperty(value = "销售类型")
    private String salesType;

    @Excel(name = "销售人员编号")
    @ApiModelProperty(value = "销售人员编号")
    private Long salesId;

    @Excel(name = "销售人员名称")
    @ApiModelProperty(value = "销售人员名称")
    private String salesName;

    @Excel(name = "销售金额")
    @ApiModelProperty(value = "销售金额")
    private BigDecimal salesAmount;

    @Excel(name = "设备负责人")
    @ApiModelProperty(value = "设备负责人")
    private String deviceCharger;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "销售时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "销售时间")
    private Date salesDate;

    @Excel(name = "代理商编号")
    @ApiModelProperty(value = "代理商编号")
    private Long agentId;

    @Excel(name = "代理商名称")
    @ApiModelProperty(value = "代理商名称")
    private String agentName;

    @Excel(name = "客户编号")
    @ApiModelProperty(value = "客户编号")
    private Long customerId;

    @Excel(name = "客户名称")
    @ApiModelProperty(value = "客户名称")
    private String customerName;

    @Excel(name = "总公司名称")
    @ApiModelProperty(value = "总公司名称")
    private String rootCompanyName;

    @Excel(name = "行业类型")
    @ApiModelProperty(value = "行业类型")
    private String industryType;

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
    public void setDeviceId(Long deviceId) {
        this.deviceId = deviceId;
    }

    public Long getDeviceId() {
        return deviceId;
    }
    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public String getDeviceName() {
        return deviceName;
    }
    public void setDeviceModel(String deviceModel) {
        this.deviceModel = deviceModel;
    }

    public String getDeviceModel() {
        return deviceModel;
    }
    public void setDeviceAddress(String deviceAddress) {
        this.deviceAddress = deviceAddress;
    }

    public String getDeviceAddress() {
        return deviceAddress;
    }
    public void setSalesType(String salesType) {
        this.salesType = salesType;
    }

    public String getSalesType() {
        return salesType;
    }
    public void setSalesId(Long salesId) {
        this.salesId = salesId;
    }

    public Long getSalesId() {
        return salesId;
    }
    public void setSalesName(String salesName) {
        this.salesName = salesName;
    }

    public String getSalesName() {
        return salesName;
    }
    public void setSalesAmount(BigDecimal salesAmount) {
        this.salesAmount = salesAmount;
    }

    public BigDecimal getSalesAmount() {
        return salesAmount;
    }
    public void setDeviceCharger(String deviceCharger) {
        this.deviceCharger = deviceCharger;
    }

    public String getDeviceCharger() {
        return deviceCharger;
    }
    public void setSalesDate(Date salesDate) {
        this.salesDate = salesDate;
    }

    public Date getSalesDate() {
        return salesDate;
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
    public void setRootCompanyName(String rootCompanyName) {
        this.rootCompanyName = rootCompanyName;
    }

    public String getRootCompanyName() {
        return rootCompanyName;
    }
    public void setIndustryType(String industryType) {
        this.industryType = industryType;
    }

    public String getIndustryType() {
        return industryType;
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
            .append("deviceId", getDeviceId())
            .append("deviceName", getDeviceName())
            .append("deviceModel", getDeviceModel())
            .append("deviceAddress", getDeviceAddress())
            .append("salesType", getSalesType())
            .append("salesId", getSalesId())
            .append("salesName", getSalesName())
            .append("salesAmount", getSalesAmount())
            .append("deviceCharger", getDeviceCharger())
            .append("salesDate", getSalesDate())
            .append("agentId", getAgentId())
            .append("agentName", getAgentName())
            .append("customerId", getCustomerId())
            .append("customerName", getCustomerName())
            .append("rootCompanyName", getRootCompanyName())
            .append("industryType", getIndustryType())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
