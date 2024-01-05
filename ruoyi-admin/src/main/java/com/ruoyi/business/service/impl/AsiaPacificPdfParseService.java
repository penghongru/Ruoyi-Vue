package com.ruoyi.business.service.impl;

import com.ruoyi.business.domain.Policy;
import com.ruoyi.business.service.IPdfParseService;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.stereotype.Service;

@Service
public class AsiaPacificPdfParseService implements IPdfParseService {
    @Override
    public void parseCommercialInsurance(String content, Policy policy) {

    }

    @Override
    public void parseAccidentInsurance(String content, Policy policy) {

    }

    @Override
    public void parseCompulsoryTrafficInsurance(String content, Policy policy) {
        setPolicyProperty(content, "保险单号码： [a-zA-Z0-9]{0,}", "保险单号码： ", policy::setPolicyNumber);
        setPolicyProperty(
                content,
                "收费确认时间： [0-9- :]{0,}",
                "收费确认时间： ",
                value -> policy.setChargeConfirmTime(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "承保确认时间： [0-9- :]{0,}",
                "承保确认时间： ",
                value -> policy.setInsuranceTime(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "被保险人 [一-龥]{0,}",
                "被保险人 ",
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
                "地址 [一-龥]{0,}",
                "地址 ",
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
                "识别代码/车架号 [0-9a-zA-Z-]{0,}",
                "识别代码/车架号 ",
                policy::setFrameNumber
        );
        setPolicyProperty(
                content,
                "厂牌型号 [一-龥0-9a-zA-Z-]{0,}",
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
                "登记日期 [0-9年月]{0,}",
                "登记日期 ",
                value -> policy.setSignDate(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "排气量 [0-9.]{0,}",
                "排气量 ",
                policy::setDisplacement
        );
        setPolicyProperty(
                content,
                "功率 [0-9.]{0,}",
                "功率 ",
                policy::setPower
        );
        setPolicyProperty(
                content,
                "保险费用合计（人民币大写）： [一-龥]{0,} （¥： [0-9.]{0,}",
                "保险费用合计（人民币大写）： [一-龥]{0,} （¥： ",
                policy::setInsuranceFee
        );
        setPolicyProperty(
                content,
                "救助基金：（ [0-9.]{0,}",
                "救助基金：（ ",
                policy::setReliefFund
        );
        setPolicyProperty(
                content,
                "保险期间自 [0-9年月日时分秒]{0,}",
                "保险期间自 ",
                value -> policy.setPolicyStartTime(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "起至 [0-9年月日时分秒]{0,}",
                "起至 ",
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
                "整备质量 [0-9.一-龥]{0,}",
                "整备质量 ",
                policy::setCurbWeight
        );
        setPolicyProperty(
                content,
                "纳税人识别号 [0-9a-zA-Z]{0,}",
                "纳税人识别号 ",
                policy::setTaxNumber
        );
        setPolicyProperty(
                content,
                "当年应缴 ¥： [0-9.]{0,}",
                "当年应缴 ¥： ",
                policy::setPayableCurrent
        );
        setPolicyProperty(
                content,
                "往年补缴 ¥： [0-9.]{0,}",
                "往年补缴 ¥： ",
                policy::setPayablePass
        );
        setPolicyProperty(
                content,
                "滞纳金 ¥： [0-9.]{0,}",
                "滞纳金 ¥： ",
                policy::setLatePayment
        );
        setPolicyProperty(
                content,
                "合计（人民币大写）： [一-龥]{0,} ¥： [0-9.]{0,}",
                "合计（人民币大写）： [一-龥]{0,} ¥： ",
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
                "开具税务机构 [一-龥]{0,}",
                "开具税务机构 ",
                policy::setTaxAuthorities
        );
        setPolicyProperty(
                content,
                "公司名称： [一-龥]{0,}",
                "公司名称： ",
                policy::setSignCompany
        );
        setPolicyProperty(
                content,
                "邮编： [0-9]{0,}",
                "邮编： ",
                policy::setSignCompanyPostCode
        );
        setPolicyProperty(
                content,
                "邮编： [0-9]{0,}",
                "邮编： ",
                policy::setSignCompanyPostCode
        );
        setPolicyProperty(
                content,
                "公司地址： [^保险人一-龥0-9-]{0,}[^保险人]{0,}",
                "公司地址： ",
                policy::setSignCompanyAddress
        );
        setPolicyProperty(
                content,
                "联系电话： [0-9]{0,}",
                "联系电话： ",
                policy::setSignCompanyTel
        );
        setPolicyProperty(
                content,
                "签单日期： [0-9年月日]{0,}",
                "签单日期： ",
                value -> policy.setSignDate(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "核保： [一-龥]{0,}",
                "核保： ",
                policy::setConfirmName
        );
        setPolicyProperty(
                content,
                "制单： [一-龥]{0,}",
                "制单： ",
                policy::setBillName
        );
        setPolicyProperty(
                content,
                "经办： [一-龥]{0,}",
                "经办： ",
                policy::setHandleName
        );
        setPolicyProperty(
                content,
                "销售从业人员：[一-龥]{0,}",
                "销售从业人员：",
                policy::setSalesman
        );
        setPolicyProperty(
                content,
                "执业证书编号:[0-9]{0,}",
                "执业证书编号:",
                policy::setSalesmanLicence
        );
    }
}
