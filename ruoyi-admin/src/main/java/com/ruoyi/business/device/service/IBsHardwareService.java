package com.ruoyi.business.device.service;

import java.util.List;
import com.ruoyi.business.device.domain.BsHardware;
import com.ruoyi.business.device.domain.BsHardwareProperty;

/**
 * 硬件管理Service接口
 * 
 * @author hongru
 * @date 2025-02-18
 */
public interface IBsHardwareService {
    boolean checkCodeExist(String code);

    /**
     * 查询硬件管理
     * 
     * @param id 硬件管理主键
     * @return 硬件管理
     */
    BsHardware selectBsHardwareById(Long id);

    /**
     * 查询硬件管理列表
     * 
     * @param bsHardware 硬件管理
     * @return 硬件管理集合
     */
    List<BsHardware> selectBsHardwareList(BsHardware bsHardware);

    /**
     * 新增硬件管理
     * 
     * @param bsHardware 硬件管理
     * @return 结果
     */
    int insertBsHardware(BsHardware bsHardware);

    /**
     * 批量新增硬件管理
     *
     * @param bsHardwareList 硬件管理集合
     * @return 结果
     */
    int insertBsHardwareBatch(List<BsHardware> bsHardwareList);

    /**
     * 修改硬件管理
     * 
     * @param bsHardware 硬件管理
     * @return 结果
     */
    int updateBsHardware(BsHardware bsHardware);

    /**
     * 批量修改硬件管理
     * 
     * @param bsHardwareList 硬件管理集合
     * @return 结果
     */
    int updateBsHardwareBatch(List<BsHardware> bsHardwareList);

    /**
     * 批量删除硬件管理
     * 
     * @param ids 需要删除的硬件管理主键集合
     * @return 结果
     */
    int deleteBsHardwareByIds(Long[] ids);

    /**
     * 删除硬件管理信息
     * 
     * @param id 硬件管理主键
     * @return 结果
     */
    int deleteBsHardwareById(Long id);

    BsHardwareProperty selectPropertyById(Long propertyId);

    /**
     * 根据设备ID和产品属性ID查询硬件属性
     *
     * @param deviceId 设备ID
     * @param productPropertyId 产品属性ID
     * @return 硬件属性
     */
    BsHardwareProperty selectPropertyByDeviceIdAndProductPropertyId(Long deviceId, Long productPropertyId);
}
