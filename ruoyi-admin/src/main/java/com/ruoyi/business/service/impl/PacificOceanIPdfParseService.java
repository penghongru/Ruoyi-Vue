package com.ruoyi.business.service.impl;

import com.google.common.collect.ImmutableMap;
import com.ruoyi.business.domain.Policy;
import com.ruoyi.business.service.IPdfParseService;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.stereotype.Service;

@Service
public class PacificOceanIPdfParseService implements IPdfParseService {


    @Override
    public void parserEnergyCommercialInsurance(String content, Policy policy) {
        setPolicyProperty(content, "保险单号：[0-9a-zA-Z]{0,}", "保险单号：", policy::setPolicyNumber);
        setPolicyProperty(content, "被保险人：[一-龥]{0,}", "被保险人：", policy::setInsuredName);
        setPolicyProperty(content, "手机号：[0-9*]{0,}", "手机号：", policy::setInsuredContractPhone);
        setPolicyProperty(content, "证件类型：[一-龥]{0,}", "证件类型：", value -> {
            if (value.contains("港澳")) {
                policy.setInsuredLicenceType("0");
            } else if (value.contains("身份证")) {
                policy.setInsuredLicenceType("1");
            }
        });
        setPolicyProperty(content, "证件号：[a-zA-Z0-9]{0,}", "证件号：", policy::setInsuredLicence);
        setPolicyProperty(content, "证件号：[a-zA-Z0-9]{0,} 地址：[一-龥]{0,}", "证件号：[a-zA-Z0-9]{0,} 地址：", policy::setInsuredAddress);
        setPolicyProperty(content, "车主：[一-龥]{0,}", "车主：", policy::setDrivingLicenseOwner);
        setPolicyProperty(content, "投保人：[一-龥]{0,}", "投保人：", policy::setPolicyName);
        setPolicyProperty(content, "号牌号码 [一-龥a-zA-Z0-9]{0,}", "号牌号码 ", policy::setPlateNumber);
        setPolicyProperty(content, "本保单厂牌型号为:[一-龥a-zA-Z0-9]{0,}", "本保单厂牌型号为:", policy::setBrandModel);
        setPolicyProperty(content, "发动机号 [a-zA-Z0-9-]{0,}", "发动机号 ", policy::setEngineNumber);
        setPolicyProperty(content, "初次登记日期 [0-9/]{0,}", "初次登记日期 ", value -> policy.setRegistrationDate(DateUtils.parseDate(value)));
        setPolicyProperty(content, "车架号 [a-zA-Z0-9]{0,}", "车架号 ", policy::setFrameNumber);
        setPolicyProperty(content, "机动车种类 [a-zA-Z0-9一-龥]{0,}", "机动车种类 ", policy::setMotorVehicleType);
        setPolicyProperty(content, "使用性质 [a-zA-Z0-9一-龥]{0,}", "使用性质 ", policy::setVehicleUsageNature);
        setPolicyProperty(content, "核定载质量 [0-9.]{0,}", "核定载质量 ", policy::setLoadQuality);
        setPolicyProperty(content, "核定载客 [0-9]{0,}", "核定载客 ", value -> policy.setSeatsNumber(Long.parseLong(value)));
        setPolicyProperty(content, "保险费合计（人民币大写）：[一-龥]{0,} （￥：[0-9.]{0,}", "保险费合计（人民币大写）：[一-龥]{0,} （￥：", policy::setInsuranceFee);
        setPolicyProperty(content, "保险期间：[0-9年月日  :]{0,}", "保险期间：", value ->  policy.setPolicyStartTime(DateUtils.parseDate(value)));
        setPolicyProperty(content, "起至 [0-9年月日  :]{0,}", "起至 ", value ->  policy.setPolicyEndTime(DateUtils.parseDate(value)));
        setPolicyProperty(content, "公司名称：[一-龥]{0,}", "公司名称：", policy::setSignCompany);
        setPolicyProperty(content, "公司地址：[一-龥]{0,}", "公司地址：", policy::setSignCompanyAddress);
        setPolicyProperty(content, "收费确认时间：[0-9/ :]{0,}", "收费确认时间：", value -> policy.setConfirmDate(DateUtils.parseDate(value)));
        setPolicyProperty(content, " 保单生成时间：[0-9/ :]{0,}", " 保单生成时间：", value -> policy.setBillDate(DateUtils.parseDate(value)));
        setPolicyProperty(content, "邮政编码：[0-9]{0,}", "邮政编码：", policy::setSignCompanyPostCode);
        setPolicyProperty(content, "联系电话：[0-9]{0,}", "联系电话：", policy::setSignCompanyTel);
        setPolicyProperty(content, "保险合同争议解决方式：[一-龥()]{0,}", "保险合同争议解决方式：", policy::setDisputeResolution);
        setPolicyProperty(content, "核保：[一-龥()]{0,}", "核保：", policy::setConfirmName);
        setPolicyProperty(content, "制单：[一-龥()]{0,}", "制单：", policy::setBillName);
        setPolicyProperty(content, "经办：[一-龥()]{0,}", "经办：", policy::setHandleName);
        setPolicyProperty(content, "签单日期：[0-9/]{0,}", "签单日期：", value -> policy.setSignDate(DateUtils.parseDate(value)));
    }

