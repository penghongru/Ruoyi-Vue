package com.ruoyi.business.after.service;

import java.util.List;
import com.ruoyi.business.after.domain.BsPartRequestBillDetail;

/**
 * 配件申请单明细Service接口
 * 
 * @author ruoyi
 * @date 2025-01-15
 */
public interface IBsPartRequestBillDetailService {
    /**
     * 查询配件申请单明细
     * 
     * @param id 配件申请单明细主键
     * @return 配件申请单明细
     */
    BsPartRequestBillDetail selectBsPartRequestBillDetailById(Long id);

    /**
     * 根据配件申请单ID查询明细列表
     * 
     * @param partRequestBillId 配件申请单ID
     * @return 配件申请单明细集合
     */
    List<BsPartRequestBillDetail> selectByPartRequestBillId(Long partRequestBillId);

    /**
     * 查询配件申请单明细列表
     * 
     * @param bsPartRequestBillDetail 配件申请单明细
     * @return 配件申请单明细集合
     */
    List<BsPartRequestBillDetail> selectBsPartRequestBillDetailList(BsPartRequestBillDetail bsPartRequestBillDetail);

    /**
     * 新增配件申请单明细
     * 
     * @param bsPartRequestBillDetail 配件申请单明细
     * @return 结果
     */
    int insertBsPartRequestBillDetail(BsPartRequestBillDetail bsPartRequestBillDetail);

    /**
     * 批量新增配件申请单明细
     * 
     * @param bsPartRequestBillDetailList 配件申请单明细集合
     * @return 结果
     */
    int insertBsPartRequestBillDetailBatch(List<BsPartRequestBillDetail> bsPartRequestBillDetailList);

    /**
     * 修改配件申请单明细
     * 
     * @param bsPartRequestBillDetail 配件申请单明细
     * @return 结果
     */
    int updateBsPartRequestBillDetail(BsPartRequestBillDetail bsPartRequestBillDetail);

    /**
     * 批量修改配件申请单明细
     * 
     * @param bsPartRequestBillDetailList 配件申请单明细集合
     * @return 结果
     */
    int updateBsPartRequestBillDetailBatch(List<BsPartRequestBillDetail> bsPartRequestBillDetailList);

    /**
     * 批量删除配件申请单明细
     * 
     * @param ids 需要删除的配件申请单明细主键集合
     * @return 结果
     */
    int deleteBsPartRequestBillDetailByIds(Long[] ids);

    /**
     * 删除配件申请单明细信息
     * 
     * @param id 配件申请单明细主键
     * @return 结果
     */
    int deleteBsPartRequestBillDetailById(Long id);

    /**
     * 根据配件申请单ID删除明细
     * 
     * @param partRequestBillId 配件申请单ID
     * @return 结果
     */
    int deleteByPartRequestBillId(Long partRequestBillId);
}

