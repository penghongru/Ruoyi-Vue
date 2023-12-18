package com.ruoyi.purchase.service.impl;

import java.util.List;

import com.ruoyi.basic.service.ICompanyService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.purchase.domain.*;
import com.ruoyi.purchase.service.IFinanceUnitService;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.purchase.mapper.FinanceAgreementMapper;
import com.ruoyi.purchase.service.IFinanceAgreementService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 融资协议Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-08
 */
@Service
public class FinanceAgreementServiceImpl implements IFinanceAgreementService {
    @Resource
    private FinanceAgreementMapper financeAgreementMapper;

    @Resource
    private ICompanyService companyService;



    @Override
    public FinanceAgreementWrapper wrapper(FinanceAgreement financeAgreement) {
        FinanceAgreementWrapper wrapper = new FinanceAgreementWrapper();
        wrapper.copySource(financeAgreement);
        wrapper.setFinanceUnitInfo(companyService.wrapper(companyService.selectCompanyById(wrapper.getFinanceCompanyId())));
        return wrapper;
    }

    /**
     * 查询融资协议
     * 
     * @param id 融资协议主键
     * @return 融资协议
     */
    @Override
    public FinanceAgreement selectFinanceAgreementById(Long id) {
        return financeAgreementMapper.selectFinanceAgreementById(id);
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
    @Transactional
    @Override
    public FinanceAgreement insertFinanceAgreement(FinanceAgreement financeAgreement) {
        financeAgreement.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        financeAgreement.setCreateTime(DateUtils.getNowDate());
        financeAgreement.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        financeAgreement.setUpdateTime(DateUtils.getNowDate());
        int rows = financeAgreementMapper.insertFinanceAgreement(financeAgreement);
        insertFinanceAgreementExt(financeAgreement);
        return financeAgreement;
    }

    /**
     * 修改融资协议
     * 
     * @param financeAgreement 融资协议
     * @return 结果
     */
    @Transactional
    @Override
    public FinanceAgreement updateFinanceAgreement(FinanceAgreement financeAgreement) {
        financeAgreement.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        financeAgreement.setUpdateTime(DateUtils.getNowDate());
        financeAgreementMapper.deleteFinanceAgreementExtByAgreementId(financeAgreement.getId());
        insertFinanceAgreementExt(financeAgreement);
        financeAgreementMapper.updateFinanceAgreement(financeAgreement);
        return financeAgreement;
    }

    /**
     * 批量删除融资协议
     * 
     * @param ids 需要删除的融资协议主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteFinanceAgreementByIds(Long[] ids) {
        financeAgreementMapper.deleteFinanceAgreementExtByAgreementIds(ids);
        return financeAgreementMapper.deleteFinanceAgreementByIds(ids);
    }

    /**
     * 删除融资协议信息
     * 
     * @param id 融资协议主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteFinanceAgreementById(Long id) {
        financeAgreementMapper.deleteFinanceAgreementExtByAgreementId(id);
        return financeAgreementMapper.deleteFinanceAgreementById(id);
    }

    /**
     * 新增融资协议拓展费用信息
     * 
     * @param financeAgreement 融资协议对象
     */
    public void insertFinanceAgreementExt(FinanceAgreement financeAgreement) {
        List<FinanceAgreementExt> financeAgreementExtList = financeAgreement.getFinanceAgreementExtList();
        Long id = financeAgreement.getId();
        if (StringUtils.isNotNull(financeAgreementExtList)) {
            List<FinanceAgreementExt> list = new ArrayList<FinanceAgreementExt>();
            for (FinanceAgreementExt financeAgreementExt : financeAgreementExtList){
                financeAgreementExt.setAgreementId(id);
                list.add(financeAgreementExt);
            }
            if (list.size() > 0) {
                financeAgreementMapper.batchFinanceAgreementExt(list);
            }
        }
    }
}
