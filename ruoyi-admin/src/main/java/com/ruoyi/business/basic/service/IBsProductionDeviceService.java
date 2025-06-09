package com.ruoyi.business.basic.service;

import java.util.List;
import com.ruoyi.business.basic.domain.BsProductionDevice;

/**
 * 生产设备Service接口
 * 
 * @author hongru
 * @date 2025-06-09
 */
public interface IBsProductionDeviceService {
    /**
     * 查询生产设备
     * 
     * @param id 生产设备主键
     * @return 生产设备
     */
    BsProductionDevice selectBsProductionDeviceById(Long id);

    /**
     * 查询生产设备列表
     * 
     * @param bsProductionDevice 生产设备
     * @return 生产设备集合
     */
    List<BsProductionDevice> selectBsProductionDeviceList(BsProductionDevice bsProductionDevice);

    /**
     * 新增生产设备
     * 
     * @param bsProductionDevice 生产设备
     * @return 结果
     */
    int insertBsProductionDevice(BsProductionDevice bsProductionDevice);

    /**
     * 批量新增生产设备
     *
     * @param bsProductionDeviceList 生产设备集合
     * @return 结果
     */
    int insertBsProductionDeviceBatch(List<BsProductionDevice> bsProductionDeviceList);

    /**
     * 修改生产设备
     * 
     * @param bsProductionDevice 生产设备
     * @return 结果
     */
    int updateBsProductionDevice(BsProductionDevice bsProductionDevice);

    /**
     * 批量修改生产设备
     * 
     * @param bsProductionDeviceList 生产设备集合
     * @return 结果
     */
    int updateBsProductionDeviceBatch(List<BsProductionDevice> bsProductionDeviceList);

    /**
     * 批量删除生产设备
     * 
     * @param ids 需要删除的生产设备主键集合
     * @return 结果
     */
    int deleteBsProductionDeviceByIds(Long[] ids);

    /**
     * 删除生产设备信息
     * 
     * @param id 生产设备主键
     * @return 结果
     */
    int deleteBsProductionDeviceById(Long id);
}
