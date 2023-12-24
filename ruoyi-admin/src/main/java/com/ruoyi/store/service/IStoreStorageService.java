package com.ruoyi.store.service;

import com.ruoyi.store.domain.StoreStorage;
import com.ruoyi.store.domain.StoreStorageWrapper;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 入库Service接口
 * 
 * @author hongru
 * @date 2023-12-19
 */
public interface IStoreStorageService {
    StoreStorageWrapper wrapper(StoreStorage storeStorage);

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
     * @param  ids
     * @return 入库集合
     */
    List<StoreStorage> selectStoreStorageListByIds(Long[] ids);

    /**
     * 查询入库列表
     * 
     * @param storeStorage 入库
     * @return 入库集合
     */
     List<StoreStorage> selectStoreStorageList(StoreStorage storeStorage);

    /**
     * 新增入库
     * 
     * @param storeStorage 入库
     * @return 结果
     */
     StoreStorage insertStoreStorage(StoreStorage storeStorage);

    /**
     * 修改入库
     * 
     * @param storeStorage 入库
     * @return 结果
     */
     StoreStorage updateStoreStorage(StoreStorage storeStorage);

    /**
     * 批量删除入库
     * 
     * @param ids 需要删除的入库主键集合
     * @return 结果
     */
     int deleteStoreStorageByIds(Long[] ids);

    /**
     * 删除入库信息
     * 
     * @param id 入库主键
     * @return 结果
     */
     int deleteStoreStorageById(Long id);

    int countTotal(Date date);

    int importStorage(List<Map<String, String>> importInfo);

    Long selectStoreStorageByNum(String num);
}
