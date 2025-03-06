package com.ruoyi.finance.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.finance.mapper.FinanceFeeMapper;
import com.ruoyi.finance.domain.FinanceFee;
import com.ruoyi.finance.service.IFinanceFeeService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 财务费用Service业务层处理
 *
 * @author hongru
 * @date 2025-03-06
 */
@Service
public class FinanceFeeServiceImpl implements IFinanceFeeService {
    @Resource
    private FinanceFeeMapper financeFeeMapper;

    /**
     * 查询财务费用
     *
     * @param id 财务费用主键
     * @return 财务费用
     */
    @Override
    public FinanceFee selectFinanceFeeById(Long id) {
        return financeFeeMapper.selectFinanceFeeById(id);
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
     * @param ids 需要删除的财务费用主键
     * @return 结果
     */
    @Override
    public int deleteFinanceFeeByIds(Long[] ids) {
        return financeFeeMapper.deleteFinanceFeeByIds(ids);
    }

    /**
     * 删除财务费用信息
     *
     * @param id 财务费用主键
     * @return 结果
     */
    @Override
    public int deleteFinanceFeeById(Long id) {
        return financeFeeMapper.deleteFinanceFeeById(id);
    }
}
