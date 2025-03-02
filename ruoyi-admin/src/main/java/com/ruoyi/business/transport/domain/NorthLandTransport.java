package com.ruoyi.business.transport.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 北方运输车队对象 jyh_north_land_transport
 * 
 * @author hongru
 * @date 2025-03-02
 */
@ApiModel(value = "北方运输车队")
public class NorthLandTransport extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "北方运输车队编号")
    private Long id;

    @Excel(name = "北方运输车队编码")
    @ApiModelProperty(value = "北方运输车队编码")
    private String code;

    @Excel(name = "北方运输车队名称")
    @ApiModelProperty(value = "北方运输车队名称")
    private String name;

    @Excel(name = "业务联系人")
    @ApiModelProperty(value = "业务联系人")
    private String businessCharger;

    @Excel(name = "业务联系电话")
    @ApiModelProperty(value = "业务联系电话")
    private String businessPhone;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "委托到期时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "委托到期时间")
    private Date entrustExpireTime;

    @Excel(name = "单位负责人编号")
    @ApiModelProperty(value = "单位负责人编号")
    private Long unitChargerId;

    @Excel(name = "单位负责人姓名")
    @ApiModelProperty(value = "单位负责人姓名")
    private String unitChargerName;

    @Excel(name = "附件")
    @ApiModelProperty(value = "附件")
    private String appendix;

    @Excel(name = "收款账户名称")
    @ApiModelProperty(value = "收款账户名称")
    private String receiveName;

    @Excel(name = "收款账户")
    @ApiModelProperty(value = "收款账户")
    private String receiveAccount;

    @Excel(name = "开户银行")
    @ApiModelProperty(value = "开户银行")
    private String openBank;

    @Excel(name = "法人")
    @ApiModelProperty(value = "法人")
    private String ledgePerson;

    @Excel(name = "税号,统一社会信用代码", readConverterExp = "或=身份证号")
    @ApiModelProperty(value = "税号,统一社会信用代码（或身份证号）")
    private String taxId;

    @Excel(name = "注册地址")
    @ApiModelProperty(value = "注册地址")
    private String registerAddress;

    @Excel(name = "注册资金")
    @ApiModelProperty(value = "注册资金")
    private String registerCapital;

    @Excel(name = "实缴资金")
    @ApiModelProperty(value = "实缴资金")
    private String paidRegisterCapital;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "营业执照过期时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "营业执照过期时间")
    private Date licenseExpireTime;

    @Excel(name = "开票类型")
    @ApiModelProperty(value = "开票类型")
    private String billType;

    @Excel(name = "开票税点")
    @ApiModelProperty(value = "开票税点")
    private Double billTaxRate;

    @Excel(name = "开票收取税点")
    @ApiModelProperty(value = "开票收取税点")
    private Double billRecTaxRate;

    @Excel(name = "对账联系人")
    @ApiModelProperty(value = "对账联系人")
    private String reconcileConnect;

    @Excel(name = "对账联系电话")
    @ApiModelProperty(value = "对账联系电话")
    private String reconcilePhone;

    @Excel(name = "邮箱")
    @ApiModelProperty(value = "邮箱")
    private String email;

    @Excel(name = "传真")
    @ApiModelProperty(value = "传真")
    private String fax;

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
    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    public void setBusinessCharger(String businessCharger) {
        this.businessCharger = businessCharger;
    }

    public String getBusinessCharger() {
        return businessCharger;
    }
    public void setBusinessPhone(String businessPhone) {
        this.businessPhone = businessPhone;
    }

    public String getBusinessPhone() {
        return businessPhone;
    }
    public void setEntrustExpireTime(Date entrustExpireTime) {
        this.entrustExpireTime = entrustExpireTime;
    }

    public Date getEntrustExpireTime() {
        return entrustExpireTime;
    }
    public void setUnitChargerId(Long unitChargerId) {
        this.unitChargerId = unitChargerId;
    }

    public Long getUnitChargerId() {
        return unitChargerId;
    }
    public void setUnitChargerName(String unitChargerName) {
        this.unitChargerName = unitChargerName;
    }

    public String getUnitChargerName() {
        return unitChargerName;
    }
    public void setAppendix(String appendix) {
        this.appendix = appendix;
    }

    public String getAppendix() {
        return appendix;
    }
    public void setReceiveName(String receiveName) {
        this.receiveName = receiveName;
    }

    public String getReceiveName() {
        return receiveName;
    }
    public void setReceiveAccount(String receiveAccount) {
        this.receiveAccount = receiveAccount;
    }

    public String getReceiveAccount() {
        return receiveAccount;
    }
    public void setOpenBank(String openBank) {
        this.openBank = openBank;
    }

    public String getOpenBank() {
        return openBank;
    }
    public void setLedgePerson(String ledgePerson) {
        this.ledgePerson = ledgePerson;
    }

    public String getLedgePerson() {
        return ledgePerson;
    }
    public void setTaxId(String taxId) {
        this.taxId = taxId;
    }

    public String getTaxId() {
        return taxId;
    }
    public void setRegisterAddress(String registerAddress) {
        this.registerAddress = registerAddress;
    }

    public String getRegisterAddress() {
        return registerAddress;
    }
    public void setRegisterCapital(String registerCapital) {
        this.registerCapital = registerCapital;
    }

    public String getRegisterCapital() {
        return registerCapital;
    }
    public void setPaidRegisterCapital(String paidRegisterCapital) {
        this.paidRegisterCapital = paidRegisterCapital;
    }

    public String getPaidRegisterCapital() {
        return paidRegisterCapital;
    }
    public void setLicenseExpireTime(Date licenseExpireTime) {
        this.licenseExpireTime = licenseExpireTime;
    }

    public Date getLicenseExpireTime() {
        return licenseExpireTime;
    }
    public void setBillType(String billType) {
        this.billType = billType;
    }

    public String getBillType() {
        return billType;
    }
    public void setBillTaxRate(Double billTaxRate) {
        this.billTaxRate = billTaxRate;
    }

    public Double getBillTaxRate() {
        return billTaxRate;
    }
    public void setBillRecTaxRate(Double billRecTaxRate) {
        this.billRecTaxRate = billRecTaxRate;
    }

    public Double getBillRecTaxRate() {
        return billRecTaxRate;
    }
    public void setReconcileConnect(String reconcileConnect) {
        this.reconcileConnect = reconcileConnect;
    }

    public String getReconcileConnect() {
        return reconcileConnect;
    }
    public void setReconcilePhone(String reconcilePhone) {
        this.reconcilePhone = reconcilePhone;
    }

    public String getReconcilePhone() {
        return reconcilePhone;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }
    public void setFax(String fax) {
        this.fax = fax;
    }

    public String getFax() {
        return fax;
    }
    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("code", getCode())
            .append("name", getName())
            .append("businessCharger", getBusinessCharger())
            .append("businessPhone", getBusinessPhone())
            .append("entrustExpireTime", getEntrustExpireTime())
            .append("unitChargerId", getUnitChargerId())
            .append("unitChargerName", getUnitChargerName())
            .append("appendix", getAppendix())
            .append("receiveName", getReceiveName())
            .append("receiveAccount", getReceiveAccount())
            .append("openBank", getOpenBank())
            .append("ledgePerson", getLedgePerson())
            .append("taxId", getTaxId())
            .append("registerAddress", getRegisterAddress())
            .append("registerCapital", getRegisterCapital())
            .append("paidRegisterCapital", getPaidRegisterCapital())
            .append("licenseExpireTime", getLicenseExpireTime())
            .append("billType", getBillType())
            .append("billTaxRate", getBillTaxRate())
            .append("billRecTaxRate", getBillRecTaxRate())
            .append("reconcileConnect", getReconcileConnect())
            .append("reconcilePhone", getReconcilePhone())
            .append("email", getEmail())
            .append("fax", getFax())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
