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
        policy.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        policy.setCreateTime(DateUtils.getNowDate());
        policy.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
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
                        PDDocument document = PDDocument.load(new File(uploadPath + file.replace("/profile/upload", "")));
                        PDFTextStripper stripper = new PDFTextStripper();
                        String content = stripper.getText(document);
                        analysisPdf(content);
                        document.close();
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
        setPolicyProperty(content, "保险单号：[0-9]{0,}", "保险单号：", policy::setPolicyNumber);
        setPolicyProperty(content, "投保人： [\\u4e00-\\u9fa5a-zA-Z]{0,}", "投保人： ", policy::setPolicyName);
        setPolicyProperty(content, "行驶证车主： [\\u4e00-\\u9fa5a-zA-Z]{0,}", "行驶证车主： ", policy::setDrivingLicenseOwner);
        setPolicyProperty(content, "被保险人 [\\u4e00-\\u9fa5a-zA-Z]{0,}", "被保险人 ", policy::setInsuredName);
        setPolicyProperty(content, "被保险人身份证号码[\\(]组织机构代码[\\)] [0-9a-zA-Z]{0,}", "被保险人身份证号码[\\(]组织机构代码[\\)] ", policy::setInsuredLicence);
        setPolicyProperty(content, "地[ ]{0,}址 [\\u4e00-\\u9fa5]{0,}", "地[ ]{0,}址 ", policy::setInsuredAddress);
        setPolicyProperty(content, "联系电话 [0-9*]{0,}", "联系电话 ", policy::setInsuredContractPhone);
        setPolicyProperty(content, "号牌号码 [\\u4e00-\\u9fa5A-Za-z0-9]{0,}", "号牌号码 ", policy::setPlateNumber);
        setPolicyProperty(content, "机动车种类 [\\u4e00-\\u9fa5A-Za-z0-9]{0,}", "动车种类 ", policy::setMotorVehicleType);
        setPolicyProperty(content, "使用性质 [\\u4e00-\\u9fa5A-Za-z0-9]{0,}", "使用性质 ", policy::setVehicleUsageNature);
        setPolicyProperty(content, "发动机号码 [A-Za-z0-9]{0,}", "发动机号码 ", policy::setEngineNumber);
        setPolicyProperty(content, "识别代码[(]车架号[)] [5A-Za-z0-9]{0,}", "识别代码[(]车架号[)] ", policy::setFrameNumber);
        setPolicyProperty(content, "厂牌型号 [A-Za-z0-9. ()]{0,}", "厂牌型号 ", policy::setBrandModel);
        setPolicyProperty(content, "核定载客 [A-Za-z0-9. ()]{0,} ", "核定载客 ", value -> policy.setSeatsNumber(Long.parseLong(value)));
        setPolicyProperty(content, "核定载质量 [A-Za-z0-9. ()]{0,} ", "核定载质量 ", policy::setLoadQuality);
        setPolicyProperty(content, "排量[A-Za-z0-9]{0,} ", "排量", policy::setDisplacement);
        setPolicyProperty(content, "功率[A-Za-z0-9]{0,} ", "功率", policy::setPower);
        setPolicyProperty(content, "登记日期 [\\u4e00-\\u9fa50-9]{0,}", "登记日期 ", value -> policy.setRegistrationDate(DateUtils.parseDate(value)));
        setPolicyProperty(content, "保险费合计[(\\u4e00-\\u9fa5]{0,}[)]：[\\u4e00-\\u9fa5(￥:]{0,}[0-9.]{0,}", "保险费合计[(\\u4e00-\\u9fa5]{0,}[)]：[\\u4e00-\\u9fa5(￥:]{0,}", policy::setInsuranceFee);
        setPolicyProperty(content, "救助基金[(0-9.%]{0,}[)] ￥ ：[0-9.]{0,}", "救助基金[(0-9.%]{0,}[)] ￥ ：", policy::setReliefFund);

        LOGGER.info(JSONObject.toJSONString(policy));
//        insertPolicy(policy);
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
