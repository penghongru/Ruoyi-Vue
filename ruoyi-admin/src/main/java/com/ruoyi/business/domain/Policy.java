package com.ruoyi.business.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 保单对象 hki_policy
 *
 * @author hongru
 * @date 2024-03-22
 */
public class Policy extends BaseEntity{
    private static final long serialVersionUID = 1L;

    /** 保单id */
    private Long policyId;

    /** 保险品牌 */
    @Excel(name = "保险品牌")
    private String policyBrand;

    /** 保险类型 */
    @Excel(name = "保险类型")
    private String policyType;

    /** 保险单号 */
    @Excel(name = "保险单号")
    private String policyNumber;

    /** 投保人姓名 */
    @Excel(name = "投保人姓名")
    private String policyName;

    /** 投保人证件类型 */
    @Excel(name = "投保人证件类型")
    private String policyLicenceType;

    /** 投保人证件号码 */
    @Excel(name = "投保人证件号码")
    private String policyLicence;

    /** 投保人手机号码 */
    @Excel(name = "投保人手机号码")
    private String policyPhone;

    /** 被保险人姓名 */
    @Excel(name = "被保险人姓名")
    private String insuredName;

    /** 被保险人地址 */
    @Excel(name = "被保险人地址")
    private String insuredAddress;

    /** 被保险人联系人 */
    @Excel(name = "被保险人联系人")
    private String insuredContract;

    /** 被保险人联系人电话 */
    @Excel(name = "被保险人联系人电话")
    private String insuredContractPhone;

    /** 被保险人证件类型 */
    @Excel(name = "被保险人证件类型")
    private String insuredLicenceType;

    /** 被保险人证件号码 */
    @Excel(name = "被保险人证件号码")
    private String insuredLicence;

    /** 方案名称 */
    @Excel(name = "方案名称")
    private String schemeName;

    /** 购买份数 */
    @Excel(name = "购买份数")
    private Long buyCopies;

    /** 厂牌型号 */
    @Excel(name = "厂牌型号")
    private String brandModel;

    /** 车牌号 */
    @Excel(name = "车牌号")
    private String plateNumber;

    /** 车架号 */
    @Excel(name = "车架号")
    private String frameNumber;

    /** 发动机号 */
    @Excel(name = "发动机号")
    private String engineNumber;

    /** 核定座位数 */
    @Excel(name = "核定座位数")
    private Long seatsNumber;

    /** 核定载质量 */
    @Excel(name = "核定载质量")
    private String loadQuality;

    /** 排量 */
    @Excel(name = "排量")
    private String displacement;

    /** 功率 */
    @Excel(name = "功率")
    private String power;

    /** 行驶证车主 */
    @Excel(name = "行驶证车主")
    private String drivingLicenseOwner;

    /** 初次登记日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "初次登记日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date registrationDate;

    /** 车辆使用性质 */
    @Excel(name = "车辆使用性质")
    private String vehicleUsageNature;

    /** 所属性质 */
    @Excel(name = "所属性质")
    private String properties;

    /** 机动车种类 */
    @Excel(name = "机动车种类")
    private String motorVehicleType;

    /** 中国境内 */
    @Excel(name = "中国境内")
    private String driveArea;

    /** 新车购置价 */
    @Excel(name = "新车购置价")
    private String newCarPurchasePrice;

    /** 驾驶员一姓名 */
    @Excel(name = "驾驶员一姓名")
    private String driver1;

    /** 驾驶员一驾驶证号 */
    @Excel(name = "驾驶员一驾驶证号")
    private String driver1Licence;

    /** 驾驶人一初次领取驾驶证时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "驾驶人一初次领取驾驶证时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date driver1RegisterDate;

    /** 驾驶人一准架车型 */
    @Excel(name = "驾驶人一准架车型")
    private String driver1AllowType;

    /** 驾驶人一性别 */
    @Excel(name = "驾驶人一性别")
    private String driver1Gender;

    /** 驾驶人一出生年月 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "驾驶人一出生年月", width = 30, dateFormat = "yyyy-MM-dd")
    private Date driver1Birthday;

    /** 驾驶员二姓名 */
    @Excel(name = "驾驶员二姓名")
    private String driver2;

