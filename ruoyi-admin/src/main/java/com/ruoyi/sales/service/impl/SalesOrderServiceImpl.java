package com.ruoyi.sales.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.sales.mapper.SalesOrderMapper;
import com.ruoyi.sales.domain.SalesOrder;
import com.ruoyi.sales.service.ISalesOrderService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 销售单Service业务层处理
 *
 * @author hongru
 * @date 2025-03-07
 */
@Service
public class SalesOrderServiceImpl implements ISalesOrderService {
    @Resource
    private SalesOrderMapper salesOrderMapper;

    /**
     * 查询销售单
     *
     * @param id 销售单主键
     * @return 销售单
     */
    @Override
    public SalesOrder selectSalesOrderById(Long id) {
        return salesOrderMapper.selectSalesOrderById(id);
    }

    /**
     * 查询销售单列表
     *
     * @param salesOrder 销售单
     * @return 销售单
     */
    @Override
    public List<SalesOrder> selectSalesOrderList(SalesOrder salesOrder) {
        return salesOrderMapper.selectSalesOrderList(salesOrder);
    }

    /**
     * 新增销售单
     *
     * @param salesOrder 销售单
     * @return 结果
     */
    @Override
    public int insertSalesOrder(SalesOrder salesOrder) {
        return salesOrderMapper.insertSalesOrder(salesOrder);
    }

    @Transactional
    @Override
    public int insertSalesOrderBatch(List<SalesOrder> salesOrderList) {
        return StreamUtil.of(salesOrderList)
                .mapToInt(this::insertSalesOrder)
                .sum();
    }

    /**
     * 修改销售单
     *
     * @param salesOrder 销售单
     * @return 结果
     */
    @Override
    public int updateSalesOrder(SalesOrder salesOrder) {
        return salesOrderMapper.updateSalesOrder(salesOrder);
    }

    @Transactional
    @Override
    public int updateSalesOrderBatch(List<SalesOrder> salesOrderList) {
        return StreamUtil.of(salesOrderList)
                .mapToInt(this::updateSalesOrder)
                .sum();
    }

    /**
     * 批量删除销售单
     *
     * @param ids 需要删除的销售单主键
     * @return 结果
     */
    @Override
    public int deleteSalesOrderByIds(Long[] ids) {
        return salesOrderMapper.deleteSalesOrderByIds(ids);
    }

    /**
     * 删除销售单信息
     *
     * @param id 销售单主键
     * @return 结果
     */
    @Override
    public int deleteSalesOrderById(Long id) {
        return salesOrderMapper.deleteSalesOrderById(id);
    }
}
