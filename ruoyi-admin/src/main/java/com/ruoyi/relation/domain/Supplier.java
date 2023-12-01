package com.ruoyi.relation.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 供应商对象 jiayuhua_supplier
 * 
 * @author hongru
 * @date 2023-12-01
 */
public class Supplier extends BaseEntity{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 单位名称 */
    @Excel(name = "单位名称")
    private String unitName;

    /** 税号 */
    @Excel(name = "税号")
    private String taxId;

    /** 统一社会信用代码 */
    @Excel(name = "统一社会信用代码")
    private String unifiedSocialCreditCode;

    /** 注册地址 */
    @Excel(name = "注册地址")
    private String registeredAddress;

    /** 注册资金 */
    @Excel(name = "注册资金")
    private String registeredCapital;

    /** 收款人 */
    @Excel(name = "收款人")
    private String payeeName;

    /** 收款账号 */
    @Excel(name = "收款账号")
    private String paymentAccount;

    /** 开户行 */
    @Excel(name = "开户行")
    private String bankName;

    /** 业务联系人 */
    @Excel(name = "业务联系人")
    private String contactPerson;

    /** 业务联电话 */
    @Excel(name = "业务联电话")
    private String contactNumber;

    /** 责任人ID */
    private Long responsible;

    /** 我司责任人 */
    @Excel(name = "我司责任人")
    private String responsibleName;

    /** 对账联系人 */
    @Excel(name = "对账联系人")
    private String reconciliationContact;

    /** 对账联系电话 */
    @Excel(name = "对账联系电话")
    private String reconciliationContactNumber;

    /** 电子邮箱 */
    @Excel(name = "电子邮箱")
    private String receivingEmail;

    /** 传真电话 */
    @Excel(name = "传真电话")
    private String fax;

    /** 开票信息 */
    @Excel(name = "开票信息")
    private String billingInfo;

    /** 开票电话 */
    @Excel(name = "开票电话")
    private String billingPhone;

    /** 营业执照到期时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "营业执照到期时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date businessLicenseExpirationDate;

    /** 委托书到期时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "委托书到期时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date powerOfAttorneyExpires;

    /** 附件1 */
    @Excel(name = "附件1")
    private String appendix1;

    /** 附件2 */
    @Excel(name = "附件2")
    private String appendix2;

    /** 附件3 */
    @Excel(name = "附件3")
    private String appendix3;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setUnitName(String unitName){
        this.unitName = unitName;
    }

    public String getUnitName(){
        return unitName;
    }
    public void setTaxId(String taxId){
        this.taxId = taxId;
    }

    public String getTaxId(){
        return taxId;
    }
    public void setUnifiedSocialCreditCode(String unifiedSocialCreditCode){
        this.unifiedSocialCreditCode = unifiedSocialCreditCode;
    }

    public String getUnifiedSocialCreditCode(){
        return unifiedSocialCreditCode;
    }
    public void setRegisteredAddress(String registeredAddress){
        this.registeredAddress = registeredAddress;
    }

    public String getRegisteredAddress(){
        return registeredAddress;
    }
    public void setRegisteredCapital(String registeredCapital){
        this.registeredCapital = registeredCapital;
    }

    public String getRegisteredCapital(){
        return registeredCapital;
    }
    public void setPayeeName(String payeeName){
        this.payeeName = payeeName;
    }

    public String getPayeeName(){
        return payeeName;
    }
    public void setPaymentAccount(String paymentAccount){
        this.paymentAccount = paymentAccount;
    }

    public String getPaymentAccount(){
        return paymentAccount;
    }
    public void setBankName(String bankName){
        this.bankName = bankName;
    }

    public String getBankName(){
        return bankName;
    }
    public void setContactPerson(String contactPerson){
        this.contactPerson = contactPerson;
    }

    public String getContactPerson(){
        return contactPerson;
    }
    public void setContactNumber(String contactNumber){
        this.contactNumber = contactNumber;
    }

    public String getContactNumber(){
        return contactNumber;
    }
    public void setResponsible(Long responsible){
        this.responsible = responsible;
    }

    public Long getResponsible(){
        return responsible;
    }
    public void setResponsibleName(String responsibleName){
        this.responsibleName = responsibleName;
    }

    public String getResponsibleName(){
        return responsibleName;
    }
    public void setReconciliationContact(String reconciliationContact){
        this.reconciliationContact = reconciliationContact;
    }

    public String getReconciliationContact(){
        return reconciliationContact;
    }
    public void setReconciliationContactNumber(String reconciliationContactNumber){
        this.reconciliationContactNumber = reconciliationContactNumber;
    }

    public String getReconciliationContactNumber(){
        return reconciliationContactNumber;
    }
    public void setReceivingEmail(String receivingEmail){
        this.receivingEmail = receivingEmail;
    }

    public String getReceivingEmail(){
        return receivingEmail;
    }
    public void setFax(String fax){
        this.fax = fax;
    }

    public String getFax(){
        return fax;
    }
    public void setBillingInfo(String billingInfo){
        this.billingInfo = billingInfo;
    }

    public String getBillingInfo(){
        return billingInfo;
    }
    public void setBillingPhone(String billingPhone){
        this.billingPhone = billingPhone;
    }

    public String getBillingPhone(){
        return billingPhone;
    }
    public void setBusinessLicenseExpirationDate(Date businessLicenseExpirationDate){
        this.businessLicenseExpirationDate = businessLicenseExpirationDate;
    }

    public Date getBusinessLicenseExpirationDate(){
        return businessLicenseExpirationDate;
    }
    public void setPowerOfAttorneyExpires(Date powerOfAttorneyExpires){
        this.powerOfAttorneyExpires = powerOfAttorneyExpires;
    }

    public Date getPowerOfAttorneyExpires(){
        return powerOfAttorneyExpires;
    }
    public void setAppendix1(String appendix1){
        this.appendix1 = appendix1;
    }

    public String getAppendix1(){
        return appendix1;
    }
    public void setAppendix2(String appendix2){
        this.appendix2 = appendix2;
    }

    public String getAppendix2(){
        return appendix2;
    }
    public void setAppendix3(String appendix3){
        this.appendix3 = appendix3;
    }

    public String getAppendix3(){
        return appendix3;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("unitName", getUnitName())
            .append("taxId", getTaxId())
            .append("unifiedSocialCreditCode", getUnifiedSocialCreditCode())
            .append("registeredAddress", getRegisteredAddress())
            .append("registeredCapital", getRegisteredCapital())
            .append("payeeName", getPayeeName())
            .append("paymentAccount", getPaymentAccount())
            .append("bankName", getBankName())
            .append("contactPerson", getContactPerson())
            .append("contactNumber", getContactNumber())
            .append("responsible", getResponsible())
            .append("responsibleName", getResponsibleName())
            .append("reconciliationContact", getReconciliationContact())
            .append("reconciliationContactNumber", getReconciliationContactNumber())
            .append("receivingEmail", getReceivingEmail())
            .append("fax", getFax())
            .append("billingInfo", getBillingInfo())
            .append("billingPhone", getBillingPhone())
            .append("businessLicenseExpirationDate", getBusinessLicenseExpirationDate())
            .append("powerOfAttorneyExpires", getPowerOfAttorneyExpires())
            .append("appendix1", getAppendix1())
            .append("appendix2", getAppendix2())
            .append("appendix3", getAppendix3())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
