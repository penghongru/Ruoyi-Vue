package com.ruoyi.store.mapper;

import java.util.List;
import com.ruoyi.store.domain.StoreOutboundDetail;

/**
 * 出库详情Mapper接口
 * 
 * @author hongru
 * @date 2023-12-08
 */
public interface StoreOutboundDetailMapper {
    /**
     * 查询出库详情
     * 
     * @param id 出库详情主键
     * @return 出库详情
     */
     StoreOutboundDetail selectStoreOutboundDetailById(Long id);

    /**
     * 查询出库详情列表
     * 
     * @param storeOutboundDetail 出库详情
     * @return 出库详情集合
     */
     List<StoreOutboundDetail> selectStoreOutboundDetailList(StoreOutboundDetail storeOutboundDetail);

    /**
     * 新增出库详情
     * 
     * @param storeOutboundDetail 出库详情
     * @return 结果
     */
     int insertStoreOutboundDetail(StoreOutboundDetail storeOutboundDetail);

    /**
     * 修改出库详情
     * 
     * @param storeOutboundDetail 出库详情
     * @return 结果
     */
     int updateStoreOutboundDetail(StoreOutboundDetail storeOutboundDetail);

    /**
     * 删除出库详情
     * 
     * @param id 出库详情主键
     * @return 结果
     */
     int deleteStoreOutboundDetailById(Long id);

    /**
     * 批量删除出库详情
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deleteStoreOutboundDetailByIds(Long[] ids);
}
