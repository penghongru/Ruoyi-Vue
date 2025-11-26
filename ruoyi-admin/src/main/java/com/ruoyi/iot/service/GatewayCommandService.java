package com.ruoyi.iot.service;

import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.iot.handler.NettyServerHandler;
import com.ruoyi.iot.lock.GatewayLockManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * 网关命令服务
 * 统一的命令发送入口，自动获取网关锁
 * 
 * <p>使用场景：</p>
 * <ul>
 *   <li>手动发送命令（sendCommand）- 自动获取锁</li>
 *   <li>采集过程中发送命令（sendCommandWithoutLock）- 调用方已持有锁</li>
 * </ul>
 * 
 * @author system
 * @date 2024-01-20
 */
@Service
public class GatewayCommandService {
    
    private static final Logger log = LoggerFactory.getLogger("iot-collector");
    
    @Resource
    private GatewayLockManager lockManager;
    
    /**
     * 发送命令（自动获取锁）
     * 适用于手动发送命令的场景
     * 
     * @param gateway 网关
     * @param command 命令
     * @return 响应结果
     * @throws ServiceException 如果获取锁超时或发送失败
     */
    public String sendCommand(BsGateway gateway, String command) {
        if (gateway == null) {
            throw new ServiceException("网关不能为空");
        }
        
        String gatewayId = gateway.getId();
        
        // 检查是否已经持有锁（避免重复获取）
        if (lockManager.isHeldByCurrentThread(gatewayId)) {
            log.debug("当前线程已持有网关锁，直接发送命令: gatewayId={}", gatewayId);
            return doSendCommand(gateway, command);
        }
        
        // 获取锁并发送命令
        if (!lockManager.tryLockForCommand(gatewayId)) {
            throw new ServiceException("网关繁忙，请稍后重试");
        }
        
        try {
            return doSendCommand(gateway, command);
        } finally {
            lockManager.unlock(gatewayId);
        }
    }
    
    /**
     * 发送命令（不获取锁）
     * 适用于调用方已持有锁的场景（如采集过程中）
     * 
     * @param gateway 网关
     * @param command 命令
     * @return 响应结果
     */
    public String sendCommandWithoutLock(BsGateway gateway, String command) {
        if (gateway == null) {
            log.warn("网关为空，无法发送命令");
            return "";
        }
        return doSendCommand(gateway, command);
    }
    
    /**
     * 执行实际的命令发送
     * 
     * @param gateway 网关
     * @param command 命令
     * @return 响应结果
     */
    private String doSendCommand(BsGateway gateway, String command) {
        try {
            return NettyServerHandler.sendCommandAndWait(gateway, command);
        } catch (ServiceException e) {
            // ServiceException 直接抛出
            throw e;
        } catch (Exception e) {
            log.error("发送命令异常: gateway={}, command={}, error={}", 
                gateway.getCode(), command, e.getMessage());
            throw new ServiceException("命令发送失败: " + e.getMessage());
        }
    }
}

