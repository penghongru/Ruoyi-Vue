package com.ruoyi.business.after.mapper;

import java.util.List;
import com.ruoyi.business.after.domain.BsFaultBill;

/**
 * 故障管理Mapper接口
 * 
 * @author hongru
 * @date 2025-02-19
 */
public interface BsFaultBillMapper {
    /**
     * 查询故障管理
     * 
     * @param id 故障管理主键
     * @return 故障管理
     */
    BsFaultBill selectBsFaultBillById(Long id);

    /**
     * 查询故障管理列表
     * 
     * @param bsFaultBill 故障管理
     * @return 故障管理集合
     */
    List<BsFaultBill> selectBsFaultBillList(BsFaultBill bsFaultBill);

    /**
     * 新增故障管理
     * 
     * @param bsFaultBill 故障管理
     * @return 结果
     */
    int insertBsFaultBill(BsFaultBill bsFaultBill);

    /**
     * 修改故障管理
     * 
     * @param bsFaultBill 故障管理
     * @return 结果
     */
    int updateBsFaultBill(BsFaultBill bsFaultBill);

    /**
     * 删除故障管理
     * 
     * @param id 故障管理主键
     * @return 结果
     */
    int deleteBsFaultBillById(Long id);

    /**
     * 批量删除故障管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsFaultBillByIds(Long[] ids);
}
