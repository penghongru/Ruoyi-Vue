package com.ruoyi.business.device.mapper;

import java.util.List;
import com.ruoyi.business.device.domain.BsDeviceAlert;
import org.apache.ibatis.annotations.Param;

/**
 * 设备报警记录Mapper接口
 * 
 * @author hongru
 * @date 2025-04-11
 */
public interface BsDeviceAlertMapper {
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
    List<BsDeviceAlert> selectBsDeviceAlertListWithDeviceFilter(@Param("bsDeviceAlert") BsDeviceAlert bsDeviceAlert,
                                                                @Param("deviceIds") List<Long> deviceIds);

    /**
     * 新增设备报警记录
     * 
     * @param bsDeviceAlert 设备报警记录
     * @return 结果
     */
    int insertBsDeviceAlert(BsDeviceAlert bsDeviceAlert);

    /**
     * 修改设备报警记录
     * 
     * @param bsDeviceAlert 设备报警记录
     * @return 结果
     */
    int updateBsDeviceAlert(BsDeviceAlert bsDeviceAlert);

    /**
     * 删除设备报警记录
     * 
     * @param id 设备报警记录主键
     * @return 结果
     */
    int deleteBsDeviceAlertById(Long id);

    /**
     * 批量删除设备报警记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsDeviceAlertByIds(Long[] ids);

    List<BsDeviceAlert> getCurrentAlertList(@Param("deviceIds") List<Long> deviceIds);

    /**
     * 获取当前告警列表（管理员权限，查看所有设备）
     *
     * @return 当前告警列表
     */
    List<BsDeviceAlert> getCurrentAlertListForAdmin();

    /**
     * 获取设备报警趋势数据
     * 
     * @param deviceIds 设备ID列表
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 报警趋势数据
     */
    List<java.util.Map<String, Object>> getAlarmTrend(@Param("deviceIds") List<Long> deviceIds, 
                                                      @Param("startTime") String startTime, 
                                                      @Param("endTime") String endTime);

    Integer getAlarmCount(@Param("deviceIds") List<Long> deviceIds,
                          @Param("startTime") String startTime,
                          @Param("endTime") String endTime);
}
