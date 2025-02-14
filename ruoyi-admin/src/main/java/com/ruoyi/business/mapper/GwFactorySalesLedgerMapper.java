package com.ruoyi.business.mapper;

import java.util.List;

import com.ruoyi.business.domain.GwFactorySalesLedger;
import com.ruoyi.business.domain.GwFactorySalesLedgerDetail;

/**
 * 工厂销售收入台账Mapper接口
 *
 * @author hongru
 * @date 2025-02-15
 */
public interface GwFactorySalesLedgerMapper {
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
     * 修改工厂销售收入台账
     *
     * @param gwFactorySalesLedger 工厂销售收入台账
     * @return 结果
     */
    int updateGwFactorySalesLedger(GwFactorySalesLedger gwFactorySalesLedger);

    /**
     * 删除工厂销售收入台账
     *
     * @param id 工厂销售收入台账主键
     * @return 结果
     */
    int deleteGwFactorySalesLedgerById(Long id);

    /**
     * 批量删除工厂销售收入台账
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteGwFactorySalesLedgerByIds(Long[] ids);

    /**
     * 批量删除工厂销售收入台账收款明细
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteGwFactorySalesLedgerDetailByLedgerIds(Long[] ids);

    /**
     * 批量新增工厂销售收入台账收款明细
     *
     * @param gwFactorySalesLedgerDetailList 工厂销售收入台账收款明细列表
     * @return 结果
     */
    int batchGwFactorySalesLedgerDetail(List<GwFactorySalesLedgerDetail> gwFactorySalesLedgerDetailList);


    /**
     * 通过工厂销售收入台账主键删除工厂销售收入台账收款明细信息
     *
     * @param id 工厂销售收入台账ID
     * @return 结果
     */
    int deleteGwFactorySalesLedgerDetailByLedgerId(Long id);

    Double sumSalesCount(GwFactorySalesLedger gwFactorySalesLedger);

    Double sumSalesAmount(GwFactorySalesLedger gwFactorySalesLedger);

    Double sumReceiveAmount(GwFactorySalesLedger gwFactorySalesLedger);
}
