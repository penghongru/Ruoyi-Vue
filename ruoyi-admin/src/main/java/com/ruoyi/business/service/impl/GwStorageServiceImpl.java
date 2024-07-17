package com.ruoyi.business.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.mapper.GwStorageMapper;
import com.ruoyi.business.domain.GwStorage;
import com.ruoyi.business.service.IGwStorageService;

import javax.annotation.Resource;

import org.springframework.transaction.annotation.Transactional;

/**
 * 出入库Service业务层处理
 *
 * @author hongru
 * @date 2024-07-17
 */
@Service
public class GwStorageServiceImpl implements IGwStorageService {
    @Resource
    private GwStorageMapper gwStorageMapper;

    /**
     * 查询出入库
     *
     * @param storageId 出入库主键
     * @return 出入库
     */
    @Override
    public GwStorage selectGwStorageByStorageId(Long storageId) {
        return gwStorageMapper.selectGwStorageByStorageId(storageId);
    }

    /**
     * 查询出入库列表
     *
     * @param gwStorage 出入库
     * @return 出入库
     */
    @Override
    public List<GwStorage> selectGwStorageList(GwStorage gwStorage) {
        return gwStorageMapper.selectGwStorageList(gwStorage);
    }

    /**
     * 新增出入库
     *
     * @param gwStorage 出入库
     * @return 结果
     */
    @Override
    public int insertGwStorage(GwStorage gwStorage) {
        return gwStorageMapper.insertGwStorage(gwStorage);
    }

    @Transactional
    @Override
    public int insertGwStorageBatch(List<GwStorage> gwStorageList) {
        return StreamUtil.of(gwStorageList)
                .mapToInt(this::insertGwStorage)
                .sum();
    }

    /**
     * 修改出入库
     *
     * @param gwStorage 出入库
     * @return 结果
     */
    @Override
    public int updateGwStorage(GwStorage gwStorage) {
        return gwStorageMapper.updateGwStorage(gwStorage);
    }

    @Transactional
    @Override
    public int updateGwStorageBatch(List<GwStorage> gwStorageList) {
        return StreamUtil.of(gwStorageList)
                .mapToInt(this::updateGwStorage)
                .sum();
    }

    /**
     * 批量删除出入库
     *
     * @param storageIds 需要删除的出入库主键
     * @return 结果
     */
    @Override
    public int deleteGwStorageByStorageIds(Long[] storageIds) {
        return gwStorageMapper.deleteGwStorageByStorageIds(storageIds);
    }

    /**
     * 删除出入库信息
     *
     * @param storageId 出入库主键
     * @return 结果
     */
    @Override
    public int deleteGwStorageByStorageId(Long storageId) {
        return gwStorageMapper.deleteGwStorageByStorageId(storageId);
    }
}
