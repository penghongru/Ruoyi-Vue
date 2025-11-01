package com.ruoyi.business.after.service.impl;

import java.util.List;
import javax.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.after.mapper.BsPartRequestBillDetailMapper;
import com.ruoyi.business.after.domain.BsPartRequestBillDetail;
import com.ruoyi.business.after.service.IBsPartRequestBillDetailService;

/**
 * 配件申请单明细Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-01-15
 */
@Service
public class BsPartRequestBillDetailServiceImpl implements IBsPartRequestBillDetailService {
    @Resource
    private BsPartRequestBillDetailMapper bsPartRequestBillDetailMapper;

    /**
     * 查询配件申请单明细
     * 
     * @param id 配件申请单明细主键
     * @return 配件申请单明细
     */
    @Override
    public BsPartRequestBillDetail selectBsPartRequestBillDetailById(Long id) {
        return bsPartRequestBillDetailMapper.selectBsPartRequestBillDetailById(id);
    }

    /**
     * 根据配件申请单ID查询明细列表
     * 
     * @param partRequestBillId 配件申请单ID
     * @return 配件申请单明细集合
     */
    @Override
    public List<BsPartRequestBillDetail> selectByPartRequestBillId(Long partRequestBillId) {
        return bsPartRequestBillDetailMapper.selectByPartRequestBillId(partRequestBillId);
    }

    /**
     * 查询配件申请单明细列表
     * 
     * @param bsPartRequestBillDetail 配件申请单明细
     * @return 配件申请单明细
     */
    @Override
    public List<BsPartRequestBillDetail> selectBsPartRequestBillDetailList(BsPartRequestBillDetail bsPartRequestBillDetail) {
        return bsPartRequestBillDetailMapper.selectBsPartRequestBillDetailList(bsPartRequestBillDetail);
    }

    /**
     * 新增配件申请单明细
     * 
     * @param bsPartRequestBillDetail 配件申请单明细
     * @return 结果
     */
    @Override
    public int insertBsPartRequestBillDetail(BsPartRequestBillDetail bsPartRequestBillDetail) {
        return bsPartRequestBillDetailMapper.insertBsPartRequestBillDetail(bsPartRequestBillDetail);
    }

    /**
     * 批量新增配件申请单明细
     * 
     * @param bsPartRequestBillDetailList 配件申请单明细集合
     * @return 结果
     */
    @Transactional
    @Override
    public int insertBsPartRequestBillDetailBatch(List<BsPartRequestBillDetail> bsPartRequestBillDetailList) {
        return StreamUtil.of(bsPartRequestBillDetailList)
                .mapToInt(this::insertBsPartRequestBillDetail)
                .sum();
    }

    /**
     * 修改配件申请单明细
     * 
     * @param bsPartRequestBillDetail 配件申请单明细
     * @return 结果
     */
    @Override
    public int updateBsPartRequestBillDetail(BsPartRequestBillDetail bsPartRequestBillDetail) {
        return bsPartRequestBillDetailMapper.updateBsPartRequestBillDetail(bsPartRequestBillDetail);
    }

    /**
     * 批量修改配件申请单明细
     * 
     * @param bsPartRequestBillDetailList 配件申请单明细集合
     * @return 结果
     */
    @Transactional
    @Override
    public int updateBsPartRequestBillDetailBatch(List<BsPartRequestBillDetail> bsPartRequestBillDetailList) {
        return StreamUtil.of(bsPartRequestBillDetailList)
                .mapToInt(this::updateBsPartRequestBillDetail)
                .sum();
    }

    /**
     * 批量删除配件申请单明细
     * 
     * @param ids 需要删除的配件申请单明细主键
     * @return 结果
     */
    @Override
    public int deleteBsPartRequestBillDetailByIds(Long[] ids) {
        return bsPartRequestBillDetailMapper.deleteBsPartRequestBillDetailByIds(ids);
    }

    /**
     * 删除配件申请单明细信息
     * 
     * @param id 配件申请单明细主键
     * @return 结果
     */
    @Override
    public int deleteBsPartRequestBillDetailById(Long id) {
        return bsPartRequestBillDetailMapper.deleteBsPartRequestBillDetailById(id);
    }

    /**
     * 根据配件申请单ID删除明细
     * 
     * @param partRequestBillId 配件申请单ID
     * @return 结果
     */
    @Override
    public int deleteByPartRequestBillId(Long partRequestBillId) {
        return bsPartRequestBillDetailMapper.deleteByPartRequestBillId(partRequestBillId);
    }
}

