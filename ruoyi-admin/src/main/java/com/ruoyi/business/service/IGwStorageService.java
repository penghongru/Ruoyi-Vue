package com.ruoyi.business.service;

import java.util.List;

import com.ruoyi.business.domain.GwStorage;

/**
 * 出入库Service接口
 *
 * @author hongru
 * @date 2024-07-17
 */
public interface IGwStorageService {
    /**
     * 查询出入库
     *
     * @param storageId 出入库主键
     * @return 出入库
     */
    GwStorage selectGwStorageByStorageId(Long storageId);

    /**
     * 查询出入库列表
     *
     * @param gwStorage 出入库
     * @return 出入库集合
     */
    List<GwStorage> selectGwStorageList(GwStorage gwStorage);

    /**
     * 新增出入库
     *
     * @param gwStorage 出入库
     * @return 结果
     */
    int insertGwStorage(GwStorage gwStorage);

    /**
     * 批量新增出入库
     *
     * @param gwStorageList 出入库集合
     * @return 结果
     */
    int insertGwStorageBatch(List<GwStorage> gwStorageList);

    /**
     * 修改出入库
     *
     * @param gwStorage 出入库
     * @return 结果
     */
    int updateGwStorage(GwStorage gwStorage);

    /**
     * 批量修改出入库
     *
     * @param gwStorageList 出入库集合
     * @return 结果
     */
    int updateGwStorageBatch(List<GwStorage> gwStorageList);

    /**
     * 批量删除出入库
     *
     * @param storageIds 需要删除的出入库主键集合
     * @return 结果
     */
    int deleteGwStorageByStorageIds(Long[] storageIds);

    /**
     * 删除出入库信息
     *
     * @param storageId 出入库主键
     * @return 结果
     */
    int deleteGwStorageByStorageId(Long storageId);
}
