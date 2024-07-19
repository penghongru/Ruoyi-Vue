package com.ruoyi.doc.mapper;

import com.ruoyi.business.domain.StoreSum;
import com.ruoyi.doc.domain.Store;
import com.ruoyi.doc.domain.StoreProduct;

import java.util.List;

/**
 * 店铺Mapper接口
 *
 * @author hongru
 * @date 2024-07-10
 */
public interface StoreMapper {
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
     * 修改店铺
     *
     * @param store 店铺
     * @return 结果
     */
    int updateStore(Store store);

    /**
     * 删除店铺
     *
     * @param id 店铺主键
     * @return 结果
     */
    int deleteStoreById(Long id);

    /**
     * 批量删除店铺
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteStoreByIds(Long[] ids);

    /**
     * 批量删除店铺商品
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteStoreProductByStoreIds(Long[] ids);

    /**
     * 批量新增店铺商品
     *
     * @param storeProductList 店铺商品列表
     * @return 结果
     */
    int batchStoreProduct(List<StoreProduct> storeProductList);


    /**
     * 通过店铺主键删除店铺商品信息
     *
     * @param id 店铺ID
     * @return 结果
     */
    int deleteStoreProductByStoreId(Long id);

    List<StoreSum> sumStoreOrder();

}
