package com.ruoyi.business.basic.domain;

import java.math.BigDecimal;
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
 * 物料损耗对象 bs_material_cost_record
 *
 * @author hongru
 * @date 2025-04-24
 */
@ApiModel(value = "物料损耗")
public class BsMaterialCostRecord extends BaseEntity implements IDataBelong {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "电费配置编号")
    @ApiModelProperty(value = "电费配置编号")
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

    @ApiModelProperty(value = "物料配置ID")
    private Long materialId;

    @Excel(name = "物料编码")
    @ApiModelProperty(value = "物料编码")
    private String name;

    @Excel(name = "物料价格")
    @ApiModelProperty(value = "物料价格")
    private BigDecimal price;

    @Excel(name = "损耗数量")
    @ApiModelProperty(value = "损耗数量")
    private Long count;

    @Excel(name = "损耗原因")
    @ApiModelProperty(value = "损耗原因")
    private String reason;

    @Excel(name = "损耗原因补充说明")
    @ApiModelProperty(value = "损耗原因补充说明")
    private String reasonRemark;

    @Excel(name = "关联生产设备ID")
    @ApiModelProperty(value = "关联生产设备ID")
    private Long productionDeviceId;

    @Excel(name = "关联生产设备名称")
    @ApiModelProperty(value = "关联生产设备名称")
    private String productionDeviceName;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "日期")
    private Date day;

    @Excel(name = "审批状态")
    @ApiModelProperty(value = "审批状态（pending-待审批,processing-审批中,approved-审批通过,rejected-审批拒绝）")
    private String approvalStatus;

    @ApiModelProperty(value = "关联的审批单ID")
    private Long approvalOrderId;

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
    public void setMaterialId(Long materialId) {
        this.materialId = materialId;
    }

    public Long getMaterialId() {
        return materialId;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getPrice() {
        return price;
    }
    public void setCount(Long count) {
        this.count = count;
    }

    public Long getCount() {
        return count;
    }
    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getReason() {
        return reason;
    }
    public void setReasonRemark(String reasonRemark) {
        this.reasonRemark = reasonRemark;
    }

    public String getReasonRemark() {
        return reasonRemark;
    }
    public void setProductionDeviceId(Long productionDeviceId) {
        this.productionDeviceId = productionDeviceId;
    }

    public Long getProductionDeviceId() {
        return productionDeviceId;
    }
    public void setProductionDeviceName(String productionDeviceName) {
        this.productionDeviceName = productionDeviceName;
    }

    public String getProductionDeviceName() {
        return productionDeviceName;
    }
    public void setDay(Date day) {
        this.day = day;
    }

    public Date getDay() {
        return day;
    }
    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    public void setApprovalStatus(String approvalStatus) {
        this.approvalStatus = approvalStatus;
    }

    public String getApprovalStatus() {
        return approvalStatus;
    }

    public void setApprovalOrderId(Long approvalOrderId) {
        this.approvalOrderId = approvalOrderId;
    }

    public Long getApprovalOrderId() {
        return approvalOrderId;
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
                .append("materialId", getMaterialId())
                .append("name", getName())
                .append("price", getPrice())
                .append("count", getCount())
                .append("reason", getReason())
                .append("reasonRemark", getReasonRemark())
                .append("productionDeviceId", getProductionDeviceId())
                .append("productionDeviceName", getProductionDeviceName())
                .append("day", getDay())
                .append("approvalStatus", getApprovalStatus())
                .append("approvalOrderId", getApprovalOrderId())
                .append("delFlag", getDelFlag())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }

    @Override
    public void setSalesUserId(Long salesUserId) {
        // 物料损耗不需要销售人员过滤，空实现
    }

    @Override
    public Long getSalesUserId() {
        return null;
    }
}
