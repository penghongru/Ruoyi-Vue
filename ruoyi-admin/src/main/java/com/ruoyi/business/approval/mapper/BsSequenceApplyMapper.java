package com.ruoyi.business.approval.mapper;

import java.util.List;
import com.ruoyi.business.approval.domain.BsSequenceApply;

/**
 * 序列号申请Mapper接口
 * 
 * @author hongru
 * @date 2025-02-19
 */
public interface BsSequenceApplyMapper {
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
     * 修改序列号申请
     * 
     * @param bsSequenceApply 序列号申请
     * @return 结果
     */
    int updateBsSequenceApply(BsSequenceApply bsSequenceApply);

    /**
     * 删除序列号申请
     * 
     * @param id 序列号申请主键
     * @return 结果
     */
    int deleteBsSequenceApplyById(Long id);

    /**
     * 批量删除序列号申请
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsSequenceApplyByIds(Long[] ids);
}
