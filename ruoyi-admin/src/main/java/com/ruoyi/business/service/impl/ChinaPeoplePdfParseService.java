package com.ruoyi.business.service.impl;

import com.ruoyi.business.domain.Policy;
import com.ruoyi.business.service.IPdfParseService;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.stereotype.Service;

@Service
public class ChinaPeoplePdfParseService implements IPdfParseService {
    @Override
    public void parseCommercialInsurance(String content, Policy policy) {
        setPolicyProperty(content, "保险单号： [a-zA-Z0-9]{0,}", "保险单号： ", policy::setPolicyNumber);
        setPolicyProperty(content, "生成保单时间:[0-9- :]{0,}", "生成保单时间:", value -> policy.setInsuranceTime(DateUtils.parseDate(value)));
        setPolicyProperty(content, "被保险人 [一-龥]{0,}", "被保险人 ", policy::setInsuredName);
        setPolicyProperty(content,
                "车主  保 险  车 辆  情 况  [一-龥]{0,}",
                "车主  保 险  车 辆  情 况  ",
                policy::setDrivingLicenseOwner
        );
        setPolicyProperty(
                content,
                "号 牌 号 码  VIN码/车架号 发 动 机 号  初次登记日期  [a-zA-Z0-9]{0,}",
                "号 牌 号 码  VIN码/车架号 发 动 机 号  初次登记日期  ",
                policy::setPlateNumber
        );
        setPolicyProperty(
                content,
                "号 牌 号 码  VIN码/车架号 发 动 机 号  初次登记日期  [a-zA-Z0-9]{0,}  [a-zA-Z0-9]{0,}",
                "号 牌 号 码  VIN码/车架号 发 动 机 号  初次登记日期  [a-zA-Z0-9]{0,}  ",
                policy::setFrameNumber
        );
        setPolicyProperty(
                content,
                "号 牌 号 码  VIN码/车架号 发 动 机 号  初次登记日期  [a-zA-Z0-9]{0,}  [a-zA-Z0-9]{0,} [a-zA-Z0-9]{0,}  [0-9-]{0,}",
                "号 牌 号 码  VIN码/车架号 发 动 机 号  初次登记日期  [a-zA-Z0-9]{0,}  [a-zA-Z0-9]{0,} [a-zA-Z0-9]{0,}  ",
                value -> policy.setRegistrationDate(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "号 牌 号 码  VIN码/车架号 发 动 机 号  初次登记日期  [a-zA-Z0-9]{0,}  [a-zA-Z0-9]{0,} [a-zA-Z0-9]{0,}",
                "号 牌 号 码  VIN码/车架号 发 动 机 号  初次登记日期  [a-zA-Z0-9]{0,}  [a-zA-Z0-9]{0,} ",
                policy::setEngineNumber
        );
        setPolicyProperty(
                content,
                "厂 牌 型 号  核 定 载 客  年平均行驶里程  [a-zA-Z 0-9()]{0,}",
                "厂 牌 型 号  核 定 载 客  年平均行驶里程  ",
                policy::setBrandModel
        );
        setPolicyProperty(
                content,
                "机动车种类 客车使用性质 [一-龥]{0,}",
                "机动车种类 客车使用性质 ",
                policy::setVehicleUsageNature
        );
        setPolicyProperty(
                content,
                "人 核定载质量 千克  公里  [0-9]{0,}",
                "人 核定载质量 千克  公里  ",
                value -> policy.setSeatsNumber(Long.parseLong(value))
        );
        setPolicyProperty(
                content,
                "人 核定载质量 千克  公里  [0-9]{0,} [0-9.]{0,}",
                "人 核定载质量 千克  公里  [0-9]{0,} ",
                policy::setLoadQuality
        );
        setPolicyProperty(
                content,
                "保险费合计（人民币大写）： [一-龥]{0,} （¥： [0-9.]{0,}",
                "保险费合计（人民币大写）： [一-龥]{0,} （¥： ",
                policy::setInsuranceFee
        );
        setPolicyProperty(
                content,
                "保险期间 自[0-9年月日时分]{0,}",
                "保险期间 自",
                value -> policy.setPolicyStartTime(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "起至[0-9年月日时分]{0,}",
                "起至",
                value -> policy.setPolicyEndTime(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "税额总  计：[0-9.]{0,}",
                "税额总  计：",
                policy::setTax
        );
        setPolicyProperty(
                content,
                "保险合同争议解决方式  [一-龥]{0,}",
                "保险合同争议解决方式  ",
                policy::setDisputeResolution
        );
        setPolicyProperty(
                content,
                "签单日期：[0-9-]{0,}",
                "签单日期：",
                value -> policy.setSignDate(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "公司地址：[一-龥0-9]{0,}",
                "公司地址：",
                policy::setSignCompanyAddress
        );
        setPolicyProperty(
                content,
                "联系电话：[0-9]{0,}",
                "联系电话：",
                policy::setSignCompanyTel
        );
        setPolicyProperty(
                content,
                "邮政编码：[0-9]{0,}",
                "邮政编码：",
                policy::setSignCompanyPostCode
        );
        setPolicyProperty(
                content,
                "公司名称：[一-龥0-9]{0,}",
                "公司名称：",
                policy::setSignCompany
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
                policy::setBillName
        );
        setPolicyProperty(
                content,
                "投保人为：[一-龥]{0,}",
                "投保人为：",
                policy::setPolicyName
        );
    }

    @Override
    public void parseAccidentInsurance(String content, Policy policy) {

    }

    @Override
    public void parseCompulsoryTrafficInsurance(String content, Policy policy) {
        setPolicyProperty(content, "保险单号： [a-zA-Z0-9]{0,}", "保险单号： ", policy::setPolicyNumber);
        setPolicyProperty(
                content,
                "生成保单时间：[0-9- :]{0,}",
                "生成保单时间：",
                value -> policy.setInsuranceTime(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "被 保 险 人 [一-龥]{0,}",
                "被 保 险 人 ",
                policy::setInsuredName
        );
        setPolicyProperty(
                content,
                "被保险人身份证号码（统一社会信用代码） [a-zA-Z0-9]{0,}",
                "被保险人身份证号码（统一社会信用代码） ",
                policy::setInsuredLicence
        );
        setPolicyProperty(
                content,
                "地 址 [一-龥0-9]{0,}",
                "地 址 ",
                policy::setInsuredAddress
        );
        setPolicyProperty(
                content,
                "联系电话 [*0-9]{0,}",
                "联系电话 ",
                policy::setInsuredContractPhone
        );
        setPolicyProperty(
                content,
                "号牌号码 [a-zA-Z0-9]{0,}",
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
                "发动机号码 [a-zA-Z0-9]{0,}",
                "发动机号码 ",
                policy::setEngineNumber
        );
        setPolicyProperty(
                content,
                "识别代码（车架号） [a-zA-Z0-9]{0,}",
                "识别代码（车架号） ",
                policy::setFrameNumber
        );
        setPolicyProperty(
                content,
                "厂牌型号 [a-zA-Z0-9 .]{0,}",
                "厂牌型号 ",
                policy::setBrandModel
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
                "排 量 [0-9.]{0,}",
                "排 量 ",
                policy::setDisplacement
        );
        setPolicyProperty(
                content,
                "功 率 [0-9.kwKW]{0,}",
                "功 率 ",
                policy::setPower
        );
        setPolicyProperty(
                content,
                "登记日期 [0-9-]{0,}",
                "登记日期 ",
                value -> policy.setSignDate(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "保险费合计（人民币大写）：[一-龥]{0,} （¥：[0-9.]{0,}",
                "保险费合计（人民币大写）：[一-龥]{0,} （¥：",
                policy::setInsuranceFee
        );
        setPolicyProperty(
                content,
                "救助基金（%）¥：[0-9.]{0,}",
                "救助基金（%）¥：",
                policy::setReliefFund
        );
        setPolicyProperty(
                content,
                "保险期间自         [0-9年月日时分]{0,}",
                "保险期间自         ",
                value -> policy.setPolicyStartTime(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "保险期间自         [0-9年月日时分]{0,}",
                "保险期间自         ",
                value -> policy.setPolicyStartTime(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "起至[0-9年月日时分]{0,}",
                "起至",
                value -> policy.setPolicyEndTime(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "险合同争议解决方式 [一-龥]{0,}",
                "险合同争议解决方式 ",
                policy::setDisputeResolution
        );
        setPolicyProperty(
                content,
                "整备质量  当年应缴  [0-9,.]{0,}",
                "整备质量  当年应缴  ",
                policy::setCurbWeight
        );
        setPolicyProperty(
                content,
                "整备质量  当年应缴  [0-9,.]{0,}  ¥：[0-9.]{0,}",
                "整备质量  当年应缴  [0-9,.]{0,}  ¥：",
                policy::setPayableCurrent
        );
        setPolicyProperty(
                content,
                "往年补缴  纳税人识别号 [a-zA-Z0-9]{0,}",
                "往年补缴  纳税人识别号 ",
                policy::setTaxNumber
        );
        setPolicyProperty(
                content,
                "往年补缴  纳税人识别号 [a-zA-Z0-9]{0,}  ¥：[0-9.]{0,}",
                "往年补缴  纳税人识别号 [a-zA-Z0-9]{0,}  ¥：",
                policy::setPayablePass
        );
        setPolicyProperty(
                content,
                "滞纳金 ¥：[0-9.]{0,}",
                "滞纳金 ¥：",
                policy::setLatePayment
        );
        setPolicyProperty(
                content,
                "滞纳金 ¥：[0-9.]{0,}元  合计（人民币大写）：[一-龥]{0,} （¥：[0-9.]{0,}",
                "滞纳金 ¥：[0-9.]{0,}元  合计（人民币大写）：[一-龥]{0,} （¥：",
                policy::setTravelTax
        );
        setPolicyProperty(
                content,
                "完税凭证号（减免税证明号） [0-9.]{0,}",
                "完税凭证号（减免税证明号） ",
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
                "税额总计：[0-9.]{0,}",
                "税额总计：",
                policy::setTax
        );
        setPolicyProperty(
                content,
                "税额总计：[0-9.]{0,}",
                "税额总计：",
                policy::setTax
        );
        setPolicyProperty(
                content,
                "邮政编码：[0-9]{0,}",
                "邮政编码：",
                policy::setSignCompanyPostCode
        );
        setPolicyProperty(
                content,
                "服务电话：[0-9]{0,}",
                "服务电话：",
                policy::setSignCompanyTel
        );
        setPolicyProperty(
                content,
                "服务电话：[0-9]{0,}",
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
                policy::setBillName
        );
        setPolicyProperty(
                content,
                "公司名称：[一-龥0-9]{0,}",
                "公司名称：",
                policy::setSignCompany
        );
        setPolicyProperty(
                content,
                "公司地址：[一-龥0-9]{0,}",
                "公司地址：",
                policy::setSignCompanyAddress
        );
    }
}
