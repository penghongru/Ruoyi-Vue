package com.ruoyi.business.after.service;

import java.util.List;
import com.ruoyi.business.after.domain.BsPartRequestBill;

/**
 * 配件申请Service接口
 * 
 * @author hongru
 * @date 2025-04-15
 */
public interface IBsPartRequestBillService {
    /**
     * 查询配件申请
     * 
     * @param id 配件申请主键
     * @return 配件申请
     */
    BsPartRequestBill selectBsPartRequestBillById(Long id);

    /**
     * 查询配件申请列表
     * 
     * @param bsPartRequestBill 配件申请
     * @return 配件申请集合
     */
    List<BsPartRequestBill> selectBsPartRequestBillList(BsPartRequestBill bsPartRequestBill);

    /**
     * 新增配件申请
     * 
     * @param bsPartRequestBill 配件申请
     * @return 结果
     */
    int insertBsPartRequestBill(BsPartRequestBill bsPartRequestBill);

    /**
     * 批量新增配件申请
     *
     * @param bsPartRequestBillList 配件申请集合
     * @return 结果
     */
    int insertBsPartRequestBillBatch(List<BsPartRequestBill> bsPartRequestBillList);

    /**
     * 修改配件申请
     * 
     * @param bsPartRequestBill 配件申请
     * @return 结果
     */
    int updateBsPartRequestBill(BsPartRequestBill bsPartRequestBill);

    /**
     * 批量修改配件申请
     * 
     * @param bsPartRequestBillList 配件申请集合
     * @return 结果
     */
    int updateBsPartRequestBillBatch(List<BsPartRequestBill> bsPartRequestBillList);

    /**
     * 批量删除配件申请
     * 
     * @param ids 需要删除的配件申请主键集合
     * @return 结果
     */
    int deleteBsPartRequestBillByIds(Long[] ids);

    /**
     * 删除配件申请信息
     * 
     * @param id 配件申请主键
     * @return 结果
     */
    int deleteBsPartRequestBillById(Long id);
}
