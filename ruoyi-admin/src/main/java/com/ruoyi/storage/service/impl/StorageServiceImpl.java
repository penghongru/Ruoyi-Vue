package com.ruoyi.storage.service.impl;

import com.ruoyi.business.service.ImportService;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.doc.domain.Product;
import com.ruoyi.doc.domain.Supplier;
import com.ruoyi.order.domain.PurchaseDetail;
import com.ruoyi.order.mapper.PurchaseMapper;
import com.ruoyi.order.service.CommonService;
import com.ruoyi.storage.domain.*;
import com.ruoyi.storage.mapper.StorageMapper;
import com.ruoyi.storage.service.IStorageService;
import com.ruoyi.storage.service.IStorehouseService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 入库Service业务层处理
 *
 * @author hongru
 * @date 2024-07-10
 */
@Service
public class StorageServiceImpl implements IStorageService {
    @Resource
    private StorageMapper storageMapper;
    @Resource
    private PurchaseMapper purchaseMapper;
    @Resource
    private ImportService importService;
    @Resource
    private CommonService commonService;
    @Resource
    private IStorehouseService storehouseService;

    /**
     * 查询入库
     *
     * @param id 入库主键
     * @return 入库
     */
    @Override
    public Storage selectStorageById(Long id) {
        return storageMapper.selectStorageById(id);
    }

    /**
     * 查询入库列表
     *
     * @param storage 入库
     * @return 入库
     */
    @Override
    public List<Storage> selectStorageList(Storage storage) {
        return storageMapper.selectStorageList(storage);
    }

    /**
     * 新增入库
     *
     * @param storage 入库
     * @return 结果
     */
    @Transactional
    @Override
    public int insertStorage(Storage storage) {
        commonService.setStorageNo(storage);
        reactPurchase(storage);
        int rows = storageMapper.insertStorage(storage);
        insertStorageDetail(storage);
        storehouseService.updateStock(storage.getStorehouseId(), StreamUtil.of(storage.getStorageDetailList()).map(StorageDetail::getProductId).collect(Collectors.toList()));
        return rows;
    }

    @Transactional
    public void reactPurchase(Storage storage) {
        Long supplierId = storage.getSupplierId();
        StreamUtil.of(storage.getStorageDetailList())
                .forEach(detail -> reactPurchase(detail, supplierId));
    }

    @Transactional
    public void reactPurchase(StorageDetail detail, Long supplierId) {
        List<PurchaseDetail> purchaseDetails = StreamUtil.of(purchaseMapper.selectPurchaseDetailByProductId(detail.getProductId(), supplierId))
                .sorted(Comparator.comparing(PurchaseDetail::getId))
                .collect(Collectors.toList());
        for (PurchaseDetail purchaseDetail : purchaseDetails) {
            if (detail.getCount() <= 0) {
                break;
            }
            if (purchaseDetail.getPreInCount() > detail.getCount()) {
                purchaseDetail.setPreInCount(purchaseDetail.getPreInCount() - detail.getCount());
            } else {
                purchaseDetail.setPreInCount(0.0);
            }
            purchaseMapper.updatePurchaseDetail(purchaseDetail);
        }
    }

    @Transactional
    @Override
    public int insertStorageBatch(List<Storage> storageList) {
        return StreamUtil.of(storageList)
                .mapToInt(this::insertStorage)
                .sum();
    }

    /**
     * 修改入库
     *
     * @param storage 入库
     * @return 结果
     */
    @Transactional
    @Override
    public int updateStorage(Storage storage) {
        storageMapper.deleteStorageDetailByStorageId(storage.getId());
        insertStorageDetail(storage);
        storehouseService.updateStock(storage.getStorehouseId(), StreamUtil.of(storage.getStorageDetailList()).map(StorageDetail::getProductId).collect(Collectors.toList()));
        return storageMapper.updateStorage(storage);
    }

    @Transactional
    @Override
    public int updateStorageBatch(List<Storage> storageList) {
        return StreamUtil.of(storageList)
                .mapToInt(this::updateStorage)
                .sum();
    }

