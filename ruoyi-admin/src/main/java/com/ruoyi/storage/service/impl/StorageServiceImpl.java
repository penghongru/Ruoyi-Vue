package com.ruoyi.storage.service.impl;

import java.util.Comparator;
import java.util.List;

import com.ruoyi.order.domain.OrderDetail;
import com.ruoyi.order.domain.PurchaseDetail;
import com.ruoyi.order.mapper.PurchaseMapper;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;

import java.util.ArrayList;
import java.util.stream.Collectors;

import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.storage.domain.StorageDetail;
import com.ruoyi.storage.mapper.StorageMapper;
import com.ruoyi.storage.domain.Storage;
import com.ruoyi.storage.service.IStorageService;

import javax.annotation.Resource;

import org.springframework.transaction.annotation.Transactional;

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
        reactPurchase(storage);
        int rows = storageMapper.insertStorage(storage);
        insertStorageDetail(storage);
        return rows;
    }

    @Transactional
    public void reactPurchase(Storage storage) {
        StreamUtil.of(storage.getStorageDetailList())
                .forEach(this::reactPurchase);

    }

    @Transactional
    public void reactPurchase(StorageDetail detail) {
        List<PurchaseDetail> purchaseDetails = StreamUtil.of(purchaseMapper.selectPurchaseDetailByProductId(detail.getProductId()))
                .sorted(Comparator.comparing(PurchaseDetail::getId))
                .collect(Collectors.toList());
        for (PurchaseDetail purchaseDetail : purchaseDetails) {
            if (detail.getCount() <= 0) {
                break;
            }
            if (purchaseDetail.getPreInCount() <= detail.getCount()) {
                detail.setCount(detail.getCount() - purchaseDetail.getPreInCount());
                purchaseDetail.setPreInCount(0.0);
            } else {
                purchaseDetail.setPreInCount(purchaseDetail.getPreInCount() - detail.getCount());
                detail.setCount(0.0);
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
        storageMapper.deleteStorageDetailByStorageIds(ids);
        return storageMapper.deleteStorageByIds(ids);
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
        storageMapper.deleteStorageDetailByStorageId(id);
        return storageMapper.deleteStorageById(id);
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
