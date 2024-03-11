package com.ruoyi.business.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 付款单对象 jiayuhua_payment_bill
 *
 * @author hongru
 * @date 2024-03-01
 */
public class PaymentBill extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 收款单ID
     */
    private Long paymentBillId;

    /**
     * 付款公司id
     */
    @Excel(name = "付款公司id")
    private Long companyId;

    /**
     * 付款公司名称
     */
    @Excel(name = "付款公司名称")
    private String companyName;

    /**
     * 付款类型: 0-采购费用;1-仓库租金;2-入库费用;3-出库费用;4-陆运费用;5-海运费用;6-代订费用;7-港口费用
     */
    @Excel(name = "付款类型: 0-采购费用;1-仓库租金;2-入库费用;3-出库费用;4-陆运费用;5-海运费用;6-代订费用;7-港口费用")
    private String paymentType;

    /**
     * 来源id
     */
    @Excel(name = "来源id")
    private Long originId;

    /**
     * 来源名称
     */
    @Excel(name = "来源名称")
    private String originName;

    /**
     * 总金额
     */
    @Excel(name = "总金额")
    private Long totalAmount;

    /**
     * 已付款金额
     */
    @Excel(name = "已付款金额")
    private Long receiveAmount;

    /**
     * 发票状态: 0-未开票;1-已开票
     */
    @Excel(name = "发票状态: 0-未开票;1-已开票")
    private String billStatus;

    /**
     * 开票日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "开票日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date billDate;

    /**
     * 付款截止日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "付款截止日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date endDate;

    public Long getPaymentBillId() {
        return paymentBillId;
    }

    public void setPaymentBillId(Long paymentBillId) {
        this.paymentBillId = paymentBillId;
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

    public String getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }

    public Long getOriginId() {
        return originId;
    }

    public void setOriginId(Long originId) {
        this.originId = originId;
    }

    public String getOriginName() {
        return originName;
    }

    public void setOriginName(String originName) {
        this.originName = originName;
    }

    public Long getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Long totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Long getReceiveAmount() {
        return receiveAmount;
    }

    public void setReceiveAmount(Long receiveAmount) {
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
                .append("paymentBillId", getPaymentBillId())
                .append("companyId", getCompanyId())
                .append("companyName", getCompanyName())
                .append("paymentType", getPaymentType())
                .append("originId", getOriginId())
                .append("originName", getOriginName())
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
