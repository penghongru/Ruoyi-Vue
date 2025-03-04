package com.ruoyi.purchase.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import java.util.ArrayList;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.purchase.domain.FinanceContract;
import com.ruoyi.purchase.mapper.FinanceMapper;
import com.ruoyi.purchase.domain.Finance;
import com.ruoyi.purchase.service.IFinanceService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 融资公司Service业务层处理
 *
 * @author hongru
 * @date 2025-03-04
 */
@Service
public class FinanceServiceImpl implements IFinanceService {
    @Resource
    private FinanceMapper financeMapper;

    /**
     * 查询融资公司
     *
     * @param id 融资公司主键
     * @return 融资公司
     */
    @Override
    public Finance selectFinanceById(Long id) {
        return financeMapper.selectFinanceById(id);
    }

    /**
     * 查询融资公司列表
     *
     * @param finance 融资公司
     * @return 融资公司
     */
    @Override
    public List<Finance> selectFinanceList(Finance finance) {
        return financeMapper.selectFinanceList(finance);
    }

    /**
     * 新增融资公司
     *
     * @param finance 融资公司
     * @return 结果
     */
    @Transactional
    @Override
    public int insertFinance(Finance finance) {
        int rows = financeMapper.insertFinance(finance);
        insertFinanceContract(finance);
        return rows;
    }

    @Transactional
    @Override
    public int insertFinanceBatch(List<Finance> financeList) {
        return StreamUtil.of(financeList)
                .mapToInt(this::insertFinance)
                .sum();
    }

    /**
     * 修改融资公司
     *
     * @param finance 融资公司
     * @return 结果
     */
    @Transactional
    @Override
    public int updateFinance(Finance finance) {
        financeMapper.deleteFinanceContractByFinanceId(finance.getId());
        insertFinanceContract(finance);
        return financeMapper.updateFinance(finance);
    }

    @Transactional
    @Override
    public int updateFinanceBatch(List<Finance> financeList) {
        return StreamUtil.of(financeList)
                .mapToInt(this::updateFinance)
                .sum();
    }

    /**
     * 批量删除融资公司
     *
     * @param ids 需要删除的融资公司主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteFinanceByIds(Long[] ids) {
        financeMapper.deleteFinanceContractByFinanceIds(ids);
        return financeMapper.deleteFinanceByIds(ids);
    }

    /**
     * 删除融资公司信息
     *
     * @param id 融资公司主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteFinanceById(Long id) {
        financeMapper.deleteFinanceContractByFinanceId(id);
        return financeMapper.deleteFinanceById(id);
    }

    /**
     * 新增融资协议信息
     *
     * @param finance 融资公司对象
     */
    public void insertFinanceContract(Finance finance) {
        List<FinanceContract> financeContractList = finance.getFinanceContractList();
        Long id = finance.getId();
        if (StringUtils.isNotNull(financeContractList)) {
            List<FinanceContract> list = new ArrayList<FinanceContract>();
            for (FinanceContract financeContract : financeContractList) {
                financeContract.setFinanceId(id);
                financeContract.setCreateBy(finance.getCreateBy());
                financeContract.setCreateTime(finance.getCreateTime());
                financeContract.setUpdateBy(finance.getUpdateBy());
                financeContract.setUpdateTime(finance.getUpdateTime());
                list.add(financeContract);
            }
            if (!list.isEmpty()) {
                financeMapper.batchFinanceContract(list);
            }
        }
    }
}
