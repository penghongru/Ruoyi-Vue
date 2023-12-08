package com.ruoyi.store.mapper;

import java.util.List;
import com.ruoyi.store.domain.StoreStorageDetail;

/**
 * 入库详情Mapper接口
 * 
 * @author hongru
 * @date 2023-12-08
 */
public interface StoreStorageDetailMapper {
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
     int insertStoreStorageDetail(StoreStorageDetail storeStorageDetail);

    /**
     * 修改入库详情
     * 
     * @param storeStorageDetail 入库详情
     * @return 结果
     */
     int updateStoreStorageDetail(StoreStorageDetail storeStorageDetail);

    /**
     * 删除入库详情
     * 
     * @param id 入库详情主键
     * @return 结果
     */
     int deleteStoreStorageDetailById(Long id);

    /**
     * 批量删除入库详情
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deleteStoreStorageDetailByIds(Long[] ids);
}
