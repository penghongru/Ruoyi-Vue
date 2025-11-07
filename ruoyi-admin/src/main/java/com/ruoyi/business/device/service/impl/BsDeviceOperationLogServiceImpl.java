package com.ruoyi.business.device.service.impl;

import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.business.device.mapper.BsDeviceOperationLogMapper;
import com.ruoyi.business.device.mapper.BsDeviceMapper;
import com.ruoyi.business.device.domain.BsDeviceOperationLog;
import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.service.IBsDeviceOperationLogService;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.ServletUtils;
import com.ruoyi.common.utils.ip.IpUtils;
import com.ruoyi.utils.BelongUtil;

import javax.annotation.Resource;

/**
 * 设备启停操作日志Service业务层处理
 * 
 * @author system
 * @date 2025-01-20
 */
@Service
public class BsDeviceOperationLogServiceImpl implements IBsDeviceOperationLogService 
{
    @Autowired
    private BsDeviceOperationLogMapper bsDeviceOperationLogMapper;
    
    @Autowired
    private BsDeviceMapper bsDeviceMapper;
    
    @Resource
    private BelongUtil belongUtil;

    /**
     * 查询设备启停操作日志
     * 
     * @param id 设备启停操作日志主键
     * @return 设备启停操作日志
     */
    @Override
    public BsDeviceOperationLog selectBsDeviceOperationLogById(Long id)
    {
        return bsDeviceOperationLogMapper.selectBsDeviceOperationLogById(id);
    }

    /**
     * 查询设备启停操作日志列表
     * 
     * @param bsDeviceOperationLog 设备启停操作日志
     * @return 设备启停操作日志
     */
    @Override
    public List<BsDeviceOperationLog> selectBsDeviceOperationLogList(BsDeviceOperationLog bsDeviceOperationLog)
    {
        return bsDeviceOperationLogMapper.selectBsDeviceOperationLogList(bsDeviceOperationLog);
    }

    /**
     * 新增设备启停操作日志
     * 
     * @param bsDeviceOperationLog 设备启停操作日志
     * @return 结果
     */
    @Override
    public int insertBsDeviceOperationLog(BsDeviceOperationLog bsDeviceOperationLog)
    {
        bsDeviceOperationLog.setCreateTime(DateUtils.getNowDate());
        return bsDeviceOperationLogMapper.insertBsDeviceOperationLog(bsDeviceOperationLog);
    }

    /**
     * 修改设备启停操作日志
     * 
     * @param bsDeviceOperationLog 设备启停操作日志
     * @return 结果
     */
    @Override
    public int updateBsDeviceOperationLog(BsDeviceOperationLog bsDeviceOperationLog)
    {
        bsDeviceOperationLog.setUpdateTime(DateUtils.getNowDate());
        return bsDeviceOperationLogMapper.updateBsDeviceOperationLog(bsDeviceOperationLog);
    }

    /**
     * 批量删除设备启停操作日志
     * 
     * @param ids 需要删除的设备启停操作日志主键
     * @return 结果
     */
    @Override
    public int deleteBsDeviceOperationLogByIds(Long[] ids)
    {
        return bsDeviceOperationLogMapper.deleteBsDeviceOperationLogByIds(ids);
    }

    /**
     * 删除设备启停操作日志信息
     * 
     * @param id 设备启停操作日志主键
     * @return 结果
     */
    @Override
    public int deleteBsDeviceOperationLogById(Long id)
    {
        return bsDeviceOperationLogMapper.deleteBsDeviceOperationLogById(id);
    }

    /**
     * 根据设备ID查询操作日志列表
     * 
     * @param deviceId 设备ID
     * @return 设备启停操作日志集合
     */
    @Override
    public List<BsDeviceOperationLog> selectBsDeviceOperationLogByDeviceId(Long deviceId)
    {
        return bsDeviceOperationLogMapper.selectBsDeviceOperationLogByDeviceId(deviceId);
    }

    /**
     * 记录设备启停操作日志
     * 
     * @param deviceId 设备ID
     * @param operationType 操作类型 (START/STOP)
     * @param operationResult 操作结果 (SUCCESS/FAILURE)
     * @param operationMessage 操作消息
     */
    @Override
    public void recordDeviceOperation(Long deviceId, String operationType, String operationResult, String operationMessage)
    {
        try {
            // 查询设备信息
            BsDevice device = bsDeviceMapper.selectBsDeviceById(deviceId);
            if (device == null) {
                return;
            }

            // 创建操作日志对象
            BsDeviceOperationLog operationLog = new BsDeviceOperationLog();
            operationLog.setDeviceId(deviceId);
            operationLog.setDeviceCode(device.getCode());
            operationLog.setDeviceName(device.getName());
            operationLog.setOperationType(operationType);
            operationLog.setOperationResult(operationResult);
            operationLog.setOperationMessage(operationMessage);
            operationLog.setOperationTime(new Date());
            operationLog.setOperationIp(IpUtils.getIpAddr());
            operationLog.setDelFlag("0");

            // 获取当前用户信息
            try {
                LoginUser loginUser = SecurityUtils.getLoginUser();
                if (loginUser != null) {
                    SysUser user = loginUser.getUser();
                    operationLog.setOperatorId(user.getUserId());
                    operationLog.setOperatorName(user.getNickName());
                    operationLog.setCreateBy(user.getNickName());
                    operationLog.setUpdateBy(user.getNickName());
                }
            } catch (Exception e) {
                // 如果获取用户信息失败，记录为系统操作
                operationLog.setOperatorName("系统");
                operationLog.setCreateBy("系统");
                operationLog.setUpdateBy("系统");
            }

            // 设置客户和代理商信息
            operationLog.setCustomerId(device.getCustomerId());
            operationLog.setCustomerName(device.getCustomerName());
            operationLog.setAgentId(device.getAgentId());
            operationLog.setAgentName(device.getAgentName());

            // 设置创建和更新时间
            Date now = DateUtils.getNowDate();
            operationLog.setCreateTime(now);
            operationLog.setUpdateTime(now);

            // 保存日志
            bsDeviceOperationLogMapper.insertBsDeviceOperationLog(operationLog);
        } catch (Exception e) {
            // 记录日志失败不应该影响主要业务流程
            e.printStackTrace();
        }
    }
} 