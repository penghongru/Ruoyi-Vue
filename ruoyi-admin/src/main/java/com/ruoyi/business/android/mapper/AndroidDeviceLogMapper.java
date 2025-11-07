package com.ruoyi.business.android.mapper;

import com.ruoyi.business.android.domain.AndroidDeviceLog;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * Android设备日志Mapper接口
 * 
 * @author ruoyi
 * @date 2025-01-07
 */
public interface AndroidDeviceLogMapper 
{
    /**
     * 查询Android设备日志
     * 
     * @param id Android设备日志主键
     * @return Android设备日志
     */
    public AndroidDeviceLog selectAndroidDeviceLogById(Long id);

    /**
     * 查询Android设备日志列表
     * 
     * @param androidDeviceLog Android设备日志
     * @return Android设备日志集合
     */
    public List<AndroidDeviceLog> selectAndroidDeviceLogList(AndroidDeviceLog androidDeviceLog);

    /**
     * 新增Android设备日志
     * 
     * @param androidDeviceLog Android设备日志
     * @return 结果
     */
    public int insertAndroidDeviceLog(AndroidDeviceLog androidDeviceLog);

    /**
     * 批量新增Android设备日志
     * 
     * @param logs Android设备日志列表
     * @return 结果
     */
    public int batchInsertAndroidDeviceLog(@Param("logs") List<AndroidDeviceLog> logs);

    /**
     * 修改Android设备日志
     * 
     * @param androidDeviceLog Android设备日志
     * @return 结果
     */
    public int updateAndroidDeviceLog(AndroidDeviceLog androidDeviceLog);

    /**
     * 删除Android设备日志
     * 
     * @param id Android设备日志主键
     * @return 结果
     */
    public int deleteAndroidDeviceLogById(Long id);

    /**
     * 批量删除Android设备日志
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAndroidDeviceLogByIds(Long[] ids);
}

