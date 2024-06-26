package com.ruoyi.business.service;

import com.ruoyi.business.domain.ReceiveBill;
import com.ruoyi.common.core.domain.AjaxResult;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 收款单Service接口
 *
 * @author hongru
 * @date 2024-03-01
 */
public interface IReceiveBillService {
    @Transactional
    AjaxResult createReceiveBillByOrder(Long orderId);

    /**
     * 查询收款单
     *
     * @param receiveBillId 收款单主键
     * @return 收款单
     */
    ReceiveBill selectReceiveBillByReceiveBillId(Long receiveBillId);

    /**
     * 查询收款单列表
     *
     * @param receiveBill 收款单
     * @return 收款单集合
     */
    List<ReceiveBill> selectReceiveBillList(ReceiveBill receiveBill);

    /**
     * 新增收款单
     *
     * @param receiveBill 收款单
     * @return 结果
     */
    int insertReceiveBill(ReceiveBill receiveBill);

    /**
     * 批量新增收款单
     *
     * @param receiveBillList 收款单集合
     * @return 结果
     */
    int insertReceiveBillBatch(List<ReceiveBill> receiveBillList);

    /**
     * 修改收款单
     *
     * @param receiveBill 收款单
     * @return 结果
     */
    int updateReceiveBill(ReceiveBill receiveBill);

    /**
     * 批量修改收款单
     *
     * @param receiveBillList 收款单集合
     * @return 结果
     */
    int updateReceiveBillBatch(List<ReceiveBill> receiveBillList);

    /**
     * 批量删除收款单
     *
     * @param receiveBillIds 需要删除的收款单主键集合
     * @return 结果
     */
    int deleteReceiveBillByReceiveBillIds(Long[] receiveBillIds);

    /**
     * 删除收款单信息
     *
     * @param receiveBillId 收款单主键
     * @return 结果
     */
    int deleteReceiveBillByReceiveBillId(Long receiveBillId);

    int refreshReceiveBillFee(Long receiveBillId);
}
