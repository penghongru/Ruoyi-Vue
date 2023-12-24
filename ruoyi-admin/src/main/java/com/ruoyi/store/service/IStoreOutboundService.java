package com.ruoyi.store.service;

import com.ruoyi.store.domain.StoreOutbound;
import com.ruoyi.store.domain.StoreOutboundWrapper;
import com.ruoyi.store.domain.StoreStorageWrapper;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 出库Service接口
 * 
 * @author hongru
 * @date 2023-12-19
 */
public interface IStoreOutboundService {
    StoreOutboundWrapper wrapper(StoreOutbound storeStorage);

    /**
     * 查询出库
     * 
     * @param id 出库主键
     * @return 出库
     */
     StoreOutbound selectStoreOutboundById(Long id);

    /**
     * 查询出库列表
     *
     * @param  ids
     * @return 出库集合
     */
    List<StoreOutbound> selectStoreOutboundListByIds(Long[] ids);

    /**
     * 查询出库列表
     * 
     * @param storeOutbound 出库
     * @return 出库集合
     */
     List<StoreOutbound> selectStoreOutboundList(StoreOutbound storeOutbound);

    /**
     * 新增出库
     * 
     * @param storeOutbound 出库
     * @return 结果
     */
    StoreOutboundWrapper insertStoreOutbound(StoreOutboundWrapper storeOutbound);

    /**
     * 修改出库
     * 
     * @param storeOutbound 出库
     * @return 结果
     */
    StoreOutboundWrapper updateStoreOutbound(StoreOutboundWrapper storeOutbound);

    /**
     * 批量删除出库
     * 
     * @param ids 需要删除的出库主键集合
     * @return 结果
     */
     int deleteStoreOutboundByIds(Long[] ids);

    /**
     * 删除出库信息
     * 
     * @param id 出库主键
     * @return 结果
     */
     int deleteStoreOutboundById(Long id);


    List<StoreStorageWrapper> selectStorageOrder(StoreOutboundWrapper storeOutbound, String type);

    int countTotal(Date date);

    int importOutbound(List<Map<String, Object>> importInfo);

    Long selectStoreOutboundByNum(String num);
}
