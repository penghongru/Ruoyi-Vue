package com.ruoyi.iot.gateway;

import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.business.device.service.IBsGatewayService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * 网关缓存管理器
 * 负责网关信息的缓存管理，优化数据库访问
 */
@Component
public class GatewayCacheManager {
    private static final Logger LOGGER = LoggerFactory.getLogger(GatewayCacheManager.class);
    
    // 修复1: 使用ConcurrentHashMap替代HashMap，确保线程安全
    private static final Map<String, Date> gatewayRealTimeRead = new ConcurrentHashMap<>();

    public final Map<String, Date> gatewaySignCache = new HashMap<>();
    public final Map<String, Date> gatewayHeartBeatCache = new HashMap<>();
    public final Map<String, Date> gatewayReadCache = new HashMap<>();

    // 网关缓存
    private final Map<String, BsGateway> gatewayMap = new ConcurrentHashMap<>();
    
    // 缓存加载状态
    private boolean isCacheLoading = false;
    
    // 上次缓存更新时间
    private long lastUpdateTime = 0;
    
    // 缓存过期时间，默认30分钟
    private static final long CACHE_EXPIRE_TIME = 30 * 60 * 1000;
    
    // 实时读取超时时间，60秒
    private static final long REALTIME_READ_TIMEOUT = 60 * 1000;
    
    @Resource
    private IBsGatewayService gatewayService;
    
    /**
     * 获取网关缓存
     * @return 网关缓存Map
     */
    public Map<String, BsGateway> getGatewayCache() {
        return gatewayMap;
    }
    
    /**
     * 根据编码获取网关
     * @param code 网关编码
     * @return 网关信息
     */
    public BsGateway getGatewayByCode(String code) {
        return gatewayMap.get(code);
    }
    
    /**
     * 是否正在加载缓存
     * @return 是否正在加载缓存
     */
    public boolean isLoading() {
        return isCacheLoading;
    }
    
    /**
     * 判断缓存是否需要更新并更新
     */
    public synchronized void updateCacheIfNeeded() {
        long currentTime = System.currentTimeMillis();
        if (gatewayMap.isEmpty() || (currentTime - lastUpdateTime > CACHE_EXPIRE_TIME)) {
            loadCache();
        }
    }
    
    /**
     * 强制更新缓存
     */
    public synchronized void forceUpdateCache() {
        loadCache();
    }
    
    /**
     * 加载网关缓存
     */
    private void loadCache() {
        if (isCacheLoading) {
            LOGGER.info("网关缓存正在加载中，跳过当前加载");
            return;
        }
        
        try {
            isCacheLoading = true;
            LOGGER.info("开始加载网关缓存");
            
            // 查询所有网关信息
            BsGateway query = new BsGateway();
            Map<String, BsGateway> newGatewayMap = Optional.ofNullable(gatewayService.selectBsGatewayList(query))
                    .orElse(Collections.emptyList())
                    .stream()
                    .collect(Collectors.toMap(BsGateway::getCode, gateway -> gateway, (o1, o2) -> o1));
            
            // 更新缓存
            gatewayMap.clear();
            gatewayMap.putAll(newGatewayMap);
            lastUpdateTime = System.currentTimeMillis();
            
            LOGGER.info("网关缓存加载完成，共加载 {} 个网关", gatewayMap.size());
        } finally {
            isCacheLoading = false;
        }
    }

    /**
     * 设置设备实时读取状态
     * @param gatewayCode 网关编码
     */
    public void setDeviceRealTimeRead(String gatewayCode) {
        Date currentTime = new Date();
        gatewayRealTimeRead.put(gatewayCode, currentTime);
        LOGGER.info("网关 {} 开启实时读取模式，时间：{}", gatewayCode, currentTime);
    }

    /**
     * 修复2: 改进时间判断逻辑，使用更安全的方式处理并发访问
     * 获取网关读取间隔
     * @param gatewayCode 网关编码
     * @return 读取间隔（秒）
     */
    public Long getGatewayReadInterval(String gatewayCode) {
        Date setRealTimeDate = gatewayRealTimeRead.get(gatewayCode);
        
        if (setRealTimeDate != null) {
            long timeDiff = System.currentTimeMillis() - setRealTimeDate.getTime();
            
            if (timeDiff < REALTIME_READ_TIMEOUT) {
                // 在60秒内，返回3秒间隔进行实时读取
                LOGGER.debug("网关 {} 处于实时读取模式，剩余时间：{}秒", gatewayCode, (REALTIME_READ_TIMEOUT - timeDiff) / 1000);
                return 3L;
            } else {
                // 超过60秒，移除实时读取记录并返回默认间隔
                boolean removed = gatewayRealTimeRead.remove(gatewayCode, setRealTimeDate);
                if (removed) {
                    LOGGER.info("网关 {} 实时读取模式已超时，自动关闭", gatewayCode);
                }
            }
        }
        
        // 返回网关默认读取间隔，如果未配置则默认60秒
        BsGateway gateway = gatewayMap.get(gatewayCode);
        return Optional.ofNullable(gateway)
                .map(BsGateway::getReadInterval)
                .filter(v -> v != null && v > 0L)
                .orElse(60L);
    }
    
    /**
     * 修复3: 添加定期清理过期实时读取记录的机制
     * 每5分钟执行一次清理任务，避免内存泄漏
     */
    @Scheduled(fixedRate = 300000) // 300秒 = 5分钟
    public void cleanExpiredRealTimeRecords() {
        if (gatewayRealTimeRead.isEmpty()) {
            return;
        }
        
        long currentTime = System.currentTimeMillis();
        int removedCount = 0;
        
        // 使用迭代器安全地移除过期记录
        Iterator<Map.Entry<String, Date>> iterator = gatewayRealTimeRead.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, Date> entry = iterator.next();
            long timeDiff = currentTime - entry.getValue().getTime();
            
            if (timeDiff > REALTIME_READ_TIMEOUT) {
                iterator.remove();
                removedCount++;
                LOGGER.debug("清理过期的实时读取记录：网关 {}", entry.getKey());
            }
        }
        
        if (removedCount > 0) {
            LOGGER.info("定期清理完成，共清理 {} 个过期的实时读取记录", removedCount);
        }
    }
    
    /**
     * 手动关闭网关实时读取模式
     * @param gatewayCode 网关编码
     * @return 是否成功关闭
     */
    public boolean closeDeviceRealTimeRead(String gatewayCode) {
        boolean removed = gatewayRealTimeRead.remove(gatewayCode) != null;
        if (removed) {
            LOGGER.info("手动关闭网关 {} 的实时读取模式", gatewayCode);
        }
        return removed;
    }
    
    /**
     * 获取当前实时读取状态的网关数量
     * @return 实时读取网关数量
     */
    public int getRealTimeReadGatewayCount() {
        return gatewayRealTimeRead.size();
    }
    
    /**
     * 获取所有实时读取状态的网关列表
     * @return 网关编码集合
     */
    public Set<String> getRealTimeReadGateways() {
        return new HashSet<>(gatewayRealTimeRead.keySet());
    }
}