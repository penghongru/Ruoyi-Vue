package com.ruoyi.business.service;

import com.ruoyi.common.core.domain.entity.SysDictData;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.doc.domain.Product;
import com.ruoyi.doc.domain.ProductQuery;
import com.ruoyi.doc.domain.Store;
import com.ruoyi.doc.domain.Supplier;
import com.ruoyi.doc.mapper.ProductMapper;
import com.ruoyi.doc.mapper.StoreMapper;
import com.ruoyi.doc.mapper.SupplierMapper;
import com.ruoyi.storage.domain.Storehouse;
import com.ruoyi.storage.mapper.StorehouseMapper;
import com.ruoyi.system.mapper.SysDictDataMapper;
import com.ruoyi.system.mapper.SysUserMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ImportService {
    @Resource
    private SysUserMapper sysUserMapper;
    @Resource
    private StorehouseMapper storehouseMapper;
    @Resource
    private SysDictDataMapper sysDictDataMapper;
    @Resource
    private ProductMapper productMapper;
    @Resource
    private SupplierMapper supplierMapper;

    @Resource
    private StoreMapper storeMapper;

    // 产品缓存，避免重复查询
    private final Map<String, Product> productCache = new ConcurrentHashMap<>();

    public String getPackingDeliveryMethodKey(String packingDeliveryMethodTag) {
        List<SysDictData> ymOrderType = sysDictDataMapper.selectDictDataByType("ym_packing_deliver_method");
        for (SysDictData dictData : ymOrderType) {
            if (dictData.getDictLabel().equals(packingDeliveryMethodTag)) {
                return dictData.getDictValue();
            }
        }
        throw new ServiceException("未找到对应:" + packingDeliveryMethodTag + " 的装箱单单发货方式");
    }

    public String getOutboundDeliveryMethodKey(String outboundDeliveryMethodTag) {
        List<SysDictData> ymOrderType = sysDictDataMapper.selectDictDataByType("ym_out_delivery_method");
        for (SysDictData dictData : ymOrderType) {
            if (dictData.getDictLabel().equals(outboundDeliveryMethodTag)) {
                return dictData.getDictValue();
            }
        }
        throw new ServiceException("未找到对应:" + outboundDeliveryMethodTag + " 的出库单发货方式");
    }

    public String getPurchaseStatusKey(String purchaseStatusTag) {
        List<SysDictData> ymOrderType = sysDictDataMapper.selectDictDataByType("ym_puchase_status");
        for (SysDictData dictData : ymOrderType) {
            if (dictData.getDictLabel().equals(purchaseStatusTag)) {
                return dictData.getDictValue();
            }
        }
        throw new ServiceException("未找到对应:" + purchaseStatusTag + " 的采购单状态");
    }

    public Supplier getSupplierByName(String supplierName) {
        Supplier supplierQuery = new Supplier();
        supplierQuery.setName(supplierName);
        Supplier supplier = StreamUtil.of(supplierMapper.selectSupplierList(supplierQuery))
                .findFirst()
                .orElse(new Supplier());
        if (supplier.getId() == null) {
            throw new ServiceException("未找到 " + supplierName + " 对应的供应商");
        }
        return supplier;
    }


    public SysUser getResponseUserByNickName(String responseName) {
        SysUser userQuery = new SysUser();
        userQuery.setNickName(responseName);
        SysUser sysUser = StreamUtil.of(sysUserMapper.selectUserList(userQuery))
                .findFirst()
                .orElse(new SysUser());
        if (sysUser.getUserId() == null) {
            throw new ServiceException("未找到责任人: " + responseName + " 对应的用户");
        }
        return sysUser;
    }

    public Storehouse getStorehouseByName(String storehouseName) {
        Storehouse storehouseQuery = new Storehouse();
        storehouseQuery.setName(storehouseName);
        Storehouse storehouse = StreamUtil.of(storehouseMapper.selectStorehouseList(storehouseQuery))
                .findFirst()
                .orElse(new Storehouse());
        if (storehouse.getId() == null) {
            throw new ServiceException("未找到 " + storehouseName + "对应的仓库");
        }
        return storehouse;
    }

    public Store getStoreByName(String storeName) {
        Store storeQuery = new Store();
        storeQuery.setName(storeName);
        Store store = StreamUtil.of(storeMapper.selectStoreList(storeQuery))
                .findFirst()
                .orElse(new Store());
        if (store.getId() == null) {
            throw new ServiceException("未找到 " + storeName + "对应的店铺");
        }
        return store;

    }


    public String getOrderStatusKey(String orderStatusTag) {
        List<SysDictData> ymOrderStatus = sysDictDataMapper.selectDictDataByType("ym_order_status");
        for (SysDictData orderStatus : ymOrderStatus) {
            if (orderStatus.getDictLabel().equals(orderStatusTag)) {
                return orderStatus.getDictValue();
            }
        }
        throw new ServiceException("未找到对应:" + orderStatusTag + " 的订单状态");
    }

    public String getOrderTypeKey(String orderTypeTag) {
        List<SysDictData> ymOrderType = sysDictDataMapper.selectDictDataByType("ym_order_type");
        for (SysDictData dictData : ymOrderType) {
            if (dictData.getDictLabel().equals(orderTypeTag)) {
                return dictData.getDictValue();
            }
        }
        throw new ServiceException("未找到对应:" + orderTypeTag + " 的订单类型");
    }

    public Product getProductBySku(String sku) {
        // 先从缓存中查找
        Product cachedProduct = productCache.get(sku);
        if (cachedProduct != null) {
            return cachedProduct;
        }

        ProductQuery productQuery = new ProductQuery();
        productQuery.setSku(sku);
        Product product = StreamUtil.of(productMapper.selectProductList(productQuery))
                .findFirst()
                .orElse(new Product());
        if (product.getId() == null) {
            throw new ServiceException("未找到对应 sku:" + sku);
        }

        // 将结果放入缓存
        productCache.put(sku, product);
        return product;
    }

    /**
     * 批量获取产品信息（性能优化版本）
     *
     * @param skuList SKU列表
     * @return SKU到产品的映射
     */
    public Map<String, Product> getProductsBySkuBatch(List<String> skuList) {
        if (skuList == null || skuList.isEmpty()) {
            return new HashMap<>();
        }

        Map<String, Product> result = new HashMap<>();
        List<String> uncachedSkus = new ArrayList<>();

        // 先从缓存中获取
        for (String sku : skuList) {
            Product cachedProduct = productCache.get(sku);
            if (cachedProduct != null) {
                result.put(sku, cachedProduct);
            } else {
                uncachedSkus.add(sku);
            }
        }

        // 批量查询未缓存的SKU
        if (!uncachedSkus.isEmpty()) {
            ProductQuery productQuery = new ProductQuery();
            productQuery.setSkuList(uncachedSkus); // 需要在ProductQuery中添加skuList字段
            List<Product> products = productMapper.selectProductList(productQuery);

            // 建立SKU到产品的映射
            Map<String, Product> skuToProductMap = new HashMap<>();
            for (Product product : products) {
                skuToProductMap.put(product.getSku(), product);
                // 同时更新缓存
                productCache.put(product.getSku(), product);
            }

            // 检查是否有未找到的SKU
            for (String sku : uncachedSkus) {
                Product product = skuToProductMap.get(sku);
                if (product != null) {
                    result.put(sku, product);
                } else {
                    throw new ServiceException("未找到对应 sku:" + sku);
                }
            }
        }

        return result;
    }

    /**
     * 清空产品缓存
     */
    public void clearProductCache() {
        productCache.clear();
    }
}
