package com.ruoyi.business.mapper;

import com.ruoyi.business.domain.ReceiveBill;

import java.util.List;

/**
 * 收款单Mapper接口
 * 
 * @author hongru
 * @date 2024-03-01
 */
public interface ReceiveBillMapper {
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
     * 修改收款单
     * 
     * @param receiveBill 收款单
     * @return 结果
     */
    int updateReceiveBill(ReceiveBill receiveBill);

    /**
     * 删除收款单
     * 
     * @param receiveBillId 收款单主键
     * @return 结果
     */
    int deleteReceiveBillByReceiveBillId(Long receiveBillId);

    /**
     * 批量删除收款单
     * 
     * @param receiveBillIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteReceiveBillByReceiveBillIds(Long[] receiveBillIds);
}
