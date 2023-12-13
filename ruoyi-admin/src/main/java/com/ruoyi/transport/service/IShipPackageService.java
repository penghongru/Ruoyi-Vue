package com.ruoyi.transport.service;

import java.util.List;
import com.ruoyi.transport.domain.ShipPackage;
import com.ruoyi.transport.domain.ShipPackageWrapper;

/**
 * 集装箱Service接口
 * 
 * @author hongru
 * @date 2023-12-13
 */
public interface IShipPackageService {
    ShipPackageWrapper wrapper(ShipPackage shipPackage);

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
     * @param  ids
     * @return 集装箱集合
     */
    List<ShipPackage> selectShipPackageListByIds(Long[] ids);

    /**
     * 查询集装箱列表
     * 
     * @param shipPackage 集装箱
     * @return 集装箱集合
     */
     List<ShipPackage> selectShipPackageList(ShipPackage shipPackage);

    /**
     * 新增集装箱
     * 
     * @param shipPackage 集装箱
     * @return 结果
     */
     ShipPackage insertShipPackage(ShipPackage shipPackage);

    /**
     * 修改集装箱
     * 
     * @param shipPackage 集装箱
     * @return 结果
     */
     ShipPackage updateShipPackage(ShipPackage shipPackage);

    /**
     * 批量删除集装箱
     * 
     * @param ids 需要删除的集装箱主键集合
     * @return 结果
     */
     int deleteShipPackageByIds(Long[] ids);

    /**
     * 删除集装箱信息
     * 
     * @param id 集装箱主键
     * @return 结果
     */
     int deleteShipPackageById(Long id);
}
