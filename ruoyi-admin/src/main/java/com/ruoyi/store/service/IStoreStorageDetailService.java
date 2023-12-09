package com.ruoyi.store.service;

import java.util.List;
import com.ruoyi.store.domain.StoreStorageDetail;
import com.ruoyi.store.domain.StoreStorageDetailWrapper;

/**
 * 入库详情Service接口
 * 
 * @author hongru
 * @date 2023-12-08
 */
public interface IStoreStorageDetailService {
    StoreStorageDetailWrapper wrapper(StoreStorageDetail storeStorageDetail);

    /**
     * 查询入库详情
     * 
     * @param id 入库详情主键
     * @return 入库详情
     */
     StoreStorageDetail selectStoreStorageDetailById(Long id);

    /**
     * 查询入库详情列表
     * 
     * @param storeStorageDetail 入库详情
     * @return 入库详情集合
     */
     List<StoreStorageDetail> selectStoreStorageDetailList(StoreStorageDetail storeStorageDetail);

    /**
     * 新增入库详情
     * 
     * @param storeStorageDetail 入库详情
     * @return 结果
     */
     StoreStorageDetail insertStoreStorageDetail(StoreStorageDetail storeStorageDetail);

    /**
     * 修改入库详情
     * 
     * @param storeStorageDetail 入库详情
     * @return 结果
     */
     StoreStorageDetail updateStoreStorageDetail(StoreStorageDetail storeStorageDetail);

    /**
     * 批量删除入库详情
     * 
     * @param ids 需要删除的入库详情主键集合
     * @return 结果
     */
     int deleteStoreStorageDetailByIds(Long[] ids);

    /**
     * 删除入库详情信息
     * 
     * @param id 入库详情主键
     * @return 结果
     */
     int deleteStoreStorageDetailById(Long id);
}
