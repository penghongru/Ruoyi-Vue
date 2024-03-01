package com.ruoyi.business.service.impl;

import com.ruoyi.business.domain.FinanceFee;
import com.ruoyi.business.mapper.FinanceFeeMapper;
import com.ruoyi.business.service.IFinanceFeeService;
import com.ruoyi.common.utils.StreamUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * 财务费用Service业务层处理
 * 
 * @author hongru
 * @date 2024-03-01
 */
@Service
public class FinanceFeeServiceImpl implements IFinanceFeeService {
    @Resource
    private FinanceFeeMapper financeFeeMapper;

    /**
     * 查询财务费用
     * 
     * @param financeFeeId 财务费用主键
     * @return 财务费用
     */
    @Override
    public FinanceFee selectFinanceFeeByFinanceFeeId(Long financeFeeId) {
        return financeFeeMapper.selectFinanceFeeByFinanceFeeId(financeFeeId);
    }

    /**
     * 查询财务费用列表
     * 
     * @param financeFee 财务费用
     * @return 财务费用
     */
    @Override
    public List<FinanceFee> selectFinanceFeeList(FinanceFee financeFee) {
        return financeFeeMapper.selectFinanceFeeList(financeFee);
    }

    /**
     * 新增财务费用
     * 
     * @param financeFee 财务费用
     * @return 结果
     */
    @Override
    public int insertFinanceFee(FinanceFee financeFee) {
        return financeFeeMapper.insertFinanceFee(financeFee);
    }

    @Transactional
    @Override
    public int insertFinanceFeeBatch(List<FinanceFee> financeFeeList) {
        return StreamUtil.of(financeFeeList)
                .mapToInt(this::insertFinanceFee)
                .sum();
    }

    /**
     * 修改财务费用
     * 
     * @param financeFee 财务费用
     * @return 结果
     */
    @Override
    public int updateFinanceFee(FinanceFee financeFee) {
        return financeFeeMapper.updateFinanceFee(financeFee);
    }

    @Transactional
    @Override
    public int updateFinanceFeeBatch(List<FinanceFee> financeFeeList) {
        return StreamUtil.of(financeFeeList)
                .mapToInt(this::updateFinanceFee)
                .sum();
    }

    /**
     * 批量删除财务费用
     * 
     * @param financeFeeIds 需要删除的财务费用主键
     * @return 结果
     */
    @Override
    public int deleteFinanceFeeByFinanceFeeIds(Long[] financeFeeIds) {
        return financeFeeMapper.deleteFinanceFeeByFinanceFeeIds(financeFeeIds);
    }

    /**
     * 删除财务费用信息
     * 
     * @param financeFeeId 财务费用主键
     * @return 结果
     */
    @Override
    public int deleteFinanceFeeByFinanceFeeId(Long financeFeeId) {
        return financeFeeMapper.deleteFinanceFeeByFinanceFeeId(financeFeeId);
    }
}
