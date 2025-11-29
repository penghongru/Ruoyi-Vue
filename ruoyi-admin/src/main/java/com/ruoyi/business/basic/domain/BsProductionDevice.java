package com.ruoyi.business.basic.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.utils.IDataBelong;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 生产设备对象 bs_production_device
 *
 * @author hongru
 * @date 2025-06-21
 */
@ApiModel(value = "生产设备")
public class BsProductionDevice extends BaseEntity implements IDataBelong {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "生产设备编号")
    @ApiModelProperty(value = "生产设备编号")
    private String code;

    @ApiModelProperty(value = "客户编号")
    private Long customerId;

    @ApiModelProperty(value = "客户名称")
    private String customerName;

    @ApiModelProperty(value = "代理商编号")
    private Long agentId;

    @ApiModelProperty(value = "代理商名称")
    private String agentName;

    @Excel(name = "生产设备名称")
    @ApiModelProperty(value = "生成设备名称")
    private String name;

    @Excel(name = "设备型号")
    @ApiModelProperty(value = "设备型号")
    private String model;

    @Excel(name = "功能描述")
    @ApiModelProperty(value = "功能描述")
    private String description;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "安装时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "安装时间")
    private Date installDate;

    @Excel(name = "影响设备数")
    @ApiModelProperty(value = "影响设备数")
    private Long affectDeviceCount;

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
    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    public void setModel(String model) {
        this.model = model;
    }

    public String getModel() {
        return model;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
    public void setInstallDate(Date installDate) {
        this.installDate = installDate;
    }

    public Date getInstallDate() {
        return installDate;
    }
    public void setAffectDeviceCount(Long affectDeviceCount) {
        this.affectDeviceCount = affectDeviceCount;
    }

    public Long getAffectDeviceCount() {
        return affectDeviceCount;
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
                .append("name", getName())
                .append("model", getModel())
                .append("description", getDescription())
                .append("installDate", getInstallDate())
                .append("affectDeviceCount", getAffectDeviceCount())
                .append("delFlag", getDelFlag())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }

    @Override
    public void setSalesUserId(Long salesUserId) {
        // 生产设备不需要销售人员过滤，空实现
    }

    @Override
    public Long getSalesUserId() {
        return null;
    }
}
