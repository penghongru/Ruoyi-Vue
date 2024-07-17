package com.ruoyi.business.service.impl;

import com.google.common.collect.ImmutableMap;
import com.ruoyi.business.domain.GwCompanyDetail;
import com.ruoyi.business.mapper.GwCompanyDetailMapper;
import com.ruoyi.business.service.IGwCompanyDetailService;
import com.ruoyi.common.utils.StreamUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
 * 公司明细Service业务层处理
 *
 * @author hongru
 * @date 2024-07-17
 */
@Service
public class GwCompanyDetailServiceImpl implements IGwCompanyDetailService {
    @Resource
    private GwCompanyDetailMapper gwCompanyDetailMapper;

    /**
     * 查询公司明细
     *
     * @param storageId 公司明细主键
     * @return 公司明细
     */
    @Override
    public GwCompanyDetail selectGwCompanyDetailByStorageId(Long storageId) {
        return gwCompanyDetailMapper.selectGwCompanyDetailByStorageId(storageId);
    }

    /**
     * 查询公司明细列表
     *
     * @param gwCompanyDetail 公司明细
     * @return 公司明细
     */
    @Override
    public List<GwCompanyDetail> selectGwCompanyDetailList(GwCompanyDetail gwCompanyDetail) {
        return gwCompanyDetailMapper.selectGwCompanyDetailList(gwCompanyDetail);
    }

    /**
     * 新增公司明细
     *
     * @param gwCompanyDetail 公司明细
     * @return 结果
     */
    @Override
    public int insertGwCompanyDetail(GwCompanyDetail gwCompanyDetail) {
        return gwCompanyDetailMapper.insertGwCompanyDetail(gwCompanyDetail);
    }

    @Transactional
    @Override
    public int insertGwCompanyDetailBatch(List<GwCompanyDetail> gwCompanyDetailList) {
        return StreamUtil.of(gwCompanyDetailList)
                .mapToInt(this::insertGwCompanyDetail)
                .sum();
    }

    /**
     * 修改公司明细
     *
     * @param gwCompanyDetail 公司明细
     * @return 结果
     */
    @Override
    public int updateGwCompanyDetail(GwCompanyDetail gwCompanyDetail) {
        return gwCompanyDetailMapper.updateGwCompanyDetail(gwCompanyDetail);
    }

    @Transactional
    @Override
    public int updateGwCompanyDetailBatch(List<GwCompanyDetail> gwCompanyDetailList) {
        return StreamUtil.of(gwCompanyDetailList)
                .mapToInt(this::updateGwCompanyDetail)
                .sum();
    }

    /**
     * 批量删除公司明细
     *
     * @param storageIds 需要删除的公司明细主键
     * @return 结果
     */
    @Override
    public int deleteGwCompanyDetailByStorageIds(Long[] storageIds) {
        return gwCompanyDetailMapper.deleteGwCompanyDetailByStorageIds(storageIds);
    }

    /**
     * 删除公司明细信息
     *
     * @param storageId 公司明细主键
     * @return 结果
     */
    @Override
    public int deleteGwCompanyDetailByStorageId(Long storageId) {
        return gwCompanyDetailMapper.deleteGwCompanyDetailByStorageId(storageId);
    }

    @Override
    public Map<String, Object> sumTotal(GwCompanyDetail gwCompanyDetail) {
        List<GwCompanyDetail> gwCompanyDetails = gwCompanyDetailMapper.selectGwCompanyDetailList(gwCompanyDetail);
        return ImmutableMap.of(
                "receive", StreamUtil.of(gwCompanyDetails)
                        .filter(detail -> "0".equals(detail.getType()))
                        .mapToDouble(GwCompanyDetail::getAmount)
                        .sum(),
                "pay", StreamUtil.of(gwCompanyDetails)
                        .filter(detail -> "1".equals(detail.getType()))
                        .mapToDouble(GwCompanyDetail::getAmount)
                        .sum()
        );
    }
}
