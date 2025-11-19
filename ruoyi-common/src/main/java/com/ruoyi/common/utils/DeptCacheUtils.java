package com.ruoyi.common.utils;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.TypeReference;
import com.ruoyi.common.constant.CacheConstants;
import com.ruoyi.common.core.redis.RedisCache;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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

    private static final Logger log = LoggerFactory.getLogger(DeptCacheUtils.class);

    @Autowired
    private RedisCache redisCache;

    /**
     * 缓存过期时间（秒）
     */
    private static final int CACHE_EXPIRE_SECONDS = 3 * 60;

    /**
     * 设备列表缓存过期时间（秒）- 10分钟
     */
    private static final int DEVICE_LIST_CACHE_EXPIRE_SECONDS = 10 * 60;

    /**
     * 单个数据类型缓存过期时间（秒）- 5分钟
     */
    private static final int DATA_TYPE_CACHE_EXPIRE_SECONDS = 5 * 60;

    /**
     * 时间范围基础数据缓存过期时间（秒）- 8分钟
     */
    private static final int TIME_RANGE_CACHE_EXPIRE_SECONDS = 8 * 60;

    /**
     * 数据钻取专用缓存过期时间（秒）- 1分钟
     */
    private static final int DATA_ANALYSIS_CACHE_EXPIRE_SECONDS = 60;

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

        try {
            // 尝试从缓存获取数据（JSON字符串）
            String cachedJson = redisCache.getCacheObject(cacheKey);
            if (StringUtils.isNotEmpty(cachedJson)) {
                // 反序列化JSON字符串为对象
                T cachedData = JSON.parseObject(cachedJson, new TypeReference<T>() {});
                log.debug("从缓存获取数据成功: {}", cacheKey);
                return cachedData;
            }
        } catch (Exception e) {
            log.warn("从缓存反序列化数据失败: {}, 错误: {}", cacheKey, e.getMessage());
            // 反序列化失败，继续执行supplier
        }

        // 缓存不存在或反序列化失败，执行supplier获取数据
        T data = supplier.get();
        if (data != null) {
            try {
                // 将数据序列化为JSON字符串后存入缓存（不包含@type字段）
                String jsonData = JSON.toJSONString(data);
                redisCache.setCacheObject(cacheKey, jsonData, CACHE_EXPIRE_SECONDS, TimeUnit.SECONDS);
                log.debug("数据已缓存: {}", cacheKey);
            } catch (Exception e) {
                log.warn("序列化数据到缓存失败: {}, 错误: {}", cacheKey, e.getMessage());
                // 序列化失败不影响返回数据
            }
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
     * 获取设备列表缓存数据，如果不存在则执行supplier并缓存结果
     *
     * @param deptId 部门ID
     * @param methodName 方法名
     * @param params 参数（用于生成缓存键）
     * @param supplier 数据提供者
     * @param <T> 返回数据类型
     * @return 缓存的数据或新计算的数据
     */
    public <T> T getOrSetDeviceList(Long deptId, String methodName, Object params, Supplier<T> supplier) {
        String cacheKey = generateCacheKey(deptId, methodName, params);

        try {
            // 尝试从缓存获取数据（JSON字符串）
            String cachedJson = redisCache.getCacheObject(cacheKey);
            if (StringUtils.isNotEmpty(cachedJson)) {
                // 反序列化JSON字符串为对象
                T cachedData = JSON.parseObject(cachedJson, new TypeReference<T>() {});
                log.debug("从设备列表缓存获取数据成功: {}", cacheKey);
                return cachedData;
            }
        } catch (Exception e) {
            log.warn("从设备列表缓存反序列化数据失败: {}, 错误: {}", cacheKey, e.getMessage());
            // 反序列化失败，继续执行supplier
        }

        // 缓存不存在或反序列化失败，执行supplier获取数据
        T data = supplier.get();
        if (data != null) {
            try {
                // 将数据序列化为JSON字符串后存入缓存（不包含@type字段）
                String jsonData = JSON.toJSONString(data);
                redisCache.setCacheObject(cacheKey, jsonData, DEVICE_LIST_CACHE_EXPIRE_SECONDS, TimeUnit.SECONDS);
                log.debug("设备列表数据已缓存: {}", cacheKey);
            } catch (Exception e) {
                log.warn("序列化设备列表数据到缓存失败: {}, 错误: {}", cacheKey, e.getMessage());
                // 序列化失败不影响返回数据
            }
        }

        return data;
    }

    /**
     * 获取单个数据类型缓存数据，如果不存在则执行supplier并缓存结果
     *
     * @param deptId 部门ID
     * @param dataType 数据类型（如：用水量、用电量等）
     * @param timeStart 开始时间
     * @param timeEnd 结束时间
     * @param groupOption 分组选项
     * @param supplier 数据提供者
     * @param <T> 返回数据类型
     * @return 缓存的数据或新计算的数据
     */
    public <T> T getOrSetDataType(Long deptId, String dataType, Object timeStart, Object timeEnd, String groupOption, Supplier<T> supplier) {
        String cacheKey = generateDataTypeCacheKey(deptId, dataType, timeStart, timeEnd, groupOption);

        try {
            // 尝试从缓存获取数据（JSON字符串）
            String cachedJson = redisCache.getCacheObject(cacheKey);
            if (StringUtils.isNotEmpty(cachedJson)) {
                // 反序列化JSON字符串为对象
                T cachedData = JSON.parseObject(cachedJson, new TypeReference<T>() {});
                log.debug("从数据类型缓存获取数据成功: {}", cacheKey);
                return cachedData;
            }
        } catch (Exception e) {
            log.warn("从数据类型缓存反序列化数据失败: {}, 错误: {}", cacheKey, e.getMessage());
            // 反序列化失败，继续执行supplier
        }

        // 缓存不存在或反序列化失败，执行supplier获取数据
        T data = supplier.get();
        if (data != null) {
            try {
                // 将数据序列化为JSON字符串后存入缓存（不包含@type字段）
                String jsonData = JSON.toJSONString(data);
                redisCache.setCacheObject(cacheKey, jsonData, DATA_TYPE_CACHE_EXPIRE_SECONDS, TimeUnit.SECONDS);
                log.debug("数据类型数据已缓存: {}", cacheKey);
            } catch (Exception e) {
                log.warn("序列化数据类型数据到缓存失败: {}, 错误: {}", cacheKey, e.getMessage());
                // 序列化失败不影响返回数据
            }
        }

        return data;
    }

    /**
     * 获取时间范围基础数据缓存，如果不存在则执行supplier并缓存结果
     *
     * @param deptId 部门ID
     * @param methodName 方法名
     * @param timeStart 开始时间
     * @param timeEnd 结束时间
     * @param supplier 数据提供者
     * @param <T> 返回数据类型
     * @return 缓存的数据或新计算的数据
     */
    public <T> T getOrSetTimeRange(Long deptId, String methodName, Object timeStart, Object timeEnd, Supplier<T> supplier) {
        String cacheKey = generateTimeRangeCacheKey(deptId, methodName, timeStart, timeEnd);

        try {
            // 尝试从缓存获取数据（JSON字符串）
            String cachedJson = redisCache.getCacheObject(cacheKey);
            if (StringUtils.isNotEmpty(cachedJson)) {
                // 反序列化JSON字符串为对象
                T cachedData = JSON.parseObject(cachedJson, new TypeReference<T>() {});
                log.debug("从时间范围缓存获取数据成功: {}", cacheKey);
                return cachedData;
            }
        } catch (Exception e) {
            log.warn("从时间范围缓存反序列化数据失败: {}, 错误: {}", cacheKey, e.getMessage());
            // 反序列化失败，继续执行supplier
        }

        // 缓存不存在或反序列化失败，执行supplier获取数据
        T data = supplier.get();
        if (data != null) {
            try {
                // 将数据序列化为JSON字符串后存入缓存（不包含@type字段）
                String jsonData = JSON.toJSONString(data);
                redisCache.setCacheObject(cacheKey, jsonData, TIME_RANGE_CACHE_EXPIRE_SECONDS, TimeUnit.SECONDS);
                log.debug("时间范围数据已缓存: {}", cacheKey);
            } catch (Exception e) {
                log.warn("序列化时间范围数据到缓存失败: {}, 错误: {}", cacheKey, e.getMessage());
                // 序列化失败不影响返回数据
            }
        }

        return data;
    }

    /**
     * 获取数据钻取专用缓存，如果不存在则执行supplier并缓存结果
     * 专门用于数据钻取接口，缓存时间为1分钟
     *
     * @param deptId 部门ID
     * @param dataFlag 数据标识（如：用水量、用电量等）
     * @param timeStart 开始时间
     * @param timeEnd 结束时间
     * @param groupOption 分组选项
     * @param supplier 数据提供者
     * @param <T> 返回数据类型
     * @return 缓存的数据或新计算的数据
     */
    public <T> T getOrSetDataAnalysis(Long deptId, String dataFlag, Object timeStart, Object timeEnd, String groupOption, Supplier<T> supplier) {
        String cacheKey = generateDataAnalysisCacheKey(deptId, dataFlag, timeStart, timeEnd, groupOption);

        try {
            // 尝试从缓存获取数据（JSON字符串）
            String cachedJson = redisCache.getCacheObject(cacheKey);
            if (StringUtils.isNotEmpty(cachedJson)) {
                // 反序列化JSON字符串为对象
                T cachedData = JSON.parseObject(cachedJson, new TypeReference<T>() {});
                log.debug("从数据钻取缓存获取数据成功: {}", cacheKey);
                return cachedData;
            }
        } catch (Exception e) {
            log.warn("从数据钻取缓存反序列化数据失败: {}, 错误: {}", cacheKey, e.getMessage());
            // 反序列化失败，继续执行supplier
        }

        // 缓存不存在或反序列化失败，执行supplier获取数据
        T data = supplier.get();
        if (data != null) {
            try {
                // 将数据序列化为JSON字符串后存入缓存（不包含@type字段）
                String jsonData = JSON.toJSONString(data);
                redisCache.setCacheObject(cacheKey, jsonData, DATA_ANALYSIS_CACHE_EXPIRE_SECONDS, TimeUnit.SECONDS);
                log.debug("数据钻取数据已缓存: {}", cacheKey);
            } catch (Exception e) {
                log.warn("序列化数据钻取数据到缓存失败: {}, 错误: {}", cacheKey, e.getMessage());
                // 序列化失败不影响返回数据
            }
        }

        return data;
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
     * 清除指定部门的数据类型缓存
     *
     * @param deptId 部门ID
     * @param dataType 数据类型
     * @param timeStart 开始时间
     * @param timeEnd 结束时间
     * @param groupOption 分组选项
     */
    public void evictDataType(Long deptId, String dataType, Object timeStart, Object timeEnd, String groupOption) {
        String cacheKey = generateDataTypeCacheKey(deptId, dataType, timeStart, timeEnd, groupOption);
        redisCache.deleteObject(cacheKey);
    }

    /**
     * 清除指定部门的时间范围缓存
     *
     * @param deptId 部门ID
     * @param methodName 方法名
     * @param timeStart 开始时间
     * @param timeEnd 结束时间
     */
    public void evictTimeRange(Long deptId, String methodName, Object timeStart, Object timeEnd) {
        String cacheKey = generateTimeRangeCacheKey(deptId, methodName, timeStart, timeEnd);
        redisCache.deleteObject(cacheKey);
    }

    /**
     * 清除指定部门的数据钻取缓存
     *
     * @param deptId 部门ID
     * @param dataFlag 数据标识
     * @param timeStart 开始时间
     * @param timeEnd 结束时间
     * @param groupOption 分组选项
     */
    public void evictDataAnalysis(Long deptId, String dataFlag, Object timeStart, Object timeEnd, String groupOption) {
        String cacheKey = generateDataAnalysisCacheKey(deptId, dataFlag, timeStart, timeEnd, groupOption);
        redisCache.deleteObject(cacheKey);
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
     * 生成数据类型缓存键
     *
     * @param deptId 部门ID
     * @param dataType 数据类型
     * @param timeStart 开始时间
     * @param timeEnd 结束时间
     * @param groupOption 分组选项
     * @return 缓存键
     */
    private String generateDataTypeCacheKey(Long deptId, String dataType, Object timeStart, Object timeEnd, String groupOption) {
        String timeRangeHash = generateParamHash(timeStart + "-" + timeEnd + "-" + groupOption);
        return CacheConstants.INDEX_CACHE_KEY + deptId + ":dataType:" + dataType + ":" + timeRangeHash;
    }

    /**
     * 生成时间范围缓存键
     *
     * @param deptId 部门ID
     * @param methodName 方法名
     * @param timeStart 开始时间
     * @param timeEnd 结束时间
     * @return 缓存键
     */
    private String generateTimeRangeCacheKey(Long deptId, String methodName, Object timeStart, Object timeEnd) {
        String timeRangeHash = generateParamHash(timeStart + "-" + timeEnd);
        return CacheConstants.INDEX_CACHE_KEY + deptId + ":timeRange:" + methodName + ":" + timeRangeHash;
    }

    /**
     * 生成数据钻取缓存键
     *
     * @param deptId 部门ID
     * @param dataFlag 数据标识
     * @param timeStart 开始时间
     * @param timeEnd 结束时间
     * @param groupOption 分组选项
     * @return 缓存键
     */
    private String generateDataAnalysisCacheKey(Long deptId, String dataFlag, Object timeStart, Object timeEnd, String groupOption) {
        String paramHash = generateParamHash(timeStart + "-" + timeEnd + "-" + groupOption);
        return CacheConstants.INDEX_CACHE_KEY + deptId + ":dataAnalysis:" + dataFlag + ":" + paramHash;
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
