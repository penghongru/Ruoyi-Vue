package com.ruoyi.business.iot.mapper;

import java.util.List;
import com.ruoyi.business.iot.domain.BsDeviceData;

/**
 * 设备上报数据Mapper接口
 * 
 * @author hongru
 * @date 2025-03-12
 */
public interface BsDeviceDataMapper {
    /**
     * 查询设备上报数据
     * 
     * @param id 设备上报数据主键
     * @return 设备上报数据
     */
    BsDeviceData selectBsDeviceDataById(Long id);

    /**
     * 查询设备上报数据列表
     * 
     * @param bsDeviceData 设备上报数据
     * @return 设备上报数据集合
     */
    List<BsDeviceData> selectBsDeviceDataList(BsDeviceData bsDeviceData);

    /**
     * 新增设备上报数据
     * 
     * @param bsDeviceData 设备上报数据
     * @return 结果
     */
    int insertBsDeviceData(BsDeviceData bsDeviceData);

    /**
     * 修改设备上报数据
     * 
     * @param bsDeviceData 设备上报数据
     * @return 结果
     */
    int updateBsDeviceData(BsDeviceData bsDeviceData);

    /**
     * 删除设备上报数据
     * 
     * @param id 设备上报数据主键
     * @return 结果
     */
    int deleteBsDeviceDataById(Long id);

    /**
     * 批量删除设备上报数据
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsDeviceDataByIds(Long[] ids);
}
