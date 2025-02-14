package com.ruoyi.business.service;

import java.util.List;

import com.ruoyi.business.domain.GwFactorySalesLedger;

/**
 * 工厂销售收入台账Service接口
 *
 * @author hongru
 * @date 2025-02-15
 */
public interface IGwFactorySalesLedgerService {
    /**
     * 查询工厂销售收入台账
     *
     * @param id 工厂销售收入台账主键
     * @return 工厂销售收入台账
     */
    GwFactorySalesLedger selectGwFactorySalesLedgerById(Long id);

    /**
     * 查询工厂销售收入台账列表
     *
     * @param gwFactorySalesLedger 工厂销售收入台账
     * @return 工厂销售收入台账集合
     */
    List<GwFactorySalesLedger> selectGwFactorySalesLedgerList(GwFactorySalesLedger gwFactorySalesLedger);

    /**
     * 新增工厂销售收入台账
     *
     * @param gwFactorySalesLedger 工厂销售收入台账
     * @return 结果
     */
    int insertGwFactorySalesLedger(GwFactorySalesLedger gwFactorySalesLedger);

    /**
     * 批量新增工厂销售收入台账
     *
     * @param gwFactorySalesLedgerList 工厂销售收入台账集合
     * @return 结果
     */
    int insertGwFactorySalesLedgerBatch(List<GwFactorySalesLedger> gwFactorySalesLedgerList);

    /**
     * 修改工厂销售收入台账
     *
     * @param gwFactorySalesLedger 工厂销售收入台账
     * @return 结果
     */
    int updateGwFactorySalesLedger(GwFactorySalesLedger gwFactorySalesLedger);

    /**
     * 批量修改工厂销售收入台账
     *
     * @param gwFactorySalesLedgerList 工厂销售收入台账集合
     * @return 结果
     */
    int updateGwFactorySalesLedgerBatch(List<GwFactorySalesLedger> gwFactorySalesLedgerList);

    /**
     * 批量删除工厂销售收入台账
     *
     * @param ids 需要删除的工厂销售收入台账主键集合
     * @return 结果
     */
    int deleteGwFactorySalesLedgerByIds(Long[] ids);

    /**
     * 删除工厂销售收入台账信息
     *
     * @param id 工厂销售收入台账主键
     * @return 结果
     */
    int deleteGwFactorySalesLedgerById(Long id);

    Double sumSalesCount(GwFactorySalesLedger gwFactorySalesLedger);

    Double sumSalesAmount(GwFactorySalesLedger gwFactorySalesLedger);

    Double sumReceiveAmount(GwFactorySalesLedger gwFactorySalesLedger);
}
