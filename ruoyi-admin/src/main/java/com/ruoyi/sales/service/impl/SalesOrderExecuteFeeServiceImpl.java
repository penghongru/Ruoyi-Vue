package com.ruoyi.sales.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.sales.mapper.SalesOrderExecuteFeeMapper;
import com.ruoyi.sales.domain.SalesOrderExecuteFee;
import com.ruoyi.sales.service.ISalesOrderExecuteFeeService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 销售执行费用Service业务层处理
 *
 * @author hongru
 * @date 2025-03-07
 */
@Service
public class SalesOrderExecuteFeeServiceImpl implements ISalesOrderExecuteFeeService {
    @Resource
    private SalesOrderExecuteFeeMapper salesOrderExecuteFeeMapper;

    /**
     * 查询销售执行费用
     *
     * @param id 销售执行费用主键
     * @return 销售执行费用
     */
    @Override
    public SalesOrderExecuteFee selectSalesOrderExecuteFeeById(Long id) {
        return salesOrderExecuteFeeMapper.selectSalesOrderExecuteFeeById(id);
    }

    /**
     * 查询销售执行费用列表
     *
     * @param salesOrderExecuteFee 销售执行费用
     * @return 销售执行费用
     */
    @Override
    public List<SalesOrderExecuteFee> selectSalesOrderExecuteFeeList(SalesOrderExecuteFee salesOrderExecuteFee) {
        return salesOrderExecuteFeeMapper.selectSalesOrderExecuteFeeList(salesOrderExecuteFee);
    }

    /**
     * 新增销售执行费用
     *
     * @param salesOrderExecuteFee 销售执行费用
     * @return 结果
     */
    @Override
    public int insertSalesOrderExecuteFee(SalesOrderExecuteFee salesOrderExecuteFee) {
        return salesOrderExecuteFeeMapper.insertSalesOrderExecuteFee(salesOrderExecuteFee);
    }

    @Transactional
    @Override
    public int insertSalesOrderExecuteFeeBatch(List<SalesOrderExecuteFee> salesOrderExecuteFeeList) {
        return StreamUtil.of(salesOrderExecuteFeeList)
                .mapToInt(this::insertSalesOrderExecuteFee)
                .sum();
    }

    /**
     * 修改销售执行费用
     *
     * @param salesOrderExecuteFee 销售执行费用
     * @return 结果
     */
    @Override
    public int updateSalesOrderExecuteFee(SalesOrderExecuteFee salesOrderExecuteFee) {
        return salesOrderExecuteFeeMapper.updateSalesOrderExecuteFee(salesOrderExecuteFee);
    }

    @Transactional
    @Override
    public int updateSalesOrderExecuteFeeBatch(List<SalesOrderExecuteFee> salesOrderExecuteFeeList) {
        return StreamUtil.of(salesOrderExecuteFeeList)
                .mapToInt(this::updateSalesOrderExecuteFee)
                .sum();
    }

    /**
     * 批量删除销售执行费用
     *
     * @param ids 需要删除的销售执行费用主键
     * @return 结果
     */
    @Override
    public int deleteSalesOrderExecuteFeeByIds(Long[] ids) {
        return salesOrderExecuteFeeMapper.deleteSalesOrderExecuteFeeByIds(ids);
    }

    /**
     * 删除销售执行费用信息
     *
     * @param id 销售执行费用主键
     * @return 结果
     */
    @Override
    public int deleteSalesOrderExecuteFeeById(Long id) {
        return salesOrderExecuteFeeMapper.deleteSalesOrderExecuteFeeById(id);
    }
}
