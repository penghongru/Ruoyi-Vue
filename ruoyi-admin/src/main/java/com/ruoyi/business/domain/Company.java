package com.ruoyi.business.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 公司对象 jiayuhua_company
 *
 * @author hongru
 * @date 2024-03-01
 */
public class Company extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 公司ID
     */
    private Long companyId;

    /**
     * 公司类型: 0-供应商;1-融资单位;2-车队;3-船务公司;4-订舱代理公司;5-衡重公司;6-仓储公司;7-保险公司;8-港口;9-销售客户
     */
    @Excel(name = "公司类型: 0-供应商;1-融资单位;2-车队;3-船务公司;4-订舱代理公司;5-衡重公司;6-仓储公司;7-保险公司;8-港口;9-销售客户")
    private String companyType;

    /**
     * 公司性质: 0-民办;1-国企;2-个人
     */
    @Excel(name = "公司性质: 0-民办;1-国企;2-个人")
    private String companyNature;

    /**
     * 收款账户
     */
    @Excel(name = "收款账户")
    private String bankAccount;

    /**
     * 收款账户名称
     */
    @Excel(name = "收款账户名称")
    private String bankName;

    /**
     * 收款账户开户行
     */
    @Excel(name = "收款账户开户行")
    private String bankCreate;

    /**
     * 税号
     */
    @Excel(name = "税号")
    private String taxId;

    /**
     * 公司名称
     */
    @Excel(name = "公司名称")
    private String companyName;

    /**
     * 有效期类型: 0-到期失效;1-长期
     */
    @Excel(name = "有效期类型: 0-到期失效;1-长期")
    private String availableType;

    /**
     * 到期时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "到期时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date availableDate;

    /**
     * 注册资金
     */
    @Excel(name = "注册资金")
    private String registerCapital;

    /**
     * 法人
     */
    @Excel(name = "法人")
    private String legalPerson;

    /**
     * 注册地址
     */
    @Excel(name = "注册地址")
    private String registerAddress;

    /**
     * 注册时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "注册时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date registerTime;

    /**
     * 业务联系人
     */
    @Excel(name = "业务联系人")
    private String businessContract;

    /**
     * 业务联系电话
     */
    @Excel(name = "业务联系电话")
    private String businessPhone;

    /**
     * 财务联系人
     */
    @Excel(name = "财务联系人")
    private String financeContract;

    /**
     * 财务联系电话
     */
    @Excel(name = "财务联系电话")
    private String financePhone;

    /**
     * 邮箱
     */
    @Excel(name = "邮箱")
    private String email;

    /**
     * 邮寄地址
     */
    @Excel(name = "邮寄地址")
    private String mainAddress;

    /**
     * 传真
     */
    @Excel(name = "传真")
    private String fax;

    /**
     * 我司负责人id
     */
    @Excel(name = "我司负责人id")
    private Long responsePersonId;

    /**
     * 我司负责人名称
     */
    @Excel(name = "我司负责人名称")
    private String responsePersonName;

    /**
     * 所属: 0-北方;1-南方
     */
    @Excel(name = "所属: 0-北方;1-南方")
    private String belong;

    /**
     * 所属销售片区id
     */
    @Excel(name = "所属销售片区id")
    private Long saleAreaId;

    /**
     * 所属销售片区名称
     */
    @Excel(name = "所属销售片区名称")
    private String saleAreaName;

    /**
     * 协议有效期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "协议有效期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date agreementAvailableDate;

    /**
     * 付款委托有效期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "付款委托有效期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date paymentAvailableDate;

    /**
     * 道路运输许可
     */
    @Excel(name = "道路运输许可")
    private String roadTransportPermit;

    /**
     * 粮食收购许可
     */
    @Excel(name = "粮食收购许可")
    private String grainPurchasePermit;

    /**
     * 粮食收购许可有效期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "粮食收购许可有效期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date grainPurchasePermitDate;

    /**
     * 销售客户授信额度
     */
    @Excel(name = "销售客户授信额度")
    private Long creditsAmount;

    /**
     * 销售客户所属区域港口id
     */
    @Excel(name = "销售客户所属区域港口id")
    private Long portId;

    /**
     * 销售客户所属区域港口名称
     */
    @Excel(name = "销售客户所属区域港口名称")
    private String portName;

    /**
     * 附件信息
     */
    private String extra;

    public Long getCompanyId() {
        return companyId;
    }

    public void setCompanyId(Long companyId) {
        this.companyId = companyId;
    }

    public String getCompanyType() {
        return companyType;
    }

    public void setCompanyType(String companyType) {
        this.companyType = companyType;
    }

    public String getCompanyNature() {
        return companyNature;
    }

    public void setCompanyNature(String companyNature) {
        this.companyNature = companyNature;
    }

    public String getBankAccount() {
        return bankAccount;
    }

    public void setBankAccount(String bankAccount) {
        this.bankAccount = bankAccount;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getBankCreate() {
        return bankCreate;
    }

    public void setBankCreate(String bankCreate) {
        this.bankCreate = bankCreate;
    }

    public String getTaxId() {
        return taxId;
    }

    public void setTaxId(String taxId) {
        this.taxId = taxId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getAvailableType() {
        return availableType;
    }

    public void setAvailableType(String availableType) {
        this.availableType = availableType;
    }

    public Date getAvailableDate() {
        return availableDate;
    }

    public void setAvailableDate(Date availableDate) {
        this.availableDate = availableDate;
    }

    public String getRegisterCapital() {
        return registerCapital;
    }

    public void setRegisterCapital(String registerCapital) {
        this.registerCapital = registerCapital;
    }

    public String getLegalPerson() {
        return legalPerson;
    }

    public void setLegalPerson(String legalPerson) {
        this.legalPerson = legalPerson;
    }

    public String getRegisterAddress() {
        return registerAddress;
    }

    public void setRegisterAddress(String registerAddress) {
        this.registerAddress = registerAddress;
    }

    public Date getRegisterTime() {
        return registerTime;
    }

    public void setRegisterTime(Date registerTime) {
        this.registerTime = registerTime;
    }

    public String getBusinessContract() {
        return businessContract;
    }

    public void setBusinessContract(String businessContract) {
        this.businessContract = businessContract;
    }

    public String getBusinessPhone() {
        return businessPhone;
    }

    public void setBusinessPhone(String businessPhone) {
        this.businessPhone = businessPhone;
    }

    public String getFinanceContract() {
        return financeContract;
    }

    public void setFinanceContract(String financeContract) {
        this.financeContract = financeContract;
    }

    public String getFinancePhone() {
        return financePhone;
    }

    public void setFinancePhone(String financePhone) {
        this.financePhone = financePhone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMainAddress() {
        return mainAddress;
    }

    public void setMainAddress(String mainAddress) {
        this.mainAddress = mainAddress;
    }

    public String getFax() {
        return fax;
    }

    public void setFax(String fax) {
        this.fax = fax;
    }

    public Long getResponsePersonId() {
        return responsePersonId;
    }

    public void setResponsePersonId(Long responsePersonId) {
        this.responsePersonId = responsePersonId;
    }

    public String getResponsePersonName() {
        return responsePersonName;
    }

    public void setResponsePersonName(String responsePersonName) {
        this.responsePersonName = responsePersonName;
    }

    public String getBelong() {
        return belong;
    }

    public void setBelong(String belong) {
        this.belong = belong;
    }

    public Long getSaleAreaId() {
        return saleAreaId;
    }

    public void setSaleAreaId(Long saleAreaId) {
        this.saleAreaId = saleAreaId;
    }

    public String getSaleAreaName() {
        return saleAreaName;
    }

    public void setSaleAreaName(String saleAreaName) {
        this.saleAreaName = saleAreaName;
    }

    public Date getAgreementAvailableDate() {
        return agreementAvailableDate;
    }

    public void setAgreementAvailableDate(Date agreementAvailableDate) {
        this.agreementAvailableDate = agreementAvailableDate;
    }

    public Date getPaymentAvailableDate() {
        return paymentAvailableDate;
    }

    public void setPaymentAvailableDate(Date paymentAvailableDate) {
        this.paymentAvailableDate = paymentAvailableDate;
    }

    public String getRoadTransportPermit() {
        return roadTransportPermit;
    }

    public void setRoadTransportPermit(String roadTransportPermit) {
        this.roadTransportPermit = roadTransportPermit;
    }

    public String getGrainPurchasePermit() {
        return grainPurchasePermit;
    }

    public void setGrainPurchasePermit(String grainPurchasePermit) {
        this.grainPurchasePermit = grainPurchasePermit;
    }

    public Date getGrainPurchasePermitDate() {
        return grainPurchasePermitDate;
    }

    public void setGrainPurchasePermitDate(Date grainPurchasePermitDate) {
        this.grainPurchasePermitDate = grainPurchasePermitDate;
    }

    public Long getCreditsAmount() {
        return creditsAmount;
    }

    public void setCreditsAmount(Long creditsAmount) {
        this.creditsAmount = creditsAmount;
    }

    public Long getPortId() {
        return portId;
    }

    public void setPortId(Long portId) {
        this.portId = portId;
    }

    public String getPortName() {
        return portName;
    }

    public void setPortName(String portName) {
        this.portName = portName;
    }

    public String getExtra() {
        return extra;
    }

    public void setExtra(String extra) {
        this.extra = extra;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("companyId", getCompanyId())
                .append("companyType", getCompanyType())
                .append("companyNature", getCompanyNature())
                .append("bankAccount", getBankAccount())
                .append("bankName", getBankName())
                .append("bankCreate", getBankCreate())
                .append("taxId", getTaxId())
                .append("companyName", getCompanyName())
                .append("availableType", getAvailableType())
                .append("availableDate", getAvailableDate())
                .append("registerCapital", getRegisterCapital())
                .append("legalPerson", getLegalPerson())
                .append("registerAddress", getRegisterAddress())
                .append("registerTime", getRegisterTime())
                .append("businessContract", getBusinessContract())
                .append("businessPhone", getBusinessPhone())
                .append("financeContract", getFinanceContract())
                .append("financePhone", getFinancePhone())
                .append("email", getEmail())
                .append("mainAddress", getMainAddress())
                .append("fax", getFax())
                .append("responsePersonId", getResponsePersonId())
                .append("responsePersonName", getResponsePersonName())
                .append("belong", getBelong())
                .append("saleAreaId", getSaleAreaId())
                .append("saleAreaName", getSaleAreaName())
                .append("agreementAvailableDate", getAgreementAvailableDate())
                .append("paymentAvailableDate", getPaymentAvailableDate())
                .append("roadTransportPermit", getRoadTransportPermit())
                .append("grainPurchasePermit", getGrainPurchasePermit())
                .append("grainPurchasePermitDate", getGrainPurchasePermitDate())
                .append("creditsAmount", getCreditsAmount())
                .append("portId", getPortId())
                .append("portName", getPortName())
                .append("extra", getExtra())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
