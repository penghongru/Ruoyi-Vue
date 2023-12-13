package com.ruoyi.transport.service;

import java.util.List;
import com.ruoyi.transport.domain.ShipPackageInspection;
import com.ruoyi.transport.domain.ShipPackageInspectionWrapper;

/**
 * 装箱质检Service接口
 * 
 * @author hongru
 * @date 2023-12-13
 */
public interface IShipPackageInspectionService {
    ShipPackageInspectionWrapper wrapper(ShipPackageInspection shipPackageInspection);

    /**
     * 查询装箱质检
     * 
     * @param id 装箱质检主键
     * @return 装箱质检
     */
     ShipPackageInspection selectShipPackageInspectionById(Long id);

    /**
     * 查询装箱质检列表
     *
     * @param  ids
     * @return 装箱质检集合
     */
    List<ShipPackageInspection> selectShipPackageInspectionListByIds(Long[] ids);

    /**
     * 查询装箱质检列表
     * 
     * @param shipPackageInspection 装箱质检
     * @return 装箱质检集合
     */
     List<ShipPackageInspection> selectShipPackageInspectionList(ShipPackageInspection shipPackageInspection);

    /**
     * 新增装箱质检
     * 
     * @param shipPackageInspection 装箱质检
     * @return 结果
     */
     ShipPackageInspection insertShipPackageInspection(ShipPackageInspection shipPackageInspection);

    /**
     * 修改装箱质检
     * 
     * @param shipPackageInspection 装箱质检
     * @return 结果
     */
     ShipPackageInspection updateShipPackageInspection(ShipPackageInspection shipPackageInspection);

    /**
     * 批量删除装箱质检
     * 
     * @param ids 需要删除的装箱质检主键集合
     * @return 结果
     */
     int deleteShipPackageInspectionByIds(Long[] ids);

    /**
     * 删除装箱质检信息
     * 
     * @param id 装箱质检主键
     * @return 结果
     */
     int deleteShipPackageInspectionById(Long id);
}
