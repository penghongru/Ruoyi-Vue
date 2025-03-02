package com.ruoyi.business.purchase.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.purchase.mapper.FinanceContractMapper;
import com.ruoyi.business.purchase.domain.FinanceContract;
import com.ruoyi.business.purchase.service.IFinanceContractService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 融资协议Service业务层处理
 *
 * @author hongru
 * @date 2025-03-02
 */
@Service
public class FinanceContractServiceImpl implements IFinanceContractService {
    @Resource
    private FinanceContractMapper financeContractMapper;

    /**
     * 查询融资协议
     *
     * @param id 融资协议主键
     * @return 融资协议
     */
    @Override
    public FinanceContract selectFinanceContractById(Long id) {
        return financeContractMapper.selectFinanceContractById(id);
    }

    /**
     * 查询融资协议列表
     *
     * @param financeContract 融资协议
     * @return 融资协议
     */
    @Override
    public List<FinanceContract> selectFinanceContractList(FinanceContract financeContract) {
        return financeContractMapper.selectFinanceContractList(financeContract);
    }

    /**
     * 新增融资协议
     *
     * @param financeContract 融资协议
     * @return 结果
     */
    @Override
    public int insertFinanceContract(FinanceContract financeContract) {
        return financeContractMapper.insertFinanceContract(financeContract);
    }

    @Transactional
    @Override
    public int insertFinanceContractBatch(List<FinanceContract> financeContractList) {
        return StreamUtil.of(financeContractList)
                .mapToInt(this::insertFinanceContract)
                .sum();
    }

    /**
     * 修改融资协议
     *
     * @param financeContract 融资协议
     * @return 结果
     */
    @Override
    public int updateFinanceContract(FinanceContract financeContract) {
        return financeContractMapper.updateFinanceContract(financeContract);
    }

    @Transactional
    @Override
    public int updateFinanceContractBatch(List<FinanceContract> financeContractList) {
        return StreamUtil.of(financeContractList)
                .mapToInt(this::updateFinanceContract)
                .sum();
    }

    /**
     * 批量删除融资协议
     *
     * @param ids 需要删除的融资协议主键
     * @return 结果
     */
    @Override
    public int deleteFinanceContractByIds(Long[] ids) {
        return financeContractMapper.deleteFinanceContractByIds(ids);
    }

    /**
     * 删除融资协议信息
     *
     * @param id 融资协议主键
     * @return 结果
     */
    @Override
    public int deleteFinanceContractById(Long id) {
        return financeContractMapper.deleteFinanceContractById(id);
    }
}
