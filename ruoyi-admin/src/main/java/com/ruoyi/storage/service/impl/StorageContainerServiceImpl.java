package com.ruoyi.storage.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.storage.mapper.StorageContainerMapper;
import com.ruoyi.storage.domain.StorageContainer;
import com.ruoyi.storage.service.IStorageContainerService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 入库集装箱Service业务层处理
 *
 * @author hongru
 * @date 2025-03-04
 */
@Service
public class StorageContainerServiceImpl implements IStorageContainerService {
    @Resource
    private StorageContainerMapper storageContainerMapper;

    /**
     * 查询入库集装箱
     *
     * @param id 入库集装箱主键
     * @return 入库集装箱
     */
    @Override
    public StorageContainer selectStorageContainerById(Long id) {
        return storageContainerMapper.selectStorageContainerById(id);
    }

    /**
     * 查询入库集装箱列表
     *
     * @param storageContainer 入库集装箱
     * @return 入库集装箱
     */
    @Override
    public List<StorageContainer> selectStorageContainerList(StorageContainer storageContainer) {
        return storageContainerMapper.selectStorageContainerList(storageContainer);
    }

    /**
     * 新增入库集装箱
     *
     * @param storageContainer 入库集装箱
     * @return 结果
     */
    @Override
    public int insertStorageContainer(StorageContainer storageContainer) {
        return storageContainerMapper.insertStorageContainer(storageContainer);
    }

    @Transactional
    @Override
    public int insertStorageContainerBatch(List<StorageContainer> storageContainerList) {
        return StreamUtil.of(storageContainerList)
                .mapToInt(this::insertStorageContainer)
                .sum();
    }

    /**
     * 修改入库集装箱
     *
     * @param storageContainer 入库集装箱
     * @return 结果
     */
    @Override
    public int updateStorageContainer(StorageContainer storageContainer) {
        return storageContainerMapper.updateStorageContainer(storageContainer);
    }

    @Transactional
    @Override
    public int updateStorageContainerBatch(List<StorageContainer> storageContainerList) {
        return StreamUtil.of(storageContainerList)
                .mapToInt(this::updateStorageContainer)
                .sum();
    }

    /**
     * 批量删除入库集装箱
     *
     * @param ids 需要删除的入库集装箱主键
     * @return 结果
     */
    @Override
    public int deleteStorageContainerByIds(Long[] ids) {
        return storageContainerMapper.deleteStorageContainerByIds(ids);
    }

    /**
     * 删除入库集装箱信息
     *
     * @param id 入库集装箱主键
     * @return 结果
     */
    @Override
    public int deleteStorageContainerById(Long id) {
        return storageContainerMapper.deleteStorageContainerById(id);
    }
}
