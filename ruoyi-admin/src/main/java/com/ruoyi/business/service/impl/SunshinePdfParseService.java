package com.ruoyi.business.service.impl;

import com.ruoyi.business.domain.Policy;
import com.ruoyi.business.service.IPdfParseService;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.stereotype.Service;

@Service
public class SunshinePdfParseService implements IPdfParseService {

    @Override
    public void parserEnergyCommercialInsurance(String content, Policy policy) {
        setPolicyProperty(content, "保险单号码：[0-9a-zA-Z]{0,}", "保险单号码：", policy::setPolicyNumber);
        setPolicyProperty(
                content,
                "收款确认：[0-9- :]{0,}",
                "收款确认：",
                value -> policy.setChargeConfirmTime(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "生成保单：[0-9- :]{0,}",
                "生成保单：",
                value -> policy.setInsuranceTime(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "投保人 [一-龥]{0,}",
                "投保人 ",
                policy::setPolicyName
        );
        setPolicyProperty(
                content,
                "被保险人 名称 [一-龥]{0,}",
                "被保险人 名称 ",
                policy::setInsuredName
        );
        setPolicyProperty(
                content,
                "证件号码 [0-9a-zA-Z]{0,}",
                "证件号码 ",
                policy::setInsuredLicence
        );
        setPolicyProperty(
                content,
                "地址 [一-龥0-9a-zA-Z]{0,}",
                "地址 ",
                policy::setInsuredAddress
        );
        setPolicyProperty(
                content,
                "联系方式 [0-9*]{0,}",
                "联系方式 ",
                policy::setInsuredContractPhone
        );
        setPolicyProperty(
                content,
                "行驶证车主 [一-龥]{0,}",
                "行驶证车主 ",
                policy::setDrivingLicenseOwner
        );
        setPolicyProperty(
                content,
                "号牌号码 [a-zA-Z0-9]{0,}",
                "号牌号码 ",
                policy::setPlateNumber
        );
        setPolicyProperty(
                content,
                "VIN码/车架号 [a-zA-Z0-9]{0,}",
                "VIN码/车架号 ",
                policy::setFrameNumber
        );
        setPolicyProperty(
                content,
                "发动机号 [a-zA-Z0-9*]{0,}",
                "发动机号 ",
                policy::setEngineNumber
        );
        setPolicyProperty(
                content,
                "机动车种类 [一-龥]{0,}",
                "机动车种类 ",
                policy::setMotorVehicleType
        );
        setPolicyProperty(
                content,
                "厂牌型号 [^轿车一-龥a-zA-Z 0-9]{0,}[^轿车排量]{0,}",
                "厂牌型号 ",
                policy::setBrandModel
        );
        setPolicyProperty(
                content,
                "排量/功率 [0-9.]{0,}",
                "排量/功率 ",
                policy::setDisplacement
        );
        setPolicyProperty(
                content,
                "排量/功率 [0-9.]{0,}L/[0-9.]{0,}",
                "排量/功率 [0-9.]{0,}L/",
                policy::setPower
        );
        setPolicyProperty(
                content,
                "核定载客 [0-9]{0,}",
                "核定载客 ",
                value -> policy.setSeatsNumber(Long.parseLong(value))
        );
        setPolicyProperty(
                content,
                "核定载质量 [0-9.]{0,}",
                "核定载质量 ",
                policy::setLoadQuality
        );
        setPolicyProperty(
                content,
                "初次登记日期 [0-9年月]{0,}",
                "初次登记日期 ",
                value -> policy.setRegistrationDate(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "使用性质 [一-龥]{0,}",
                "使用性质 ",
                policy::setVehicleUsageNature
        );
        setPolicyProperty(
                content,
                "行驶区域 [一-龥]{0,}",
                "行驶区域 ",
                policy::setDriveArea
        );
        setPolicyProperty(
                content,
                "保险合同争议解决方式 [一-龥]{0,}",
                "保险合同争议解决方式 ",
                policy::setDisputeResolution
        );
        setPolicyProperty(
                content,
                "保险期间：[0-9年月日 :]{0,}",
                "保险期间：",
                value -> policy.setPolicyStartTime(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "至 [0-9年月日 :]{0,}",
                "至 ",
                value -> policy.setPolicyEndTime(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "保险费合计 [(]人民币大写[)]：[一-龥]{0,}[(]￥：[0-9.]*",
                "保险费合计 [(]人民币大写[)]：[一-龥]{0,}[(]￥：",
                policy::setInsuranceFee
        );
        setPolicyProperty(
                content,
                "销售人员：[^职业证一-龥]{0,}[^职业证]{0,}",
                "销售人员：",
                policy::setSalesman
        );
        setPolicyProperty(
                content,
                "职业证: [0-9]{0,}",
                "职业证: ",
                policy::setSalesmanLicence
        );
        setPolicyProperty(
                content,
                "公司名称：[一-龥]{0,}",
                "公司名称：",
                policy::setSignCompany
        );
        setPolicyProperty(
                content,
                "邮政编码：[0-9]{0,}",
                "邮政编码：",
                policy::setSignCompanyPostCode
        );
        setPolicyProperty(
                content,
                "联系电话：[0-9/-]{0,}",
                "联系电话：",
                policy::setSignCompanyTel
        );
        setPolicyProperty(
                content,
                "公司地址：[一-龥0-9]{0,}",
                "公司地址：",
                policy::setSignCompanyAddress
        );
        setPolicyProperty(
                content,
                "签单日期：[0-9-]{0,}",
                "签单日期：",
                value -> policy.setSignDate(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "核保：[一-龥]{0,}",
                "核保：",
                policy::setConfirmName
        );
        setPolicyProperty(
                content,
                "制单：[一-龥]{0,}",
                "制单：",
                policy::setBillName
        );
        setPolicyProperty(
                content,
                "经办：[一-龥]{0,}",
                "经办：",
                policy::setHandleName
        );
    }

    @Override
    public void parseCommercialInsurance(String content, Policy policy) {
        setPolicyProperty(content, "保险单号码：[0-9a-zA-Z]{0,}", "保险单号码：", policy::setPolicyNumber);
        setPolicyProperty(
                content,
                "收款确认：[0-9- :]{0,}",
                "收款确认：",
                value -> policy.setChargeConfirmTime(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "生成保单：[0-9- :]{0,}",
                "生成保单：",
                value -> policy.setInsuranceTime(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "投保人 [一-龥]{0,}",
                "投保人 ",
                policy::setPolicyName
        );
        setPolicyProperty(
                content,
                "被保险人  名称 [一-龥]{0,}",
                "被保险人  名称 ",
                policy::setInsuredName
        );
        setPolicyProperty(
                content,
                "证件号码 [0-9a-zA-Z]{0,}",
                "证件号码 ",
                policy::setInsuredLicence
        );
        setPolicyProperty(
                content,
                "地址 [一-龥0-9a-zA-Z]{0,}",
                "地址 ",
                policy::setInsuredAddress
        );
        setPolicyProperty(
                content,
                "联系方式 [0-9*]{0,}",
                "联系方式 ",
                policy::setInsuredContractPhone
        );
        setPolicyProperty(
                content,
                "行驶证车主 [一-龥]{0,}",
                "行驶证车主 ",
                policy::setDrivingLicenseOwner
        );
        setPolicyProperty(
                content,
                "号牌号码 [a-zA-Z0-9]{0,}",
                "号牌号码 ",
                policy::setPlateNumber
        );
        setPolicyProperty(
                content,
                "VIN码/车架号 [a-zA-Z0-9]{0,}",
                "VIN码/车架号 ",
                policy::setFrameNumber
        );
        setPolicyProperty(
                content,
                "发动机号 [a-zA-Z0-9]{0,}",
                "发动机号 ",
                policy::setEngineNumber
        );
        setPolicyProperty(
                content,
                "机动车种类 [一-龥]{0,}",
                "机动车种类 ",
                policy::setMotorVehicleType
        );
        setPolicyProperty(
                content,
                "厂牌型号 [^轿车一-龥a-zA-Z 0-9]{0,}[^轿车排量]{0,}",
                "厂牌型号 ",
                policy::setBrandModel
        );
        setPolicyProperty(
                content,
                "排量/功率 [0-9.]{0,}",
                "排量/功率 ",
                policy::setDisplacement
        );
        setPolicyProperty(
                content,
                "排量/功率 [0-9.]{0,}L/[0-9.]{0,}",
                "排量/功率 [0-9.]{0,}L/",
                policy::setPower
        );
        setPolicyProperty(
                content,
                "核定载客 [0-9]{0,}",
                "核定载客 ",
                value -> policy.setSeatsNumber(Long.parseLong(value))
        );
        setPolicyProperty(
                content,
                "核定载质量 [0-9.]{0,}",
                "核定载质量 ",
                policy::setLoadQuality
        );
        setPolicyProperty(
                content,
                "初次登记日期 [0-9年月]{0,}",
                "初次登记日期 ",
                value -> policy.setRegistrationDate(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "使用性质 [一-龥]{0,}",
                "使用性质 ",
                policy::setVehicleUsageNature
        );
        setPolicyProperty(
                content,
                "行驶区域 [一-龥]{0,}",
                "行驶区域 ",
                policy::setDriveArea
        );
        setPolicyProperty(
                content,
                "保险合同争议解决方式 [一-龥]{0,}",
                "保险合同争议解决方式 ",
                policy::setDisputeResolution
        );
        setPolicyProperty(
                content,
                "保险期间：[0-9年月日 :]{0,}",
                "保险期间：",
                value -> policy.setPolicyStartTime(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "至 [0-9年月日 :]{0,}",
                "至 ",
                value -> policy.setPolicyEndTime(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "保险费合计 [(]人民币大写[)]：[一-龥]{0,}[(]￥：[0-9.]*",
                "保险费合计 [(]人民币大写[)]：[一-龥]{0,}[(]￥：",
                policy::setInsuranceFee
        );
        setPolicyProperty(
                content,
                "销售人员：[^职业证一-龥]{0,}[^职业证]{0,}",
                "销售人员：",
                policy::setSalesman
        );
        setPolicyProperty(
                content,
                "职业证:  [0-9]{0,}",
                "职业证:  ",
                policy::setSalesmanLicence
        );
        setPolicyProperty(
                content,
                "公司名称：[一-龥]{0,}",
                "公司名称：",
                policy::setSignCompany
        );
        setPolicyProperty(
                content,
                "邮政编码：[0-9]{0,}",
                "邮政编码：",
                policy::setSignCompanyPostCode
        );
        setPolicyProperty(
                content,
                "联系电话：[0-9/-]{0,}",
                "联系电话：",
                policy::setSignCompanyTel
        );
        setPolicyProperty(
                content,
                "公司地址：[一-龥0-9]{0,}",
                "公司地址：",
                policy::setSignCompanyAddress
        );
        setPolicyProperty(
                content,
                "签单日期：[0-9-]{0,}",
                "签单日期：",
                value -> policy.setSignDate(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "核保：[一-龥]{0,}",
                "核保：",
                policy::setConfirmName
        );
        setPolicyProperty(
                content,
                "制单：[一-龥]{0,}",
                "制单：",
                policy::setBillName
        );
        setPolicyProperty(
                content,
                "经办：[一-龥]{0,}",
                "经办：",
                policy::setHandleName
        );

    }

    @Override
    public void parseAccidentInsurance(String content, Policy policy) {
        setPolicyProperty(content, "保险单号：  [0-9a-zA-Z]{0,}", "保险单号：  ", policy::setPolicyNumber);
        setPolicyProperty(content, "投保人姓名 [一-龥]{0,}", "投保人姓名 ", policy::setPolicyName);
        setPolicyProperty(content, "证件类型 [一-龥]{0,}", "证件类型  ", value -> {
            if (value.contains("港澳")) {
                policy.setPolicyLicenceType("0");
            } else if (value.contains("身份证")) {
                policy.setPolicyLicenceType("1");
            }
        });
        setPolicyProperty(content, "证件号码 [0-9A-Za-z]{0,}", "证件号码 ", policy::setPolicyLicence);
        setPolicyProperty(content, "手机号码 [0-9]{0,}", "手机号码 ", policy::setPolicyPhone);
        setPolicyProperty(content, "车牌号 [a-zA-Z0-9]{0,}", "车牌号 ", policy::setPlateNumber);
        setPolicyProperty(content, "车架号 [a-zA-Z0-9]{0,}", "车架号 ", policy::setFrameNumber);
        setPolicyProperty(content, "发动机号 [a-zA-Z0-9*]{0,}", "发动机号 ", policy::setEngineNumber);
        setPolicyProperty(
                content,
                "核定载人数 [0-9]{0,}",
                "核定载人数 ",
                value -> policy.setSeatsNumber(Long.parseLong(value))
        );
        setPolicyProperty(
                content,
                "受益人信息  [一-龥]{0,}",
                "受益人信息  ",
                policy::setBeneficiaryType
        );
        setPolicyProperty(
                content,
                "保险期间 [0-9年月日 :]{0,}",
                "保险期间 ",
                value -> policy.setPolicyStartTime(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "至 [0-9年月日 :]{0,}",
                "至 ",
                value -> policy.setPolicyEndTime(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "保险费合计 人民币（大写）:[一-龥]{0,}        ￥[0-9.]{0,}",
                "保险费合计 人民币（大写）:[一-龥]{0,}        ￥",
                policy::setInsuranceFee
        );
        setPolicyProperty(
                content,
                "增值税:[0-9.]{0,}",
                "增值税:",
                policy::setTax
        );
        setPolicyProperty(
                content,
                " 签单公司信息：[^电子保单一-龥]{0,}[^电子保单]{0,}",
                "签单公司信息：",
                policy::setSignCompany
        );
        setPolicyProperty(
                content,
                "地址：[一-龥]{0,}",
                "地址：",
                policy::setSignCompanyAddress
        );
        setPolicyProperty(
                content,
                "邮政编码：[0-9]{0,}",
                "邮政编码：",
                policy::setSignCompanyPostCode
        );
        setPolicyProperty(
                content,
                "维权电话：[0-9-]{0,}",
                "维权电话：",
                policy::setSignCompanyTel
        );
        setPolicyProperty(
                content,
                "签单日期：[0-9-]{0,}",
                "签单日期：",
                value -> policy.setSignDate(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "核保：[一-龥]{0,}",
                "核保：",
                policy::setConfirmName
        );
        setPolicyProperty(
                content,
                "制单：[一-龥]{0,}",
                "制单：",
                policy::setBillName
        );
        setPolicyProperty(
                content,
                "经办：[一-龥]{0,}",
                "经办：",
                policy::setHandleName
        );

    }

    @Override
    public void parseCompulsoryTrafficInsurance(String content, Policy policy) {
        setPolicyProperty(content, "保险单号码：[a-zA-Z0-9]{0,}", "保险单号码：", policy::setPolicyNumber);
        setPolicyProperty(content, "被保险人 [一-龥]{0,}", "被保险人 ", policy::setInsuredName);
        setPolicyProperty(
                content,
                "被保险人身份证号码[(]统一社会信用代码[)] [a-zA-Z0-9]{0,}",
                "被保险人身份证号码[(]统一社会信用代码[)] ",
                policy::setInsuredLicence
        );
        setPolicyProperty(
                content,
                "地  址 [一-龥]{0,}",
                "地  址 ",
                policy::setInsuredAddress
        );
        setPolicyProperty(
                content,
                "联系电话 [0-9*]{0,}",
                "联系电话 ",
                policy::setInsuredContractPhone
        );
        setPolicyProperty(
                content,
                "号牌号码 [0-9a-zA-Z]{0,}",
                "号牌号码 ",
                policy::setPlateNumber
        );
        setPolicyProperty(
                content,
                "机动车种类 [一-龥]{0,}",
                "机动车种类 ",
                policy::setMotorVehicleType
        );
        setPolicyProperty(
                content,
                "使用性质 [一-龥]{0,}",
                "使用性质 ",
                policy::setVehicleUsageNature
        );
        setPolicyProperty(
                content,
                "发动机号 [0-9-a-zA-Z]{0,}",
                "发动机号 ",
                policy::setEngineNumber
        );
        setPolicyProperty(
                content,
                "识别代码[(]车架号[)] [0-9-a-zA-Z]{0,}",
                "识别代码[(]车架号[)] ",
                policy::setFrameNumber
        );
        setPolicyProperty(
                content,
                "厂牌型号  [^轿一-龥0-9-a-zA-Z ]{0,}[^轿]{0,}",
                "厂牌型号  ",
                policy::setBrandModel
        );
        setPolicyProperty(
                content,
                "核定载客数 [0-9]{0,}",
                "核定载客数 ",
                value -> policy.setSeatsNumber(Long.parseLong(value))
        );
        setPolicyProperty(
                content,
                "核定载质量 [0-9.]{0,}",
                "核定载质量 ",
                policy::setLoadQuality
        );
        setPolicyProperty(
                content,
                "排  量 [0-9.]{0,}",
                "排  量 ",
                policy::setDisplacement
        );
        setPolicyProperty(
                content,
                "功  率 [0-9.]{0,}",
                "功  率 ",
                policy::setPower
        );
        setPolicyProperty(
                content,
                "登记日期 [0-9年月]{0,}",
                "登记日期 ",
                value -> policy.setRegistrationDate(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "保险费合计[(]人民币大写[)]：陆佰陆拾伍元整[(]￥：[0-9.]{0,}",
                "保险费合计[(]人民币大写[)]：陆佰陆拾伍元整[(]￥：",
                policy::setInsuranceFee
        );
        setPolicyProperty(
                content,
                "救助基金（1.00%）￥：[0-9.]{0,}",
                "救助基金（1.00%）￥：",
                policy::setReliefFund
        );
        setPolicyProperty(
                content,
                "增值税：[0-9.]{0,}",
                "增值税：",
                policy::setTax
        );
        setPolicyProperty(
                content,
                "保险期间    [0-9年月日 :]{0,}",
                "保险期间    ",
                value -> policy.setPolicyStartTime(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "[0-9年月日 :]{0,}保险合同争议解决方式",
                "保险合同争议解决方式",
                value -> policy.setPolicyEndTime(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "保险合同争议解决方式 [一-龥]{0,}",
                "保险合同争议解决方式 ",
                policy::setDisputeResolution
        );
        setPolicyProperty(
                content,
                "整备质量 [0-9.]{0,}",
                "整备质量 ",
                policy::setCurbWeight
        );
        setPolicyProperty(
                content,
                "纳税人识别号 [a-zA-Z0-9]{0,}",
                "纳税人识别号 ",
                policy::setTaxNumber
        );
        setPolicyProperty(
                content,
                "当年应缴 ￥ [0-9.]{0,}",
                "当年应缴 ￥ ",
                policy::setPayableCurrent
        );
        setPolicyProperty(
                content,
                "往年补缴 ￥ [0-9.]{0,}",
                "往年补缴 ￥ ",
                policy::setPayablePass
        );
        setPolicyProperty(
                content,
                "滞纳金 ￥ [0-9.]{0,}",
                "滞纳金 ￥ ",
                policy::setLatePayment
        );
        setPolicyProperty(
                content,
                "合计[(]人民币大写[)]：        [(]￥：[0-9.]{0,}",
                "合计[(]人民币大写[)]：        [(]￥：",
                policy::setTravelTax
        );
        setPolicyProperty(
                content,
                "完税凭证号[(]减免税证明号[)] [0-9.]{0,}",
                "完税凭证号[(]减免税证明号[)] ",
                policy::setTaxCertificate
        );
        setPolicyProperty(
                content,
                "开具税务机关 [一-龥]{0,}",
                "开具税务机关 ",
                policy::setTaxAuthorities
        );
        setPolicyProperty(
                content,
                "公司名称：[一-龥]{0,}",
                "公司名称：",
                policy::setSignCompany
        );
        setPolicyProperty(
                content,
                "公司地址：[一-龥0-9]{0,}",
                "公司地址：",
                policy::setSignCompanyAddress
        );
        setPolicyProperty(
                content,
                "邮政编码：[0-9]{0,}",
                "邮政编码：",
                policy::setSignCompanyPostCode
        );
        setPolicyProperty(
                content,
                "服务电话：[0-9/-]{0,}",
                "服务电话：",
                policy::setSignCompanyTel
        );
        setPolicyProperty(
                content,
                "服务电话：[0-9/-]{0,}",
                "服务电话：",
                policy::setSignCompanyTel
        );
        setPolicyProperty(
                content,
                "签单日期：[0-9-]{0,}",
                "签单日期：",
                value -> policy.setSignDate(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "核保：[一-龥]{0,}",
                "核保：",
                policy::setConfirmName
        );
        setPolicyProperty(
                content,
                "制单：[一-龥]{0,}",
                "制单：",
                policy::setBillName
        );
        setPolicyProperty(
                content,
                "经办：[一-龥]{0,}",
                "经办：",
                policy::setHandleName
        );
        setPolicyProperty(
                content,
                "收款确认：[0-9- :]{0,}",
                "收款确认：",
                value -> policy.setChargeConfirmTime(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "生成保单：[0-9- :]{0,}",
                "生成保单：",
                value -> policy.setInsuranceTime(DateUtils.parseDate(value))
        );

    }
}
