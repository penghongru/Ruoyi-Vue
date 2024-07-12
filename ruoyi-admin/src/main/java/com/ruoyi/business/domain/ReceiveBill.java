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
 * 收款单对象 jiayuhua_receive_bill
 *
 * @author hongru
 * @date 2024-07-12
 */
@ApiModel(value = "收款单")
public class ReceiveBill extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "收款单ID")
    private Long receiveBillId;

    @Excel(name = "来源id")
    @ApiModelProperty(value = "来源id")
    private Long originId;

    @Excel(name = "来源名称")
    @ApiModelProperty(value = "来源名称")
    private String originName;

    @Excel(name = "收款公司id")
    @ApiModelProperty(value = "收款公司id")
    private Long companyId;

    @Excel(name = "收款公司名称")
    @ApiModelProperty(value = "收款公司名称")
    private String companyName;

    @Excel(name = "收款单状态")
    @ApiModelProperty(value = "收款单状态")
    private String receiveStatus;

    @Excel(name = "收款账户id")
    @ApiModelProperty(value = "收款账户id")
    private Long receiveAccountId;

    @Excel(name = "收款账户")
    @ApiModelProperty(value = "收款账户")
    private String receiveAccount;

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

    @Excel(name = "收款分类")
    @ApiModelProperty(value = "收款分类")
    private String receiveType;

    @Excel(name = "制单人")
    @ApiModelProperty(value = "制单人")
    private String documenter;

    @Excel(name = "制单人id")
    @ApiModelProperty(value = "制单人id")
    private Long documenterId;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "收款截止日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "收款截止日期")
    private Date endDate;

    @Excel(name = "付款人银行")
    @ApiModelProperty(value = "付款人银行")
    private String payingBank;

    public void setReceiveBillId(Long receiveBillId) {
        this.receiveBillId = receiveBillId;
    }

    public Long getReceiveBillId() {
        return receiveBillId;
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
    public void setReceiveStatus(String receiveStatus) {
        this.receiveStatus = receiveStatus;
    }

    public String getReceiveStatus() {
        return receiveStatus;
    }
    public void setReceiveAccountId(Long receiveAccountId) {
        this.receiveAccountId = receiveAccountId;
    }

    public Long getReceiveAccountId() {
        return receiveAccountId;
    }
    public void setReceiveAccount(String receiveAccount) {
        this.receiveAccount = receiveAccount;
    }

    public String getReceiveAccount() {
        return receiveAccount;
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
    public void setReceiveType(String receiveType) {
        this.receiveType = receiveType;
    }

    public String getReceiveType() {
        return receiveType;
    }
    public void setDocumenter(String documenter) {
        this.documenter = documenter;
    }

    public String getDocumenter() {
        return documenter;
    }
    public void setDocumenterId(Long documenterId) {
        this.documenterId = documenterId;
    }

    public Long getDocumenterId() {
        return documenterId;
    }
    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public Date getEndDate() {
        return endDate;
    }
    public void setPayingBank(String payingBank) {
        this.payingBank = payingBank;
    }

    public String getPayingBank() {
        return payingBank;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("receiveBillId", getReceiveBillId())
                .append("originId", getOriginId())
                .append("originName", getOriginName())
                .append("companyId", getCompanyId())
                .append("companyName", getCompanyName())
                .append("receiveStatus", getReceiveStatus())
                .append("receiveAccountId", getReceiveAccountId())
                .append("receiveAccount", getReceiveAccount())
                .append("totalAmount", getTotalAmount())
                .append("receiveAmount", getReceiveAmount())
                .append("billStatus", getBillStatus())
                .append("billDate", getBillDate())
                .append("receiveType", getReceiveType())
                .append("documenter", getDocumenter())
                .append("documenterId", getDocumenterId())
                .append("endDate", getEndDate())
                .append("payingBank", getPayingBank())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