    /** 驾驶员二驾驶证号 */
    @Excel(name = "驾驶员二驾驶证号")
    private String driver2Licence;

    /** 驾驶人二初次领取驾驶证时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "驾驶人二初次领取驾驶证时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date driver2RegisterDate;

    /** 驾驶人二准架车型 */
    @Excel(name = "驾驶人二准架车型")
    private String driver2AllowType;

    /** 驾驶人二性别 */
    @Excel(name = "驾驶人二性别")
    private String driver2Gender;

    /** 驾驶人二出生年月 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "驾驶人二出生年月", width = 30, dateFormat = "yyyy-MM-dd")
    private Date driver2Birthday;

    /** 是否有社保 */
    @Excel(name = "是否有社保")
    private String socialSecurity;

    /** 受益人类型 */
    @Excel(name = "受益人类型")
    private String beneficiaryType;

    /** 保险开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "保险开始时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date policyStartTime;

    /** 保险截止时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "保险截止时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date policyEndTime;

    /** 绝对免赔额 */
    @Excel(name = "绝对免赔额")
    private String absoluteDeductible;

    /** 保险费用(合计) */
    @Excel(name = "保险费用(合计)")
    private String insuranceFee;

    /** 税额 */
    @Excel(name = "税额")
    private String tax;

    /** 救助基金(1.0%) */
    @Excel(name = "救助基金(1.0%)")
    private String reliefFund;

    /** 争议解决方式 */
    @Excel(name = "争议解决方式")
    private String disputeResolution;

    /** 收费确认时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "收费确认时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date chargeConfirmTime;

    /** 保单生成时间/投保确认时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "保单生成时间/投保确认时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date insuranceTime;

    /** 保单打印时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "保单打印时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date policyPrintingTime;

    /** 银行流水号 */
    @Excel(name = "银行流水号")
    private String bankSerialNumber;

    /** 业务员姓名 */
    @Excel(name = "业务员姓名")
    private String salesman;

    /** 业务员执业证编码 */
    @Excel(name = "业务员执业证编码")
    private String salesmanLicence;

    /** 中介机构名称/代理人/签单公司名称 */
    @Excel(name = "中介机构名称/代理人/签单公司名称")
    private String signCompany;

    /** 公司邮编 */
    @Excel(name = "公司邮编")
    private String signCompanyPostCode;

    /** 公司电话/服务电话 */
    @Excel(name = "公司电话/服务电话")
    private String signCompanyTel;

    /** 签单公司地址 */
    @Excel(name = "签单公司地址")
    private String signCompanyAddress;

    /** 核保人员 */
    @Excel(name = "核保人员")
    private String confirmName;

    /** 核保时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "核保时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date confirmDate;

    /** 制单人员 */
    @Excel(name = "制单人员")
    private String billName;

    /** 制单时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "制单时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date billDate;

    /** 经办人员 */
    @Excel(name = "经办人员")
    private String handleName;

    /** 签单日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "签单日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date signDate;

    /** 整备质量 */
    @Excel(name = "整备质量")
    private String curbWeight;

    /** 纳税人识别号 */
    @Excel(name = "纳税人识别号")
    private String taxNumber;

    /** 当年应缴 */
    @Excel(name = "当年应缴")
    private String payableCurrent;

    /** 往年补缴 */
    @Excel(name = "往年补缴")
    private String payablePass;

    /** 滞纳金 */
    @Excel(name = "滞纳金")
    private String latePayment;

    /** 车船税代缴合计 */
    @Excel(name = "车船税代缴合计")
    private String travelTax;

    /** 完税证明号(减免税证明号) */
    @Excel(name = "完税证明号(减免税证明号)")
    private String taxCertificate;

    /** 开具税务机关 */
    @Excel(name = "开具税务机关")
    private String taxAuthorities;

    /** 文件链接 */
    @Excel(name = "文件链接")
    private String policyResource;

    public void setPolicyId(Long policyId){
        this.policyId = policyId;
    }

    public Long getPolicyId(){
        return policyId;
    }
    public void setPolicyBrand(String policyBrand){
        this.policyBrand = policyBrand;
    }

