package com.ruoyi.business.service.impl;

import com.ruoyi.business.domain.StorageAgreement;
import com.ruoyi.business.mapper.StorageAgreementMapper;
import com.ruoyi.business.service.IStorageAgreementService;
import com.ruoyi.common.utils.StreamUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * 仓储协议Service业务层处理
 * 
 * @author hongru
 * @date 2024-03-01
 */
@Service
public class StorageAgreementServiceImpl implements IStorageAgreementService {
    @Resource
    private StorageAgreementMapper storageAgreementMapper;

    /**
     * 查询仓储协议
     * 
     * @param storageAgreementId 仓储协议主键
     * @return 仓储协议
     */
    @Override
    public StorageAgreement selectStorageAgreementByStorageAgreementId(Long storageAgreementId) {
        return storageAgreementMapper.selectStorageAgreementByStorageAgreementId(storageAgreementId);
    }

    /**
     * 查询仓储协议列表
     * 
     * @param storageAgreement 仓储协议
     * @return 仓储协议
     */
    @Override
    public List<StorageAgreement> selectStorageAgreementList(StorageAgreement storageAgreement) {
        return storageAgreementMapper.selectStorageAgreementList(storageAgreement);
    }

    /**
     * 新增仓储协议
     * 
     * @param storageAgreement 仓储协议
     * @return 结果
     */
    @Override
    public int insertStorageAgreement(StorageAgreement storageAgreement) {
        return storageAgreementMapper.insertStorageAgreement(storageAgreement);
    }

    @Transactional
    @Override
    public int insertStorageAgreementBatch(List<StorageAgreement> storageAgreementList) {
        return StreamUtil.of(storageAgreementList)
                .mapToInt(this::insertStorageAgreement)
                .sum();
    }

    /**
     * 修改仓储协议
     * 
     * @param storageAgreement 仓储协议
     * @return 结果
     */
    @Override
    public int updateStorageAgreement(StorageAgreement storageAgreement) {
        return storageAgreementMapper.updateStorageAgreement(storageAgreement);
    }

    @Transactional
    @Override
    public int updateStorageAgreementBatch(List<StorageAgreement> storageAgreementList) {
        return StreamUtil.of(storageAgreementList)
                .mapToInt(this::updateStorageAgreement)
                .sum();
    }

    /**
     * 批量删除仓储协议
     * 
     * @param storageAgreementIds 需要删除的仓储协议主键
     * @return 结果
     */
    @Override
    public int deleteStorageAgreementByStorageAgreementIds(Long[] storageAgreementIds) {
        return storageAgreementMapper.deleteStorageAgreementByStorageAgreementIds(storageAgreementIds);
    }

    /**
     * 删除仓储协议信息
     * 
     * @param storageAgreementId 仓储协议主键
     * @return 结果
     */
    @Override
    public int deleteStorageAgreementByStorageAgreementId(Long storageAgreementId) {
        return storageAgreementMapper.deleteStorageAgreementByStorageAgreementId(storageAgreementId);
    }
}
