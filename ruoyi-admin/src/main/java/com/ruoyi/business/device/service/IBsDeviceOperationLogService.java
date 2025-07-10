package com.ruoyi.business.device.service;

import java.util.List;
import com.ruoyi.business.device.domain.BsDeviceOperationLog;

/**
 * 设备启停操作日志Service接口
 * 
 * @author system
 * @date 2025-01-20
 */
public interface IBsDeviceOperationLogService 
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
     * 批量删除设备启停操作日志
     * 
     * @param ids 需要删除的设备启停操作日志主键集合
     * @return 结果
     */
    public int deleteBsDeviceOperationLogByIds(Long[] ids);

    /**
     * 删除设备启停操作日志信息
     * 
     * @param id 设备启停操作日志主键
     * @return 结果
     */
    public int deleteBsDeviceOperationLogById(Long id);

    /**
     * 根据设备ID查询操作日志列表
     * 
     * @param deviceId 设备ID
     * @return 设备启停操作日志集合
     */
    public List<BsDeviceOperationLog> selectBsDeviceOperationLogByDeviceId(Long deviceId);

    /**
     * 记录设备启停操作日志
     * 
     * @param deviceId 设备ID
     * @param operationType 操作类型 (START/STOP)
     * @param operationResult 操作结果 (SUCCESS/FAILURE)
     * @param operationMessage 操作消息
     */
    public void recordDeviceOperation(Long deviceId, String operationType, String operationResult, String operationMessage);
} 