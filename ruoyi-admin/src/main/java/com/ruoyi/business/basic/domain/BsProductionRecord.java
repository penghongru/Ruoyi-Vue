package com.ruoyi.business.basic.domain;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.utils.IDataBelong;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 产值记录对象 bs_production_record
 *
 * @author hongru
 * @date 2025-04-23
 */
@ApiModel(value = "产值记录")
public class BsProductionRecord extends BaseEntity implements IDataBelong {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "产值记录编号")
    @ApiModelProperty(value = "产值记录编号")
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

    @Excel(name = "产值")
    @ApiModelProperty(value = "产值")
    private BigDecimal productionValue;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "日期")
    private Date recordDay;

    @Excel(name = "审批状态")
    @ApiModelProperty(value = "审批状态")
    private String approvalStatus;

    @ApiModelProperty(value = "关联的审批单ID")
    private Long approvalOrderId;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    @ApiModelProperty(value = "产值记录子表列表")
    private List<BsProductionRecordItem> itemList;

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
    public void setProductionValue(BigDecimal productionValue) {
        this.productionValue = productionValue;
    }

    public BigDecimal getProductionValue() {
        return productionValue;
    }
    public void setRecordDay(Date recordDay) {
        this.recordDay = recordDay;
    }

    public Date getRecordDay() {
        return recordDay;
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

    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    public void setItemList(List<BsProductionRecordItem> itemList) {
        this.itemList = itemList;
    }

    public List<BsProductionRecordItem> getItemList() {
        return itemList;
    }

    /**
     * 计算产值总额（基于子表数据）
     */
    public void calculateProductionValue() {
        if (this.itemList != null && !this.itemList.isEmpty()) {
            BigDecimal total = BigDecimal.ZERO;
            for (BsProductionRecordItem item : this.itemList) {
                if (item.getTotalValue() != null) {
                    total = total.add(item.getTotalValue());
                }
            }
            this.productionValue = total;
        } else {
            this.productionValue = BigDecimal.ZERO;
        }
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
                .append("productionValue", getProductionValue())
                .append("recordDay", getRecordDay())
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
        // 产值记录不需要销售人员过滤，空实现
    }

    @Override
    public Long getSalesUserId() {
        return null;
    }
}
