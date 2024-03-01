package com.ruoyi.business.service.impl;

import com.ruoyi.business.domain.Visit;
import com.ruoyi.business.mapper.VisitMapper;
import com.ruoyi.business.service.IVisitService;
import com.ruoyi.common.utils.StreamUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * 拜访记录Service业务层处理
 * 
 * @author hongru
 * @date 2024-03-01
 */
@Service
public class VisitServiceImpl implements IVisitService {
    @Resource
    private VisitMapper visitMapper;

    /**
     * 查询拜访记录
     * 
     * @param storageAgreementId 拜访记录主键
     * @return 拜访记录
     */
    @Override
    public Visit selectVisitByStorageAgreementId(Long storageAgreementId) {
        return visitMapper.selectVisitByStorageAgreementId(storageAgreementId);
    }

    /**
     * 查询拜访记录列表
     * 
     * @param visit 拜访记录
     * @return 拜访记录
     */
    @Override
    public List<Visit> selectVisitList(Visit visit) {
        return visitMapper.selectVisitList(visit);
    }

    /**
     * 新增拜访记录
     * 
     * @param visit 拜访记录
     * @return 结果
     */
    @Override
    public int insertVisit(Visit visit) {
        return visitMapper.insertVisit(visit);
    }

    @Transactional
    @Override
    public int insertVisitBatch(List<Visit> visitList) {
        return StreamUtil.of(visitList)
                .mapToInt(this::insertVisit)
                .sum();
    }

    /**
     * 修改拜访记录
     * 
     * @param visit 拜访记录
     * @return 结果
     */
    @Override
    public int updateVisit(Visit visit) {
        return visitMapper.updateVisit(visit);
    }

    @Transactional
    @Override
    public int updateVisitBatch(List<Visit> visitList) {
        return StreamUtil.of(visitList)
                .mapToInt(this::updateVisit)
                .sum();
    }

    /**
     * 批量删除拜访记录
     * 
     * @param storageAgreementIds 需要删除的拜访记录主键
     * @return 结果
     */
    @Override
    public int deleteVisitByStorageAgreementIds(Long[] storageAgreementIds) {
        return visitMapper.deleteVisitByStorageAgreementIds(storageAgreementIds);
    }

    /**
     * 删除拜访记录信息
     * 
     * @param storageAgreementId 拜访记录主键
     * @return 结果
     */
    @Override
    public int deleteVisitByStorageAgreementId(Long storageAgreementId) {
        return visitMapper.deleteVisitByStorageAgreementId(storageAgreementId);
    }
}
