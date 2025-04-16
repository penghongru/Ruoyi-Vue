package com.ruoyi.business.after.service.impl;

import com.ruoyi.business.after.domain.BsSequenceApply;
import com.ruoyi.business.after.mapper.BsSequenceApplyMapper;
import com.ruoyi.business.after.service.IBsSequenceApplyService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.uuid.Seq;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * 序列号申请Service业务层处理
 *
 * @author hongru
 * @date 2025-02-19
 */
@Service
public class BsSequenceApplyServiceImpl implements IBsSequenceApplyService {
    @Resource
    private BsSequenceApplyMapper bsSequenceApplyMapper;

    /**
     * 查询序列号申请
     *
     * @param id 序列号申请主键
     * @return 序列号申请
     */
    @Override
    public BsSequenceApply selectBsSequenceApplyById(Long id) {
        return bsSequenceApplyMapper.selectBsSequenceApplyById(id);
    }

    /**
     * 查询序列号申请列表
     *
     * @param bsSequenceApply 序列号申请
     * @return 序列号申请
     */
    @Override
    public List<BsSequenceApply> selectBsSequenceApplyList(BsSequenceApply bsSequenceApply) {
        return bsSequenceApplyMapper.selectBsSequenceApplyList(bsSequenceApply);
    }

    /**
     * 新增序列号申请
     *
     * @param bsSequenceApply 序列号申请
     * @return 结果
     */
    @Override
    public int insertBsSequenceApply(BsSequenceApply bsSequenceApply) {
        bsSequenceApply.setCode(Seq.getId());
        return bsSequenceApplyMapper.insertBsSequenceApply(bsSequenceApply);
    }

    @Transactional
    @Override
    public int insertBsSequenceApplyBatch(List<BsSequenceApply> bsSequenceApplyList) {
        return StreamUtil.of(bsSequenceApplyList)
                .mapToInt(this::insertBsSequenceApply)
                .sum();
    }

    /**
     * 修改序列号申请
     *
     * @param bsSequenceApply 序列号申请
     * @return 结果
     */
    @Override
    public int updateBsSequenceApply(BsSequenceApply bsSequenceApply) {
        return bsSequenceApplyMapper.updateBsSequenceApply(bsSequenceApply);
    }

    @Transactional
    @Override
    public int updateBsSequenceApplyBatch(List<BsSequenceApply> bsSequenceApplyList) {
        return StreamUtil.of(bsSequenceApplyList)
                .mapToInt(this::updateBsSequenceApply)
                .sum();
    }

    /**
     * 批量删除序列号申请
     *
     * @param ids 需要删除的序列号申请主键
     * @return 结果
     */
    @Override
    public int deleteBsSequenceApplyByIds(Long[] ids) {
        return bsSequenceApplyMapper.deleteBsSequenceApplyByIds(ids);
    }

    /**
     * 删除序列号申请信息
     *
     * @param id 序列号申请主键
     * @return 结果
     */
    @Override
    public int deleteBsSequenceApplyById(Long id) {
        return bsSequenceApplyMapper.deleteBsSequenceApplyById(id);
    }

    @Override
    public String reply(Long id, String sequenceCode) {
        BsSequenceApply sequenceApply = selectBsSequenceApplyById(id);
        sequenceApply.setSequenceCode(sequenceCode);
        sequenceApply.setReplyDate(DateUtils.getNowDate());
        if (updateBsSequenceApply(sequenceApply) > 0) {
            return "success";
        }
        return "fail";
    }
}
