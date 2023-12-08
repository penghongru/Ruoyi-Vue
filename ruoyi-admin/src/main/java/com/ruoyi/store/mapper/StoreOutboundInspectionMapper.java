package com.ruoyi.store.mapper;

import java.util.List;
import com.ruoyi.store.domain.StoreOutboundInspection;

/**
 * 出库质检Mapper接口
 * 
 * @author hongru
 * @date 2023-12-08
 */
public interface StoreOutboundInspectionMapper {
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
     int insertStoreOutboundInspection(StoreOutboundInspection storeOutboundInspection);

    /**
     * 修改出库质检
     * 
     * @param storeOutboundInspection 出库质检
     * @return 结果
     */
     int updateStoreOutboundInspection(StoreOutboundInspection storeOutboundInspection);

    /**
     * 删除出库质检
     * 
     * @param id 出库质检主键
     * @return 结果
     */
     int deleteStoreOutboundInspectionById(Long id);

    /**
     * 批量删除出库质检
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deleteStoreOutboundInspectionByIds(Long[] ids);
}
