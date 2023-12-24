package com.ruoyi.store.mapper;

import com.ruoyi.store.domain.StoreStorage;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 入库Mapper接口
 * 
 * @author hongru
 * @date 2023-12-19
 */
public interface StoreStorageMapper {
    /**
     * 查询入库
     * 
     * @param id 入库主键
     * @return 入库
     */
     StoreStorage selectStoreStorageById(Long id);

    /**
     * 查询入库列表
     * 
     * @param storeStorage 入库
     * @return 入库集合
     */
     List<StoreStorage> selectStoreStorageList(StoreStorage storeStorage);

    /**
     * 查询入库列表
     *
     * @param  ids
     * @return 入库集合
     */
     List<StoreStorage> selectStoreStorageListByIds(Long[] ids);

    /**
     * 新增入库
     * 
     * @param storeStorage 入库
     * @return 结果
     */
     int insertStoreStorage(StoreStorage storeStorage);

    /**
     * 修改入库
     * 
     * @param storeStorage 入库
     * @return 结果
     */
     int updateStoreStorage(StoreStorage storeStorage);

    /**
     * 删除入库
     * 
     * @param id 入库主键
     * @return 结果
     */
     int deleteStoreStorageById(Long id);

    /**
     * 批量删除入库
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deleteStoreStorageByIds(Long[] ids);

    int countTotal(Date date);

    Long selectStoreStorageByNum(@Param("num") String num);
}
