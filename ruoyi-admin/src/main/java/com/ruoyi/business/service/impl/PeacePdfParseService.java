package com.ruoyi.business.service.impl;

import com.ruoyi.business.domain.Policy;
import com.ruoyi.business.service.IPdfParseService;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.stereotype.Service;

/**
 * 安盛天平保险单解析
 */
@Service
public class PeacePdfParseService implements IPdfParseService {

    @Override
    public void parserEnergyCommercialInsurance(String content, Policy policy) {
        setPolicyProperty(content, "保险单号： [a-zA-Z0-9]{0,}", "保险单号： ", policy::setPolicyNumber);
        setPolicyProperty(content, "被保险人 姓名：[一-龥]{0,}", "被保险人 姓名：", policy::setInsuredName);
        setPolicyProperty(content, "本保单投保人为： [一-龥]{0,}", "本保单投保人为： ", policy::setPolicyName);
        setPolicyProperty(content,"身份证号（统一社会信用代码）：[0-9A-Za-z]{1,}","身份证号（统一社会信用代码）：",policy::setInsuredLicence);
        setPolicyProperty(content,"地址：[一-龥a-zA-Z0-9]{1,}","地址：",policy::setInsuredAddress);
        setPolicyProperty(content,"联系方式：[0-9*]{1,}","联系方式：",policy::setInsuredContractPhone);
        setPolicyProperty(content,"[一-龥()]{1,}机动车种类","机动车种类",policy::setMotorVehicleType);
        setPolicyProperty(content,"[A-Za-z0-9]{1,}号牌号码","号牌号码",policy::setPlateNumber);
        setPolicyProperty(content,"[一-龥()]{1,}使用性质 ","使用性质 ",policy::setVehicleUsageNature);
        setPolicyProperty(content,"[A-Za-z0-9*]{1,}发动机号","发动机号",policy::setEngineNumber);
        setPolicyProperty(content,"[A-Za-z0-9]{1,}V I N 码/ 车架号","V I N 码/ 车架号",policy::setFrameNumber);
        setPolicyProperty(content,"核定载客 [0-9]{1,}","核定载客 ",num -> policy.setSeatsNumber(Long.parseLong(num)));
        setPolicyProperty(content,"签单日期： [0-9-: ]{1,}","签单日期： ",date -> policy.setSignDate(DateUtils.parseDate(date)));
        setPolicyProperty(content,"保险费合计（人民币大写）： [一-龥]{1,} （￥： [0-9.,]{1,}","保险费合计（人民币大写）： [",policy::setInsuranceFee);
        setPolicyProperty(content,"保险费合计（人民币大写）： [一-龥]{1,} （￥： [0-9.,]{1,} 元） [ 0-9年月日秒]{1,}","保险费合计（人民币大写）： [一-龥]{1,} （￥： [0-9.,]{1,} 元） ",date -> policy.setPolicyStartTime(DateUtils.parseDate(date)));
        setPolicyProperty(content,"起至 [0-9年月日时秒 ]{1,}","起至 ",date -> policy.setPolicyEndTime(DateUtils.parseDate(date)));
        setPolicyProperty(content,"公司名称： [一-龥()]{1,}","公司名称： ",policy::setSignCompany);
        setPolicyProperty(content,"公司地址： [一-龥()0-9]{1,}","公司地址： ",policy::setSignCompanyAddress);
        setPolicyProperty(content,"核保： [一-龥()0-9]{1,}","核保： ",policy::setConfirmName);
        setPolicyProperty(content,"制单： [一-龥()0-9]{1,}","制单： ",policy::setBillName);
        setPolicyProperty(content,"经办： [一-龥()0-9]{1,}","经办： ",policy::setHandleName);

    }

