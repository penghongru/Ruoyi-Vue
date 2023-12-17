package com.ruoyi.finance.mapper;

import java.util.List;
import com.ruoyi.finance.domain.StoreStorageFee;

/**
 * 入库费用Mapper接口
 * 
 * @author hongru
 * @date 2023-12-18
 */
public interface StoreStorageFeeMapper {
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
     * @param storeStorageFee 入库费用
     * @return 入库费用集合
     */
     List<StoreStorageFee> selectStoreStorageFeeList(StoreStorageFee storeStorageFee);

    /**
     * 查询入库费用列表
     *
     * @param  ids
     * @return 入库费用集合
     */
     List<StoreStorageFee> selectStoreStorageFeeListByIds(Long[] ids);

    /**
     * 新增入库费用
     * 
     * @param storeStorageFee 入库费用
     * @return 结果
     */
     int insertStoreStorageFee(StoreStorageFee storeStorageFee);

    /**
     * 修改入库费用
     * 
     * @param storeStorageFee 入库费用
     * @return 结果
     */
     int updateStoreStorageFee(StoreStorageFee storeStorageFee);

    /**
     * 删除入库费用
     * 
     * @param id 入库费用主键
     * @return 结果
     */
     int deleteStoreStorageFeeById(Long id);

    /**
     * 批量删除入库费用
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deleteStoreStorageFeeByIds(Long[] ids);
}
