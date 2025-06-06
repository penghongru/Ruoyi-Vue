package com.ruoyi.iot.gateway;

import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.business.device.service.IBsGatewayService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
    private static final Map<String,Date> gatewayRealTimeRead = new HashMap<>();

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


    public void setDeviceRealTimeRead(String gatewayCode) {
        gatewayRealTimeRead.put(gatewayCode, new Date());
    }

    public Long getGatewayReadInterval(String gatewayCode) {
        if (gatewayRealTimeRead.containsKey(gatewayCode)) {
            Date setRealTimeDate = gatewayRealTimeRead.get(gatewayCode);
            if (new Date().getTime() - setRealTimeDate.getTime() < 60 * 1000) {
                return 3L;
            } else {
                gatewayRealTimeRead.remove(gatewayCode);
            }
        }
        BsGateway gateway = gatewayMap.get(gatewayCode);
        return Optional.of(gateway).map(BsGateway::getReadInterval).filter(v -> v != 0L).orElse(60L);
    }
}