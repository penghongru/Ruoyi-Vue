package com.ruoyi.business.service.impl;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.google.common.collect.ImmutableMap;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.mapper.GwFactoryDetailMapper;
import com.ruoyi.business.domain.GwFactoryDetail;
import com.ruoyi.business.service.IGwFactoryDetailService;

import javax.annotation.Resource;

import org.springframework.transaction.annotation.Transactional;

/**
 * 工厂明细Service业务层处理
 *
 * @author hongru
 * @date 2024-12-03
 */
@Service
public class GwFactoryDetailServiceImpl implements IGwFactoryDetailService {
    @Resource
    private GwFactoryDetailMapper gwFactoryDetailMapper;

    /**
     * 查询工厂明细
     *
     * @param storageId 工厂明细主键
     * @return 工厂明细
     */
    @Override
    public GwFactoryDetail selectGwFactoryDetailByStorageId(Long storageId) {
        return gwFactoryDetailMapper.selectGwFactoryDetailByStorageId(storageId);
    }

    /**
     * 查询工厂明细列表
     *
     * @param gwFactoryDetail 工厂明细
     * @return 工厂明细
     */
    @Override
    public List<GwFactoryDetail> selectGwFactoryDetailList(GwFactoryDetail gwFactoryDetail) {
        return gwFactoryDetailMapper.selectGwFactoryDetailList(gwFactoryDetail);
    }

    /**
     * 新增工厂明细
     *
     * @param gwFactoryDetail 工厂明细
     * @return 结果
     */
    @Override
    public int insertGwFactoryDetail(GwFactoryDetail gwFactoryDetail) {
        return gwFactoryDetailMapper.insertGwFactoryDetail(gwFactoryDetail);
    }

    @Transactional
    @Override
    public int insertGwFactoryDetailBatch(List<GwFactoryDetail> gwFactoryDetailList) {
        return StreamUtil.of(gwFactoryDetailList)
                .mapToInt(this::insertGwFactoryDetail)
                .sum();
    }

    /**
     * 修改工厂明细
     *
     * @param gwFactoryDetail 工厂明细
     * @return 结果
     */
    @Override
    public int updateGwFactoryDetail(GwFactoryDetail gwFactoryDetail) {
        return gwFactoryDetailMapper.updateGwFactoryDetail(gwFactoryDetail);
    }

    @Transactional
    @Override
    public int updateGwFactoryDetailBatch(List<GwFactoryDetail> gwFactoryDetailList) {
        return StreamUtil.of(gwFactoryDetailList)
                .mapToInt(this::updateGwFactoryDetail)
                .sum();
    }

    /**
     * 批量删除工厂明细
     *
     * @param storageIds 需要删除的工厂明细主键
     * @return 结果
     */
    @Override
    public int deleteGwFactoryDetailByStorageIds(Long[] storageIds) {
        return gwFactoryDetailMapper.deleteGwFactoryDetailByStorageIds(storageIds);
    }

    /**
     * 删除工厂明细信息
     *
     * @param storageId 工厂明细主键
     * @return 结果
     */
    @Override
    public int deleteGwFactoryDetailByStorageId(Long storageId) {
        return gwFactoryDetailMapper.deleteGwFactoryDetailByStorageId(storageId);
    }

    @Override
    public Map<String, Object> sumTotal(GwFactoryDetail gwFactoryDetail) {
        gwFactoryDetail.setAudit("2");
        return ImmutableMap.of(
                "receive", Optional.ofNullable(gwFactoryDetailMapper.sumReceive(gwFactoryDetail)).orElse(0.0),
                "pay", Optional.ofNullable(gwFactoryDetailMapper.sumPay(gwFactoryDetail)).orElse(0.0)
        );
    }
}