    public String getPolicyBrand(){
        return policyBrand;
    }
    public void setPolicyType(String policyType){
        this.policyType = policyType;
    }

    public String getPolicyType(){
        return policyType;
    }
    public void setPolicyNumber(String policyNumber){
        this.policyNumber = policyNumber;
    }

    public String getPolicyNumber(){
        return policyNumber;
    }
    public void setPolicyName(String policyName){
        this.policyName = policyName;
    }

    public String getPolicyName(){
        return policyName;
    }
    public void setPolicyLicenceType(String policyLicenceType){
        this.policyLicenceType = policyLicenceType;
    }

    public String getPolicyLicenceType(){
        return policyLicenceType;
    }
    public void setPolicyLicence(String policyLicence){
        this.policyLicence = policyLicence;
    }

    public String getPolicyLicence(){
        return policyLicence;
    }
    public void setPolicyPhone(String policyPhone){
        this.policyPhone = policyPhone;
    }

    public String getPolicyPhone(){
        return policyPhone;
    }
    public void setInsuredName(String insuredName){
        this.insuredName = insuredName;
    }

    public String getInsuredName(){
        return insuredName;
    }
    public void setInsuredAddress(String insuredAddress){
        this.insuredAddress = insuredAddress;
    }

    public String getInsuredAddress(){
        return insuredAddress;
    }
    public void setInsuredContract(String insuredContract){
        this.insuredContract = insuredContract;
    }

    public String getInsuredContract(){
        return insuredContract;
    }
    public void setInsuredContractPhone(String insuredContractPhone){
        this.insuredContractPhone = insuredContractPhone;
    }

    public String getInsuredContractPhone(){
        return insuredContractPhone;
    }
    public void setInsuredLicenceType(String insuredLicenceType){
        this.insuredLicenceType = insuredLicenceType;
    }

    public String getInsuredLicenceType(){
        return insuredLicenceType;
    }
    public void setInsuredLicence(String insuredLicence){
        this.insuredLicence = insuredLicence;
    }

    public String getInsuredLicence(){
        return insuredLicence;
    }
    public void setSchemeName(String schemeName){
        this.schemeName = schemeName;
    }

    public String getSchemeName(){
        return schemeName;
    }
    public void setBuyCopies(Long buyCopies){
        this.buyCopies = buyCopies;
    }

    public Long getBuyCopies(){
        return buyCopies;
    }
    public void setBrandModel(String brandModel){
        this.brandModel = brandModel;
    }

    public String getBrandModel(){
        return brandModel;
    }
    public void setPlateNumber(String plateNumber){
        this.plateNumber = plateNumber;
    }

    public String getPlateNumber(){
        return plateNumber;
    }
    public void setFrameNumber(String frameNumber){
        this.frameNumber = frameNumber;
    }

    public String getFrameNumber(){
        return frameNumber;
    }
    public void setEngineNumber(String engineNumber){
        this.engineNumber = engineNumber;
    }

    public String getEngineNumber(){
        return engineNumber;
    }
    public void setSeatsNumber(Long seatsNumber){
        this.seatsNumber = seatsNumber;
    }

    public Long getSeatsNumber(){
        return seatsNumber;
    }
    public void setLoadQuality(String loadQuality){
        this.loadQuality = loadQuality;
    }

    public String getLoadQuality(){
        return loadQuality;
    }
    public void setDisplacement(String displacement){
        this.displacement = displacement;
    }

    public String getDisplacement(){
        return displacement;
    }
    public void setPower(String power){
        this.power = power;
    }

    public String getPower(){
        return power;
    }
    public void setDrivingLicenseOwner(String drivingLicenseOwner){
        this.drivingLicenseOwner = drivingLicenseOwner;
    }

    public String getDrivingLicenseOwner(){
        return drivingLicenseOwner;
    }
    public void setRegistrationDate(Date registrationDate){
        this.registrationDate = registrationDate;
    }

    public Date getRegistrationDate(){
        return registrationDate;
    }
    public void setVehicleUsageNature(String vehicleUsageNature){
        this.vehicleUsageNature = vehicleUsageNature;
    }

