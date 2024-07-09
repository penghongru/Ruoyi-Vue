package com.ruoyi.doc.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;

import java.util.ArrayList;

import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.doc.domain.StoreProduct;
import com.ruoyi.doc.mapper.StoreMapper;
import com.ruoyi.doc.domain.Store;
import com.ruoyi.doc.service.IStoreService;

import javax.annotation.Resource;

import org.springframework.transaction.annotation.Transactional;

/**
 * 店铺Service业务层处理
 *
 * @author hongru
 * @date 2024-07-10
 */
@Service
public class StoreServiceImpl implements IStoreService {
    @Resource
    private StoreMapper storeMapper;

    /**
     * 查询店铺
     *
     * @param id 店铺主键
     * @return 店铺
     */
    @Override
    public Store selectStoreById(Long id) {
        return storeMapper.selectStoreById(id);
    }

    /**
     * 查询店铺列表
     *
     * @param store 店铺
     * @return 店铺
     */
    @Override
    public List<Store> selectStoreList(Store store) {
        return storeMapper.selectStoreList(store);
    }

    /**
     * 新增店铺
     *
     * @param store 店铺
     * @return 结果
     */
    @Transactional
    @Override
    public int insertStore(Store store) {
        int rows = storeMapper.insertStore(store);
        insertStoreProduct(store);
        return rows;
    }

    @Transactional
    @Override
    public int insertStoreBatch(List<Store> storeList) {
        return StreamUtil.of(storeList)
                .mapToInt(this::insertStore)
                .sum();
    }

    /**
     * 修改店铺
     *
     * @param store 店铺
     * @return 结果
     */
    @Transactional
    @Override
    public int updateStore(Store store) {
        storeMapper.deleteStoreProductByStoreId(store.getId());
        insertStoreProduct(store);
        return storeMapper.updateStore(store);
    }

    @Transactional
    @Override
    public int updateStoreBatch(List<Store> storeList) {
        return StreamUtil.of(storeList)
                .mapToInt(this::updateStore)
                .sum();
    }

    /**
     * 批量删除店铺
     *
     * @param ids 需要删除的店铺主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteStoreByIds(Long[] ids) {
        storeMapper.deleteStoreProductByStoreIds(ids);
        return storeMapper.deleteStoreByIds(ids);
    }

    /**
     * 删除店铺信息
     *
     * @param id 店铺主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteStoreById(Long id) {
        storeMapper.deleteStoreProductByStoreId(id);
        return storeMapper.deleteStoreById(id);
    }

    /**
     * 新增店铺商品信息
     *
     * @param store 店铺对象
     */
    public void insertStoreProduct(Store store) {
        List<StoreProduct> storeProductList = store.getStoreProductList();
        Long id = store.getId();
        if (StringUtils.isNotNull(storeProductList)) {
            List<StoreProduct> list = new ArrayList<StoreProduct>();
            for (StoreProduct storeProduct : storeProductList) {
                storeProduct.setStoreId(id);
                list.add(storeProduct);
            }
            if (!list.isEmpty()) {
                storeMapper.batchStoreProduct(list);
            }
        }
    }
}
