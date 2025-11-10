package com.ruoyi.business.device.service.impl;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import com.ruoyi.business.device.domain.*;
import com.ruoyi.business.device.domain.wrapper.ProductWrapper;
import com.ruoyi.business.device.mapper.*;
import com.ruoyi.business.device.service.IBsProductPropertyService;
import com.ruoyi.business.iot.service.RealTimeDataCacheService;
import com.ruoyi.common.utils.InsertFunction;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.device.service.IBsProductService;

import javax.annotation.Resource;

import org.springframework.transaction.annotation.Transactional;

/**
 * 产品Service业务层处理
 *
 * @author hongru
 * @date 2025-02-18
 */
@Service
public class BsProductServiceImpl implements IBsProductService {
    @Resource
    private BsProductMapper bsProductMapper;
    @Resource
    private BsProductPropertyMapper bsProductPropertyMapper;
    @Resource
    private BsProductModelMapper bsProductModelMapper;
    @Resource
    private BsProductFitMapper bsProductFitMapper;
    @Resource
    private BsProductAlarmMapper bsProductAlarmMapper;
    @Resource
    private RealTimeDataCacheService realTimeDataCacheService;
    @Resource
    private IBsProductPropertyService productPropertyService;

    public ProductWrapper wrapper(BsProduct product) {
        ProductWrapper wrapper = new ProductWrapper(product);
        BsProductProperty propertyQuery = new BsProductProperty();
        propertyQuery.setProductId(product.getId());
        wrapper.setProperties(bsProductPropertyMapper.selectBsProductPropertyList(propertyQuery));
        BsProductModel modelQuery = new BsProductModel();
        modelQuery.setProductId(product.getId());
        wrapper.setModels(bsProductModelMapper.selectBsProductModelList(modelQuery));
        BsProductFit fitQuery = new BsProductFit();
        fitQuery.setProductId(product.getId());
        wrapper.setFits(bsProductFitMapper.selectBsProductFitList(fitQuery));
        BsProductAlarm alarmQuery = new BsProductAlarm();
        alarmQuery.setProductId(product.getId());
        wrapper.setAlarms(bsProductAlarmMapper.selectBsProductAlarmList(alarmQuery));
        Optional.ofNullable(wrapper.getProperties()).orElse(new ArrayList<>()).sort(Comparator.comparing(BsProductProperty::getCode, Comparator.nullsLast(String::compareTo)));
        return wrapper;
    }

    @Transactional
    public int addRel(ProductWrapper wrapper, InsertFunction<ProductWrapper> insertFunction) {
        int result = insertFunction.apply(wrapper);
        StreamUtil.of(wrapper.getProperties())
                .peek(obj -> obj.setProductId(wrapper.getId()))
                .forEach(property -> {
                    // 使用 ProductPropertyService 的方法插入，确保所有缓存都被正确更新
                    productPropertyService.insertBsProductProperty(property);
                });
        StreamUtil.of(wrapper.getModels())
                .peek(obj -> obj.setProductId(wrapper.getId()))
                .forEach(bsProductModelMapper::insertBsProductModel);
        StreamUtil.of(wrapper.getFits())
                .peek(obj -> obj.setProductId(wrapper.getId()))
                .forEach(bsProductFitMapper::insertBsProductFit);
        StreamUtil.of(wrapper.getAlarms())
                .peek(obj -> obj.setProductId(wrapper.getId()))
                .forEach(bsProductAlarmMapper::insertBsProductAlarm);
        return result;
    }

    @Transactional
    public void deleteRel(Long productId) {
        // 删除产品属性
        bsProductPropertyMapper.deletePropertyByProductId(productId);

        // 清除该产品的所有属性缓存（包括本地 PROPERTY_Cache 和 RealTimeDataCacheService）
        if (productPropertyService instanceof BsProductPropertyServiceImpl) {
            ((BsProductPropertyServiceImpl) productPropertyService).evictProductPropertyCacheByProductId(productId);
        }

        bsProductModelMapper.deleteModelByProductId(productId);
        bsProductFitMapper.deleteFitByProductId(productId);
        bsProductAlarmMapper.deleteAlarmByProductId(productId);
    }

    /**
     * 查询产品
     *
     * @param id 产品主键
     * @return 产品
     */
    @Override
    public ProductWrapper selectBsProductById(Long id) {
        return wrapper(bsProductMapper.selectBsProductById(id));
    }

    /**
     * 查询产品列表
     *
     * @param bsProduct 产品
     * @return 产品
     */
    @Override
    public List<BsProduct> selectBsProductList(BsProduct bsProduct) {
        return bsProductMapper.selectBsProductList(bsProduct);
    }

    /**
     * 新增产品
     *
     * @param bsProduct 产品
     * @return 结果
     */
    @Transactional
    @Override
    public int insertBsProduct(ProductWrapper bsProduct) {
        int rows = addRel(bsProduct, bsProductMapper::insertBsProduct);

        // 新增成功后清除产品缓存
        if (rows > 0) {
            realTimeDataCacheService.evictProduct(bsProduct.getId());
        }

        return rows;
    }

    @Transactional
    @Override
    public int insertBsProductBatch(List<ProductWrapper> bsProductList) {
        return StreamUtil.of(bsProductList)
                .mapToInt(this::insertBsProduct)
                .sum();
    }

    /**
     * 修改产品
     *
     * @param bsProduct 产品
     * @return 结果
     */
    @Transactional
    @Override
    public int updateBsProduct(ProductWrapper bsProduct) {
        deleteRel(bsProduct.getId());
        int rows = addRel(bsProduct, bsProductMapper::updateBsProduct);

        // 修改成功后清除产品缓存
        if (rows > 0) {
            realTimeDataCacheService.evictProduct(bsProduct.getId());
        }

        return rows;
    }

    @Transactional
    @Override
    public int updateBsProductBatch(List<ProductWrapper> bsProductList) {
        return StreamUtil.of(bsProductList)
                .mapToInt(this::updateBsProduct)
                .sum();
    }

    /**
     * 批量删除产品
     *
     * @param ids 需要删除的产品主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteBsProductByIds(Long[] ids) {
        Stream.of(ids).forEach(this::deleteRel);
        int rows = bsProductMapper.deleteBsProductByIds(ids);

        // 删除成功后清除产品缓存
        if (rows > 0) {
            for (Long id : ids) {
                realTimeDataCacheService.evictProduct(id);
            }
        }

        return rows;
    }

    /**
     * 删除产品信息
     *
     * @param id 产品主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteBsProductById(Long id) {
        deleteRel(id);
        int rows = bsProductMapper.deleteBsProductById(id);

        // 删除成功后清除产品缓存
        if (rows > 0) {
            realTimeDataCacheService.evictProduct(id);
        }

        return rows;
    }
}
