package com.ruoyi.business.after.service;

import java.util.List;
import com.ruoyi.business.after.domain.BsSequenceApply;

/**
 * 序列号申请Service接口
 * 
 * @author hongru
 * @date 2025-02-19
 */
public interface IBsSequenceApplyService {
    /**
     * 查询序列号申请
     * 
     * @param id 序列号申请主键
     * @return 序列号申请
     */
    BsSequenceApply selectBsSequenceApplyById(Long id);

    /**
     * 查询序列号申请列表
     * 
     * @param bsSequenceApply 序列号申请
     * @return 序列号申请集合
     */
    List<BsSequenceApply> selectBsSequenceApplyList(BsSequenceApply bsSequenceApply);

    /**
     * 新增序列号申请
     * 
     * @param bsSequenceApply 序列号申请
     * @return 结果
     */
    int insertBsSequenceApply(BsSequenceApply bsSequenceApply);

    /**
     * 批量新增序列号申请
     *
     * @param bsSequenceApplyList 序列号申请集合
     * @return 结果
     */
    int insertBsSequenceApplyBatch(List<BsSequenceApply> bsSequenceApplyList);

    /**
     * 修改序列号申请
     * 
     * @param bsSequenceApply 序列号申请
     * @return 结果
     */
    int updateBsSequenceApply(BsSequenceApply bsSequenceApply);

    /**
     * 批量修改序列号申请
     * 
     * @param bsSequenceApplyList 序列号申请集合
     * @return 结果
     */
    int updateBsSequenceApplyBatch(List<BsSequenceApply> bsSequenceApplyList);

    /**
     * 批量删除序列号申请
     * 
     * @param ids 需要删除的序列号申请主键集合
     * @return 结果
     */
    int deleteBsSequenceApplyByIds(Long[] ids);

    /**
     * 删除序列号申请信息
     * 
     * @param id 序列号申请主键
     * @return 结果
     */
    int deleteBsSequenceApplyById(Long id);

    String reply(Long id, String sequenceCode);
}
