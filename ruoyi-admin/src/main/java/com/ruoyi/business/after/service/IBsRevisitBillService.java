package com.ruoyi.business.after.service;

import java.util.List;
import com.ruoyi.business.after.domain.BsRevisitBill;

/**
 * 回访巡检保养Service接口
 * 
 * @author hongru
 * @date 2025-04-15
 */
public interface IBsRevisitBillService {
    /**
     * 查询回访巡检保养
     * 
     * @param id 回访巡检保养主键
     * @return 回访巡检保养
     */
    BsRevisitBill selectBsRevisitBillById(Long id);

    /**
     * 查询回访巡检保养列表
     * 
     * @param bsRevisitBill 回访巡检保养
     * @return 回访巡检保养集合
     */
    List<BsRevisitBill> selectBsRevisitBillList(BsRevisitBill bsRevisitBill);

    /**
     * 新增回访巡检保养
     * 
     * @param bsRevisitBill 回访巡检保养
     * @return 结果
     */
    int insertBsRevisitBill(BsRevisitBill bsRevisitBill);

    /**
     * 批量新增回访巡检保养
     *
     * @param bsRevisitBillList 回访巡检保养集合
     * @return 结果
     */
    int insertBsRevisitBillBatch(List<BsRevisitBill> bsRevisitBillList);

    /**
     * 修改回访巡检保养
     * 
     * @param bsRevisitBill 回访巡检保养
     * @return 结果
     */
    int updateBsRevisitBill(BsRevisitBill bsRevisitBill);

    /**
     * 批量修改回访巡检保养
     * 
     * @param bsRevisitBillList 回访巡检保养集合
     * @return 结果
     */
    int updateBsRevisitBillBatch(List<BsRevisitBill> bsRevisitBillList);

    /**
     * 批量删除回访巡检保养
     * 
     * @param ids 需要删除的回访巡检保养主键集合
     * @return 结果
     */
    int deleteBsRevisitBillByIds(Long[] ids);

    /**
     * 删除回访巡检保养信息
     * 
     * @param id 回访巡检保养主键
     * @return 结果
     */
    int deleteBsRevisitBillById(Long id);
}
