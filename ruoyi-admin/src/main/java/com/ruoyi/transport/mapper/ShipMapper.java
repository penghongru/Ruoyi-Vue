package com.ruoyi.transport.mapper;

import java.util.List;
import com.ruoyi.transport.domain.Ship;

/**
 * 商船Mapper接口
 * 
 * @author hongru
 * @date 2023-12-13
 */
public interface ShipMapper {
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
     * @param ship 商船
     * @return 商船集合
     */
     List<Ship> selectShipList(Ship ship);

    /**
     * 查询商船列表
     *
     * @param  ids
     * @return 商船集合
     */
     List<Ship> selectShipListByIds(Long[] ids);

    /**
     * 新增商船
     * 
     * @param ship 商船
     * @return 结果
     */
     int insertShip(Ship ship);

    /**
     * 修改商船
     * 
     * @param ship 商船
     * @return 结果
     */
     int updateShip(Ship ship);

    /**
     * 删除商船
     * 
     * @param id 商船主键
     * @return 结果
     */
     int deleteShipById(Long id);

    /**
     * 批量删除商船
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deleteShipByIds(Long[] ids);
}
