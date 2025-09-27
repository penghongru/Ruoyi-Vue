package com.ruoyi.business.iot.service;

import com.ruoyi.business.device.domain.wrapper.PropertyHistory;
import com.ruoyi.business.iot.domain.BsDeviceData;
import com.ruoyi.business.iot.domain.PropertyHistoryResponse;

import java.util.Date;
import java.util.List;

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

    /**
     * 获取指定时间范围内的设备属性历史数据，根据时间范围自动聚合
     *
     * @param deviceId 设备ID
     * @param propertyId 属性ID
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param interval 聚合时间间隔，例如"1h"（小时）, "1d"（天）, "1n"（月）
     * @return 聚合后的设备属性历史数据
     */
    List<BsDeviceData> getPropertyHistoryWithTimeRange(Long deviceId, Long propertyId, Date startTime, Date endTime, String interval);

    /**
     * 获取指定日期的设备属性历史数据（按20分钟间隔采样）
     *
     * @param deviceId 设备ID
     * @param propertyId 属性ID
     * @param date 查询日期
     * @return 包含数据和统计信息的响应
     */
    PropertyHistoryResponse getPropertyHistoryByDate(Long deviceId, Long propertyId, Date date);

    /**
     * 获取指定日期前7天的设备属性历史数据（按天采样）
     *
     * @param deviceId 设备ID
     * @param propertyId 属性ID
     * @param endDate 结束日期（包含该日期）
     * @return 包含数据和统计信息的响应
     */
    PropertyHistoryResponse getPropertyHistoryByWeek(Long deviceId, Long propertyId, Date endDate);

    List<PropertyHistory> getTotalPropertyHistory(Long deviceId);

    int deleteDataBefore(Date date);
}
