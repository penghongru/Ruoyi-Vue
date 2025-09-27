package com.ruoyi.business.device.service;

import java.util.List;
import com.ruoyi.business.device.domain.BsDeviceAlert;

/**
 * 设备报警记录Service接口
 * 
 * @author hongru
 * @date 2025-04-11
 */
public interface IBsDeviceAlertService {
    /**
     * 查询设备报警记录
     * 
     * @param id 设备报警记录主键
     * @return 设备报警记录
     */
    BsDeviceAlert selectBsDeviceAlertById(Long id);

    /**
     * 查询设备报警记录列表
     *
     * @param bsDeviceAlert 设备报警记录
     * @return 设备报警记录集合
     */
    List<BsDeviceAlert> selectBsDeviceAlertList(BsDeviceAlert bsDeviceAlert);

    /**
     * 查询设备报警记录列表（带设备权限筛选）
     *
     * @param bsDeviceAlert 设备报警记录
     * @param deviceIds 用户有权限访问的设备ID列表，null表示管理员权限
     * @return 设备报警记录集合
     */
    List<BsDeviceAlert> selectBsDeviceAlertList(BsDeviceAlert bsDeviceAlert, List<Long> deviceIds);

    /**
     * 新增设备报警记录
     * 
     * @param bsDeviceAlert 设备报警记录
     * @return 结果
     */
    int insertBsDeviceAlert(BsDeviceAlert bsDeviceAlert);

    /**
     * 批量新增设备报警记录
     *
     * @param bsDeviceAlertList 设备报警记录集合
     * @return 结果
     */
    int insertBsDeviceAlertBatch(List<BsDeviceAlert> bsDeviceAlertList);

    /**
     * 修改设备报警记录
     * 
     * @param bsDeviceAlert 设备报警记录
     * @return 结果
     */
    int updateBsDeviceAlert(BsDeviceAlert bsDeviceAlert);

    /**
     * 批量修改设备报警记录
     * 
     * @param bsDeviceAlertList 设备报警记录集合
     * @return 结果
     */
    int updateBsDeviceAlertBatch(List<BsDeviceAlert> bsDeviceAlertList);

    /**
     * 批量删除设备报警记录
     * 
     * @param ids 需要删除的设备报警记录主键集合
     * @return 结果
     */
    int deleteBsDeviceAlertByIds(Long[] ids);

    /**
     * 删除设备报警记录信息
     * 
     * @param id 设备报警记录主键
     * @return 结果
     */
    int deleteBsDeviceAlertById(Long id);

    List<BsDeviceAlert> getCurrentAlertList();

    /**
     * 获取当前告警列表（带设备权限筛选）
     *
     * @param deviceIds 用户有权限访问的设备ID列表，null表示管理员权限
     * @return 当前告警列表
     */
    List<BsDeviceAlert> getCurrentAlertList(List<Long> deviceIds);

    /**
     * 获取设备报警趋势数据
     * 
     * @param deviceIds 设备ID列表
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 报警趋势数据
     */
    List<java.util.Map<String, Object>> getAlarmTrend(List<Long> deviceIds, String startTime, String endTime);
    Double getAlarmCount(List<Long> deviceIds, String startTime, String endTime);
}
