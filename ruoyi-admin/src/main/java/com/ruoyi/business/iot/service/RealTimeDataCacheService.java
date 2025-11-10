package com.ruoyi.business.iot.service;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.business.device.domain.BsHardware;
import com.ruoyi.business.device.domain.BsProduct;
import com.ruoyi.business.device.domain.BsProductProperty;
import com.ruoyi.business.device.service.IBsDeviceService;
import com.ruoyi.business.device.service.IBsGatewayService;
import com.ruoyi.business.device.service.IBsHardwareService;
import com.ruoyi.business.device.service.IBsProductPropertyService;
import com.ruoyi.business.device.service.IBsProductService;
import com.ruoyi.business.iot.domain.BsDeviceData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * 实时数据查询缓存服务
 * 为实时数据查询接口提供短期缓存，提高查询效率
 *
 * @author system
 * @date 2025-01-18
 */
@Service
public class RealTimeDataCacheService {
    private static final Logger log = LoggerFactory.getLogger(RealTimeDataCacheService.class);

    @Resource
    private IBsDeviceService deviceService;

    @Resource
    private IBsGatewayService gatewayService;

    @Resource
    private IBsHardwareService hardwareService;

    @Resource
    private IBsProductPropertyService productPropertyService;

    @Resource
    private IBsProductService productService;

    // 设备信息缓存，缓存60秒（优化：延长缓存时间，减少数据库查询）
    private final Cache<Long, BsDevice> deviceCache = CacheBuilder.newBuilder()
            .expireAfterWrite(60, TimeUnit.SECONDS)
            .maximumSize(1000)
            .build();

    // 网关信息缓存，缓存60秒（优化：延长缓存时间，减少数据库查询）
    private final Cache<String, BsGateway> gatewayCache = CacheBuilder.newBuilder()
            .expireAfterWrite(60, TimeUnit.SECONDS)
            .maximumSize(1000)
            .build();

    // 硬件信息缓存，缓存60秒（优化：延长缓存时间，减少数据库查询）
    private final Cache<Long, BsHardware> hardwareCache = CacheBuilder.newBuilder()
            .expireAfterWrite(60, TimeUnit.SECONDS)
            .maximumSize(200)
            .build();

    // 产品信息缓存，缓存60秒
    private final Cache<Long, BsProduct> productCache = CacheBuilder.newBuilder()
            .expireAfterWrite(60, TimeUnit.SECONDS)
            .maximumSize(200)
            .build();

    // 产品属性配置缓存，缓存60秒
    private final Cache<String, Map<String, BsProductProperty>> productPropertyCache = CacheBuilder.newBuilder()
            .expireAfterWrite(60, TimeUnit.SECONDS)
            .maximumSize(2000)
            .build();

    // 设备数据缓存
    private final Cache<Long, List<BsDeviceData>> deviceDataCache = CacheBuilder.newBuilder()
            .expireAfterWrite(3, TimeUnit.SECONDS)
            .maximumSize(500)
            .build();

    public void cacheDeviceData(BsDevice device, List<BsDeviceData> freshData) {
        deviceDataCache.put(device.getId(), freshData);
    }

    public List<BsDeviceData> getCacheDeviceData(Long deviceId) {
        List<BsDeviceData> data = deviceDataCache.getIfPresent(deviceId);
        if (data == null || data.isEmpty()) {
            data = Collections.emptyList();
        }
        return data;
    }

    /**
     * 获取设备信息（带缓存）
     *
     * @param deviceId 设备ID
     * @return 设备信息
     */
    public BsDevice getDevice(Long deviceId) {
        try {
            return deviceCache.get(deviceId, () -> {
                log.debug("缓存未命中，从数据库查询设备信息: {}", deviceId);
                return deviceService.selectBsDeviceById(deviceId);
            });
        } catch (Exception e) {
            log.error("获取设备信息失败: {}", deviceId, e);
            return null;
        }
    }

    /**
     * 获取网关信息（带缓存）
     *
     * @param gatewayId 网关ID
     * @return 网关信息
     */
    public BsGateway getGateway(String gatewayId) {
        try {
            return gatewayCache.get(gatewayId, () -> {
                log.debug("缓存未命中，从数据库查询网关信息: {}", gatewayId);
                return gatewayService.selectBsGatewayById(gatewayId);
            });
        } catch (Exception e) {
            log.error("获取网关信息失败: {}", gatewayId, e);
            return null;
        }
    }

