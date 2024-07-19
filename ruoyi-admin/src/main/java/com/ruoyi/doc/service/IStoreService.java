package com.ruoyi.doc.service;

import com.ruoyi.doc.domain.Store;

import java.util.List;

/**
 * 店铺Service接口
 *
 * @author hongru
 * @date 2024-07-10
 */
public interface IStoreService {
    /**
     * 查询店铺
     *
     * @param id 店铺主键
     * @return 店铺
     */
    Store selectStoreById(Long id);

    /**
     * 查询店铺列表
     *
     * @param store 店铺
     * @return 店铺集合
     */
    List<Store> selectStoreList(Store store);

    /**
     * 新增店铺
     *
     * @param store 店铺
     * @return 结果
     */
    int insertStore(Store store);

    /**
     * 批量新增店铺
     *
     * @param storeList 店铺集合
     * @return 结果
     */
    int insertStoreBatch(List<Store> storeList);

    /**
     * 修改店铺
     *
     * @param store 店铺
     * @return 结果
     */
    int updateStore(Store store);

    /**
     * 批量修改店铺
     *
     * @param storeList 店铺集合
     * @return 结果
     */
    int updateStoreBatch(List<Store> storeList);

    /**
     * 批量删除店铺
     *
     * @param ids 需要删除的店铺主键集合
     * @return 结果
     */
    int deleteStoreByIds(Long[] ids);

    /**
     * 删除店铺信息
     *
     * @param id 店铺主键
     * @return 结果
     */
    int deleteStoreById(Long id);
}
