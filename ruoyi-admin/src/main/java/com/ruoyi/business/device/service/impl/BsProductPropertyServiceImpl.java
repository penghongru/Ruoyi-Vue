package com.ruoyi.business.device.service.impl;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.HashMap;
import java.util.Collections;
import java.util.stream.Collectors;

import com.ruoyi.business.iot.service.RealTimeDataCacheService;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.device.mapper.BsProductPropertyMapper;
import com.ruoyi.business.device.domain.BsProductProperty;
import com.ruoyi.business.device.service.IBsProductPropertyService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 产品属性Service业务层处理
 *
 * @author hongru
 * @date 2025-02-18
 */
@Service
public class BsProductPropertyServiceImpl implements IBsProductPropertyService {

    private static final Map<String, BsProductProperty> PROPERTY_Cache = new ConcurrentHashMap<>();

    @Resource
    private BsProductPropertyMapper bsProductPropertyMapper;
    @Resource
    private RealTimeDataCacheService realTimeDataCacheService;


    /**
     * 查询产品属性
     *
     * @param id 产品属性主键
     * @return 产品属性
     */
    @Override
    public BsProductProperty selectBsProductPropertyById(Long id) {
        return bsProductPropertyMapper.selectBsProductPropertyById(id);
    }

    /**
     * 查询产品属性列表
     *
     * @param bsProductProperty 产品属性
     * @return 产品属性
     */
    @Override
    public List<BsProductProperty> selectBsProductPropertyList(BsProductProperty bsProductProperty) {
        return bsProductPropertyMapper.selectBsProductPropertyList(bsProductProperty);
    }

    /**
     * 新增产品属性
     *
     * @param bsProductProperty 产品属性
     * @return 结果
     */
    @Override
    public int insertBsProductProperty(BsProductProperty bsProductProperty) {
        PROPERTY_Cache.put(getCacheKey(bsProductProperty.getProductId(), bsProductProperty.getCode()), bsProductProperty);
        int rows = bsProductPropertyMapper.insertBsProductProperty(bsProductProperty);

        // 新增成功后清除产品属性缓存
        if (rows > 0) {
            realTimeDataCacheService.evictProductProperty(bsProductProperty.getId());
        }

        return rows;
    }

    @Transactional
    @Override
    public int insertBsProductPropertyBatch(List<BsProductProperty> bsProductPropertyList) {
        return StreamUtil.of(bsProductPropertyList)
                .mapToInt(this::insertBsProductProperty)
                .sum();
    }

    /**
     * 修改产品属性
     *
     * @param bsProductProperty 产品属性
     * @return 结果
     */
    @Override
    public int updateBsProductProperty(BsProductProperty bsProductProperty) {
        PROPERTY_Cache.put(getCacheKey(bsProductProperty.getProductId(), bsProductProperty.getCode()), bsProductProperty);
        int rows = bsProductPropertyMapper.updateBsProductProperty(bsProductProperty);

        // 修改成功后清除产品属性缓存
        if (rows > 0) {
            realTimeDataCacheService.evictProductProperty(bsProductProperty.getId());
        }

        return rows;
    }

    @Transactional
    @Override
    public int updateBsProductPropertyBatch(List<BsProductProperty> bsProductPropertyList) {
        return StreamUtil.of(bsProductPropertyList)
                .mapToInt(this::updateBsProductProperty)
                .sum();
    }

    /**
     * 批量删除产品属性
     *
     * @param ids 需要删除的产品属性主键
     * @return 结果
     */
    @Override
    public int deleteBsProductPropertyByIds(Long[] ids) {
        for (Long id : ids) {
            BsProductProperty bsProductProperty = selectBsProductPropertyById(id);
            PROPERTY_Cache.remove(getCacheKey(id, bsProductProperty.getCode()));
        }
        int rows = bsProductPropertyMapper.deleteBsProductPropertyByIds(ids);

        // 删除成功后清除产品属性缓存
        if (rows > 0) {
            for (Long id : ids) {
                realTimeDataCacheService.evictProductProperty(id);
            }
        }

        return rows;
    }

    /**
     * 删除产品属性信息
     *
     * @param id 产品属性主键
     * @return 结果
     */
    @Override
    public int deleteBsProductPropertyById(Long id) {
        BsProductProperty bsProductProperty = selectBsProductPropertyById(id);
        PROPERTY_Cache.remove(getCacheKey(id, bsProductProperty.getCode()));
        int rows = bsProductPropertyMapper.deleteBsProductPropertyById(id);

        // 删除成功后清除产品属性缓存
        if (rows > 0) {
            realTimeDataCacheService.evictProductProperty(id);
        }

        return rows;
    }

    @Override
    public BsProductProperty selectBsProductPropertyByCode(Long productId,String code) {
        BsProductProperty bsProductProperty = PROPERTY_Cache.get(getCacheKey(productId, code));
        if (bsProductProperty == null) {
            bsProductProperty = bsProductPropertyMapper.selectBsProductPropertyByNo(productId,code);
            if (bsProductProperty != null) {
                PROPERTY_Cache.put(getCacheKey(productId, code), bsProductProperty);
            }
        }
        return bsProductProperty;
    }

    public String getCacheKey(Long productId, String code) {
        return String.format("%s_%s", productId, code);
    }

    @Override
    public Map<String, BsProductProperty> batchSelectByProductIdAndCodes(Long productId, List<String> codes) {
        if (codes == null || codes.isEmpty()) {
            return Collections.emptyMap();
        }

        // 优化：一次性查询该产品的所有属性，避免N次数据库查询
        BsProductProperty query = new BsProductProperty();
        query.setProductId(productId);
        List<BsProductProperty> allProperties = bsProductPropertyMapper.selectBsProductPropertyList(query);

        // 过滤出需要的属性并转换为Map
        return allProperties.stream()
            .filter(p -> codes.contains(p.getCode()))
            .collect(Collectors.toMap(
                BsProductProperty::getCode,
                p -> p,
                (existing, replacement) -> replacement
            ));
    }

    /**
     * 清除指定产品的所有属性缓存
     *
     * @param productId 产品ID
     */
    public void evictProductPropertyCacheByProductId(Long productId) {
        // 清除本地 PROPERTY_Cache 中该产品的所有缓存
        PROPERTY_Cache.entrySet().removeIf(entry -> entry.getKey().startsWith(productId + "_"));
        // 清除 RealTimeDataCacheService 中的产品属性缓存
        realTimeDataCacheService.evictProductProperty(null);
    }
}
