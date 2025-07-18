package com.ruoyi.common.utils;

import com.ruoyi.common.constant.CacheConstants;
import com.ruoyi.common.core.redis.RedisCache;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;

/**
 * 部门缓存工具类
 * 提供基于部门的缓存功能，同一部门下的用户共享缓存数据
 * 
 * @author ruoyi
 */
@Component
public class DeptCacheUtils {

    @Autowired
    private RedisCache redisCache;

    /**
     * 缓存过期时间（秒）
     */
    private static final int CACHE_EXPIRE_SECONDS = 3 * 60;

    /**
     * 获取缓存数据，如果不存在则执行supplier并缓存结果
     *
     * @param deptId 部门ID
     * @param methodName 方法名
     * @param params 参数（用于生成缓存键）
     * @param supplier 数据提供者
     * @param <T> 返回数据类型
     * @return 缓存的数据或新计算的数据
     */
    public <T> T getOrSet(Long deptId, String methodName, Object params, Supplier<T> supplier) {
        String cacheKey = generateCacheKey(deptId, methodName, params);
        
        // 尝试从缓存获取数据
        T cachedData = redisCache.getCacheObject(cacheKey);
        if (cachedData != null) {
            return cachedData;
        }
        
        // 缓存不存在，执行supplier获取数据
        T data = supplier.get();
        if (data != null) {
            // 将数据存入缓存，设置8秒过期时间
            redisCache.setCacheObject(cacheKey, data, CACHE_EXPIRE_SECONDS, TimeUnit.SECONDS);
        }
        
        return data;
    }

    /**
     * 获取缓存数据，如果不存在则执行supplier并缓存结果（无参数版本）
     *
     * @param deptId 部门ID
     * @param methodName 方法名
     * @param supplier 数据提供者
     * @param <T> 返回数据类型
     * @return 缓存的数据或新计算的数据
     */
    public <T> T getOrSet(Long deptId, String methodName, Supplier<T> supplier) {
        return getOrSet(deptId, methodName, "", supplier);
    }

    /**
     * 清除指定部门的指定方法缓存
     *
     * @param deptId 部门ID
     * @param methodName 方法名
     * @param params 参数
     */
    public void evict(Long deptId, String methodName, Object params) {
        String cacheKey = generateCacheKey(deptId, methodName, params);
        redisCache.deleteObject(cacheKey);
    }

    /**
     * 清除指定部门的指定方法缓存（无参数版本）
     *
     * @param deptId 部门ID
     * @param methodName 方法名
     */
    public void evict(Long deptId, String methodName) {
        evict(deptId, methodName, "");
    }

    /**
     * 清除指定部门的所有缓存
     *
     * @param deptId 部门ID
     */
    public void evictDept(Long deptId) {
        String pattern = CacheConstants.INDEX_CACHE_KEY + deptId + ":*";
        redisCache.deleteObject(redisCache.keys(pattern));
    }

    /**
     * 生成缓存键
     *
     * @param deptId 部门ID
     * @param methodName 方法名
     * @param params 参数
     * @return 缓存键
     */
    private String generateCacheKey(Long deptId, String methodName, Object params) {
        String paramHash = generateParamHash(params);
        return CacheConstants.INDEX_CACHE_KEY + deptId + ":" + methodName + ":" + paramHash;
    }

    /**
     * 生成参数哈希值
     *
     * @param params 参数对象
     * @return 哈希值
     */
    private String generateParamHash(Object params) {
        if (params == null) {
            return "null";
        }
        
        try {
            String paramStr = params.toString();
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] digest = md.digest(paramStr.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            // 如果MD5不可用，使用hashCode作为备选方案
            return String.valueOf(params.hashCode());
        }
    }
}
