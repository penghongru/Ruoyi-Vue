package com.ruoyi.business.mapper;

import com.ruoyi.business.domain.Visit;

import java.util.List;

/**
 * 拜访记录Mapper接口
 * 
 * @author hongru
 * @date 2024-03-01
 */
public interface VisitMapper {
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
     * 修改拜访记录
     * 
     * @param visit 拜访记录
     * @return 结果
     */
    int updateVisit(Visit visit);

    /**
     * 删除拜访记录
     * 
     * @param storageAgreementId 拜访记录主键
     * @return 结果
     */
    int deleteVisitByStorageAgreementId(Long storageAgreementId);

    /**
     * 批量删除拜访记录
     * 
     * @param storageAgreementIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteVisitByStorageAgreementIds(Long[] storageAgreementIds);
}
