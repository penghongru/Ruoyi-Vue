package com.ruoyi.sell.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.basic.service.impl.AppendixSource;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 销售客户对象 jiayuhua_customer
 *
 * @author hongru
 * @date 2023-12-10
 */
public class Customer extends BaseEntity implements AppendixSource {
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 名称 */
    @Excel(name = "名称")
    private String name;

    /** 税号 */
    @Excel(name = "税号")
    private String taxId;

    /** 信用代码 */
    @Excel(name = "信用代码")
    private String creditId;

    /** 注册地址 */
    @Excel(name = "注册地址")
    private String registerAddress;

    /** 注册资金 */
    @Excel(name = "注册资金")
    private String registerCapital;

    /** 收款人 */
    @Excel(name = "收款人")
    private String collectionName;

    /** 收款账户 */
    @Excel(name = "收款账户")
    private String collectionAccount;

    /** 开户行名称 */
    @Excel(name = "开户行名称")
    private String bankName;

    /** 我司负责人id */
    @Excel(name = "我司负责人id")
    private Long principal;

    /** 业务联系人 */
    @Excel(name = "业务联系人")
    private String businessContract;

    /** 业务联系电话 */
    @Excel(name = "业务联系电话")
    private String businessContractTel;

    /** 业务负责人 */
    @Excel(name = "业务负责人")
    private String businessPrincipal;

    /** 业务负责电话 */
    @Excel(name = "业务负责电话")
    private String businessPrincipalTel;

    /** 对账联系人 */
    @Excel(name = "对账联系人")
    private String statementContract;

    /** 对账联系电话 */
    @Excel(name = "对账联系电话")
    private String statementTel;

    /** 邮箱 */
    @Excel(name = "邮箱")
    private String email;

    /** 传真 */
    @Excel(name = "传真")
    private String fax;

    /** 开票名称 */
    @Excel(name = "开票名称")
    private String invoiceName;

    /** 开票税号 */
    @Excel(name = "开票税号")
    private String invoiceTaxId;

    /** 开票地址 */
    @Excel(name = "开票地址")
    private String invoiceAddress;

    /** 开票电话 */
    @Excel(name = "开票电话")
    private String invoiceTel;

    /** 账期 */
    @Excel(name = "账期")
    private String accountPeriod;

    /** 收货地址 */
    @Excel(name = "收货地址")
    private String shipAddress;

    /** 送货片区港口id */
    @Excel(name = "送货片区港口id")
    private Long shipPortId;

    /** 授信额度 */
    @Excel(name = "授信额度")
    private String creditLine;

