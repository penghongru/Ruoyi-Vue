package com.ruoyi.iot.lock;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Supplier;

/**
 * 网关锁管理器
 * 统一管理所有网关级别的锁，确保同一网关下的操作串行执行
 * 
 * <p>设计原则：</p>
 * <ul>
 *   <li>同一网关下的所有操作（采集、命令发送）必须串行执行</li>
 *   <li>不同网关之间可以并行操作</li>
 *   <li>使用公平锁，避免线程饥饿</li>
 * </ul>
 * 
 * @author system
 * @date 2024-01-20
 */
@Component
public class GatewayLockManager {
    
    private static final Logger log = LoggerFactory.getLogger("iot-collector");
    
    /**
     * 网关锁映射表
     * Key: 网关ID, Value: 该网关的锁
     */
    private static final ConcurrentHashMap<String, ReentrantLock> GATEWAY_LOCKS = new ConcurrentHashMap<>();
    
    /**
     * 采集任务超时时间（秒）
     * 采集任务可能包含多个设备、多条命令，需要较长的超时时间
     */
    public static final int COLLECTION_TIMEOUT_SECONDS = 60;
    
    /**
     * 手动命令超时时间（秒）
     * 手动命令通常是单条命令，超时时间较短
     */
    public static final int COMMAND_TIMEOUT_SECONDS = 10;
    
    /**
     * 获取或创建网关锁
     * 
     * @param gatewayId 网关ID
     * @return 网关锁
     */
    private ReentrantLock getOrCreateLock(String gatewayId) {
        return GATEWAY_LOCKS.computeIfAbsent(gatewayId, k -> new ReentrantLock(true));
    }
    
    /**
     * 尝试获取网关锁（用于采集任务）
     * 
     * @param gatewayId 网关ID
     * @return 是否成功获取锁
     */
    public boolean tryLockForCollection(String gatewayId) {
        return tryLock(gatewayId, COLLECTION_TIMEOUT_SECONDS);
    }
    
    /**
     * 尝试获取网关锁（用于手动命令）
     * 
     * @param gatewayId 网关ID
     * @return 是否成功获取锁
     */
    public boolean tryLockForCommand(String gatewayId) {
        return tryLock(gatewayId, COMMAND_TIMEOUT_SECONDS);
    }
    
    /**
     * 尝试获取网关锁
     * 
     * @param gatewayId 网关ID
     * @param timeoutSeconds 超时时间（秒）
     * @return 是否成功获取锁
     */
    public boolean tryLock(String gatewayId, int timeoutSeconds) {
        ReentrantLock lock = getOrCreateLock(gatewayId);
        try {
            boolean acquired = lock.tryLock(timeoutSeconds, TimeUnit.SECONDS);
            if (acquired) {
                log.debug("获取网关锁成功: gatewayId={}, timeout={}s", gatewayId, timeoutSeconds);
            } else {
                log.warn("获取网关锁超时: gatewayId={}, timeout={}s", gatewayId, timeoutSeconds);
            }
            return acquired;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("获取网关锁被中断: gatewayId={}", gatewayId);
            return false;
        }
    }
    
    /**
     * 释放网关锁
     * 
     * @param gatewayId 网关ID
     */
    public void unlock(String gatewayId) {
        ReentrantLock lock = GATEWAY_LOCKS.get(gatewayId);
        if (lock != null && lock.isHeldByCurrentThread()) {
            lock.unlock();
            log.debug("释放网关锁: gatewayId={}", gatewayId);
        }
    }
    
    /**
     * 检查当前线程是否持有网关锁
     * 
     * @param gatewayId 网关ID
     * @return 是否持有锁
     */
    public boolean isHeldByCurrentThread(String gatewayId) {
        ReentrantLock lock = GATEWAY_LOCKS.get(gatewayId);
        return lock != null && lock.isHeldByCurrentThread();
    }
    
    /**
     * 在锁保护下执行采集操作
     * 
     * @param gatewayId 网关ID
     * @param action 要执行的操作
     * @param <T> 返回值类型
     * @return 操作结果，如果获取锁失败返回 null
     */
    public <T> T executeForCollection(String gatewayId, Supplier<T> action) {
        return executeWithLock(gatewayId, COLLECTION_TIMEOUT_SECONDS, action);
    }
    
    /**
     * 在锁保护下执行命令操作
     * 
     * @param gatewayId 网关ID
     * @param action 要执行的操作
     * @param <T> 返回值类型
     * @return 操作结果，如果获取锁失败返回 null
     */
    public <T> T executeForCommand(String gatewayId, Supplier<T> action) {
        return executeWithLock(gatewayId, COMMAND_TIMEOUT_SECONDS, action);
    }
    
    /**
     * 在锁保护下执行操作
     * 
     * @param gatewayId 网关ID
     * @param timeoutSeconds 超时时间（秒）
     * @param action 要执行的操作
     * @param <T> 返回值类型
     * @return 操作结果，如果获取锁失败返回 null
     */
    public <T> T executeWithLock(String gatewayId, int timeoutSeconds, Supplier<T> action) {
        if (!tryLock(gatewayId, timeoutSeconds)) {
            return null;
        }
        try {
            return action.get();
        } finally {
            unlock(gatewayId);
        }
    }
    
    /**
     * 在锁保护下执行操作（无返回值）
     * 
     * @param gatewayId 网关ID
     * @param timeoutSeconds 超时时间（秒）
     * @param action 要执行的操作
     * @return 是否成功执行（获取锁成功则为 true）
     */
    public boolean executeWithLock(String gatewayId, int timeoutSeconds, Runnable action) {
        if (!tryLock(gatewayId, timeoutSeconds)) {
            return false;
        }
        try {
            action.run();
            return true;
        } finally {
            unlock(gatewayId);
        }
    }
    
    /**
     * 获取当前锁的数量（用于监控）
     * 
     * @return 锁的数量
     */
    public int getLockCount() {
        return GATEWAY_LOCKS.size();
    }
    
    /**
     * 清理不再使用的锁（可选，用于内存优化）
     * 注意：只清理没有被持有的锁
     */
    public void cleanupUnusedLocks() {
        GATEWAY_LOCKS.entrySet().removeIf(entry -> {
            ReentrantLock lock = entry.getValue();
            // 只移除没有被持有且没有等待线程的锁
            return !lock.isLocked() && !lock.hasQueuedThreads();
        });
    }
}

