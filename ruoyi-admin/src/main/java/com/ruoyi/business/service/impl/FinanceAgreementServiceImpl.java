package com.ruoyi.business.service.impl;

import com.ruoyi.business.config.FeeTemplateConfig;
import com.ruoyi.business.domain.FinanceAgreement;
import com.ruoyi.business.domain.response.FinanceAgreementWrapper;
import com.ruoyi.business.mapper.FinanceAgreementMapper;
import com.ruoyi.business.service.IFinanceAgreementService;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * 融资协议Service业务层处理
 *
 * @author hongru
 * @date 2024-03-01
 */
@Service
public class FinanceAgreementServiceImpl implements IFinanceAgreementService {
    @Resource
    private FinanceAgreementMapper financeAgreementMapper;


    /**
     * 查询融资协议
     *
     * @param financeAgreementId 融资协议主键
     * @return 融资协议
     */
    @Override
    public FinanceAgreementWrapper selectFinanceAgreementByFinanceAgreementId(Long financeAgreementId) {
        FinanceAgreement financeAgreement = financeAgreementMapper.selectFinanceAgreementByFinanceAgreementId(financeAgreementId);
        FinanceAgreementWrapper financeAgreementWrapper = new FinanceAgreementWrapper();
        financeAgreementWrapper.copySource(financeAgreement);
        financeAgreementWrapper.setFeeTemplate(FeeTemplateConfig.financeAgreementTemplate());
        return financeAgreementWrapper;
    }

    /**
     * 查询融资协议列表
     *
     * @param financeAgreement 融资协议
     * @return 融资协议
     */
    @Override
    public List<FinanceAgreement> selectFinanceAgreementList(FinanceAgreement financeAgreement) {
        return financeAgreementMapper.selectFinanceAgreementList(financeAgreement);
    }

    /**
     * 新增融资协议
     *
     * @param financeAgreement 融资协议
     * @return 结果
     */
    @Override
    public int insertFinanceAgreement(FinanceAgreement financeAgreement) {
        return financeAgreementMapper.insertFinanceAgreement(financeAgreement);
    }

    @Transactional
    @Override
    public int insertFinanceAgreementBatch(List<FinanceAgreement> financeAgreementList) {
        return StreamUtil.of(financeAgreementList)
                .mapToInt(this::insertFinanceAgreement)
                .sum();
    }

    /**
     * 修改融资协议
     *
     * @param financeAgreement 融资协议
     * @return 结果
     */
    @Override
    public int updateFinanceAgreement(FinanceAgreement financeAgreement) {
        return financeAgreementMapper.updateFinanceAgreement(financeAgreement);
    }

    @Transactional
    @Override
    public int updateFinanceAgreementBatch(List<FinanceAgreement> financeAgreementList) {
        return StreamUtil.of(financeAgreementList)
                .mapToInt(this::updateFinanceAgreement)
                .sum();
    }

    /**
     * 批量删除融资协议
     *
     * @param financeAgreementIds 需要删除的融资协议主键
     * @return 结果
     */
    @Override
    public int deleteFinanceAgreementByFinanceAgreementIds(Long[] financeAgreementIds) {
        return financeAgreementMapper.deleteFinanceAgreementByFinanceAgreementIds(financeAgreementIds);
    }

    /**
     * 删除融资协议信息
     *
     * @param financeAgreementId 融资协议主键
     * @return 结果
     */
    @Override
    public int deleteFinanceAgreementByFinanceAgreementId(Long financeAgreementId) {
        return financeAgreementMapper.deleteFinanceAgreementByFinanceAgreementId(financeAgreementId);
    }
}
