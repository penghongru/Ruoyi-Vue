package com.ruoyi.business.service.impl;

import java.util.List;

import com.ruoyi.basic.service.IHwPlatformConfigService;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.mapper.StorageMapper;
import com.ruoyi.business.domain.Storage;
import com.ruoyi.business.service.IStorageService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 贮存Service业务层处理
 *
 * @author hongru
 * @date 2024-10-01
 */
@Service
public class StorageServiceImpl implements IStorageService {
    @Resource
    private StorageMapper storageMapper;
    @Resource
    private IHwPlatformConfigService platformConfigService;

    /**
     * 查询贮存
     *
     * @param id 贮存主键
     * @return 贮存
     */
    @Override
    public Storage selectStorageById(Long id) {
        return storageMapper.selectStorageById(id);
    }

    /**
     * 查询贮存列表
     *
     * @param storage 贮存
     * @return 贮存
     */
    @Override
    public List<Storage> selectStorageList(Storage storage) {
        return storageMapper.selectStorageList(storage);
    }

    /**
     * 新增贮存
     *
     * @param storage 贮存
     * @return 结果
     */
    @Transactional
    @Override
    public int insertStorage(Storage storage) {
        storage.setPlatformConfigId(platformConfigService.getCurrentPlatformId());
        return storageMapper.insertStorage(storage);
    }

    @Transactional
    @Override
    public int insertStorageBatch(List<Storage> storageList) {
        return StreamUtil.of(storageList)
                .mapToInt(this::insertStorage)
                .sum();
    }

    /**
     * 修改贮存
     *
     * @param storage 贮存
     * @return 结果
     */
    @Override
    public int updateStorage(Storage storage) {
        return storageMapper.updateStorage(storage);
    }

    @Transactional
    @Override
    public int updateStorageBatch(List<Storage> storageList) {
        return StreamUtil.of(storageList)
                .mapToInt(this::updateStorage)
                .sum();
    }

    /**
     * 批量删除贮存
     *
     * @param ids 需要删除的贮存主键
     * @return 结果
     */
    @Override
    public int deleteStorageByIds(Long[] ids) {
        return storageMapper.deleteStorageByIds(ids);
    }

    /**
     * 删除贮存信息
     *
     * @param id 贮存主键
     * @return 结果
     */
    @Override
    public int deleteStorageById(Long id) {
        return storageMapper.deleteStorageById(id);
    }
}
