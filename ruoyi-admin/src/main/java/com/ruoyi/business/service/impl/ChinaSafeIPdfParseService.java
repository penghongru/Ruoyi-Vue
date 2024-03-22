package com.ruoyi.business.service.impl;

import com.google.common.collect.ImmutableMap;
import com.ruoyi.business.domain.Policy;
import com.ruoyi.business.service.IPdfParseService;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.stereotype.Service;

@Service
public class ChinaSafeIPdfParseService implements IPdfParseService {
    @Override
    public void parseCommercialInsurance(String content, Policy policy) {
        setPolicyProperty(content, "保险单号：[0-9]{0,}", "保险单号：", policy::setPolicyNumber);
        setPolicyProperty(content, ImmutableMap.of(
                "[0-9a-zA-Z]{0,}  使用性质  号牌号码",
                "  使用性质  号牌号码",
                "被保险人 联系地址  [一-龥]{0,}  [一-龥]{0,}  [一-龥]{0,}  [0-9*]{0,}     [A-Za-z0-9]{0,}",
                "被保险人 联系地址  [一-龥]{0,}  [一-龥]{0,}  [一-龥]{0,}  [0-9*]{0,}     "
        ), policy::setPlateNumber);
        setPolicyProperty(content, "行驶证车主：[一-龥]{0,}", "行驶证车主：", policy::setDrivingLicenseOwner);
        setPolicyProperty(content, ImmutableMap.of(
                "被保险人  联系地址   [一-龥]{0,}", "被保险人  联系地址   ",
                "被保险人 联系地址  [一-龥]{0,}","被保险人 联系地址  "
        ), policy::setInsuredName);
        setPolicyProperty(content,
                "被保险人  联系地址   [一-龥]{0,}   [一-龥]{0,}",
                "被保险人  联系地址   [一-龥]{0,}   ",
                policy::setInsuredAddress
        );
        setPolicyProperty(content,
                "被保险人  联系地址   [一-龥]{0,}   [一-龥]{0,}   [一-龥]{0,}",
                "被保险人  联系地址   [一-龥]{0,}   [一-龥]{0,}   ",
                policy::setInsuredContract
        );
        setPolicyProperty(
                content,
                "被保险人  联系地址   [一-龥]{0,}   [一-龥]{0,}   [一-龥]{0,}",
                "被保险人  联系地址   [一-龥]{0,}   [一-龥]{0,}   ",
                policy::setInsuredContract
        );
        setPolicyProperty(
                content,
                "被保险人  联系地址   [一-龥]{0,}   [一-龥]{0,}   [一-龥]{0,}   [0-9]{0,}",
                "被保险人  联系地址   [一-龥]{0,}   [一-龥]{0,}   [一-龥]{0,}   ",
                policy::setInsuredContractPhone
        );
        setPolicyProperty(
                content,
                "被保险人  联系地址   [一-龥]{0,}   [一-龥]{0,}   [一-龥]{0,}   [0-9]{0,}      [a-zA-Z0-9]{0,}",
                "被保险人  联系地址   [一-龥]{0,}   [一-龥]{0,}   [一-龥]{0,}   [0-9]{0,}      ",
                policy::setInsuredContractPhone
        );
        setPolicyProperty(
                content,ImmutableMap.of(
                        "新车购置价  [a-zA-Z0-9]{0,}",
                        "新车购置价  "
                ),
                policy::setEngineNumber
        );
        setPolicyProperty(
                content,ImmutableMap.of(
                        "行驶区域 平均年行驶里程 [A-Za-z0-9 ]{0,}[()a-zA-Z0-9]{0,} [a-zA-Z0-9]{0,}",
                        "行驶区域 平均年行驶里程 [A-Za-z0-9 ]{0,}[()a-zA-Z0-9]{0,} "
                ),
                policy::setFrameNumber
        );
        setPolicyProperty(
                content,
                "新车购置价  [a-zA-Z0-9]{0,}  [一-龥]{0,}",
                "新车购置价  [a-zA-Z0-9]{0,}  ",
                policy::setVehicleUsageNature
        );
        setPolicyProperty(
                content,
                "所属性质 [一-龥]{0,}",
                "新车购置价  [a-zA-Z0-9]{0,}  ",
                policy::setProperties
        );
        setPolicyProperty(
                content,
                "所属性质 [一-龥]{0,}  [一-龥]{0,}",
                "所属性质 [一-龥]{0,}  ",
                policy::setMotorVehicleType
        );
        setPolicyProperty(
                content,
                "平均年行驶里程  [ (a-zA-Z0-9.]{0,}[)]{0,}",
                "平均年行驶里程  [一-龥]{0,}  ",
                policy::setBrandModel
        );
        setPolicyProperty(
                content,
                "平均年行驶里程  [ (a-zA-Z0-9.]{0,}[)]{0,}  [a-zA-Z0-9]{0,}",
                "平均年行驶里程  [ (a-zA-Z0-9.]{0,}[)]{0,}  ",
                policy::setFrameNumber
        );
        setPolicyProperty(
                content,
                "平均年行驶里程  [ (a-zA-Z0-9.]{0,}[)]{0,}  [a-zA-Z0-9]{0,} [0-9/ ]{0,}",
                "平均年行驶里程  [ (a-zA-Z0-9.]{0,}[)]{0,}  [a-zA-Z0-9]{0,} ",
                value -> policy.setRegistrationDate(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "核定载客/核定载质量 [0-9]{0,}",
                "核定载客/核定载质量 ",
                value -> policy.setSeatsNumber(Long.parseLong(value))
        );
        setPolicyProperty(
                content,
                "核定载客/核定载质量 [0-9]{0,}/[0-9]{0,}",
                "核定载客/核定载质量 [0-9]{0,}/",
                policy::setLoadQuality
        );
        setPolicyProperty(
                content,
                "核定载客/核定载质量 [0-9]{0,}/[0-9]{0,}  [一-龥]{0,}",
                "核定载客/核定载质量 [0-9]{0,}/[0-9]{0,}  ",
                policy::setDriveArea
        );
        setPolicyProperty(
                content,
                "争议解决方式  [一-龥]{0,}",
                "争议解决方式  ",
                policy::setDisputeResolution
        );
        setPolicyProperty(
                content,
                "保险期间：自[0-9年月日]{0,}",
                "保险期间：自",
                value -> policy.setPolicyStartTime(DateUtils.parseDate(value + "00时00分00秒"))
        );
        setPolicyProperty(
                content,
                "起至[0-9年月日]{0,}",
                "起至",
                value -> policy.setPolicyEndTime(DateUtils.parseDate(value + "24时00分00秒"))
        );
        setPolicyProperty(
                content,
                "保 险 费 合 计:RMB  [0-9.]{0,}",
                "保 险 费 合 计:RMB  ",
                policy::setInsuranceFee
        );
        setPolicyProperty(
                content,
                "保险人：  [一-龥]{0,}",
                "保险人：  ",
                policy::setSignCompany
        );
        setPolicyProperty(
                content,
                "地址：  [一-龥0-9]{0,}",
                "地址：  ",
                policy::setSignCompanyAddress
        );
        setPolicyProperty(
                content,
                "邮政编码 [0-9]{0,}",
                "邮政编码 ",
                policy::setSignCompanyPostCode
        );
        setPolicyProperty(
                content,
                "报案及服务电话：[0-9]{0,}",
                "报案及服务电话：",
                policy::setSignCompanyTel
        );
        setPolicyProperty(
                content,
                "签单日期：[0-9/]{0,}",
                "签单日期：",
                value -> policy.setSignDate(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "核保:[一-龥0-9a-zA-Z]{0,}",
                "核保:",
                policy::setConfirmName
        );
        setPolicyProperty(
                content,
                "制单：[一-龥0-9a-zA-Z]{0,}",
                "制单：",
                policy::setBillName
        );
        setPolicyProperty(
                content,
                "经办：[一-龥0-9a-zA-Z]{0,}",
                "经办：",
                policy::setHandleName
        );

    }

    @Override
    public void parseAccidentInsurance(String content, Policy policy) {
        setPolicyProperty(content,
                ImmutableMap.of(
                "保单号：  验真码：  [0-9]{0,}", "保单号：  验真码：  ",
                "保单号：[0-9]{0,}","保单号："
                ),
                policy::setPolicyNumber);
        setPolicyProperty(
                content,ImmutableMap.of(
                        "投保人姓名 证件类型 证件号码 手机号码  [一-龥]{0,}",
                        "投保人姓名 证件类型 证件号码 手机号码  ",
                        "投保人姓名 证件类型 证件号码 手机号码 [一-龥]{0,}",
                        "投保人姓名 证件类型 证件号码 手机号码 "
                ),
                policy::setPolicyName
        );
        setPolicyProperty(
                content,ImmutableMap.of(
                        "投保人姓名 证件类型 证件号码 手机号码  [一-龥]{0,} [一-龥]{0,}",
                        "投保人姓名 证件类型 证件号码 手机号码  ",
                        "2、被保险人信息 序号 被保险人姓名 证件类型 证件号码 方案名称 购买份数 其他信息 受益人 1 [一-龥]{0,} [一-龥]{0,}",
                        "2、被保险人信息 序号 被保险人姓名 证件类型 证件号码 方案名称 购买份数 其他信息 受益人 1 [一-龥]{0,} "
                ),
                value -> {
                    if (value.contains("港澳通行证")) {
                        policy.setPolicyLicenceType("0");
                    } else if (value.contains("身份证")) {
                        policy.setPolicyLicenceType("1");
                    }
                }
        );
        setPolicyProperty(
                content,ImmutableMap.of(
                        "投保人姓名 证件类型 证件号码 手机号码  [一-龥]{0,} [一-龥]{0,} [0-9A-Za-z]{0,} [0-9*]{0,}",
                        "投保人姓名 证件类型 证件号码 手机号码  [一-龥]{0,} [一-龥]{0,} [0-9A-Za-z]{0,} ",
                        "2、被保险人信息 序号 被保险人姓名 证件类型 证件号码 方案名称 购买份数 其他信息 受益人 1 [一-龥]{0,} [一-龥]{0,} [0-9A-Za-z]{0,}",
                        "2、被保险人信息 序号 被保险人姓名 证件类型 证件号码 方案名称 购买份数 其他信息 受益人 1 [一-龥]{0,} [一-龥]{0,} "
                ),
                policy::setPolicyLicence
        );
        setPolicyProperty(
                content,ImmutableMap.of(
                        "投保人姓名 证件类型 证件号码 手机号码  [一-龥]{0,} [一-龥]{0,} [0-9A-Za-z]{0,} [0-9*]{0,}",
                        "投保人姓名 证件类型 证件号码 手机号码  [一-龥]{0,} [一-龥]{0,} [0-9A-Za-z]{0,} ",
                        "1、投保人信息 投保人姓名 证件类型 证件号码 手机号码 陈文峰 往来港澳通行证 [0-9A-Za-z]{0,} [0-9*]{0,}",
                        "1、投保人信息 投保人姓名 证件类型 证件号码 手机号码 陈文峰 往来港澳通行证 [0-9A-Za-z]{0,} "
                ),
                policy::setPolicyPhone
        );
        setPolicyProperty(
                content,ImmutableMap.of(
                        "被保险人姓名 证件类型 证件号码 方案名称 购买份数 其他信息 受益人  [0-9]{0,} [一-龥]{0,}",
                        "被保险人姓名 证件类型 证件号码 方案名称 购买份数 其他信息 受益人  [0-9]{0,} ",
                        "受益人 [0-9]{0,} [一-龥]{0,}",
                        "受益人 [0-9]{0,} "
                ),
                policy::setInsuredName
        );
        setPolicyProperty(
                content,
                "被保险人姓名 证件类型 证件号码 方案名称 购买份数 其他信息 受益人  [0-9]{0,} [一-龥]{0,} [一-龥]{0,}",
                "被保险人姓名 证件类型 证件号码 方案名称 购买份数 其他信息 受益人  [0-9]{0,} [一-龥]{0,} ",
                value -> {
                    if (value.contains("港澳通行证")) {
                        policy.setInsuredLicenceType("0");
                    } else if (value.contains("身份证")) {
                        policy.setInsuredLicenceType("1");
                    }
                }
        );
        setPolicyProperty(
                content,
                "保险人姓名 证件类型 证件号码 方案名称 购买份数 其他信息 受益人  [0-9]{0,} [一-龥]{0,} [一-龥]{0,} [a-zA-Z0-9]{0,}",
                "保险人姓名 证件类型 证件号码 方案名称 购买份数 其他信息 受益人  [0-9]{0,} [一-龥]{0,} [一-龥]{0,} ",
                policy::setInsuredLicence
        );
        setPolicyProperty(
                content,
                "被保险人姓名 证件类型 证件号码 方案名称 购买份数 其他信息 受益人  [0-9]{0,} [一-龥]{0,} [一-龥]{0,} [A-Za-z0-9]{0,} [一-龥]{0,} [一-龥]{0,}",
                "被保险人姓名 证件类型 证件号码 方案名称 购买份数 其他信息 受益人  [0-9]{0,} [一-龥]{0,} [一-龥]{0,} [A-Za-z0-9]{0,} ",
                policy::setSchemeName
        );
        setPolicyProperty(
                content,
                "被保险人姓名 证件类型 证件号码 方案名称 购买份数 其他信息 受益人  [0-9]{0,} [一-龥]{0,} [一-龥]{0,} [A-Za-z0-9]{0,} [一-龥]{0,} [一-龥]{0,} [0-9]{0,}",
                "被保险人姓名 证件类型 证件号码 方案名称 购买份数 其他信息 受益人  [0-9]{0,} [一-龥]{0,} [一-龥]{0,} [A-Za-z0-9]{0,} [一-龥]{0,} [一-龥]{0,} ",
                value -> policy.setBuyCopies(Long.parseLong(value))
        );
        setPolicyProperty(content, ImmutableMap.of(
                "车架号:  [a-zA-Z0-9]{0,}", "车架号:  ",
                "车架号: [0-9A-Z]{0,}", "车架号: "
        ), policy::setFrameNumber);
        setPolicyProperty(content, "社保：[一-龥]{0,}", "社保：", policy::setSocialSecurity);
        setPolicyProperty(content, "社保：[一-龥]{0,};  [一-龥]{0,}", "社保：[一-龥]{0,};  ", policy::setBeneficiaryType);
        setPolicyProperty(content, "（小写）RMB[0-9.]{0,}", "（小写）RMB", policy::setInsuranceFee);
        setPolicyProperty(content, "税额：[0-9.]{0,}", "税额：", policy::setTax);
        setPolicyProperty(content, "争议解决方式  [一-龥]{0,2} ", "争议解决方式  ", policy::setDisputeResolution);
        setPolicyProperty(content, "[0-9年月日时分秒]{0,} 起 至", " 起 至", value -> policy.setPolicyStartTime(DateUtils.parseDate(value)));
        setPolicyProperty(content, "[0-9年月日时分秒]{0,} 止", " 止", value -> policy.setPolicyEndTime(DateUtils.parseDate(value)));
        setPolicyProperty(content, "车牌号:[一-龥a-zA-Z0-9]{0,}", "车牌号:", policy::setPlateNumber);
        setPolicyProperty(content, "发动机号：[一-龥a-zA-Z0-9]{0,}", "发动机号：", policy::setEngineNumber);
        setPolicyProperty(content, "银行流水号：[一-龥a-zA-Z0-9]{0,}", "银行流水号：", policy::setBankSerialNumber);
        setPolicyProperty(content, "保单生成时间：[0-9年月日时分秒 ]{0,}", "保单生成时间：", value -> policy.setInsuranceTime(DateUtils.parseDate(value)));
        setPolicyProperty(content, "保单打印时间：[0-9年月日时分秒 ]{0,}", "保单打印时间：", value -> policy.setPolicyPrintingTime(DateUtils.parseDate(value)));
        setPolicyProperty(content, "业务员姓名：[一-龥a-zA-Z0-9]{0,}", "业务员姓名：", policy::setSalesman);
        setPolicyProperty(content, "中介机构名称 : [一-龥a-zA-Z0-9]{0,}", "中介机构名称 : ", policy::setSignCompany);
        setPolicyProperty(content, "业务员执业证编码: [一-龥a-zA-Z0-9]{0,}", "业务员执业证编码: ", policy::setSalesmanLicence);

    }

    @Override
    public void parseCompulsoryTrafficInsurance(String content, Policy policy) {
        setPolicyProperty(content, "保险单号：[0-9]{0,}", "保险单号：", policy::setPolicyNumber);
        setPolicyProperty(content, "投保人： [一-龥a-zA-Z]{0,}", "投保人： ", policy::setPolicyName);
        setPolicyProperty(content, "[一-龥]{0,}行驶证车主： ", "行驶证车主： ", policy::setDrivingLicenseOwner);
        setPolicyProperty(content, "被保险人 [一-龥a-zA-Z]{0,}", "被保险人 ", policy::setInsuredName);
        setPolicyProperty(content, "被保险人身份证号码[(]组织机构代码[)] [0-9a-zA-Z]{0,}", "被保险人身份证号码[(]组织机构代码[)] ", policy::setInsuredLicence);
        setPolicyProperty(content, "地[ ]{0,}址 [一-龥]{0,}", "地[ ]{0,}址 ", policy::setInsuredAddress);
        setPolicyProperty(content, "联系电话 [0-9*]{0,}", "联系电话 ", policy::setInsuredContractPhone);
        setPolicyProperty(content, "号牌号码 [一-龥A-Za-z0-9]{0,}", "号牌号码 ", policy::setPlateNumber);
        setPolicyProperty(content, "机动车种类 [一-龥A-Za-z0-9]{0,}", "动车种类 ", policy::setMotorVehicleType);
        setPolicyProperty(content, "使用性质 [一-龥A-Za-z0-9]{0,}", "使用性质 ", policy::setVehicleUsageNature);
        setPolicyProperty(content, "发动机号码 [A-Za-z0-9]{0,}", "发动机号码 ", policy::setEngineNumber);
        setPolicyProperty(content, "识别代码[(]车架号[)] [5A-Za-z0-9]{0,}", "识别代码[(]车架号[)] ", policy::setFrameNumber);
        setPolicyProperty(content, "厂牌型号 [A-Za-z0-9. ()]{0,}", "厂牌型号 ", policy::setBrandModel);
        setPolicyProperty(content, "核定载客 [A-Za-z0-9. ()]{0,} ", "核定载客 ", value -> policy.setSeatsNumber(Long.parseLong(value)));
        setPolicyProperty(content, "核定载质量 [A-Za-z0-9. ()]{0,} ", "核定载质量 ", policy::setLoadQuality);
        setPolicyProperty(content, "排量[A-Za-z0-9]{0,} ", "排量", policy::setDisplacement);
        setPolicyProperty(content, "功率[A-Za-z0-9]{0,} ", "功率", policy::setPower);
        setPolicyProperty(content, "登记日期 [一-龥0-9]{0,}", "登记日期 ", value -> policy.setRegistrationDate(DateUtils.parseDate(value)));
        setPolicyProperty(content, "保险费合计[(一-龥]{0,}[)]：[一-龥(￥:]{0,}[0-9.]{0,}", "保险费合计[(一-龥]{0,}[)]：[一-龥(￥:]{0,}", policy::setInsuranceFee);
        setPolicyProperty(content, "救助基金[(0-9.%]{0,}[)] ￥ ：[0-9.]{0,}", "救助基金[(0-9.%]{0,}[)] ￥ ：", policy::setReliefFund);
        setPolicyProperty(content, "保险期间自 [年月日0-9 :]{0,}", "保险期间自 ", value -> policy.setPolicyStartTime(DateUtils.parseDate(value)));
        setPolicyProperty(content, "时起至 [年月日0-9 :]{0,}", "时起至 ", value -> policy.setPolicyEndTime(DateUtils.parseDate(value)));
        setPolicyProperty(content, "保险合同争议解决方式 [一-龥]{0,}", "保险合同争议解决方式 ", policy::setDisputeResolution);
        setPolicyProperty(content, "整备质量 [一-龥0-9a-zA-Z]{0,}", "整备质量 ", policy::setCurbWeight);
        setPolicyProperty(content, "纳税人识别号 [一-龥0-9a-zA-Z]{0,}", "纳税人识别号 ", policy::setTaxNumber);
        setPolicyProperty(content, "当年应缴 [(] ￥ [0-9.]{0,}", "当年应缴 [(] ￥ ", policy::setPayableCurrent);
        setPolicyProperty(content, "往年补缴 [(] ￥ [0-9.]{0,}", "往年补缴 [(] ￥ ", policy::setPayablePass);
        setPolicyProperty(content, "滞纳金 [(] ￥ [0-9.]{0,}", "滞纳金 [(] ￥ ", policy::setLatePayment);
        setPolicyProperty(content, "合计[(]人民币大写[)]： [一-龥]{0,} [(] ￥ [0-9.]{0,}", "合计[(]人民币大写[)]： [一-龥]{0,} [(] ￥ ", policy::setTravelTax);
        setPolicyProperty(content, "完税凭证号[(]减免税证明号[)] [0-9a-zA-Z]{0,}", "完税凭证号[(]减免税证明号[)] ", policy::setTaxCertificate);
        setPolicyProperty(content, "开具税务机关 [0-9a-zA-Z]{0,}", "开具税务机关 ", policy::setTaxAuthorities);
        setPolicyProperty(content, "银行流水号：[0-9a-zA-Z]{0,}", "银行流水号：", policy::setBankSerialNumber);
        setPolicyProperty(content, "收费确认时间：[0-9年月日:]{0,}", "收费确认时间：", value -> policy.setChargeConfirmTime(DateUtils.parseDate(value)));
        setPolicyProperty(content, "投保确认时间：[0-9年月日:]{0,}", "投保确认时间：", value -> policy.setInsuranceTime(DateUtils.parseDate(value)));
        setPolicyProperty(content, "打印时间:[0-9年月日:]{0,}", "打印时间:", value -> policy.setPolicyPrintingTime(DateUtils.parseDate(value)));
        setPolicyProperty(content, "公司名称： [一-龥]{0,}", "公司名称： ", policy::setSignCompany);
        setPolicyProperty(content, "公司地址： [一-龥0-9]{0,}", "公司地址： ", policy::setSignCompanyAddress);
        setPolicyProperty(content, "邮政编码： [0-9]{0,}", "邮政编码： ", policy::setSignCompanyPostCode);
        setPolicyProperty(content, "服务电话:[0-9]{0,}", "服务电话:", policy::setSignCompanyTel);
        setPolicyProperty(content, "签单日期： [0-9年月日]{0,}", "签单日期： ", value -> policy.setSignDate(DateUtils.parseDate(value)));
        setPolicyProperty(content, "核保： [一-龥a-zA-Z0-9]{0,}", "核保： ", policy::setConfirmName);
        setPolicyProperty(content, "制单： [一-龥a-zA-Z0-9]{0,}", "制单： ", policy::setBillName);
        setPolicyProperty(content, "经办： [一-龥a-zA-Z0-9]{0,}", "经办： ", policy::setHandleName);
        setPolicyProperty(content, "经办： [一-龥a-zA-Z0-9]{0,}", "经办： ", policy::setHandleName);
        setPolicyProperty(
                content,
                "核保： [a-zA-Z0-9一-龥]{0,} 制单： [a-zA-Z0-9一-龥]{0,} 经办： [a-zA-Z0-9一-龥]{0,}  [0-9年月日]{0,}",
                "核保： [a-zA-Z0-9一-龥]{0,} 制单： [a-zA-Z0-9一-龥]{0,} 经办： [a-zA-Z0-9一-龥]{0,}  ",
                value -> policy.setConfirmDate(DateUtils.parseDate(value))
        );
        setPolicyProperty(
                content,
                "核保： [a-zA-Z0-9一-龥]{0,} 制单： [a-zA-Z0-9一-龥]{0,} 经办： [a-zA-Z0-9一-龥]{0,}  [0-9年月日]{0,} [0-9年月日]{0,}",
                "核保： [a-zA-Z0-9一-龥]{0,} 制单： [a-zA-Z0-9一-龥]{0,} 经办： [a-zA-Z0-9一-龥]{0,}  [0-9年月日]{0,} ",
                value -> policy.setBillDate(DateUtils.parseDate(value))
        );
    }


}
