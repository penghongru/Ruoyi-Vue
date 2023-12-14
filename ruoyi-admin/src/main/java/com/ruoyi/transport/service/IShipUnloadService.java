package com.ruoyi.transport.service;

import java.util.List;
import com.ruoyi.transport.domain.ShipUnload;
import com.ruoyi.transport.domain.ShipUnloadWrapper;

/**
 * 卸船Service接口
 * 
 * @author hongru
 * @date 2023-12-13
 */
public interface IShipUnloadService {
    ShipUnloadWrapper wrapper(ShipUnload ship);

    /**
     * 查询卸船
     * 
     * @param id 卸船主键
     * @return 卸船
     */
     ShipUnload selectShipUnloadById(Long id);

    /**
     * 查询卸船列表
     *
     * @param  ids
     * @return 卸船集合
     */
    List<ShipUnload> selectShipUnloadListByIds(Long[] ids);

    /**
     * 查询卸船列表
     * 
     * @param shipUnload 卸船
     * @return 卸船集合
     */
     List<ShipUnload> selectShipUnloadList(ShipUnload shipUnload);

    /**
     * 新增卸船
     * 
     * @param shipUnload 卸船
     * @return 结果
     */
     ShipUnload insertShipUnload(ShipUnload shipUnload);

    /**
     * 修改卸船
     * 
     * @param shipUnload 卸船
     * @return 结果
     */
     ShipUnload updateShipUnload(ShipUnload shipUnload);

    /**
     * 批量删除卸船
     * 
     * @param ids 需要删除的卸船主键集合
     * @return 结果
     */
     int deleteShipUnloadByIds(Long[] ids);

    /**
     * 删除卸船信息
     * 
     * @param id 卸船主键
     * @return 结果
     */
     int deleteShipUnloadById(Long id);
}