    public String getVehicleUsageNature(){
        return vehicleUsageNature;
    }
    public void setProperties(String properties){
        this.properties = properties;
    }

    public String getProperties(){
        return properties;
    }
    public void setMotorVehicleType(String motorVehicleType){
        this.motorVehicleType = motorVehicleType;
    }

    public String getMotorVehicleType(){
        return motorVehicleType;
    }
    public void setDriveArea(String driveArea){
        this.driveArea = driveArea;
    }

    public String getDriveArea(){
        return driveArea;
    }
    public void setNewCarPurchasePrice(String newCarPurchasePrice){
        this.newCarPurchasePrice = newCarPurchasePrice;
    }

    public String getNewCarPurchasePrice(){
        return newCarPurchasePrice;
    }
    public void setDriver1(String driver1){
        this.driver1 = driver1;
    }

    public String getDriver1(){
        return driver1;
    }
    public void setDriver1Licence(String driver1Licence){
        this.driver1Licence = driver1Licence;
    }

    public String getDriver1Licence(){
        return driver1Licence;
    }
    public void setDriver1RegisterDate(Date driver1RegisterDate){
        this.driver1RegisterDate = driver1RegisterDate;
    }

    public Date getDriver1RegisterDate(){
        return driver1RegisterDate;
    }
    public void setDriver1AllowType(String driver1AllowType){
        this.driver1AllowType = driver1AllowType;
    }

    public String getDriver1AllowType(){
        return driver1AllowType;
    }
    public void setDriver1Gender(String driver1Gender){
        this.driver1Gender = driver1Gender;
    }

    public String getDriver1Gender(){
        return driver1Gender;
    }
    public void setDriver1Birthday(Date driver1Birthday){
        this.driver1Birthday = driver1Birthday;
    }

    public Date getDriver1Birthday(){
        return driver1Birthday;
    }
    public void setDriver2(String driver2){
        this.driver2 = driver2;
    }

    public String getDriver2(){
        return driver2;
    }
    public void setDriver2Licence(String driver2Licence){
        this.driver2Licence = driver2Licence;
    }

    public String getDriver2Licence(){
        return driver2Licence;
    }
    public void setDriver2RegisterDate(Date driver2RegisterDate){
        this.driver2RegisterDate = driver2RegisterDate;
    }

    public Date getDriver2RegisterDate(){
        return driver2RegisterDate;
    }
    public void setDriver2AllowType(String driver2AllowType){
        this.driver2AllowType = driver2AllowType;
    }

    public String getDriver2AllowType(){
        return driver2AllowType;
    }
    public void setDriver2Gender(String driver2Gender){
        this.driver2Gender = driver2Gender;
    }

    public String getDriver2Gender(){
        return driver2Gender;
    }
    public void setDriver2Birthday(Date driver2Birthday){
        this.driver2Birthday = driver2Birthday;
    }

    public Date getDriver2Birthday(){
        return driver2Birthday;
    }
    public void setSocialSecurity(String socialSecurity){
        this.socialSecurity = socialSecurity;
    }

    public String getSocialSecurity(){
        return socialSecurity;
    }
    public void setBeneficiaryType(String beneficiaryType){
        this.beneficiaryType = beneficiaryType;
    }

    public String getBeneficiaryType(){
        return beneficiaryType;
    }
    public void setPolicyStartTime(Date policyStartTime){
        this.policyStartTime = policyStartTime;
    }

    public Date getPolicyStartTime(){
        return policyStartTime;
    }
    public void setPolicyEndTime(Date policyEndTime){
        this.policyEndTime = policyEndTime;
    }

    public Date getPolicyEndTime(){
        return policyEndTime;
    }
    public void setAbsoluteDeductible(String absoluteDeductible){
        this.absoluteDeductible = absoluteDeductible;
    }

    public String getAbsoluteDeductible(){
        return absoluteDeductible;
    }
    public void setInsuranceFee(String insuranceFee){
        this.insuranceFee = insuranceFee;
    }

    public String getInsuranceFee(){
        return insuranceFee;
    }
    public void setTax(String tax){
        this.tax = tax;
    }

    public String getTax(){
        return tax;
    }
    public void setReliefFund(String reliefFund){
        this.reliefFund = reliefFund;
    }

