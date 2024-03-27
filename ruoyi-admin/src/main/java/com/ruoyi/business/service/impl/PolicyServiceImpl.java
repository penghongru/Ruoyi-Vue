package com.ruoyi.business.service.impl;

import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.business.domain.Car;
import com.ruoyi.business.domain.Customer;
import com.ruoyi.business.domain.Policy;
import com.ruoyi.business.domain.PolicyPdfImport;
import com.ruoyi.business.mapper.CustomerMapper;
import com.ruoyi.business.mapper.PolicyMapper;
import com.ruoyi.business.service.IPolicyService;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.RequestThreadLocalUtil;
import com.ruoyi.common.utils.file.FileUploadUtils;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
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

    @Resource
    private CustomerMapper customerMapper;

    @Resource
    private ChinaSafeIPdfParseService chinaSafePdfParseService;

    @Resource
    private PacificOceanIPdfParseService pacificOceanPdfParseService;

    @Resource
    private ChinaPeoplePdfParseService chinaPeoplePdfParseService;

    @Resource
    private AsiaPacificPdfParseService asiaPacificPdfParseService;

    @Resource
    private SunshinePdfParseService sunshinePdfParseService;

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
                        Policy policy = new Policy();
                        policy.setPolicyResource(file);
                        File pdfFile = new File(uploadPath + file.replace("/profile/upload", ""));
                        importPdf(pdfFile,policy);
                    } catch (IOException exception) {
                        LOGGER.error("file not found", exception);
                    }
                });
        return fileList.length;
    }

    @Override
    public boolean importPdf(List<MultipartFile> multipartFiles) throws IOException {
        int successCount = 0;
        for (MultipartFile multipartFile : multipartFiles) {
            //判断文件类型是否正确
            if (Optional.ofNullable(multipartFile)
                    .map(MultipartFile::getOriginalFilename)
                    .map(fileName -> fileName.substring(fileName.lastIndexOf(".")))
                    .map(fileType -> !".pdf".equalsIgnoreCase(fileType))
                    .orElse(false)) {
                continue;
            }
            if (multipartFile != null) {
                Policy policy = new Policy();
                policy.setPolicyResource(FileUploadUtils.upload(multipartFile));
                importPdf(multipartFile.getInputStream(),policy);
            }
            successCount++;
        }
        return multipartFiles.size() == successCount;
    }

    @Override
    public List<Policy> customerPolicyList(Long customerId) {
        Customer customer = customerMapper.selectCustomerByCustomerId(customerId);
        String phone = customer.getPhone();
        return policyMapper.selectCustomerPolicyList(phone, customer.getNumberPlate(),customer.getLicence());
    }

    public void importPdf(InputStream pdfFile,Policy policy) throws IOException {
        PDDocument document = PDDocument.load(pdfFile);
        PDFTextStripper stripper = new PDFTextStripper();
        String content = stripper.getText(document);
        analysisPdf(content.replaceAll("[\r\n]", " ").replace("\u00a0", " "),policy);
        document.close();
    }

    public void importPdf(File pdfFile,Policy policy) throws IOException {
        PDDocument document = PDDocument.load(pdfFile);
        PDFTextStripper stripper = new PDFTextStripper();
        String content = stripper.getText(document);
        analysisPdf(content.replaceAll("[\r\n]", " ").replace("\u00a0", " "),policy);
        document.close();
        pdfFile.deleteOnExit();
    }

    private void analysisPdf(String content,Policy policy) {
        // 设置保险品牌
        if (content.contains("中国平安财产保险股份有限公司")) {
            policy.setPolicyBrand("0");
        } else if (content.contains("中国太平洋财产保险股份有限公司")) {
            policy.setPolicyBrand("1");
        } else if (content.contains("中国人民财产保险股份有限公司")) {
            policy.setPolicyBrand("2");
        } else if (content.contains("亚太财险")) {
            policy.setPolicyBrand("3");
        } else if (content.contains("阳光财产保险股份有限公司")) {
            policy.setPolicyBrand("4");
        } else if (content.contains("安盛天平")) {
            policy.setPolicyBrand("5");
        }
        // 设置保险类型
        if (content.contains("机动车交通事故责任强制保险单") || content.contains("机动车交通事故责任强制保险电子保单")) {
            policy.setPolicyType("0");
        } else if (content.contains("平安港澳车驾乘险") || content.contains("驾乘人员人身意外伤害保险") || content.contains("驾乘无忧")) {
            policy.setPolicyType("1");
        } else if (content.contains("机动车辆保险单") || content.contains("神行车保机动车保险单") || content.contains("机动车商业保险") || content.contains("商业保险保险单")) {
            policy.setPolicyType("2");
        } else if (content.contains("神行车保新能源汽车保险单") || content.contains("新能源汽车商业保险")) {
            policy.setPolicyType("3");
        }
        if ("0".equals(policy.getPolicyBrand()) && "0".equals(policy.getPolicyType())) {
            chinaSafePdfParseService.parseCompulsoryTrafficInsurance(content, policy);
        } else if ("0".equals(policy.getPolicyBrand()) && "1".equals(policy.getPolicyType())) {
            chinaSafePdfParseService.parseAccidentInsurance(content, policy);
        } else if ("0".equals(policy.getPolicyBrand()) && "2".equals(policy.getPolicyType())) {
            chinaSafePdfParseService.parseCommercialInsurance(content, policy);
        } else if ("1".equals(policy.getPolicyBrand()) && "0".equals(policy.getPolicyType())) {
            pacificOceanPdfParseService.parseCompulsoryTrafficInsurance(content, policy);
        } else if ("1".equals(policy.getPolicyBrand()) && "1".equals(policy.getPolicyType())) {
            pacificOceanPdfParseService.parseAccidentInsurance(content, policy);
        } else if ("1".equals(policy.getPolicyBrand()) && "2".equals(policy.getPolicyType())) {
            pacificOceanPdfParseService.parseCommercialInsurance(content, policy);
        } else if ("1".equals(policy.getPolicyBrand()) && "3".equals(policy.getPolicyType())) {
            pacificOceanPdfParseService.parserEnergyCommercialInsurance(content, policy);
        } else if ("2".equals(policy.getPolicyBrand()) && "0".equals(policy.getPolicyType())) {
            chinaPeoplePdfParseService.parseCompulsoryTrafficInsurance(content, policy);
        } else if ("2".equals(policy.getPolicyBrand()) && "2".equals(policy.getPolicyType())) {
            chinaPeoplePdfParseService.parseCommercialInsurance(content, policy);
        } else if ("3".equals(policy.getPolicyBrand()) && "0".equals(policy.getPolicyType())) {
            asiaPacificPdfParseService.parseCompulsoryTrafficInsurance(content, policy);
        } else if ("4".equals(policy.getPolicyBrand()) && "0".equals(policy.getPolicyType())) {
            sunshinePdfParseService.parseCompulsoryTrafficInsurance(content, policy);
        } else if ("4".equals(policy.getPolicyBrand()) && "1".equals(policy.getPolicyType())) {
            sunshinePdfParseService.parseAccidentInsurance(content, policy);
        } else if ("4".equals(policy.getPolicyBrand()) && "2".equals(policy.getPolicyType())) {
            sunshinePdfParseService.parseCommercialInsurance(content, policy);
        }else if ("4".equals(policy.getPolicyBrand()) && "3".equals(policy.getPolicyType())) {
            sunshinePdfParseService.parserEnergyCommercialInsurance(content, policy);
        } else if ("5".equals(policy.getPolicyBrand()) && "0".equals(policy.getPolicyType())) {
            peacePdfParseService.parseCompulsoryTrafficInsurance(content,policy);
        } else if ("5".equals(policy.getPolicyBrand()) && "2".equals(policy.getPolicyType())) {
            peacePdfParseService.parseCommercialInsurance(content,policy);
        }else if ("5".equals(policy.getPolicyBrand()) && "3".equals(policy.getPolicyType())) {
            peacePdfParseService.parserEnergyCommercialInsurance(content,policy);
        }
        LOGGER.info(JSONObject.toJSONString(policy));
        insertPolicy(policy);
    }

    @Resource
    private PeacePdfParseService peacePdfParseService;

}
