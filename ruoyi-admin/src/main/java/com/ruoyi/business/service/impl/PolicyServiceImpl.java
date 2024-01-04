package com.ruoyi.business.service.impl;

import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.business.domain.Policy;
import com.ruoyi.business.domain.PolicyPdfImport;
import com.ruoyi.business.mapper.PolicyMapper;
import com.ruoyi.business.service.IPolicyService;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.RequestThreadLocalUtil;
import com.ruoyi.common.utils.StringUtils;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

/**
 * 保单Service业务层处理
 *
 * @author hongru
 * @date 2024-01-04
 */
@Service
public class PolicyServiceImpl implements IPolicyService {
    private static final Logger LOGGER = LoggerFactory.getLogger(PolicyServiceImpl.class);

    @Resource
    private PolicyMapper policyMapper;

    /**
     * 查询保单
     *
     * @param policyId 保单主键
     * @return 保单
     */
    @Override
    public Policy selectPolicyByPolicyId(Long policyId) {
        return policyMapper.selectPolicyByPolicyId(policyId);
    }

    /**
     * 查询保单列表
     *
     * @param policy 保单
     * @return 保单
     */
    @Override
    public List<Policy> selectPolicyList(Policy policy) {
        return policyMapper.selectPolicyList(policy);
    }


    /**
     * 查询保单列表
     *
     * @param policyIds
     * @return 保单集合
     */
    @Override
    public List<Policy> selectPolicyListByPolicyIds(Long[] policyIds) {
        return policyMapper.selectPolicyListByPolicyIds(policyIds);
    }

    /**
     * 新增保单
     *
     * @param policy 保单
     * @return 结果
     */
    @Override
    public Policy insertPolicy(Policy policy) {
        policy.setCreateTime(DateUtils.getNowDate());
        policy.setUpdateTime(DateUtils.getNowDate());
        policyMapper.insertPolicy(policy);
        return policy;
    }

    /**
     * 修改保单
     *
     * @param policy 保单
     * @return 结果
     */
    @Override
    public Policy updatePolicy(Policy policy) {
        policy.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        policy.setUpdateTime(DateUtils.getNowDate());
        policyMapper.updatePolicy(policy);
        return policy;
    }

    /**
     * 批量删除保单
     *
     * @param policyIds 需要删除的保单主键
     * @return 结果
     */
    @Override
    public int deletePolicyByPolicyIds(Long[] policyIds) {
        return policyMapper.deletePolicyByPolicyIds(policyIds);
    }

    /**
     * 删除保单信息
     *
     * @param policyId 保单主键
     * @return 结果
     */
    @Override
    public int deletePolicyByPolicyId(Long policyId) {
        return policyMapper.deletePolicyByPolicyId(policyId);
    }

    @Transactional
    @Override
    public int importPdf(PolicyPdfImport pdfImport) {
        String[] fileList = pdfImport.getFileList().split(",");
        String uploadPath = RuoYiConfig.getUploadPath();
        Stream.of(fileList).parallel()
                .forEach(file -> {
                    try {
                        File pdfFile = new File(uploadPath + file.replace("/profile/upload", ""));
                        PDDocument document = PDDocument.load(pdfFile);
                        PDFTextStripper stripper = new PDFTextStripper();
                        String content = stripper.getText(document);
                        analysisPdf(content.replaceAll("[\r\n]"," ").replace("\u00a0"," "));
                        document.close();
                        pdfFile.deleteOnExit();
                    } catch (IOException exception) {
                        LOGGER.error("file not found", exception);
                    }
                });
        return fileList.length;
    }

    private void analysisPdf(String content) {
        Policy policy = new Policy();
        // 设置保险品牌
        if (content.contains("中国平安财产保险股份有限公司")) {
            policy.setPolicyBrand("0");
        } else if (content.contains("中国太平洋财产保险股份有限公司")) {
            policy.setPolicyBrand("1");
        }
        // 设置保险类型
        if (content.contains("机动车交通事故责任强制保险单")) {
            policy.setPolicyType("0");
        } else if (content.contains("平安港澳车驾乘险") || content.contains("驾乘人员人身意外伤害保险")) {
            policy.setPolicyType("1");
        } else if (content.contains("机动车辆保险单") || content.contains("神行车保机动车保险单")) {
            policy.setPolicyType("2");
        }
        if ("0".equals(policy.getPolicyBrand()) && "0".equals(policy.getPolicyType())) {
            setChinaSafeCompulsoryTrafficInsurance(content, policy);
        } else if ("0".equals(policy.getPolicyBrand()) && "1".equals(policy.getPolicyType())) {
            setChinaSafeAccidentInsurance(content, policy);
        } else if ("0".equals(policy.getPolicyBrand()) && "2".equals(policy.getPolicyType())) {
            setChinaSafeCommercialInsurance(content, policy);
        } else if ("1".equals(policy.getPolicyBrand()) && "0".equals(policy.getPolicyType())) {
            setPacificOceanCompulsoryTrafficInsurance(content, policy);
        } else if ("1".equals(policy.getPolicyBrand()) && "1".equals(policy.getPolicyType())) {
            setPacificOceanAccidentInsurance(content, policy);
        } else if ("1".equals(policy.getPolicyBrand()) && "2".equals(policy.getPolicyType())) {
            setPacificOceanCommercialInsurance(content, policy);
        }
        LOGGER.info(JSONObject.toJSONString(policy));
        insertPolicy(policy);
    }

