package com.ruoyi.finance.service;

import java.util.List;
import com.ruoyi.finance.domain.ReceiveBill;
import com.ruoyi.finance.domain.ReceiveBillWrapper;

/**
 * 收款单Service接口
 * 
 * @author hongru
 * @date 2023-12-23
 */
public interface IReceiveBillService {
    ReceiveBillWrapper wrapper(ReceiveBill receiveBill);

    /**
     * 查询收款单
     * 
     * @param id 收款单主键
     * @return 收款单
     */
     ReceiveBill selectReceiveBillById(Long id);

    /**
     * 查询收款单列表
     *
     * @param  ids
     * @return 收款单集合
     */
    List<ReceiveBill> selectReceiveBillListByIds(Long[] ids);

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
     ReceiveBill insertReceiveBill(ReceiveBill receiveBill);

    /**
     * 修改收款单
     * 
     * @param receiveBill 收款单
     * @return 结果
     */
     ReceiveBill updateReceiveBill(ReceiveBill receiveBill);

    /**
     * 批量删除收款单
     * 
     * @param ids 需要删除的收款单主键集合
     * @return 结果
     */
     int deleteReceiveBillByIds(Long[] ids);

    /**
     * 删除收款单信息
     * 
     * @param id 收款单主键
     * @return 结果
     */
     int deleteReceiveBillById(Long id);
}