    public String getReliefFund(){
        return reliefFund;
    }
    public void setDisputeResolution(String disputeResolution){
        this.disputeResolution = disputeResolution;
    }

    public String getDisputeResolution(){
        return disputeResolution;
    }
    public void setChargeConfirmTime(Date chargeConfirmTime){
        this.chargeConfirmTime = chargeConfirmTime;
    }

    public Date getChargeConfirmTime(){
        return chargeConfirmTime;
    }
    public void setInsuranceTime(Date insuranceTime){
        this.insuranceTime = insuranceTime;
    }

    public Date getInsuranceTime(){
        return insuranceTime;
    }
    public void setPolicyPrintingTime(Date policyPrintingTime){
        this.policyPrintingTime = policyPrintingTime;
    }

    public Date getPolicyPrintingTime(){
        return policyPrintingTime;
    }
    public void setBankSerialNumber(String bankSerialNumber){
        this.bankSerialNumber = bankSerialNumber;
    }

    public String getBankSerialNumber(){
        return bankSerialNumber;
    }
    public void setSalesman(String salesman){
        this.salesman = salesman;
    }

    public String getSalesman(){
        return salesman;
    }
    public void setSalesmanLicence(String salesmanLicence){
        this.salesmanLicence = salesmanLicence;
    }

    public String getSalesmanLicence(){
        return salesmanLicence;
    }
    public void setSignCompany(String signCompany){
        this.signCompany = signCompany;
    }

    public String getSignCompany(){
        return signCompany;
    }
    public void setSignCompanyPostCode(String signCompanyPostCode){
        this.signCompanyPostCode = signCompanyPostCode;
    }

    public String getSignCompanyPostCode(){
        return signCompanyPostCode;
    }
    public void setSignCompanyTel(String signCompanyTel){
        this.signCompanyTel = signCompanyTel;
    }

    public String getSignCompanyTel(){
        return signCompanyTel;
    }
    public void setSignCompanyAddress(String signCompanyAddress){
        this.signCompanyAddress = signCompanyAddress;
    }

    public String getSignCompanyAddress(){
        return signCompanyAddress;
    }
    public void setConfirmName(String confirmName){
        this.confirmName = confirmName;
    }

    public String getConfirmName(){
        return confirmName;
    }
    public void setConfirmDate(Date confirmDate){
        this.confirmDate = confirmDate;
    }

    public Date getConfirmDate(){
        return confirmDate;
    }
    public void setBillName(String billName){
        this.billName = billName;
    }

    public String getBillName(){
        return billName;
    }
    public void setBillDate(Date billDate){
        this.billDate = billDate;
    }

    public Date getBillDate(){
        return billDate;
    }
    public void setHandleName(String handleName){
        this.handleName = handleName;
    }

    public String getHandleName(){
        return handleName;
    }
    public void setSignDate(Date signDate){
        this.signDate = signDate;
    }

    public Date getSignDate(){
        return signDate;
    }
    public void setCurbWeight(String curbWeight){
        this.curbWeight = curbWeight;
    }

    public String getCurbWeight(){
        return curbWeight;
    }
    public void setTaxNumber(String taxNumber){
        this.taxNumber = taxNumber;
    }

    public String getTaxNumber(){
        return taxNumber;
    }
    public void setPayableCurrent(String payableCurrent){
        this.payableCurrent = payableCurrent;
    }

    public String getPayableCurrent(){
        return payableCurrent;
    }
    public void setPayablePass(String payablePass){
        this.payablePass = payablePass;
    }

    public String getPayablePass(){
        return payablePass;
    }
    public void setLatePayment(String latePayment){
        this.latePayment = latePayment;
    }

    public String getLatePayment(){
        return latePayment;
    }
    public void setTravelTax(String travelTax){
        this.travelTax = travelTax;
    }

    public String getTravelTax(){
        return travelTax;
    }
    public void setTaxCertificate(String taxCertificate){
        this.taxCertificate = taxCertificate;
    }

    public String getTaxCertificate(){
        return taxCertificate;
    }
    public void setTaxAuthorities(String taxAuthorities){
        this.taxAuthorities = taxAuthorities;
    }

