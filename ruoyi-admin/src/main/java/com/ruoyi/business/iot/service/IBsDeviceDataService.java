package com.ruoyi.business.iot.service;

import java.util.List;

import com.ruoyi.business.device.domain.BsHardwareProperty;
import com.ruoyi.business.device.domain.wrapper.PropertyHistory;
import com.ruoyi.business.iot.domain.BsDeviceData;

/**
 * 设备上报数据Service接口
 * 
 * @author hongru
 * @date 2025-03-12
 */
public interface IBsDeviceDataService {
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
     * 批量新增设备上报数据
     *
     * @param bsDeviceDataList 设备上报数据集合
     * @return 结果
     */
    int insertBsDeviceDataBatch(List<BsDeviceData> bsDeviceDataList);

    /**
     * 修改设备上报数据
     * 
     * @param bsDeviceData 设备上报数据
     * @return 结果
     */
    int updateBsDeviceData(BsDeviceData bsDeviceData);

    /**
     * 批量修改设备上报数据
     * 
     * @param bsDeviceDataList 设备上报数据集合
     * @return 结果
     */
    int updateBsDeviceDataBatch(List<BsDeviceData> bsDeviceDataList);

    /**
     * 批量删除设备上报数据
     * 
     * @param ids 需要删除的设备上报数据主键集合
     * @return 结果
     */
    int deleteBsDeviceDataByIds(Long[] ids);

    /**
     * 删除设备上报数据信息
     * 
     * @param id 设备上报数据主键
     * @return 结果
     */
    int deleteBsDeviceDataById(Long id);

    List<PropertyHistory> getRealTimeData(Long deviceId);

    List<BsDeviceData> getPropertyHistory(Long deviceId, Long propertyId);

    List<PropertyHistory> getTotalPropertyHistory(Long deviceId);
}
