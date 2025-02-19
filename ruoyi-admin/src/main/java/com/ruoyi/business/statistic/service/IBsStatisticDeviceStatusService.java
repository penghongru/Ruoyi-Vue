package com.ruoyi.business.statistic.service;

import java.util.List;
import com.ruoyi.business.statistic.domain.BsStatisticDeviceStatus;

/**
 * 设备状态统计报表Service接口
 * 
 * @author hongru
 * @date 2025-02-19
 */
public interface IBsStatisticDeviceStatusService {
    /**
     * 查询设备状态统计报表
     * 
     * @param id 设备状态统计报表主键
     * @return 设备状态统计报表
     */
    BsStatisticDeviceStatus selectBsStatisticDeviceStatusById(Long id);

    /**
     * 查询设备状态统计报表列表
     * 
     * @param bsStatisticDeviceStatus 设备状态统计报表
     * @return 设备状态统计报表集合
     */
    List<BsStatisticDeviceStatus> selectBsStatisticDeviceStatusList(BsStatisticDeviceStatus bsStatisticDeviceStatus);

    /**
     * 新增设备状态统计报表
     * 
     * @param bsStatisticDeviceStatus 设备状态统计报表
     * @return 结果
     */
    int insertBsStatisticDeviceStatus(BsStatisticDeviceStatus bsStatisticDeviceStatus);

    /**
     * 批量新增设备状态统计报表
     *
     * @param bsStatisticDeviceStatusList 设备状态统计报表集合
     * @return 结果
     */
    int insertBsStatisticDeviceStatusBatch(List<BsStatisticDeviceStatus> bsStatisticDeviceStatusList);

    /**
     * 修改设备状态统计报表
     * 
     * @param bsStatisticDeviceStatus 设备状态统计报表
     * @return 结果
     */
    int updateBsStatisticDeviceStatus(BsStatisticDeviceStatus bsStatisticDeviceStatus);

    /**
     * 批量修改设备状态统计报表
     * 
     * @param bsStatisticDeviceStatusList 设备状态统计报表集合
     * @return 结果
     */
    int updateBsStatisticDeviceStatusBatch(List<BsStatisticDeviceStatus> bsStatisticDeviceStatusList);

    /**
     * 批量删除设备状态统计报表
     * 
     * @param ids 需要删除的设备状态统计报表主键集合
     * @return 结果
     */
    int deleteBsStatisticDeviceStatusByIds(Long[] ids);

    /**
     * 删除设备状态统计报表信息
     * 
     * @param id 设备状态统计报表主键
     * @return 结果
     */
    int deleteBsStatisticDeviceStatusById(Long id);
}
