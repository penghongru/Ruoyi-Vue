package com.ruoyi.business.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 收款单对象 jiayuhua_receive_bill
 * 
 * @author hongru
 * @date 2024-03-01
 */
public class ReceiveBill extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /** 收款单ID */
    private Long receiveBillId;

    /** 收款公司id */
    @Excel(name = "收款公司id")
    private Long companyId;

    /** 收款公司名称 */
    @Excel(name = "收款公司名称")
    private String companyName;

    /** 总金额 */
    @Excel(name = "总金额")
    private Long totalAmount;

    /** 已收款金额 */
    @Excel(name = "已收款金额")
    private Long receiveAmount;

    /** 发票状态: 0-未开票;1-已开票 */
    @Excel(name = "发票状态: 0-未开票;1-已开票")
    private String billStatus;

    /** 开票日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "开票日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date billDate;

    /** 收款截止日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "收款截止日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date endDate;

    public void setReceiveBillId(Long receiveBillId) {
        this.receiveBillId = receiveBillId;
    }

    public Long getReceiveBillId() {
        return receiveBillId;
    }
    public void setCompanyId(Long companyId) {
        this.companyId = companyId;
    }

    public Long getCompanyId() {
        return companyId;
    }
    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getCompanyName() {
        return companyName;
    }
    public void setTotalAmount(Long totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Long getTotalAmount() {
        return totalAmount;
    }
    public void setReceiveAmount(Long receiveAmount) {
        this.receiveAmount = receiveAmount;
    }

    public Long getReceiveAmount() {
        return receiveAmount;
    }
    public void setBillStatus(String billStatus) {
        this.billStatus = billStatus;
    }

    public String getBillStatus() {
        return billStatus;
    }
    public void setBillDate(Date billDate) {
        this.billDate = billDate;
    }

    public Date getBillDate() {
        return billDate;
    }
    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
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
