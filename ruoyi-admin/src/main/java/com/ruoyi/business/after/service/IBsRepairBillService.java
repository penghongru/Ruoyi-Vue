package com.ruoyi.business.after.service;

import java.util.List;
import com.ruoyi.business.after.domain.BsRepairBill;

/**
 * 维修单Service接口
 * 
 * @author hongru
 * @date 2025-04-15
 */
public interface IBsRepairBillService {
    /**
     * 查询维修单
     * 
     * @param id 维修单主键
     * @return 维修单
     */
    BsRepairBill selectBsRepairBillById(Long id);

    /**
     * 查询维修单列表
     * 
     * @param bsRepairBill 维修单
     * @return 维修单集合
     */
    List<BsRepairBill> selectBsRepairBillList(BsRepairBill bsRepairBill);

    /**
     * 新增维修单
     * 
     * @param bsRepairBill 维修单
     * @return 结果
     */
    int insertBsRepairBill(BsRepairBill bsRepairBill);

    /**
     * 批量新增维修单
     *
     * @param bsRepairBillList 维修单集合
     * @return 结果
     */
    int insertBsRepairBillBatch(List<BsRepairBill> bsRepairBillList);

    /**
     * 修改维修单
     * 
     * @param bsRepairBill 维修单
     * @return 结果
     */
    int updateBsRepairBill(BsRepairBill bsRepairBill);

    /**
     * 批量修改维修单
     * 
     * @param bsRepairBillList 维修单集合
     * @return 结果
     */
    int updateBsRepairBillBatch(List<BsRepairBill> bsRepairBillList);

    /**
     * 批量删除维修单
     * 
     * @param ids 需要删除的维修单主键集合
     * @return 结果
     */
    int deleteBsRepairBillByIds(Long[] ids);

    /**
     * 删除维修单信息
     * 
     * @param id 维修单主键
     * @return 结果
     */
    int deleteBsRepairBillById(Long id);
}
