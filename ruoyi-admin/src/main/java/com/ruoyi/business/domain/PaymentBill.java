package com.ruoyi.business.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 付款单对象 jiayuhua_payment_bill
 *
 * @author hongru
 * @date 2024-07-12
 */
@ApiModel(value = "付款单")
public class PaymentBill extends BaseEntity {

    /**
     * 来源类型枚举
     */
    public interface PaymentType {
        String purchaseOrder = "0";
        String storageOrder = "1";
        String outboundOrder = "2";
        String transport = "3";
        String salesOrder = "4";
    }
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "收款单ID")
    private Long paymentBillId;

    @Excel(name = "付款公司id")
    @ApiModelProperty(value = "付款公司id")
    private Long companyId;

    @Excel(name = "付款公司名称")
    @ApiModelProperty(value = "付款公司名称")
    private String companyName;

    @Excel(name = "付款银行")
    @ApiModelProperty(value = "付款银行")
    private String payingBank;

    @Excel(name = "付款类型: 0-采购费用;1-仓库租金;2-入库费用;3-出库费用;4-陆运费用;5-海运费用;6-代订费用;7-港口费用")
    @ApiModelProperty(value = "付款类型: 0-采购费用;1-仓库租金;2-入库费用;3-出库费用;4-陆运费用;5-海运费用;6-代订费用;7-港口费用")
    private String paymentType;

    @Excel(name = "付款单状态")
    @ApiModelProperty(value = "付款单状态")
    private String paymentStatus;

    @Excel(name = "付款账户")
    @ApiModelProperty(value = "付款账户")
    private Long paymentAccountId;

    @Excel(name = "付款账户")
    @ApiModelProperty(value = "付款账户")
    private String paymentAccountName;

    @Excel(name = "账户")
    @ApiModelProperty(value = "账户")
    private String receiveAccount;

    @Excel(name = "收款人")
    @ApiModelProperty(value = "收款人")
    private String receiveAccountOwner;

    @Excel(name = "付款方式")
    @ApiModelProperty(value = "付款方式")
    private String paymentMethod;

    @Excel(name = "制单人")
    @ApiModelProperty(value = "制单人")
    private String documenter;

    @Excel(name = "来源id")
    @ApiModelProperty(value = "来源id")
    private Long originId;

    @Excel(name = "来源名称")
    @ApiModelProperty(value = "来源名称")
    private String originName;

    @Excel(name = "总金额")
    @ApiModelProperty(value = "总金额")
    private Double totalAmount;

    @Excel(name = "已付款金额")
    @ApiModelProperty(value = "已付款金额")
    private Double receiveAmount;

    @Excel(name = "发票状态: 0-未开票;1-已开票")
    @ApiModelProperty(value = "发票状态: 0-未开票;1-已开票")
    private String billStatus;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "开票日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "开票日期")
    private Date billDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "付款截止日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "付款截止日期")
    private Date endDate;

    public void setPaymentBillId(Long paymentBillId) {
        this.paymentBillId = paymentBillId;
    }

    public Long getPaymentBillId() {
        return paymentBillId;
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
    public void setPayingBank(String payingBank) {
        this.payingBank = payingBank;
    }

    public String getPayingBank() {
        return payingBank;
    }
    public void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }

    public String getPaymentType() {
        return paymentType;
    }
    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }
    public void setPaymentAccountId(Long paymentAccountId) {
        this.paymentAccountId = paymentAccountId;
    }

    public Long getPaymentAccountId() {
        return paymentAccountId;
    }
    public void setPaymentAccountName(String paymentAccountName) {
        this.paymentAccountName = paymentAccountName;
    }

    public String getPaymentAccountName() {
        return paymentAccountName;
    }
    public void setReceiveAccount(String receiveAccount) {
        this.receiveAccount = receiveAccount;
    }

    public String getReceiveAccount() {
        return receiveAccount;
    }
    public void setReceiveAccountOwner(String receiveAccountOwner) {
        this.receiveAccountOwner = receiveAccountOwner;
    }

    public String getReceiveAccountOwner() {
        return receiveAccountOwner;
    }
    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }
    public void setDocumenter(String documenter) {
        this.documenter = documenter;
    }

    public String getDocumenter() {
        return documenter;
    }
    public void setOriginId(Long originId) {
        this.originId = originId;
    }

    public Long getOriginId() {
        return originId;
    }
    public void setOriginName(String originName) {
        this.originName = originName;
    }

    public String getOriginName() {
        return originName;
    }
    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }
    public void setReceiveAmount(Double receiveAmount) {
        this.receiveAmount = receiveAmount;
    }

    public Double getReceiveAmount() {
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
                .append("paymentBillId", getPaymentBillId())
                .append("companyId", getCompanyId())
                .append("companyName", getCompanyName())
                .append("payingBank", getPayingBank())
                .append("paymentType", getPaymentType())
                .append("paymentStatus", getPaymentStatus())
                .append("paymentAccountId", getPaymentAccountId())
                .append("paymentAccountName", getPaymentAccountName())
                .append("receiveAccount", getReceiveAccount())
                .append("receiveAccountOwner", getReceiveAccountOwner())
                .append("paymentMethod", getPaymentMethod())
                .append("documenter", getDocumenter())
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
