package com.ruoyi.business.device.mapper;

import java.util.List;
import com.ruoyi.business.device.domain.BsHardware;
import com.ruoyi.business.device.domain.BsHardwareProperty;
import org.apache.ibatis.annotations.Param;

/**
 * 硬件管理Mapper接口
 * 
 * @author hongru
 * @date 2025-02-18
 */
public interface BsHardwareMapper {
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
     * 修改硬件管理
     * 
     * @param bsHardware 硬件管理
     * @return 结果
     */
    int updateBsHardware(BsHardware bsHardware);

    /**
     * 删除硬件管理
     * 
     * @param id 硬件管理主键
     * @return 结果
     */
    int deleteBsHardwareById(Long id);

    /**
     * 批量删除硬件管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsHardwareByIds(Long[] ids);

    /**
     * 批量删除硬件属性
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsHardwarePropertyByHardwareIds(Long[] ids);
    
    /**
     * 批量新增硬件属性
     * 
     * @param bsHardwarePropertyList 硬件属性列表
     * @return 结果
     */
    int batchBsHardwareProperty(List<BsHardwareProperty> bsHardwarePropertyList);
    

    /**
     * 通过硬件管理主键删除硬件属性信息
     * 
     * @param id 硬件管理ID
     * @return 结果
     */
    int deleteBsHardwarePropertyByHardwareId(Long id);

    BsHardware selectBsHardwareByCode(@Param("code") String code);

    BsHardwareProperty selectPropertyById(@Param("propertyId") Long propertyId);

    /**
     * 根据设备ID和产品属性ID查询硬件属性
     * 通过关联查询: bs_device -> bs_hardware -> bs_hardware_property <- bs_product_property
     *
     * @param deviceId 设备ID
     * @param productPropertyId 产品属性ID
     * @return 硬件属性
     */
    BsHardwareProperty selectPropertyByDeviceIdAndProductPropertyId(
            @Param("deviceId") Long deviceId,
            @Param("productPropertyId") Long productPropertyId);
}