    @Override
    public void parseCommercialInsurance(String content, Policy policy) {
        setPolicyProperty(content, "保险单号：[0-9a-zA-Z]{0,}", "保险单号：", policy::setPolicyNumber);
        setPolicyProperty(content, "被保险人：[一-龥]{0,}", "被保险人：", policy::setInsuredName);
        setPolicyProperty(content, "手机号：[0-9*]{0,}", "手机号：", policy::setInsuredContractPhone);
        setPolicyProperty(content, "证件类型：[一-龥]{0,}", "证件类型：", value -> {
            if (value.contains("港澳")) {
                policy.setInsuredLicenceType("0");
            } else if (value.contains("身份证")) {
                policy.setInsuredLicenceType("1");
            }
        });
        setPolicyProperty(content, "证件号：[a-zA-Z0-9]{0,}", "证件号：", policy::setInsuredLicence);
        setPolicyProperty(content, "地址：[一-龥]{0,}", "地址：", policy::setInsuredAddress);
        setPolicyProperty(content, "车主：[一-龥]{0,}", "车主：", policy::setDrivingLicenseOwner);
        setPolicyProperty(content, "投保人：[一-龥]{0,}", "投保人：", policy::setPolicyName);
        setPolicyProperty(content, "号牌号码：[一-龥a-zA-Z0-9]{0,}", "号牌号码：", policy::setPlateNumber);
        setPolicyProperty(content, "本保单厂牌型号为:[一-龥a-zA-Z0-9]{0,}", "本保单厂牌型号为:", policy::setBrandModel);
        setPolicyProperty(content, "发动机号：[a-zA-Z0-9-]{0,}", "发动机号：", policy::setEngineNumber);
        setPolicyProperty(content, "初次登记日期：[0-9/]{0,}", "初次登记日期：", value -> policy.setRegistrationDate(DateUtils.parseDate(value)));
        setPolicyProperty(content, "车架号：[a-zA-Z0-9]{0,}", "车架号：", policy::setFrameNumber);
        setPolicyProperty(content, "机动车种类：[a-zA-Z0-9一-龥]{0,}", "机动车种类：", policy::setMotorVehicleType);
        setPolicyProperty(content, "使用性质：[a-zA-Z0-9一-龥]{0,}", "使用性质：", policy::setVehicleUsageNature);
        setPolicyProperty(content, "核定载质量：[0-9.]{0,}", "核定载质量：", policy::setLoadQuality);
        setPolicyProperty(content, "核定载客：[0-9]{0,}", "核定载客：", value -> policy.setSeatsNumber(Long.parseLong(value)));
        setPolicyProperty(content, "保险费合计（人民币大写）：[一-龥]{0,}       （￥：[0-9.]{0,}", "保险费合计（人民币大写）：[一-龥]{0,}       （￥：", policy::setInsuranceFee);
        setPolicyProperty(content, "保险期间：[0-9年月日  :]{0,}", "保险期间：", value ->  policy.setPolicyStartTime(DateUtils.parseDate(value)));
        setPolicyProperty(content, "起至 [0-9年月日  :]{0,}", "起至 ", value ->  policy.setPolicyEndTime(DateUtils.parseDate(value)));
        setPolicyProperty(content, "公司名称：[一-龥]{0,}", "公司名称：", policy::setSignCompany);
        setPolicyProperty(content, "公司地址：[一-龥]{0,}", "公司地址：", policy::setSignCompanyAddress);
        setPolicyProperty(content, "收费确认时间：[0-9/ :]{0,}", "收费确认时间：", value -> policy.setConfirmDate(DateUtils.parseDate(value)));
        setPolicyProperty(content, "保单生成时间：[0-9/ :]{0,}", "保单生成时间：", value -> policy.setBillDate(DateUtils.parseDate(value)));
        setPolicyProperty(content, "邮政编码：[0-9]{0,}", "邮政编码：", policy::setSignCompanyPostCode);
        setPolicyProperty(content, "联系电话：[0-9]{0,}", "联系电话：", policy::setSignCompanyTel);
        setPolicyProperty(content, "保险合同争议解决方式：[一-龥()]{0,}", "保险合同争议解决方式：", policy::setDisputeResolution);
        setPolicyProperty(content, "核保：[一-龥()]{0,}", "核保：", policy::setConfirmName);
        setPolicyProperty(content, "制单：[一-龥()]{0,}", "制单：", policy::setBillName);
        setPolicyProperty(content, "经办：[一-龥()]{0,}", "经办：", policy::setHandleName);
        setPolicyProperty(content, "签单日期：[0-9/]{0,}", "签单日期：", value -> policy.setSignDate(DateUtils.parseDate(value)));
    }
    @Override
    public void parseAccidentInsurance(String content, Policy policy) {
        setPolicyProperty(content, "保险单号:[a-zA-Z0-9]{0,}", "保险单号:", policy::setPolicyNumber);
        setPolicyProperty(content, "投保人名称：[一-龥]{0,}", "投保人名称：", policy::setPolicyName);
        setPolicyProperty(content, "投保人证件类型： [一-龥]{0,}", "投保人证件类型： ：", value -> {
            if (value.contains("港澳")) {
                policy.setPolicyLicenceType("0");
            } else if (value.contains("身份证")) {
                policy.setPolicyLicenceType("1");
            }
        });
        setPolicyProperty(content, "投保人手机号码： [0-9*]{0,}", "投保人手机号码： ", policy::setPolicyPhone);
        setPolicyProperty(content, "受益人：[一-龥]{0,}", "受益人：", policy::setBeneficiaryType);
        setPolicyProperty(content, "购买份数：[0-9]{0,}", "购买份数：", value -> policy.setBuyCopies(Long.parseLong(value)));
        setPolicyProperty(content, "车牌号: [a-zA-Z0-9-]{0,}", "车牌号: ", policy::setPlateNumber);
        setPolicyProperty(content, "车架号: [a-zA-Z0-9]{0,}", "车架号: ", policy::setFrameNumber);
        setPolicyProperty(content, "发动机号: [a-zA-Z0-9-]{0,}", "发动机号: ", policy::setEngineNumber);
        setPolicyProperty(content, "核定座位数: [0-9]{0,}", "核定座位数: ", value -> policy.setSeatsNumber(Long.parseLong(value)));
        setPolicyProperty(content, "车辆使用性质: [一-龥]{0,}", "车辆使用性质: ", policy::setVehicleUsageNature);
        setPolicyProperty(content, "保险费合计（大写）：人民币 [一-龥]{0,}（RMB: ￥[0-9.]{0,}", "保险费合计（大写）：人民币 [一-龥]{0,}（RMB: ￥", policy::setInsuranceFee);
        setPolicyProperty(
                content,
                "自（From）[0-9年月日]{0,}",
                "自（From）",
                value -> policy.setPolicyStartTime(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "至（To）[0-9年月日]{0,}",
                "至（To）",
                value -> policy.setPolicyEndTime(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "签单公司信息:  地址：  邮编：  电话： 传真：  [一-龥]{0,}",
                "签单公司信息:  地址：  邮编：  电话： 传真：  ",
                policy::setSignCompany
        );
        setPolicyProperty(
                content,
                "签单公司信息:  地址：  邮编：  电话： 传真：  中国太平洋财产保险股份有限公司  （公司签章）  核保 制单 经办 签单日期  [一-龥0-9-、 ]{0,}房",
                "签单公司信息:  地址：  邮编：  电话： 传真：  中国太平洋财产保险股份有限公司  （公司签章）  核保 制单 经办 签单日期  ",
                policy::setSignCompanyAddress
        );
        setPolicyProperty(
                content,
                "签单公司信息:  地址：  邮编：  电话： 传真：  中国太平洋财产保险股份有限公司  （公司签章）  核保 制单 经办 签单日期  [一-龥0-9-、 ]{0,}房  [0-9]{0,}",
                "签单公司信息:  地址：  邮编：  电话： 传真：  中国太平洋财产保险股份有限公司  （公司签章）  核保 制单 经办 签单日期  [一-龥0-9-、 ]{0,}房  ",
                policy::setSignCompanyPostCode
        );
        setPolicyProperty(
                content,
                "签单公司信息:  地址：  邮编：  电话： 传真：  中国太平洋财产保险股份有限公司  （公司签章）  核保 制单 经办 签单日期  [一-龥0-9-、 ]{0,}房  [0-9]{0,}  [0-9]{0,}",
                "签单公司信息:  地址：  邮编：  电话： 传真：  中国太平洋财产保险股份有限公司  （公司签章）  核保 制单 经办 签单日期  [一-龥0-9-、 ]{0,}房  [0-9]{0,}  ",
                policy::setSignCompanyTel
        );
        setPolicyProperty(
                content,
                "签单公司信息:  地址：  邮编：  电话： 传真：  中国太平洋财产保险股份有限公司  （公司签章）  核保 制单 经办 签单日期  [一-龥0-9-、 ]{0,}房  [0-9]{0,}  [0-9]{0,}  [a-zA-Z一-龥]{0,}",
                "签单公司信息:  地址：  邮编：  电话： 传真：  中国太平洋财产保险股份有限公司  （公司签章）  核保 制单 经办 签单日期  [一-龥0-9-、 ]{0,}房  [0-9]{0,}  [0-9]{0,}  ",
                policy::setConfirmName
        );
        setPolicyProperty(
                content,
                "签单公司信息:  地址：  邮编：  电话： 传真：  中国太平洋财产保险股份有限公司  （公司签章）  核保 制单 经办 签单日期  [一-龥0-9-、 ]{0,}房  [0-9]{0,}  [0-9]{0,}  [a-zA-Z一-龥]{0,} [a-zA-Z一-龥]{0,}",
                "签单公司信息:  地址：  邮编：  电话： 传真：  中国太平洋财产保险股份有限公司  （公司签章）  核保 制单 经办 签单日期  [一-龥0-9-、 ]{0,}房  [0-9]{0,}  [0-9]{0,}  [a-zA-Z一-龥]{0,}",
                policy::setBillName
        );
        setPolicyProperty(
                content,
                "签单公司信息:  地址：  邮编：  电话： 传真：  中国太平洋财产保险股份有限公司  （公司签章）  核保 制单 经办 签单日期  [一-龥0-9-、 ]{0,}房  [0-9]{0,}  [0-9]{0,}  [a-zA-Z一-龥]{0,} [a-zA-Z一-龥]{0,} [a-zA-Z一-龥]{0,}",
                "签单公司信息:  地址：  邮编：  电话： 传真：  中国太平洋财产保险股份有限公司  （公司签章）  核保 制单 经办 签单日期  [一-龥0-9-、 ]{0,}房  [0-9]{0,}  [0-9]{0,}  [a-zA-Z一-龥]{0,} [a-zA-Z一-龥]{0,}",
                policy::setHandleName
        );
        setPolicyProperty(
                content,
                "签单公司信息:  地址：  邮编：  电话： 传真：  中国太平洋财产保险股份有限公司  （公司签章）  核保 制单 经办 签单日期  [一-龥0-9-、 ]{0,}房  [0-9]{0,}  [0-9]{0,}  [a-zA-Z一-龥]{0,} [a-zA-Z一-龥]{0,} [a-zA-Z一-龥]{0,} [0-9-]{0,}",
                "签单公司信息:  地址：  邮编：  电话： 传真：  中国太平洋财产保险股份有限公司  （公司签章）  核保 制单 经办 签单日期  [一-龥0-9-、 ]{0,}房  [0-9]{0,}  [0-9]{0,}  [a-zA-Z一-龥]{0,} [a-zA-Z一-龥]{0,} [a-zA-Z一-龥]{0,} ",
                value -> policy.setSignDate(DateUtils.parseDate(value))
        );

    }
    @Override
    public void parseCompulsoryTrafficInsurance(String content, Policy policy) {
        setPolicyProperty(content, ImmutableMap.of(
                "[a-zA-Z0-9(一-龥)]{0,}保险单号：  ", "保险单号：  ",
                "[a-zA-Z0-9(一-龥)]{0,}保险单号：", "保险单号："
        ), policy::setPolicyNumber);
        setPolicyProperty(content, "车牌为:[a-zA-Z0-9(]{0,}", "车牌为:", policy::setPlateNumber);
        setPolicyProperty(
                content,
                "收费确认时间：[0-9/ :]{0,}",
                "收费确认时间：",
                value -> policy.setChargeConfirmTime(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "保单生成时间：[0-9/ :]{0,}",
                "保单生成时间：",
                value -> policy.setInsuranceTime(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "销售人员：[一-龥， ]{0,}",
                "销售人员：",
                policy::setSalesman
        );
        setPolicyProperty(
                content,
                "销售人员：[一-龥， ]{0,}[0-9，]{0,}",
                "销售人员：[一-龥， ]{0,}",
                policy::setSalesmanLicence
        );
        setPolicyProperty(
                content,
                "被 保 险 人 [一-龥]{0,}",
                "被 保 险 人 ",
                policy::setInsuredName
        );
        setPolicyProperty(
                content,
                "被保险人身份证号码[(]统一社会信用代码[)] [A-Za-z0-9]{0,}",
                "被保险人身份证号码[(]统一社会信用代码[)] ",
                policy::setInsuredLicence
        );
        setPolicyProperty(
                content,
                "地           址 [一-龥a-zA-Z]{0,}",
                "地           址 ",
                policy::setInsuredAddress
        );
        setPolicyProperty(
                content,
                "联 系 电 话 [0-9*]{0,}",
                "联 系 电 话 ",
                policy::setInsuredContractPhone
        );
        setPolicyProperty(
                content,
                "被  保  险  机  动  车  号 牌 号 码 [a-zA-Z0-9*]{0,}",
                "被  保  险  机  动  车  号 牌 号 码 ",
                policy::setPlateNumber
        );
        setPolicyProperty(
                content,
                "使 用 性 质 [0-9一-龥]{0,}",
                "使 用 性 质 ",
                policy::setVehicleUsageNature
        );
        setPolicyProperty(
                content,
                "发动机号码 [0-9a-zA-Z-]{0,}",
                "发动机号码 ",
                policy::setEngineNumber
        );
        setPolicyProperty(
                content,
                "识别代码[(]车架号[)] [0-9a-zA-Z-]{0,}",
                "识别代码[(]车架号[)] ",
                policy::setFrameNumber
        );
        setPolicyProperty(
                content,
                "厂牌型号为:[0-9a-zA-Z ]{0,}",
                "厂牌型号为:",
                policy::setBrandModel
        );
        setPolicyProperty(
                content,
                "核 定 载 客 [0-9]{0,}",
                "核 定 载 客 ",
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
                "排         量 [0-9.]{0,}",
                "排         量 ",
                policy::setDisplacement
        );
        setPolicyProperty(
                content,
                "功             率 [0-9.]{0,}",
                "功             率 ",
                policy::setPower
        );
        setPolicyProperty(
                content,
                "登 记 日 期 [0-9/]{0,}",
                "登 记 日 期 ",
                value -> policy.setRegistrationDate(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "保险费合计（人民币大写）：[一-龥]{0,} （￥：[0-9.]{0,}",
                "保险费合计（人民币大写）：[一-龥]{0,} （￥：",
                policy::setInsuranceFee
        );
        setPolicyProperty(
                content,
                "救助基金（ %）￥：[0-9.]{0,}",
                "救助基金（ %）￥：",
                policy::setReliefFund
        );
        setPolicyProperty(
                content,
                "保险期间自[0-9年月日:]{0,}",
                "保险期间自",
                value -> policy.setPolicyStartTime(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "起至[0-9年月日:]{0,}",
                "起至",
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
                "纳税人识别号 [a-zA-Z0-9.]{0,}",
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
                "滞 纳 金 ￥ [0-9.]{0,}",
                "滞 纳 金 ￥ ",
                policy::setLatePayment
        );
        setPolicyProperty(
                content,
                "合计（人民币大写）：   （￥：[0-9.]{0,}",
                "合计（人民币大写）：   （￥：",
                policy::setTravelTax
        );
        setPolicyProperty(
                content,
                "完税凭证号（减免税证明号） [0-9]{0,}",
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
                "邮政编码： [0-9]{0,}",
                "邮政编码： ",
                policy::setSignCompanyPostCode
        );
        setPolicyProperty(
                content,
                "服务电话： [0-9]{0,}",
                "服务电话： ",
                policy::setSignCompanyTel
        );
        setPolicyProperty(
                content,
                "签单日期： [0-9/]{0,}",
                "签单日期： ",
                value -> policy.setSignDate(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "核保： [一-龥a-zA-Z]{0,}",
                "核保： ",
                policy::setConfirmName
        );
        setPolicyProperty(
                content,
                "制单： [一-龥a-zA-Z]{0,}",
                "制单： ",
                policy::setBillName
        );
        setPolicyProperty(
                content,
                "经办： [一-龥a-zA-Z()]{0,}",
                "经办： ",
                policy::setHandleName
        );

    }
}
