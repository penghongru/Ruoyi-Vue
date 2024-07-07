package com.ruoyi.business.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.mapper.GwIoDetailMapper;
import com.ruoyi.business.domain.GwIoDetail;
import com.ruoyi.business.service.IGwIoDetailService;

import javax.annotation.Resource;

import org.springframework.transaction.annotation.Transactional;

/**
 * 收支明细Service业务层处理
 *
 * @author hongru
 * @date 2024-07-08
 */
@Service
public class GwIoDetailServiceImpl implements IGwIoDetailService {
    @Resource
    private GwIoDetailMapper gwIoDetailMapper;

    /**
     * 查询收支明细
     *
     * @param ioDetailId 收支明细主键
     * @return 收支明细
     */
    @Override
    public GwIoDetail selectGwIoDetailByIoDetailId(Long ioDetailId) {
        return gwIoDetailMapper.selectGwIoDetailByIoDetailId(ioDetailId);
    }

    /**
     * 查询收支明细列表
     *
     * @param gwIoDetail 收支明细
     * @return 收支明细
     */
    @Override
    public List<GwIoDetail> selectGwIoDetailList(GwIoDetail gwIoDetail) {
        return gwIoDetailMapper.selectGwIoDetailList(gwIoDetail);
    }

    /**
     * 新增收支明细
     *
     * @param gwIoDetail 收支明细
     * @return 结果
     */
    @Override
    public int insertGwIoDetail(GwIoDetail gwIoDetail) {
        return gwIoDetailMapper.insertGwIoDetail(gwIoDetail);
    }

    @Transactional
    @Override
    public int insertGwIoDetailBatch(List<GwIoDetail> gwIoDetailList) {
        return StreamUtil.of(gwIoDetailList)
                .mapToInt(this::insertGwIoDetail)
                .sum();
    }

    /**
     * 修改收支明细
     *
     * @param gwIoDetail 收支明细
     * @return 结果
     */
    @Override
    public int updateGwIoDetail(GwIoDetail gwIoDetail) {
        return gwIoDetailMapper.updateGwIoDetail(gwIoDetail);
    }

    @Transactional
    @Override
    public int updateGwIoDetailBatch(List<GwIoDetail> gwIoDetailList) {
        return StreamUtil.of(gwIoDetailList)
                .mapToInt(this::updateGwIoDetail)
                .sum();
    }

    /**
     * 批量删除收支明细
     *
     * @param ioDetailIds 需要删除的收支明细主键
     * @return 结果
     */
    @Override
    public int deleteGwIoDetailByIoDetailIds(Long[] ioDetailIds) {
        return gwIoDetailMapper.deleteGwIoDetailByIoDetailIds(ioDetailIds);
    }

    /**
     * 删除收支明细信息
     *
     * @param ioDetailId 收支明细主键
     * @return 结果
     */
    @Override
    public int deleteGwIoDetailByIoDetailId(Long ioDetailId) {
        return gwIoDetailMapper.deleteGwIoDetailByIoDetailId(ioDetailId);
    }
}
