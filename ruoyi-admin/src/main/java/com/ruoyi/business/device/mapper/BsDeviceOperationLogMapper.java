package com.ruoyi.business.device.mapper;

import java.util.List;
import com.ruoyi.business.device.domain.BsDeviceOperationLog;

/**
 * 设备启停操作日志Mapper接口
 * 
 * @author system
 * @date 2025-01-20
 */
public interface BsDeviceOperationLogMapper 
{
    /**
     * 查询设备启停操作日志
     * 
     * @param id 设备启停操作日志主键
     * @return 设备启停操作日志
     */
    public BsDeviceOperationLog selectBsDeviceOperationLogById(Long id);

    /**
     * 查询设备启停操作日志列表
     * 
     * @param bsDeviceOperationLog 设备启停操作日志
     * @return 设备启停操作日志集合
     */
    public List<BsDeviceOperationLog> selectBsDeviceOperationLogList(BsDeviceOperationLog bsDeviceOperationLog);

    /**
     * 新增设备启停操作日志
     * 
     * @param bsDeviceOperationLog 设备启停操作日志
     * @return 结果
     */
    public int insertBsDeviceOperationLog(BsDeviceOperationLog bsDeviceOperationLog);

    /**
     * 修改设备启停操作日志
     * 
     * @param bsDeviceOperationLog 设备启停操作日志
     * @return 结果
     */
    public int updateBsDeviceOperationLog(BsDeviceOperationLog bsDeviceOperationLog);

    /**
     * 删除设备启停操作日志
     * 
     * @param id 设备启停操作日志主键
     * @return 结果
     */
    public int deleteBsDeviceOperationLogById(Long id);

    /**
     * 批量删除设备启停操作日志
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBsDeviceOperationLogByIds(Long[] ids);

    /**
     * 根据设备ID查询操作日志列表
     * 
     * @param deviceId 设备ID
     * @return 设备启停操作日志集合
     */
    public List<BsDeviceOperationLog> selectBsDeviceOperationLogByDeviceId(Long deviceId);
} 