    /**
     * 获取硬件信息（带缓存）
     *
     * @param hardwareId 硬件ID
     * @return 硬件信息
     */
    public BsHardware getHardware(Long hardwareId) {
        try {
            return hardwareCache.get(hardwareId, () -> {
                log.debug("缓存未命中，从数据库查询硬件信息: {}", hardwareId);
                return hardwareService.selectBsHardwareById(hardwareId);
            });
        } catch (Exception e) {
            log.error("获取硬件信息失败: {}", hardwareId, e);
            return null;
        }
    }

    /**
     * 获取产品信息（带缓存）
     *
     * @param productId 产品ID
     * @return 产品信息
     */
    public BsProduct getProduct(Long productId) {
        try {
            return productCache.get(productId, () -> {
                log.debug("缓存未命中，从数据库查询产品信息: {}", productId);
                return productService.selectBsProductById(productId);
            });
        } catch (Exception e) {
            log.error("获取产品信息失败: {}", productId, e);
            return null;
        }
    }

    /**
     * 批量获取产品属性配置（带缓存）
     *
     * @param productId 产品ID
     * @param codes     属性代码列表
     * @return 属性代码 -> 配置对象的映射
     */
    public Map<String, BsProductProperty> getProductPropertyConfig(Long productId, List<String> codes) {
        String cacheKey = productId + "_" + String.join(",", codes);
        try {
            return productPropertyCache.get(cacheKey, () -> {
                log.debug("缓存未命中，从数据库查询产品属性配置: productId={}, codes={}", productId, codes);
                return productPropertyService.batchSelectByProductIdAndCodes(productId, codes);
            });
        } catch (Exception e) {
            log.error("获取产品属性配置失败: productId={}, codes={}", productId, codes, e);
            return Collections.emptyMap();
        }
    }

    /**
     * 清除指定设备的缓存
     *
     * @param deviceId 设备ID
     */
    public void evictDevice(Long deviceId) {
        deviceCache.invalidate(deviceId);
        log.debug("清除设备缓存: {}", deviceId);
    }

    /**
     * 清除指定网关的缓存
     *
     * @param gatewayId 网关ID
     */
    public void evictGateway(String gatewayId) {
        gatewayCache.invalidate(gatewayId);
        log.debug("清除网关缓存: {}", gatewayId);
    }

    /**
     * 清除指定硬件的缓存
     *
     * @param hardwareId 硬件ID
     */
    public void evictHardware(Long hardwareId) {
        hardwareCache.invalidate(hardwareId);
        log.debug("清除硬件缓存: {}", hardwareId);
    }

    /**
     * 清除指定产品的缓存
     *
     * @param productId 产品ID
     */
    public void evictProduct(Long productId) {
        productCache.invalidate(productId);
        log.debug("清除产品缓存: {}", productId);
    }

    /**
     * 清除指定产品属性的缓存
     *
     * @param productPropertyId 产品属性ID
     */
    public void evictProductProperty(Long productPropertyId) {
        // 产品属性缓存的key是 "productId_code1,code2,..." 格式
        // 由于无法精确匹配，这里清除所有产品属性缓存
        productPropertyCache.invalidateAll();
        log.debug("清除产品属性缓存: {}", productPropertyId);
    }

    /**
     * 清除所有缓存
     */
    public void evictAll() {
        deviceCache.invalidateAll();
        gatewayCache.invalidateAll();
        hardwareCache.invalidateAll();
        productCache.invalidateAll();
        productPropertyCache.invalidateAll();
        log.info("清除所有实时数据查询缓存");
    }

    /**
     * 获取缓存统计信息
     *
     * @return 缓存统计信息
     */
    public String getCacheStats() {
        return String.format(
                "设备缓存: %s, 网关缓存: %s, 硬件缓存: %s, 产品缓存: %s, 产品属性缓存: %s",
                deviceCache.stats(),
                gatewayCache.stats(),
                hardwareCache.stats(),
                productCache.stats(),
                productPropertyCache.stats()
        );
    }
}