    /**
     * 批量删除入库
     *
     * @param ids 需要删除的入库主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteStorageByIds(Long[] ids) {
        Map<Long, List<Long>> stockMap = new HashMap<>();
        for (Long id : ids) {
            stockMap.put(id, Optional.ofNullable(selectStorageById(id)).map(Storage::getStorageDetailList).orElse(Collections.emptyList()).stream().map(StorageDetail::getProductId).collect(Collectors.toList()));
        }
        storageMapper.deleteStorageDetailByStorageIds(ids);
        int row = storageMapper.deleteStorageByIds(ids);
        stockMap.forEach((storehouseId, productIds) -> storehouseService.updateStock(storehouseId, productIds));
        return row;
    }

    /**
     * 删除入库信息
     *
     * @param id 入库主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteStorageById(Long id) {
        Storage storage = selectStorageById(id);
        Long storehouseId = storage.getStorehouseId();
        List<Long> productIds = StreamUtil.of(storage.getStorageDetailList()).map(StorageDetail::getProductId).collect(Collectors.toList());
        storageMapper.deleteStorageDetailByStorageId(id);
        int row = storageMapper.deleteStorageById(id);
        storehouseService.updateStock(storehouseId, productIds);
        return row;
    }

    @Override
    public List<Storage> reactImportData(List<StorageImport> importList) {
        Map<String, Storage> storageMap = new HashMap<>();
        for (StorageImport storageImport : importList) {
            Storage storage;
            if (storageMap.containsKey(storageImport.getStorageNo())) {
                storage = storageMap.get(storageImport.getStorageNo());
            } else {
                storage = new Storage();
                storage.setStorageNo(storageImport.getStorageNo());
                storage.setStorageDate(storageImport.getStorageDate());
                Storehouse storehouse = importService.getStorehouseByName(storageImport.getStorehouseName());
                storage.setStorehouseId(storehouse.getId());
                storage.setStorehouseName(storehouse.getName());
                SysUser user = importService.getResponseUserByNickName(storageImport.getResponseName());
                storage.setResponseId(user.getUserId());
                storage.setResponseName(user.getNickName());
                Supplier supplier = importService.getSupplierByName(storageImport.getSupplierName());
                storage.setSupplierId(supplier.getId());
                storage.setSupplierName(supplier.getName());
                storageMap.put(storage.getStorageNo(), storage);
            }
            storage.getStorageDetailList().add(reactDetail(storageImport));
        }
        return new ArrayList<>(storageMap.values());
    }

    @Override
    public List<StorageDetail> reactProductImportData(List<StorageProductImport> importList) {
        if (importList == null || importList.isEmpty()) {
            return new ArrayList<>();
        }

        // 提取所有SKU
        List<String> skuList = importList.stream()
                .map(StorageProductImport::getSku)
                .distinct()
                .collect(Collectors.toList());

        // 批量获取产品信息
        Map<String, Product> productMap = importService.getProductsBySkuBatch(skuList);

        // 转换为StorageDetail
        return importList.stream()
                .map(importItem -> reactDetail(importItem, productMap.get(importItem.getSku())))
                .collect(Collectors.toList());
    }

    private StorageDetail reactDetail(StorageProductImport storageProductImport, Product product) {
        if (product == null) {
            throw new ServiceException("未找到对应 sku:" + storageProductImport.getSku());
        }

        StorageDetail storageDetail = new StorageDetail();
        BeanUtils.copyBeanProp(storageDetail, product);
        storageDetail.setProductId(product.getId());
        storageDetail.setId(null);
        storageDetail.setCount(storageProductImport.getCount());
        return storageDetail;
    }

    // 保留原方法以兼容其他调用
    private StorageDetail reactDetail(StorageProductImport storageProductImport) {
        StorageDetail storageDetail = new StorageDetail();
        Product product = importService.getProductBySku(storageProductImport.getSku());
        BeanUtils.copyBeanProp(storageDetail, product);
        storageDetail.setProductId(product.getId());
        storageDetail.setId(null);
        storageDetail.setCount(storageProductImport.getCount());
        return storageDetail;
    }


    /**
     * 新增入库详情信息
     *
     * @param storage 入库对象
     */
    public void insertStorageDetail(Storage storage) {
        List<StorageDetail> storageDetailList = storage.getStorageDetailList();
        Long id = storage.getId();
        if (StringUtils.isNotNull(storageDetailList)) {
            List<StorageDetail> list = new ArrayList<StorageDetail>();
            for (StorageDetail storageDetail : storageDetailList) {
                storageDetail.setStorageId(id);
                storageDetail.setCreateTime(storage.getStorageDate());
                list.add(storageDetail);
            }
            if (!list.isEmpty()) {
                storageMapper.batchStorageDetail(list);
            }
        }
    }
}