    /** 执照到期时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "执照到期时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date licenseExpiry;

    /** 委托到期时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "委托到期时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date entrustExpiry;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }
    public void setTaxId(String taxId){
        this.taxId = taxId;
    }

    public String getTaxId(){
        return taxId;
    }
    public void setCreditId(String creditId){
        this.creditId = creditId;
    }

    public String getCreditId(){
        return creditId;
    }
    public void setRegisterAddress(String registerAddress){
        this.registerAddress = registerAddress;
    }

    public String getRegisterAddress(){
        return registerAddress;
    }
    public void setRegisterCapital(String registerCapital){
        this.registerCapital = registerCapital;
    }

    public String getRegisterCapital(){
        return registerCapital;
    }
    public void setCollectionName(String collectionName){
        this.collectionName = collectionName;
    }

    public String getCollectionName(){
        return collectionName;
    }
    public void setCollectionAccount(String collectionAccount){
        this.collectionAccount = collectionAccount;
    }

    public String getCollectionAccount(){
        return collectionAccount;
    }
    public void setBankName(String bankName){
        this.bankName = bankName;
    }

    public String getBankName(){
        return bankName;
    }
    public void setPrincipal(Long principal){
        this.principal = principal;
    }

    public Long getPrincipal(){
        return principal;
    }
    public void setBusinessContract(String businessContract){
        this.businessContract = businessContract;
    }

    public String getBusinessContract(){
        return businessContract;
    }
    public void setBusinessContractTel(String businessContractTel){
        this.businessContractTel = businessContractTel;
    }

    public String getBusinessContractTel(){
        return businessContractTel;
    }
    public void setBusinessPrincipal(String businessPrincipal){
        this.businessPrincipal = businessPrincipal;
    }

    public String getBusinessPrincipal(){
        return businessPrincipal;
    }
    public void setBusinessPrincipalTel(String businessPrincipalTel){
        this.businessPrincipalTel = businessPrincipalTel;
    }

    public String getBusinessPrincipalTel(){
        return businessPrincipalTel;
    }
    public void setStatementContract(String statementContract){
        this.statementContract = statementContract;
    }

    public String getStatementContract(){
        return statementContract;
    }
    public void setStatementTel(String statementTel){
        this.statementTel = statementTel;
    }

    public String getStatementTel(){
        return statementTel;
    }
    public void setEmail(String email){
        this.email = email;
    }

    public String getEmail(){
        return email;
    }
    public void setFax(String fax){
        this.fax = fax;
    }

    public String getFax(){
        return fax;
    }
    public void setInvoiceName(String invoiceName){
        this.invoiceName = invoiceName;
    }

    public String getInvoiceName(){
        return invoiceName;
    }
    public void setInvoiceTaxId(String invoiceTaxId){
        this.invoiceTaxId = invoiceTaxId;
    }

    public String getInvoiceTaxId(){
        return invoiceTaxId;
    }
    public void setInvoiceAddress(String invoiceAddress){
        this.invoiceAddress = invoiceAddress;
    }

    public String getInvoiceAddress(){
        return invoiceAddress;
    }
    public void setInvoiceTel(String invoiceTel){
        this.invoiceTel = invoiceTel;
    }

    public String getInvoiceTel(){
        return invoiceTel;
    }
    public void setAccountPeriod(String accountPeriod){
        this.accountPeriod = accountPeriod;
    }

    public String getAccountPeriod(){
        return accountPeriod;
    }
    public void setShipAddress(String shipAddress){
        this.shipAddress = shipAddress;
    }

    public String getShipAddress(){
        return shipAddress;
    }
    public void setShipPortId(Long shipPortId){
        this.shipPortId = shipPortId;
    }

    public Long getShipPortId(){
        return shipPortId;
    }
    public void setCreditLine(String creditLine){
        this.creditLine = creditLine;
    }

    public String getCreditLine(){
        return creditLine;
    }
    public void setLicenseExpiry(Date licenseExpiry){
        this.licenseExpiry = licenseExpiry;
    }

    public Date getLicenseExpiry(){
        return licenseExpiry;
    }
    public void setEntrustExpiry(Date entrustExpiry){
        this.entrustExpiry = entrustExpiry;
    }

    public Date getEntrustExpiry(){
        return entrustExpiry;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("name", getName())
                .append("taxId", getTaxId())
                .append("creditId", getCreditId())
                .append("registerAddress", getRegisterAddress())
                .append("registerCapital", getRegisterCapital())
                .append("collectionName", getCollectionName())
                .append("collectionAccount", getCollectionAccount())
                .append("bankName", getBankName())
                .append("principal", getPrincipal())
                .append("businessContract", getBusinessContract())
                .append("businessContractTel", getBusinessContractTel())
                .append("businessPrincipal", getBusinessPrincipal())
                .append("businessPrincipalTel", getBusinessPrincipalTel())
                .append("statementContract", getStatementContract())
                .append("statementTel", getStatementTel())
                .append("email", getEmail())
                .append("fax", getFax())
                .append("invoiceName", getInvoiceName())
                .append("invoiceTaxId", getInvoiceTaxId())
                .append("invoiceAddress", getInvoiceAddress())
                .append("invoiceTel", getInvoiceTel())
                .append("accountPeriod", getAccountPeriod())
                .append("shipAddress", getShipAddress())
                .append("shipPortId", getShipPortId())
                .append("creditLine", getCreditLine())
                .append("licenseExpiry", getLicenseExpiry())
                .append("entrustExpiry", getEntrustExpiry())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
