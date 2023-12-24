package com.ruoyi.store.mapper;

import com.ruoyi.store.domain.StoreOutbound;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 出库Mapper接口
 * 
 * @author hongru
 * @date 2023-12-19
 */
public interface StoreOutboundMapper {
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
     * @param storeOutbound 出库
     * @return 出库集合
     */
     List<StoreOutbound> selectStoreOutboundList(StoreOutbound storeOutbound);

    /**
     * 查询出库列表
     *
     * @param  ids
     * @return 出库集合
     */
     List<StoreOutbound> selectStoreOutboundListByIds(Long[] ids);

    /**
     * 新增出库
     * 
     * @param storeOutbound 出库
     * @return 结果
     */
     int insertStoreOutbound(StoreOutbound storeOutbound);

    /**
     * 修改出库
     * 
     * @param storeOutbound 出库
     * @return 结果
     */
     int updateStoreOutbound(StoreOutbound storeOutbound);

    /**
     * 删除出库
     * 
     * @param id 出库主键
     * @return 结果
     */
     int deleteStoreOutboundById(Long id);

    /**
     * 批量删除出库
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deleteStoreOutboundByIds(Long[] ids);

    int countTotal(Date date);

    Long selectStoreOutboundByNum(@Param("num") String num);
}