    private void setPacificOceanCommercialInsurance(String content, Policy policy) {
        setPolicyProperty(content, "保险单号：[0-9a-zA-Z]{0,}", "保险单号：", policy::setPolicyNumber);
        setPolicyProperty(content, "被保险人：[\u4e00-\u9fa5]{0,}", "被保险人：", policy::setInsuredName);
        setPolicyProperty(content, "手机号：[0-9*]{0,}", "手机号：", policy::setInsuredContractPhone);
        setPolicyProperty(content, "证件类型：[\u4e00-\u9fa5]{0,}", "证件类型：", value -> {
            if (value.contains("港澳")) {
                policy.setInsuredLicenceType("0");
            } else if (value.contains("身份证")) {
                policy.setInsuredLicenceType("1");
            }
        });
        setPolicyProperty(content, "证件号：[a-zA-Z0-9]{0,}", "证件号：", policy::setInsuredLicence);
        setPolicyProperty(content, "地址：[\u4e00-\u9fa5]{0,}", "地址：", policy::setInsuredAddress);
        setPolicyProperty(content, "车主：[\u4e00-\u9fa5]{0,}", "车主：", policy::setDrivingLicenseOwner);
        setPolicyProperty(content, "投保人：[\u4e00-\u9fa5]{0,}", "投保人：", policy::setPolicyName);
        setPolicyProperty(content, "号牌号码：[\u4e00-\u9fa5a-zA-Z0-9]{0,}", "号牌号码：", policy::setPlateNumber);
        setPolicyProperty(content, "本保单厂牌型号为:[\u4e00-\u9fa5a-zA-Z0-9]{0,}", "本保单厂牌型号为:", policy::setBrandModel);
        setPolicyProperty(content, "发动机号：[a-zA-Z0-9-]{0,}", "发动机号：", policy::setEngineNumber);
        setPolicyProperty(content, "初次登记日期：[0-9/]{0,}", "初次登记日期：", value -> policy.setRegistrationDate(DateUtils.parseDate(value)));
        setPolicyProperty(content, "车架号：[a-zA-Z0-9]{0,}", "车架号：", policy::setFrameNumber);
        setPolicyProperty(content, "机动车种类：[a-zA-Z0-9\u4e00-\u9fa5]{0,}", "机动车种类：", policy::setMotorVehicleType);
        setPolicyProperty(content, "使用性质：[a-zA-Z0-9\u4e00-\u9fa5]{0,}", "使用性质：", policy::setVehicleUsageNature);
        setPolicyProperty(content, "核定载质量：[0-9.]{0,}", "核定载质量：", policy::setLoadQuality);
        setPolicyProperty(content, "核定载客：[0-9]{0,}", "核定载客：", value -> policy.setSeatsNumber(Long.parseLong(value)));
        setPolicyProperty(content, "保险费合计（人民币大写）：[\u4e00-\u9fa5]{0,}       （￥：[0-9.]{0,}", "保险费合计（人民币大写）：[\u4e00-\u9fa5]{0,}       （￥：", policy::setInsuranceFee);
        setPolicyProperty(content, "保险期间：[0-9年月日  :]{0,}", "保险期间：", value ->  policy.setPolicyStartTime(DateUtils.parseDate(value)));
        setPolicyProperty(content, "起至 [0-9年月日  :]{0,}", "起至 ", value ->  policy.setPolicyEndTime(DateUtils.parseDate(value)));
        setPolicyProperty(content, "公司名称：[\u4e00-\u9fa5]{0,}", "公司名称：", policy::setSignCompany);
        setPolicyProperty(content, "公司地址：[\u4e00-\u9fa5]{0,}", "公司地址：", policy::setSignCompanyAddress);
        setPolicyProperty(content, "收费确认时间：[0-9/ :]{0,}", "收费确认时间：", value -> policy.setConfirmDate(DateUtils.parseDate(value)));
        setPolicyProperty(content, "保单生成时间：[0-9/ :]{0,}", "保单生成时间：", value -> policy.setBillDate(DateUtils.parseDate(value)));
        setPolicyProperty(content, "邮政编码：[0-9]{0,}", "邮政编码：", policy::setSignCompanyPostCode);
        setPolicyProperty(content, "联系电话：[0-9]{0,}", "联系电话：", policy::setSignCompanyTel);
        setPolicyProperty(content, "保险合同争议解决方式：[\u4e00-\u9fa5()]{0,}", "保险合同争议解决方式：", policy::setDisputeResolution);
        setPolicyProperty(content, "核保：[\u4e00-\u9fa5()]{0,}", "核保：", policy::setConfirmName);
        setPolicyProperty(content, "制单：[\u4e00-\u9fa5()]{0,}", "制单：", policy::setBillName);
        setPolicyProperty(content, "经办：[\u4e00-\u9fa5()]{0,}", "经办：", policy::setHandleName);
        setPolicyProperty(content, "签单日期：[0-9/]{0,}", "签单日期：", value -> policy.setSignDate(DateUtils.parseDate(value)));


    }

