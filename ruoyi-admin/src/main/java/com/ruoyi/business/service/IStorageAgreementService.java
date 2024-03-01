package com.ruoyi.business.service;

import com.ruoyi.business.domain.StorageAgreement;

import java.util.List;

/**
 * 仓储协议Service接口
 * 
 * @author hongru
 * @date 2024-03-01
 */
public interface IStorageAgreementService {
    /**
     * 查询仓储协议
     * 
     * @param storageAgreementId 仓储协议主键
     * @return 仓储协议
     */
    StorageAgreement selectStorageAgreementByStorageAgreementId(Long storageAgreementId);

    /**
     * 查询仓储协议列表
     * 
     * @param storageAgreement 仓储协议
     * @return 仓储协议集合
     */
    List<StorageAgreement> selectStorageAgreementList(StorageAgreement storageAgreement);

    /**
     * 新增仓储协议
     * 
     * @param storageAgreement 仓储协议
     * @return 结果
     */
    int insertStorageAgreement(StorageAgreement storageAgreement);

    /**
     * 批量新增仓储协议
     *
     * @param storageAgreementList 仓储协议集合
     * @return 结果
     */
    int insertStorageAgreementBatch(List<StorageAgreement> storageAgreementList);

    /**
     * 修改仓储协议
     * 
     * @param storageAgreement 仓储协议
     * @return 结果
     */
    int updateStorageAgreement(StorageAgreement storageAgreement);

    /**
     * 批量修改仓储协议
     * 
     * @param storageAgreementList 仓储协议集合
     * @return 结果
     */
    int updateStorageAgreementBatch(List<StorageAgreement> storageAgreementList);

    /**
     * 批量删除仓储协议
     * 
     * @param storageAgreementIds 需要删除的仓储协议主键集合
     * @return 结果
     */
    int deleteStorageAgreementByStorageAgreementIds(Long[] storageAgreementIds);

    /**
     * 删除仓储协议信息
     * 
     * @param storageAgreementId 仓储协议主键
     * @return 结果
     */
    int deleteStorageAgreementByStorageAgreementId(Long storageAgreementId);
}
