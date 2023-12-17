package com.ruoyi.finance.service;

import java.util.List;
import com.ruoyi.finance.domain.StoreStorageFee;
import com.ruoyi.finance.domain.StoreStorageFeeWrapper;

/**
 * 入库费用Service接口
 * 
 * @author hongru
 * @date 2023-12-18
 */
public interface IStoreStorageFeeService {
    StoreStorageFeeWrapper wrapper(StoreStorageFee receiveAccountDetail);

    /**
     * 查询入库费用
     * 
     * @param id 入库费用主键
     * @return 入库费用
     */
     StoreStorageFee selectStoreStorageFeeById(Long id);

    /**
     * 查询入库费用列表
     *
     * @param  ids
     * @return 入库费用集合
     */
    List<StoreStorageFee> selectStoreStorageFeeListByIds(Long[] ids);

    /**
     * 查询入库费用列表
     * 
     * @param storeStorageFee 入库费用
     * @return 入库费用集合
     */
     List<StoreStorageFee> selectStoreStorageFeeList(StoreStorageFee storeStorageFee);

    /**
     * 新增入库费用
     * 
     * @param storeStorageFee 入库费用
     * @return 结果
     */
     StoreStorageFee insertStoreStorageFee(StoreStorageFee storeStorageFee);

    /**
     * 修改入库费用
     * 
     * @param storeStorageFee 入库费用
     * @return 结果
     */
     StoreStorageFee updateStoreStorageFee(StoreStorageFee storeStorageFee);

    /**
     * 批量删除入库费用
     * 
     * @param ids 需要删除的入库费用主键集合
     * @return 结果
     */
     int deleteStoreStorageFeeByIds(Long[] ids);

    /**
     * 删除入库费用信息
     * 
     * @param id 入库费用主键
     * @return 结果
     */
     int deleteStoreStorageFeeById(Long id);
}
