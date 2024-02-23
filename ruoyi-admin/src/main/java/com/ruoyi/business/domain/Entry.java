package com.ruoyi.business.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 入境信息对象 hki_entry
 *
 * @author hongru
 * @date 2024-01-05
 */
public class Entry extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 入境id
     */
    @Excel(name = "入境信息ID")
    private Long entryId;

    /**
     * 客户id
     */
    private Long customerId;

    @Excel(name = "客户名称")
    private String customerName;
    /**
     * 手机号码
     */
    @Excel(name = "手机号码")
    private String customerPhone;

    /**
     * 车牌号
     */
    @Excel(name = "车牌号")
    private String numberPlate;

    /**
     * 入境日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "入境日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date entryDate;

    /**
     * 离境日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "离境日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date leaveDate;

    /**
     * 验车状态
     */
    @Excel(name = "验车状态")
    private String checkStatus;

    /**
     * 保险状态
     */
    @Excel(name = "保险状态")
    private String policyStatus;

    /**
     * 保单号
     */
    @Excel(name = "保单号")
    private String policyNumber;

    /**
     * 保险截止日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "保险截止日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date policyEndDate;

    /**
     * 下次验单日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "下次验单日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date nextCheckDate;

    public void setEntryId(Long entryId) {
        this.entryId = entryId;
    }

    public Long getEntryId() {
        return entryId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setNumberPlate(String numberPlate) {
        this.numberPlate = numberPlate;
    }

    public String getNumberPlate() {
        return numberPlate;
    }

    public void setEntryDate(Date entryDate) {
        this.entryDate = entryDate;
    }

    public Date getEntryDate() {
        return entryDate;
    }

    public void setLeaveDate(Date leaveDate) {
        this.leaveDate = leaveDate;
    }

    public Date getLeaveDate() {
        return leaveDate;
    }

    public void setCheckStatus(String checkStatus) {
        this.checkStatus = checkStatus;
    }

    public String getCheckStatus() {
        return checkStatus;
    }

    public void setPolicyStatus(String policyStatus) {
        this.policyStatus = policyStatus;
    }

    public String getPolicyStatus() {
        return policyStatus;
    }

    public void setPolicyNumber(String policyNumber) {
        this.policyNumber = policyNumber;
    }

    public String getPolicyNumber() {
        return policyNumber;
    }

    public void setPolicyEndDate(Date policyEndDate) {
        this.policyEndDate = policyEndDate;
    }

    public Date getPolicyEndDate() {
        return policyEndDate;
    }

    public void setNextCheckDate(Date nextCheckDate) {
        this.nextCheckDate = nextCheckDate;
    }

    public Date getNextCheckDate() {
        return nextCheckDate;
    }


    public Entry convert() {
        switch (this.getCheckStatus()) {
            case "0":
                this.setCheckStatus("未验车");
                break;
            case "1":
                this.setCheckStatus("已验车");
        }
        switch (this.getPolicyStatus()) {
            case "0":
                this.setPolicyStatus("未保险");
                break;
            case "1":
                this.setPolicyStatus("已保险");
                break;
        }
        return this;
    }

    public Entry unConvert() {
        switch (this.getCheckStatus()) {
            case "未验车":
                this.setCheckStatus("0");
                break;
            case "已验车":
                this.setCheckStatus("1");
        }
        switch (this.getPolicyStatus()) {
            case "未保险":
                this.setPolicyStatus("0");
                break;
            case "已保险":
                this.setPolicyStatus("1");
                break;
        }
        return this;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("entryId", getEntryId())
                .append("customerId", getCustomerId())
                .append("numberPlate", getNumberPlate())
                .append("entryDate", getEntryDate())
                .append("leaveDate", getLeaveDate())
                .append("checkStatus", getCheckStatus())
                .append("policyStatus", getPolicyStatus())
                .append("policyNumber", getPolicyNumber())
                .append("policyEndDate", getPolicyEndDate())
                .append("nextCheckDate", getNextCheckDate())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }


    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }
}
