package com.ruoyi.transport.mapper;

import java.util.List;
import com.ruoyi.transport.domain.ShipPackage;

/**
 * 集装箱Mapper接口
 * 
 * @author hongru
 * @date 2023-12-13
 */
public interface ShipPackageMapper {
    /**
     * 查询集装箱
     * 
     * @param id 集装箱主键
     * @return 集装箱
     */
     ShipPackage selectShipPackageById(Long id);

    /**
     * 查询集装箱列表
     * 
     * @param shipPackage 集装箱
     * @return 集装箱集合
     */
     List<ShipPackage> selectShipPackageList(ShipPackage shipPackage);

    /**
     * 查询集装箱列表
     *
     * @param  ids
     * @return 集装箱集合
     */
     List<ShipPackage> selectShipPackageListByIds(Long[] ids);

    /**
     * 新增集装箱
     * 
     * @param shipPackage 集装箱
     * @return 结果
     */
     int insertShipPackage(ShipPackage shipPackage);

    /**
     * 修改集装箱
     * 
     * @param shipPackage 集装箱
     * @return 结果
     */
     int updateShipPackage(ShipPackage shipPackage);

    /**
     * 删除集装箱
     * 
     * @param id 集装箱主键
     * @return 结果
     */
     int deleteShipPackageById(Long id);

    /**
     * 批量删除集装箱
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deleteShipPackageByIds(Long[] ids);
}
