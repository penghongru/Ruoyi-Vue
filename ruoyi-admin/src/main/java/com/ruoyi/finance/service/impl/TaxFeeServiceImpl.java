package com.ruoyi.finance.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.finance.mapper.TaxFeeMapper;
import com.ruoyi.finance.domain.TaxFee;
import com.ruoyi.finance.service.ITaxFeeService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 税费Service业务层处理
 *
 * @author hongru
 * @date 2025-03-06
 */
@Service
public class TaxFeeServiceImpl implements ITaxFeeService {
    @Resource
    private TaxFeeMapper taxFeeMapper;

    /**
     * 查询税费
     *
     * @param id 税费主键
     * @return 税费
     */
    @Override
    public TaxFee selectTaxFeeById(Long id) {
        return taxFeeMapper.selectTaxFeeById(id);
    }

    /**
     * 查询税费列表
     *
     * @param taxFee 税费
     * @return 税费
     */
    @Override
    public List<TaxFee> selectTaxFeeList(TaxFee taxFee) {
        return taxFeeMapper.selectTaxFeeList(taxFee);
    }

    /**
     * 新增税费
     *
     * @param taxFee 税费
     * @return 结果
     */
    @Override
    public int insertTaxFee(TaxFee taxFee) {
        return taxFeeMapper.insertTaxFee(taxFee);
    }

    @Transactional
    @Override
    public int insertTaxFeeBatch(List<TaxFee> taxFeeList) {
        return StreamUtil.of(taxFeeList)
                .mapToInt(this::insertTaxFee)
                .sum();
    }

    /**
     * 修改税费
     *
     * @param taxFee 税费
     * @return 结果
     */
    @Override
    public int updateTaxFee(TaxFee taxFee) {
        return taxFeeMapper.updateTaxFee(taxFee);
    }

    @Transactional
    @Override
    public int updateTaxFeeBatch(List<TaxFee> taxFeeList) {
        return StreamUtil.of(taxFeeList)
                .mapToInt(this::updateTaxFee)
                .sum();
    }

    /**
     * 批量删除税费
     *
     * @param ids 需要删除的税费主键
     * @return 结果
     */
    @Override
    public int deleteTaxFeeByIds(Long[] ids) {
        return taxFeeMapper.deleteTaxFeeByIds(ids);
    }

    /**
     * 删除税费信息
     *
     * @param id 税费主键
     * @return 结果
     */
    @Override
    public int deleteTaxFeeById(Long id) {
        return taxFeeMapper.deleteTaxFeeById(id);
    }
}
