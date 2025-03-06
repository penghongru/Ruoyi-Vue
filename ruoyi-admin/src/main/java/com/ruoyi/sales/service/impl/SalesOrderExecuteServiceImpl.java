package com.ruoyi.sales.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.sales.mapper.SalesOrderExecuteMapper;
import com.ruoyi.sales.domain.SalesOrderExecute;
import com.ruoyi.sales.service.ISalesOrderExecuteService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 销售单执行Service业务层处理
 *
 * @author hongru
 * @date 2025-03-07
 */
@Service
public class SalesOrderExecuteServiceImpl implements ISalesOrderExecuteService {
    @Resource
    private SalesOrderExecuteMapper salesOrderExecuteMapper;

    /**
     * 查询销售单执行
     *
     * @param id 销售单执行主键
     * @return 销售单执行
     */
    @Override
    public SalesOrderExecute selectSalesOrderExecuteById(Long id) {
        return salesOrderExecuteMapper.selectSalesOrderExecuteById(id);
    }

    /**
     * 查询销售单执行列表
     *
     * @param salesOrderExecute 销售单执行
     * @return 销售单执行
     */
    @Override
    public List<SalesOrderExecute> selectSalesOrderExecuteList(SalesOrderExecute salesOrderExecute) {
        return salesOrderExecuteMapper.selectSalesOrderExecuteList(salesOrderExecute);
    }

    /**
     * 新增销售单执行
     *
     * @param salesOrderExecute 销售单执行
     * @return 结果
     */
    @Override
    public int insertSalesOrderExecute(SalesOrderExecute salesOrderExecute) {
        return salesOrderExecuteMapper.insertSalesOrderExecute(salesOrderExecute);
    }

    @Transactional
    @Override
    public int insertSalesOrderExecuteBatch(List<SalesOrderExecute> salesOrderExecuteList) {
        return StreamUtil.of(salesOrderExecuteList)
                .mapToInt(this::insertSalesOrderExecute)
                .sum();
    }

    /**
     * 修改销售单执行
     *
     * @param salesOrderExecute 销售单执行
     * @return 结果
     */
    @Override
    public int updateSalesOrderExecute(SalesOrderExecute salesOrderExecute) {
        return salesOrderExecuteMapper.updateSalesOrderExecute(salesOrderExecute);
    }

    @Transactional
    @Override
    public int updateSalesOrderExecuteBatch(List<SalesOrderExecute> salesOrderExecuteList) {
        return StreamUtil.of(salesOrderExecuteList)
                .mapToInt(this::updateSalesOrderExecute)
                .sum();
    }

    /**
     * 批量删除销售单执行
     *
     * @param ids 需要删除的销售单执行主键
     * @return 结果
     */
    @Override
    public int deleteSalesOrderExecuteByIds(Long[] ids) {
        return salesOrderExecuteMapper.deleteSalesOrderExecuteByIds(ids);
    }

    /**
     * 删除销售单执行信息
     *
     * @param id 销售单执行主键
     * @return 结果
     */
    @Override
    public int deleteSalesOrderExecuteById(Long id) {
        return salesOrderExecuteMapper.deleteSalesOrderExecuteById(id);
    }
}
