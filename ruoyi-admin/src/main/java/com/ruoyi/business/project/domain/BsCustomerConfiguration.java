package com.ruoyi.business.project.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.utils.IDataBelong;

/**
 * 组态管理对象 bs_customer_configuration
 *
 * @author hongru
 * @date 2025-04-04
 */
@ApiModel(value = "组态管理")
public class BsCustomerConfiguration extends BaseEntity implements IDataBelong {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "组态编号")
    @ApiModelProperty(value = "组态编号")
    private String code;

    @Excel(name = "组态名称")
    @ApiModelProperty(value = "组态名称")
    private String name;

    @ApiModelProperty(value = "设备客户编号")
    private Long deviceCustomerId;

    @Excel(name = "设备客户名称")
    @ApiModelProperty(value = "设备客户名称")
    private String deviceCustomerName;

    @ApiModelProperty(value = "代理商编号")
    private Long agentId;

    @Excel(name = "代理商名称")
    @ApiModelProperty(value = "代理商名称")
    private String agentName;

    @Excel(name = "背景图")
    @ApiModelProperty(value = "背景图")
    private String backgroundImg;

    @Excel(name = "组态配置数据")
    @ApiModelProperty(value = "组态配置数据")
    private String metadata;

    @Excel(name = "状态")
    @ApiModelProperty(value = "状态")
    private String status;

    @Excel(name = "组态使用场景类型")
    @ApiModelProperty(value = "组态使用场景类型")
    private String type;

    @Excel(name = "网关编码")
    @ApiModelProperty(value = "网关编码")
    private String gatewayCode;

    @ApiModelProperty(value = "跳转组态id")
    private Long jumpConfigurationId;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    /**
     * 销售人员用户ID（查询条件，非数据库字段）
     * 用于销售人员角色过滤：只查询该销售人员负责的终端客户/渠道伙伴的组态数据
     */
    @ApiModelProperty(value = "销售人员用户ID（查询条件）", hidden = true)
    private Long salesUserId;

    @Override
    public Long getSalesUserId() {
        return salesUserId;
    }

    @Override
    public void setSalesUserId(Long salesUserId) {
        this.salesUserId = salesUserId;
    }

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
    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    public void setDeviceCustomerId(Long deviceCustomerId) {
        this.deviceCustomerId = deviceCustomerId;
    }

    public Long getDeviceCustomerId() {
        return deviceCustomerId;
    }
    public void setDeviceCustomerName(String deviceCustomerName) {
        this.deviceCustomerName = deviceCustomerName;
    }

    public String getDeviceCustomerName() {
        return deviceCustomerName;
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
    public void setBackgroundImg(String backgroundImg) {
        this.backgroundImg = backgroundImg;
    }

    public String getBackgroundImg() {
        return backgroundImg;
    }
    public void setMetadata(String metadata) {
        this.metadata = metadata;
    }

    public String getMetadata() {
        return metadata;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
    public void setGatewayCode(String gatewayCode) {
        this.gatewayCode = gatewayCode;
    }

    public String getGatewayCode() {
        return gatewayCode;
    }
    public void setJumpConfigurationId(Long jumpConfigurationId) {
        this.jumpConfigurationId = jumpConfigurationId;
    }

    public Long getJumpConfigurationId() {
        return jumpConfigurationId;
    }
    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    // 实现IDataBelong接口方法 - 映射到deviceCustomerId/deviceCustomerName
    @Override
    public void setCustomerId(Long customerId) {
        this.deviceCustomerId = customerId;
    }

    @Override
    public Long getCustomerId() {
        return this.deviceCustomerId;
    }

    @Override
    public void setCustomerName(String customerName) {
        this.deviceCustomerName = customerName;
    }

    @Override
    public String getCustomerName() {
        return this.deviceCustomerName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("code", getCode())
            .append("name", getName())
            .append("deviceCustomerId", getDeviceCustomerId())
            .append("deviceCustomerName", getDeviceCustomerName())
            .append("agentId", getAgentId())
            .append("agentName", getAgentName())
            .append("backgroundImg", getBackgroundImg())
            .append("metadata", getMetadata())
            .append("status", getStatus())
            .append("type", getType())
            .append("gatewayCode", getGatewayCode())
            .append("jumpConfigurationId", getJumpConfigurationId())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
