package com.ruoyi.business.service;

import com.ruoyi.business.domain.Visit;

import java.util.List;

/**
 * 拜访记录Service接口
 * 
 * @author hongru
 * @date 2024-03-01
 */
public interface IVisitService {
    /**
     * 查询拜访记录
     * 
     * @param storageAgreementId 拜访记录主键
     * @return 拜访记录
     */
    Visit selectVisitByStorageAgreementId(Long storageAgreementId);

    /**
     * 查询拜访记录列表
     * 
     * @param visit 拜访记录
     * @return 拜访记录集合
     */
    List<Visit> selectVisitList(Visit visit);

    /**
     * 新增拜访记录
     * 
     * @param visit 拜访记录
     * @return 结果
     */
    int insertVisit(Visit visit);

    /**
     * 批量新增拜访记录
     *
     * @param visitList 拜访记录集合
     * @return 结果
     */
    int insertVisitBatch(List<Visit> visitList);

    /**
     * 修改拜访记录
     * 
     * @param visit 拜访记录
     * @return 结果
     */
    int updateVisit(Visit visit);

    /**
     * 批量修改拜访记录
     * 
     * @param visitList 拜访记录集合
     * @return 结果
     */
    int updateVisitBatch(List<Visit> visitList);

    /**
     * 批量删除拜访记录
     * 
     * @param storageAgreementIds 需要删除的拜访记录主键集合
     * @return 结果
     */
    int deleteVisitByStorageAgreementIds(Long[] storageAgreementIds);

    /**
     * 删除拜访记录信息
     * 
     * @param storageAgreementId 拜访记录主键
     * @return 结果
     */
    int deleteVisitByStorageAgreementId(Long storageAgreementId);
}
