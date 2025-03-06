package com.ruoyi.finance.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 财务费用对象 jyh_finance_fee
 * 
 * @author hongru
 * @date 2025-03-06
 */
@ApiModel(value = "财务费用")
public class FinanceFee extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "单据编号")
    @ApiModelProperty(value = "单据编号")
    private String billCode;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "业务日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "业务日期")
    private Date businessDate;

    @Excel(name = "费用类型")
    @ApiModelProperty(value = "费用类型")
    private String type;

    @Excel(name = "费用项目")
    @ApiModelProperty(value = "费用项目")
    private String businessName;

    @Excel(name = "结算单位编号")
    @ApiModelProperty(value = "结算单位编号")
    private Long dealCompanyId;

    @Excel(name = "结算单位名称")
    @ApiModelProperty(value = "结算单位名称")
    private String dealCompanyName;

    @Excel(name = "单据状态")
    @ApiModelProperty(value = "单据状态")
    private String billStatus;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "付款日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "付款日期")
    private Date payDate;

    @Excel(name = "付款方式")
    @ApiModelProperty(value = "付款方式")
    private String payMethod;

    @Excel(name = "费用金额")
    @ApiModelProperty(value = "费用金额")
    private Double amount;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setBillCode(String billCode) {
        this.billCode = billCode;
    }

    public String getBillCode() {
        return billCode;
    }
    public void setBusinessDate(Date businessDate) {
        this.businessDate = businessDate;
    }

    public Date getBusinessDate() {
        return businessDate;
    }
    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
    public void setBusinessName(String businessName) {
        this.businessName = businessName;
    }

    public String getBusinessName() {
        return businessName;
    }
    public void setDealCompanyId(Long dealCompanyId) {
        this.dealCompanyId = dealCompanyId;
    }

    public Long getDealCompanyId() {
        return dealCompanyId;
    }
    public void setDealCompanyName(String dealCompanyName) {
        this.dealCompanyName = dealCompanyName;
    }

    public String getDealCompanyName() {
        return dealCompanyName;
    }
    public void setBillStatus(String billStatus) {
        this.billStatus = billStatus;
    }

    public String getBillStatus() {
        return billStatus;
    }
    public void setPayDate(Date payDate) {
        this.payDate = payDate;
    }

    public Date getPayDate() {
        return payDate;
    }
    public void setPayMethod(String payMethod) {
        this.payMethod = payMethod;
    }

    public String getPayMethod() {
        return payMethod;
    }
    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Double getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("billCode", getBillCode())
            .append("businessDate", getBusinessDate())
            .append("type", getType())
            .append("businessName", getBusinessName())
            .append("dealCompanyId", getDealCompanyId())
            .append("dealCompanyName", getDealCompanyName())
            .append("billStatus", getBillStatus())
            .append("payDate", getPayDate())
            .append("payMethod", getPayMethod())
            .append("amount", getAmount())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
