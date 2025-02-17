package com.ruoyi.business.after.mapper;

import java.util.List;
import com.ruoyi.business.after.domain.BsRevisitBill;

/**
 * 回访巡检保养Mapper接口
 * 
 * @author hongru
 * @date 2025-02-18
 */
public interface BsRevisitBillMapper {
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
     * 修改回访巡检保养
     * 
     * @param bsRevisitBill 回访巡检保养
     * @return 结果
     */
    int updateBsRevisitBill(BsRevisitBill bsRevisitBill);

    /**
     * 删除回访巡检保养
     * 
     * @param id 回访巡检保养主键
     * @return 结果
     */
    int deleteBsRevisitBillById(Long id);

    /**
     * 批量删除回访巡检保养
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsRevisitBillByIds(Long[] ids);
}
