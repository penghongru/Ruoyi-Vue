package com.ruoyi.business.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 收款单对象 jiayuhua_receive_bill
 *
 * @author hongru
 * @date 2024-03-14
 */
@ApiModel(value = "收款单")
public class ReceiveBill extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "收款单ID")
    private Long receiveBillId;

    @Excel(name = "收款公司id")
    @ApiModelProperty(value = "收款公司id")
    private Long companyId;

    @Excel(name = "收款公司名称")
    @ApiModelProperty(value = "收款公司名称")
    private String companyName;

    @Excel(name = "总金额")
    @ApiModelProperty(value = "总金额")
    private Double totalAmount;

    @Excel(name = "已收款金额")
    @ApiModelProperty(value = "已收款金额")
    private Double receiveAmount;

    @Excel(name = "发票状态: 0-未开票;1-已开票")
    @ApiModelProperty(value = "发票状态: 0-未开票;1-已开票")
    private String billStatus;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "开票日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "开票日期")
    private Date billDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "收款截止日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "收款截止日期")
    private Date endDate;

    public Long getReceiveBillId() {
        return receiveBillId;
    }

    public void setReceiveBillId(Long receiveBillId) {
        this.receiveBillId = receiveBillId;
    }

    public Long getCompanyId() {
        return companyId;
    }

    public void setCompanyId(Long companyId) {
        this.companyId = companyId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Double getReceiveAmount() {
        return receiveAmount;
    }

    public void setReceiveAmount(Double receiveAmount) {
        this.receiveAmount = receiveAmount;
    }

    public String getBillStatus() {
        return billStatus;
    }

    public void setBillStatus(String billStatus) {
        this.billStatus = billStatus;
    }

    public Date getBillDate() {
        return billDate;
    }

    public void setBillDate(Date billDate) {
        this.billDate = billDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("receiveBillId", getReceiveBillId())
                .append("companyId", getCompanyId())
                .append("companyName", getCompanyName())
                .append("totalAmount", getTotalAmount())
                .append("receiveAmount", getReceiveAmount())
                .append("billStatus", getBillStatus())
                .append("billDate", getBillDate())
                .append("endDate", getEndDate())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
