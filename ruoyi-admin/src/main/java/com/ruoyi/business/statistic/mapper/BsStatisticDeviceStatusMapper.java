package com.ruoyi.business.statistic.mapper;

import java.util.List;
import com.ruoyi.business.statistic.domain.BsStatisticDeviceStatus;

/**
 * 设备状态统计报表Mapper接口
 * 
 * @author hongru
 * @date 2025-02-19
 */
public interface BsStatisticDeviceStatusMapper {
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
     * 修改设备状态统计报表
     * 
     * @param bsStatisticDeviceStatus 设备状态统计报表
     * @return 结果
     */
    int updateBsStatisticDeviceStatus(BsStatisticDeviceStatus bsStatisticDeviceStatus);

    /**
     * 删除设备状态统计报表
     * 
     * @param id 设备状态统计报表主键
     * @return 结果
     */
    int deleteBsStatisticDeviceStatusById(Long id);

    /**
     * 批量删除设备状态统计报表
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsStatisticDeviceStatusByIds(Long[] ids);
}
