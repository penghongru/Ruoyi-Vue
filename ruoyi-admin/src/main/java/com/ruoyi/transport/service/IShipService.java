package com.ruoyi.transport.service;

import java.util.List;
import com.ruoyi.transport.domain.Ship;
import com.ruoyi.transport.domain.ShipWrapper;

/**
 * 商船Service接口
 * 
 * @author hongru
 * @date 2023-12-13
 */
public interface IShipService {
    ShipWrapper wrapper(Ship ship);

    /**
     * 查询商船
     * 
     * @param id 商船主键
     * @return 商船
     */
     Ship selectShipById(Long id);

    /**
     * 查询商船列表
     *
     * @param  ids
     * @return 商船集合
     */
    List<Ship> selectShipListByIds(Long[] ids);

    /**
     * 查询商船列表
     * 
     * @param ship 商船
     * @return 商船集合
     */
     List<Ship> selectShipList(Ship ship);

    /**
     * 新增商船
     * 
     * @param ship 商船
     * @return 结果
     */
     Ship insertShip(Ship ship);

    /**
     * 修改商船
     * 
     * @param ship 商船
     * @return 结果
     */
     Ship updateShip(Ship ship);

    /**
     * 批量删除商船
     * 
     * @param ids 需要删除的商船主键集合
     * @return 结果
     */
     int deleteShipByIds(Long[] ids);

    /**
     * 删除商船信息
     * 
     * @param id 商船主键
     * @return 结果
     */
     int deleteShipById(Long id);
}