    private void setPacificOceanAccidentInsurance(String content, Policy policy) {
        setPolicyProperty(content, "保险单号:[a-zA-Z0-9]{0,}", "保险单号:", policy::setPolicyNumber);
        setPolicyProperty(content, "投保人名称：[\u4e00-\u9fa5]{0,}", "投保人名称：", policy::setPolicyName);
        setPolicyProperty(content, "投保人证件类型： [\u4e00-\u9fa5]{0,}", "投保人证件类型： ：", value -> {
            if (value.contains("港澳")) {
                policy.setPolicyLicenceType("0");
            } else if (value.contains("身份证")) {
                policy.setPolicyLicenceType("1");
            }
        });
        setPolicyProperty(content, "投保人手机号码： [0-9*]{0,}", "投保人手机号码： ", policy::setPolicyPhone);
        setPolicyProperty(content, "受益人：[\u4e00-\u9fa5]{0,}", "受益人：", policy::setBeneficiaryType);
        setPolicyProperty(content, "购买份数：[0-9]{0,}", "购买份数：", value -> policy.setBuyCopies(Long.parseLong(value)));
        setPolicyProperty(content, "车牌号: [a-zA-Z0-9]{0,}", "车牌号: ", policy::setPlateNumber);
        setPolicyProperty(content, "车架号: [a-zA-Z0-9]{0,}", "车架号: ", policy::setFrameNumber);
        setPolicyProperty(content, "发动机号: [a-zA-Z0-9-]{0,}", "发动机号: ", policy::setEngineNumber);
        setPolicyProperty(content, "核定座位数: [0-9]{0,}", "核定座位数: ", value -> policy.setSeatsNumber(Long.parseLong(value)));
        setPolicyProperty(content, "车辆使用性质: [\u4e00-\u9fa5]{0,}", "车辆使用性质: ", policy::setVehicleUsageNature);
        setPolicyProperty(content, "保险费合计（大写）：人民币 [\u4e00-\u9fa5]{0,}（RMB: ￥[0-9.]{0,}", "保险费合计（大写）：人民币 [\u4e00-\u9fa5]{0,}（RMB: ￥", policy::setInsuranceFee);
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
                "签单公司信息:  地址：  邮编：  电话： 传真：  [\u4e00-\u9fa5]{0,}",
                "签单公司信息:  地址：  邮编：  电话： 传真：  ",
                policy::setSignCompany
        );
        setPolicyProperty(
                content,
                "签单公司信息:  地址：  邮编：  电话： 传真：  中国太平洋财产保险股份有限公司  （公司签章）  核保 制单 经办 签单日期  [\u4e00-\u9fa50-9-、 ]{0,}房",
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
                "签单公司信息:  地址：  邮编：  电话： 传真：  中国太平洋财产保险股份有限公司  （公司签章）  核保 制单 经办 签单日期  [一-龥0-9-、 ]{0,}房  [0-9]{0,}  [0-9]{0,}  [a-zA-Z\u4e00-\u9fa5]{0,}",
                "签单公司信息:  地址：  邮编：  电话： 传真：  中国太平洋财产保险股份有限公司  （公司签章）  核保 制单 经办 签单日期  [一-龥0-9-、 ]{0,}房  [0-9]{0,}  [0-9]{0,}  ",
                policy::setConfirmName
        );
        setPolicyProperty(
                content,
                "签单公司信息:  地址：  邮编：  电话： 传真：  中国太平洋财产保险股份有限公司  （公司签章）  核保 制单 经办 签单日期  [一-龥0-9-、 ]{0,}房  [0-9]{0,}  [0-9]{0,}  [a-zA-Z一-龥]{0,} [a-zA-Z一-龥]{0,}",
                "签单公司信息:  地址：  邮编：  电话： 传真：  中国太平洋财产保险股份有限公司  （公司签章）  核保 制单 经办 签单日期  [一-龥0-9-、 ]{0,}房  [0-9]{0,}  [0-9]{0,}  [a-zA-Z\u4e00-\u9fa5]{0,}",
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

    private void setPacificOceanCompulsoryTrafficInsurance(String content, Policy policy) {
        setPolicyProperty(content, "保险单号：  [a-zA-Z0-9(一-龥)]{0,}", "保险单号：  ", policy::setPolicyNumber);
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

    private void setChinaSafeCommercialInsurance(String content, Policy policy) {
        setPolicyProperty(content, "保险单号：[0-9]{0,}", "保险单号：", policy::setPolicyNumber);
        setPolicyProperty(content, "行驶证车主：[一-龥]{0,}", "行驶证车主：", policy::setDrivingLicenseOwner);
        setPolicyProperty(content, "被保险人  联系地址   [一-龥]{0,}", "被保险人  联系地址   ", policy::setInsuredName);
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
                content,
                "新车购置价  [a-zA-Z0-9]{0,}",
                "新车购置价  ",
                policy::setEngineNumber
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

    private void setChinaSafeAccidentInsurance(String content, Policy policy) {
        setPolicyProperty(content, "保单号：  验真码：  [0-9]{0,}", "保单号：  验真码：  ", policy::setPolicyNumber);
        setPolicyProperty(
                content,
                "投保人姓名 证件类型 证件号码 手机号码  [一-龥]{0,}",
                "投保人姓名 证件类型 证件号码 手机号码  ",
                policy::setPolicyName
        );
        setPolicyProperty(
                content,
                "投保人姓名 证件类型 证件号码 手机号码  [一-龥]{0,} [一-龥]{0,}",
                "投保人姓名 证件类型 证件号码 手机号码  ",
                value -> {
                    if (value.contains("港澳通行证")) {
                        policy.setPolicyLicenceType("0");
                    } else if (value.contains("身份证")) {
                        policy.setPolicyLicenceType("1");
                    }
                }
        );
        setPolicyProperty(
                content,
                "投保人姓名 证件类型 证件号码 手机号码  [一-龥]{0,} [一-龥]{0,} [0-9A-Za-z]{0,}",
                "投保人姓名 证件类型 证件号码 手机号码  [一-龥]{0,} [一-龥]{0,} ",
                policy::setPolicyLicence
        );
        setPolicyProperty(
                content,
                "投保人姓名 证件类型 证件号码 手机号码  [一-龥]{0,} [一-龥]{0,} [0-9A-Za-z]{0,} [0-9*]{0,}",
                "投保人姓名 证件类型 证件号码 手机号码  [一-龥]{0,} [一-龥]{0,} [0-9A-Za-z]{0,} ",
                policy::setPolicyPhone
        );
        setPolicyProperty(
                content,
                "被保险人姓名 证件类型 证件号码 方案名称 购买份数 其他信息 受益人  [0-9]{0,} [一-龥]{0,}",
                "被保险人姓名 证件类型 证件号码 方案名称 购买份数 其他信息 受益人  [0-9]{0,} ",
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
        setPolicyProperty(content, "车架号:  [a-zA-Z0-9]{0,}", "车架号:  ", policy::setFrameNumber);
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

    private static void setChinaSafeCompulsoryTrafficInsurance(String content, Policy policy) {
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

    private static void setPolicyProperty(String content, String reg, String label, ValueSet valueSet) {
        Pattern compile = Pattern.compile(reg);
        Matcher matcher = compile.matcher(content);
        if (matcher.find()) {
            String value = matcher.group();
            if (StringUtils.isNotBlank(value)) {
                compile = Pattern.compile(label);
                matcher = compile.matcher(value);
                valueSet.set(matcher.replaceAll("").trim());
            }
        }
    }


    @FunctionalInterface
    interface ValueSet {
        void set(String value);
    }


}
