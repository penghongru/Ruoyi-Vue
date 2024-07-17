package com.ruoyi.business.mapper;

import java.util.List;

import com.ruoyi.business.domain.GwStorage;

/**
 * 出入库Mapper接口
 *
 * @author hongru
 * @date 2024-07-17
 */
public interface GwStorageMapper {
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
     * 修改出入库
     *
     * @param gwStorage 出入库
     * @return 结果
     */
    int updateGwStorage(GwStorage gwStorage);

    /**
     * 删除出入库
     *
     * @param storageId 出入库主键
     * @return 结果
     */
    int deleteGwStorageByStorageId(Long storageId);

    /**
     * 批量删除出入库
     *
     * @param storageIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteGwStorageByStorageIds(Long[] storageIds);
}
