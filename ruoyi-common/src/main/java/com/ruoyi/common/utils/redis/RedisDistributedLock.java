package com.ruoyi.common.utils.redis;

import com.ruoyi.common.core.redis.RedisCache;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * Redis分布式锁工具类
 * 基于Redis的SET NX EX命令实现分布式锁
 * 
 * @author system
 * @date 2025-01-28
 */
@Component
public class RedisDistributedLock {
    
    private static final Logger log = LoggerFactory.getLogger(RedisDistributedLock.class);
    
    @Resource
    private RedisTemplate<String, Object> redisTemplate;
    
    @Resource
    private RedisCache redisCache;
    
    // Lua脚本：原子性释放锁
    private static final String UNLOCK_SCRIPT = 
        "if redis.call('get', KEYS[1]) == ARGV[1] then " +
        "    return redis.call('del', KEYS[1]) " +
        "else " +
        "    return 0 " +
        "end";
    
    private final DefaultRedisScript<Long> unlockScript;
    
    public RedisDistributedLock() {
        unlockScript = new DefaultRedisScript<>();
        unlockScript.setScriptText(UNLOCK_SCRIPT);
        unlockScript.setResultType(Long.class);
    }
    
    /**
     * 尝试获取分布式锁
     * 
     * @param lockKey 锁的key
     * @param expireTime 锁的过期时间（秒）
     * @return 锁的标识符，获取失败返回null
     */
    public String tryLock(String lockKey, int expireTime) {
        String lockValue = UUID.randomUUID().toString();
        
        try {
            // 使用SET NX EX命令原子性地设置锁
            Boolean success = redisTemplate.opsForValue().setIfAbsent(lockKey, lockValue, expireTime, TimeUnit.SECONDS);
            
            if (Boolean.TRUE.equals(success)) {
                log.debug("获取分布式锁成功: key={}, value={}, expireTime={}s", lockKey, lockValue, expireTime);
                return lockValue;
            } else {
                log.debug("获取分布式锁失败: key={}", lockKey);
                return null;
            }
        } catch (Exception e) {
            log.error("获取分布式锁异常: key={}", lockKey, e);
            return null;
        }
    }
    
    /**
     * 释放分布式锁
     * 
     * @param lockKey 锁的key
     * @param lockValue 锁的标识符
     * @return 是否释放成功
     */
    public boolean unlock(String lockKey, String lockValue) {
        if (lockValue == null) {
            return false;
        }
        
        try {
            // 使用Lua脚本原子性地检查并释放锁
            Long result = redisTemplate.execute(unlockScript, Collections.singletonList(lockKey), lockValue);
            boolean success = result != null && result > 0;
            
            if (success) {
                log.debug("释放分布式锁成功: key={}, value={}", lockKey, lockValue);
            } else {
                log.debug("释放分布式锁失败: key={}, value={}", lockKey, lockValue);
            }
            
            return success;
        } catch (Exception e) {
            log.error("释放分布式锁异常: key={}, value={}", lockKey, lockValue, e);
            return false;
        }
    }
    
    /**
     * 检查锁是否存在
     * 
     * @param lockKey 锁的key
     * @return 是否存在
     */
    public boolean isLocked(String lockKey) {
        try {
            return redisCache.hasKey(lockKey);
        } catch (Exception e) {
            log.error("检查分布式锁状态异常: key={}", lockKey, e);
            return false;
        }
    }
}