    public String getTaxAuthorities(){
        return taxAuthorities;
    }
    public void setPolicyResource(String policyResource){
        this.policyResource = policyResource;
    }

    public String getPolicyResource(){
        return policyResource;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("policyId", getPolicyId())
                .append("policyBrand", getPolicyBrand())
                .append("policyType", getPolicyType())
                .append("policyNumber", getPolicyNumber())
                .append("policyName", getPolicyName())
                .append("policyLicenceType", getPolicyLicenceType())
                .append("policyLicence", getPolicyLicence())
                .append("policyPhone", getPolicyPhone())
                .append("insuredName", getInsuredName())
                .append("insuredAddress", getInsuredAddress())
                .append("insuredContract", getInsuredContract())
                .append("insuredContractPhone", getInsuredContractPhone())
                .append("insuredLicenceType", getInsuredLicenceType())
                .append("insuredLicence", getInsuredLicence())
                .append("schemeName", getSchemeName())
                .append("buyCopies", getBuyCopies())
                .append("brandModel", getBrandModel())
                .append("plateNumber", getPlateNumber())
                .append("frameNumber", getFrameNumber())
                .append("engineNumber", getEngineNumber())
                .append("seatsNumber", getSeatsNumber())
                .append("loadQuality", getLoadQuality())
                .append("displacement", getDisplacement())
                .append("power", getPower())
                .append("drivingLicenseOwner", getDrivingLicenseOwner())
                .append("registrationDate", getRegistrationDate())
                .append("vehicleUsageNature", getVehicleUsageNature())
                .append("properties", getProperties())
                .append("motorVehicleType", getMotorVehicleType())
                .append("driveArea", getDriveArea())
                .append("newCarPurchasePrice", getNewCarPurchasePrice())
                .append("driver1", getDriver1())
                .append("driver1Licence", getDriver1Licence())
                .append("driver1RegisterDate", getDriver1RegisterDate())
                .append("driver1AllowType", getDriver1AllowType())
                .append("driver1Gender", getDriver1Gender())
                .append("driver1Birthday", getDriver1Birthday())
                .append("driver2", getDriver2())
                .append("driver2Licence", getDriver2Licence())
                .append("driver2RegisterDate", getDriver2RegisterDate())
                .append("driver2AllowType", getDriver2AllowType())
                .append("driver2Gender", getDriver2Gender())
                .append("driver2Birthday", getDriver2Birthday())
                .append("socialSecurity", getSocialSecurity())
                .append("beneficiaryType", getBeneficiaryType())
                .append("policyStartTime", getPolicyStartTime())
                .append("policyEndTime", getPolicyEndTime())
                .append("absoluteDeductible", getAbsoluteDeductible())
                .append("insuranceFee", getInsuranceFee())
                .append("tax", getTax())
                .append("reliefFund", getReliefFund())
                .append("disputeResolution", getDisputeResolution())
                .append("chargeConfirmTime", getChargeConfirmTime())
                .append("insuranceTime", getInsuranceTime())
                .append("policyPrintingTime", getPolicyPrintingTime())
                .append("bankSerialNumber", getBankSerialNumber())
                .append("salesman", getSalesman())
                .append("salesmanLicence", getSalesmanLicence())
                .append("signCompany", getSignCompany())
                .append("signCompanyPostCode", getSignCompanyPostCode())
                .append("signCompanyTel", getSignCompanyTel())
                .append("signCompanyAddress", getSignCompanyAddress())
                .append("confirmName", getConfirmName())
                .append("confirmDate", getConfirmDate())
                .append("billName", getBillName())
                .append("billDate", getBillDate())
                .append("handleName", getHandleName())
                .append("signDate", getSignDate())
                .append("curbWeight", getCurbWeight())
                .append("taxNumber", getTaxNumber())
                .append("payableCurrent", getPayableCurrent())
                .append("payablePass", getPayablePass())
                .append("latePayment", getLatePayment())
                .append("travelTax", getTravelTax())
                .append("taxCertificate", getTaxCertificate())
                .append("taxAuthorities", getTaxAuthorities())
                .append("policyResource", getPolicyResource())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
