package com.ruoyi.store.service;

import java.util.List;
import com.ruoyi.store.domain.StoreOutboundInspection;
import com.ruoyi.store.domain.StoreOutboundInspectionWrapper;

/**
 * 出库质检Service接口
 * 
 * @author hongru
 * @date 2023-12-08
 */
public interface IStoreOutboundInspectionService {
    StoreOutboundInspectionWrapper wrapper(StoreOutboundInspection storeOutboundInspection);

    /**
     * 查询出库质检
     * 
     * @param id 出库质检主键
     * @return 出库质检
     */
     StoreOutboundInspection selectStoreOutboundInspectionById(Long id);

    /**
     * 查询出库质检列表
     * 
     * @param storeOutboundInspection 出库质检
     * @return 出库质检集合
     */
     List<StoreOutboundInspection> selectStoreOutboundInspectionList(StoreOutboundInspection storeOutboundInspection);

    /**
     * 新增出库质检
     * 
     * @param storeOutboundInspection 出库质检
     * @return 结果
     */
     StoreOutboundInspection insertStoreOutboundInspection(StoreOutboundInspection storeOutboundInspection);

    /**
     * 修改出库质检
     * 
     * @param storeOutboundInspection 出库质检
     * @return 结果
     */
     StoreOutboundInspection updateStoreOutboundInspection(StoreOutboundInspection storeOutboundInspection);

    /**
     * 批量删除出库质检
     * 
     * @param ids 需要删除的出库质检主键集合
     * @return 结果
     */
     int deleteStoreOutboundInspectionByIds(Long[] ids);

    /**
     * 删除出库质检信息
     * 
     * @param id 出库质检主键
     * @return 结果
     */
     int deleteStoreOutboundInspectionById(Long id);
}
