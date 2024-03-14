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
 * 仓储公司对象 jiayuhua_company
 * 
 * @author hongru
 * @date 2024-03-14
 */
@ApiModel(value = "仓储公司")
public class Company extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "公司ID")
    private Long companyId;

    @Excel(name = "公司类型: 0-供应商;1-融资单位;2-车队;3-船务公司;4-订舱代理公司;5-衡重公司;6-仓储公司;7-保险公司;8-港口;9-销售客户")
    @ApiModelProperty(value = "公司类型: 0-供应商;1-融资单位;2-车队;3-船务公司;4-订舱代理公司;5-衡重公司;6-仓储公司;7-保险公司;8-港口;9-销售客户")
    private String companyType;

    @Excel(name = "公司性质: 0-民办;1-国企;2-个人")
    @ApiModelProperty(value = "公司性质: 0-民办;1-国企;2-个人")
    private String companyNature;

    @Excel(name = "收款账户")
    @ApiModelProperty(value = "收款账户")
    private String bankAccount;

    @Excel(name = "收款账户名称")
    @ApiModelProperty(value = "收款账户名称")
    private String bankName;

    @Excel(name = "收款账户开户行")
    @ApiModelProperty(value = "收款账户开户行")
    private String bankCreate;

    @Excel(name = "税号")
    @ApiModelProperty(value = "税号")
    private String taxId;

    @Excel(name = "公司名称")
    @ApiModelProperty(value = "公司名称")
    private String companyName;

    @Excel(name = "有效期类型: 0-到期失效;1-长期")
    @ApiModelProperty(value = "有效期类型: 0-到期失效;1-长期")
    private String availableType;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "到期时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "到期时间")
    private Date availableDate;

    @Excel(name = "注册资金")
    @ApiModelProperty(value = "注册资金")
    private String registerCapital;

    @Excel(name = "法人")
    @ApiModelProperty(value = "法人")
    private String legalPerson;

    @Excel(name = "注册地址")
    @ApiModelProperty(value = "注册地址")
    private String registerAddress;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "注册时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "注册时间")
    private Date registerTime;

    @Excel(name = "业务联系人")
    @ApiModelProperty(value = "业务联系人")
    private String businessContract;

    @Excel(name = "业务联系电话")
    @ApiModelProperty(value = "业务联系电话")
    private String businessPhone;

    @Excel(name = "财务联系人")
    @ApiModelProperty(value = "财务联系人")
    private String financeContract;

    @Excel(name = "财务联系电话")
    @ApiModelProperty(value = "财务联系电话")
    private String financePhone;

    @Excel(name = "邮箱")
    @ApiModelProperty(value = "邮箱")
    private String email;

    @Excel(name = "邮寄地址")
    @ApiModelProperty(value = "邮寄地址")
    private String mainAddress;

    @Excel(name = "传真")
    @ApiModelProperty(value = "传真")
    private String fax;

    @Excel(name = "我司负责人id")
    @ApiModelProperty(value = "我司负责人id")
    private Long responsePersonId;

    @Excel(name = "我司负责人名称")
    @ApiModelProperty(value = "我司负责人名称")
    private String responsePersonName;

    @Excel(name = "所属: 0-北方;1-南方")
    @ApiModelProperty(value = "所属: 0-北方;1-南方")
    private String belong;

    @Excel(name = "所属销售片区id")
    @ApiModelProperty(value = "所属销售片区id")
    private Long saleAreaId;

    @Excel(name = "所属销售片区名称")
    @ApiModelProperty(value = "所属销售片区名称")
    private String saleAreaName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "协议有效期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "协议有效期")
    private Date agreementAvailableDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "付款委托有效期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "付款委托有效期")
    private Date paymentAvailableDate;

    @Excel(name = "道路运输许可")
    @ApiModelProperty(value = "道路运输许可")
    private String roadTransportPermit;

    @Excel(name = "粮食收购许可")
    @ApiModelProperty(value = "粮食收购许可")
    private String grainPurchasePermit;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "粮食收购许可有效期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "粮食收购许可有效期")
    private Date grainPurchasePermitDate;

    @Excel(name = "销售客户授信额度")
    @ApiModelProperty(value = "销售客户授信额度")
    private Long creditsAmount;

    @Excel(name = "销售客户所属区域港口id")
    @ApiModelProperty(value = "销售客户所属区域港口id")
    private Long portId;

    @Excel(name = "销售客户所属区域港口名称")
    @ApiModelProperty(value = "销售客户所属区域港口名称")
    private String portName;

    @ApiModelProperty(value = "附件信息")
    private String extra;

    public void setCompanyId(Long companyId) {
        this.companyId = companyId;
    }

    public Long getCompanyId() {
        return companyId;
    }
    public void setCompanyType(String companyType) {
        this.companyType = companyType;
    }

    public String getCompanyType() {
        return companyType;
    }
    public void setCompanyNature(String companyNature) {
        this.companyNature = companyNature;
    }

    public String getCompanyNature() {
        return companyNature;
    }
    public void setBankAccount(String bankAccount) {
        this.bankAccount = bankAccount;
    }

    public String getBankAccount() {
        return bankAccount;
    }
    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getBankName() {
        return bankName;
    }
    public void setBankCreate(String bankCreate) {
        this.bankCreate = bankCreate;
    }

    public String getBankCreate() {
        return bankCreate;
    }
    public void setTaxId(String taxId) {
        this.taxId = taxId;
    }

    public String getTaxId() {
        return taxId;
    }
    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getCompanyName() {
        return companyName;
    }
    public void setAvailableType(String availableType) {
        this.availableType = availableType;
    }

    public String getAvailableType() {
        return availableType;
    }
    public void setAvailableDate(Date availableDate) {
        this.availableDate = availableDate;
    }

    public Date getAvailableDate() {
        return availableDate;
    }
    public void setRegisterCapital(String registerCapital) {
        this.registerCapital = registerCapital;
    }

    public String getRegisterCapital() {
        return registerCapital;
    }
    public void setLegalPerson(String legalPerson) {
        this.legalPerson = legalPerson;
    }

    public String getLegalPerson() {
        return legalPerson;
    }
    public void setRegisterAddress(String registerAddress) {
        this.registerAddress = registerAddress;
    }

    public String getRegisterAddress() {
        return registerAddress;
    }
    public void setRegisterTime(Date registerTime) {
        this.registerTime = registerTime;
    }

    public Date getRegisterTime() {
        return registerTime;
    }
    public void setBusinessContract(String businessContract) {
        this.businessContract = businessContract;
    }

    public String getBusinessContract() {
        return businessContract;
    }
    public void setBusinessPhone(String businessPhone) {
        this.businessPhone = businessPhone;
    }

    public String getBusinessPhone() {
        return businessPhone;
    }
    public void setFinanceContract(String financeContract) {
        this.financeContract = financeContract;
    }

    public String getFinanceContract() {
        return financeContract;
    }
    public void setFinancePhone(String financePhone) {
        this.financePhone = financePhone;
    }

    public String getFinancePhone() {
        return financePhone;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }
    public void setMainAddress(String mainAddress) {
        this.mainAddress = mainAddress;
    }

    public String getMainAddress() {
        return mainAddress;
    }
    public void setFax(String fax) {
        this.fax = fax;
    }

    public String getFax() {
        return fax;
    }
    public void setResponsePersonId(Long responsePersonId) {
        this.responsePersonId = responsePersonId;
    }

    public Long getResponsePersonId() {
        return responsePersonId;
    }
    public void setResponsePersonName(String responsePersonName) {
        this.responsePersonName = responsePersonName;
    }

    public String getResponsePersonName() {
        return responsePersonName;
    }
    public void setBelong(String belong) {
        this.belong = belong;
    }

    public String getBelong() {
        return belong;
    }
    public void setSaleAreaId(Long saleAreaId) {
        this.saleAreaId = saleAreaId;
    }

    public Long getSaleAreaId() {
        return saleAreaId;
    }
    public void setSaleAreaName(String saleAreaName) {
        this.saleAreaName = saleAreaName;
    }

    public String getSaleAreaName() {
        return saleAreaName;
    }
    public void setAgreementAvailableDate(Date agreementAvailableDate) {
        this.agreementAvailableDate = agreementAvailableDate;
    }

    public Date getAgreementAvailableDate() {
        return agreementAvailableDate;
    }
    public void setPaymentAvailableDate(Date paymentAvailableDate) {
        this.paymentAvailableDate = paymentAvailableDate;
    }

    public Date getPaymentAvailableDate() {
        return paymentAvailableDate;
    }
    public void setRoadTransportPermit(String roadTransportPermit) {
        this.roadTransportPermit = roadTransportPermit;
    }

    public String getRoadTransportPermit() {
        return roadTransportPermit;
    }
    public void setGrainPurchasePermit(String grainPurchasePermit) {
        this.grainPurchasePermit = grainPurchasePermit;
    }

    public String getGrainPurchasePermit() {
        return grainPurchasePermit;
    }
    public void setGrainPurchasePermitDate(Date grainPurchasePermitDate) {
        this.grainPurchasePermitDate = grainPurchasePermitDate;
    }

    public Date getGrainPurchasePermitDate() {
        return grainPurchasePermitDate;
    }
    public void setCreditsAmount(Long creditsAmount) {
        this.creditsAmount = creditsAmount;
    }

    public Long getCreditsAmount() {
        return creditsAmount;
    }
    public void setPortId(Long portId) {
        this.portId = portId;
    }

    public Long getPortId() {
        return portId;
    }
    public void setPortName(String portName) {
        this.portName = portName;
    }

    public String getPortName() {
        return portName;
    }
    public void setExtra(String extra) {
        this.extra = extra;
    }

    public String getExtra() {
        return extra;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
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
