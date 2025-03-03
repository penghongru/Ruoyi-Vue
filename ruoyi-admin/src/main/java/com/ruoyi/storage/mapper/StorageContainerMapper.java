package com.ruoyi.storage.mapper;

import java.util.List;
import com.ruoyi.storage.domain.StorageContainer;

/**
 * 入库集装箱Mapper接口
 * 
 * @author hongru
 * @date 2025-03-04
 */
public interface StorageContainerMapper {
    /**
     * 查询入库集装箱
     * 
     * @param id 入库集装箱主键
     * @return 入库集装箱
     */
    StorageContainer selectStorageContainerById(Long id);

    /**
     * 查询入库集装箱列表
     * 
     * @param storageContainer 入库集装箱
     * @return 入库集装箱集合
     */
    List<StorageContainer> selectStorageContainerList(StorageContainer storageContainer);

    /**
     * 新增入库集装箱
     * 
     * @param storageContainer 入库集装箱
     * @return 结果
     */
    int insertStorageContainer(StorageContainer storageContainer);

    /**
     * 修改入库集装箱
     * 
     * @param storageContainer 入库集装箱
     * @return 结果
     */
    int updateStorageContainer(StorageContainer storageContainer);

    /**
     * 删除入库集装箱
     * 
     * @param id 入库集装箱主键
     * @return 结果
     */
    int deleteStorageContainerById(Long id);

    /**
     * 批量删除入库集装箱
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteStorageContainerByIds(Long[] ids);
}