    @Override
    public void parseCommercialInsurance(String content, Policy policy) {
        setPolicyProperty(content, "保险单号： [a-zA-Z0-9]{0,}", "保险单号： ", policy::setPolicyNumber);
        setPolicyProperty(content, "被保险人 姓名：[一-龥]{0,}", "被保险人 姓名：", policy::setInsuredName);
        setPolicyProperty(content, "本保单投保人为： [一-龥]{0,}", "本保单投保人为： ", policy::setPolicyName);
        setPolicyProperty(content,"身份证号（统一社会信用代码）：[0-9A-Za-z]{1,}","身份证号（统一社会信用代码）：",policy::setInsuredLicence);
        setPolicyProperty(content,"地址：[一-龥a-zA-Z0-9]{1,}","地址：",policy::setInsuredAddress);
        setPolicyProperty(content,"联系方式：[0-9*]{1,}","联系方式：",policy::setInsuredContractPhone);
        setPolicyProperty(content,"[一-龥()]{1,}机动车种类","机动车种类",policy::setMotorVehicleType);
        setPolicyProperty(content,"[A-Za-z0-9]{1,}号牌号码","号牌号码",policy::setPlateNumber);
        setPolicyProperty(content,"[一-龥()]{1,}使用性质 ","使用性质 ",policy::setVehicleUsageNature);
        setPolicyProperty(content,"[A-Za-z0-9]{1,}发动机号码","发动机号码",policy::setEngineNumber);
        setPolicyProperty(content,"[A-Za-z0-9]{1,}V I N 码/ 车架号","V I N 码/ 车架号",policy::setFrameNumber);
        setPolicyProperty(content,"核定载客 [0-9]{1,}","核定载客 ",num -> policy.setSeatsNumber(Long.parseLong(num)));
        setPolicyProperty(content,"签单日期： [0-9-: ]{1,}","签单日期： ",date -> policy.setSignDate(DateUtils.parseDate(date)));
        setPolicyProperty(content,"保险费合计（人民币大写）： [一-龥]{1,} （￥： [0-9.,]{1,}","保险费合计（人民币大写）： [",policy::setInsuranceFee);
        setPolicyProperty(content,"特别约定 保险期间 [0-9年月日秒 ]{1,}","特别约定 保险期间 ",date -> policy.setPolicyStartTime(DateUtils.parseDate(date)));
        setPolicyProperty(content,"起至 [0-9年月日时秒 ]{1,}","起至 ",date -> policy.setPolicyEndTime(DateUtils.parseDate(date)));
        setPolicyProperty(content,"公司名称： [一-龥()]{1,}","公司名称： ",policy::setSignCompany);
        setPolicyProperty(content,"公司地址： [一-龥()0-9]{1,}","公司地址： ",policy::setSignCompanyAddress);
        setPolicyProperty(content,"核保： [一-龥()0-9]{1,}","核保： ",policy::setConfirmName);
        setPolicyProperty(content,"制单： [一-龥()0-9]{1,}","制单： ",policy::setBillName);
        setPolicyProperty(content,"经办： [一-龥()0-9]{1,}","经办： ",policy::setHandleName);
    }

    @Override
    public void parseAccidentInsurance(String content, Policy policy) {

    }

    @Override
    public void parseCompulsoryTrafficInsurance(String content, Policy policy) {
        setPolicyProperty(content, "保险单号： [a-zA-Z0-9]{0,}", "保险单号： ", policy::setPolicyNumber);
        setPolicyProperty(content, "被保险人 [一-龥]{0,}", "被保险人 ", policy::setInsuredName);
        setPolicyProperty(content,"被保险人身份证号码（统一社会信用代码） [0-9A-Za-z]{1,}","被保险人身份证号码（统一社会信用代码） ",policy::setInsuredLicence);
        setPolicyProperty(content,"地址 [一-龥a-zA-Z0-9]{1,}","地址 ",policy::setInsuredAddress);
        setPolicyProperty(content,"地址 [一-龥a-zA-Z0-9]{1,} [0-9*]{1,}","地址 [一-龥a-zA-Z0-9]{1,} ",policy::setInsuredContractPhone);
        setPolicyProperty(content,"[一-龥()]{1,}机动车种类","机动车种类",policy::setMotorVehicleType);
        setPolicyProperty(content,"[A-Za-z0-9]{1,}号牌号码","号牌号码",policy::setPlateNumber);
        setPolicyProperty(content,"[一-龥()]{1,}使用性质","使用性质",policy::setVehicleUsageNature);
        setPolicyProperty(content,"[A-Za-z0-9]{1,}发动机号码","发动机号码",policy::setEngineNumber);
        setPolicyProperty(content,"[A-Za-z0-9]{1,}识别代码（车架号）","识别代码（车架号）",policy::setFrameNumber);
        setPolicyProperty(content,"核定载客 [0-9]{1,}","核定载客 ",num -> policy.setSeatsNumber(Long.parseLong(num)));
        setPolicyProperty(content,"[0-9.]{1,}L排量","L排量",policy::setDisplacement);
        setPolicyProperty(content,"[0-9.]{1,}功率","功率",policy::setPower);
        setPolicyProperty(content,"[0-9-]{1,}登记日期","登记日期",date -> policy.setSignDate(DateUtils.parseDate(date)));
        setPolicyProperty(content,"保险费合计（人民币大写）： [一-龥]{1,} （￥： [0-9.]{1,}","保险费合计（人民币大写）： [一-龥]{1,} （￥： ",policy::setInsuranceFee);
        setPolicyProperty(content,"KW 保险期间 [0-9年月日秒 ]{1,}","KW 保险期间 ",date -> policy.setPolicyStartTime(DateUtils.parseDate(date)));
        setPolicyProperty(content,"起至 [0-9年月日时秒 ]{1,}","起至 ",date -> policy.setPolicyEndTime(DateUtils.parseDate(date)));
        setPolicyProperty(content,"公司名称： [一-龥()]{1,}","公司名称： ",policy::setSignCompany);
        setPolicyProperty(content,"公司地址： [一-龥()0-9]{1,}","公司地址： ",policy::setSignCompanyAddress);
        setPolicyProperty(content,"核保： [一-龥()0-9]{1,}","核保： ",policy::setConfirmName);
        setPolicyProperty(content,"制单： [一-龥()0-9]{1,}","制单： ",policy::setBillName);
        setPolicyProperty(content,"经办： [一-龥()0-9]{1,}","经办： ",policy::setHandleName);

    }
}
