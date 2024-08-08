package com.ruoyi.order.service.impl;

import com.ruoyi.business.service.ImportService;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.doc.domain.Product;
import com.ruoyi.doc.domain.Supplier;
import com.ruoyi.order.domain.*;
import com.ruoyi.order.mapper.PurchaseMapper;
import com.ruoyi.order.service.CommonService;
import com.ruoyi.order.service.IPurchaseService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 采购单Service业务层处理
 *
 * @author hongru
 * @date 2024-07-10
 */
@Service
public class PurchaseServiceImpl implements IPurchaseService {
    @Resource
    private PurchaseMapper purchaseMapper;
    @Resource
    private ImportService importService;
    @Resource
    private CommonService commonService;

    /**
     * 查询采购单
     *
     * @param id 采购单主键
     * @return 采购单
     */
    @Override
    public Purchase selectPurchaseById(Long id) {
        return purchaseMapper.selectPurchaseById(id);
    }

    /**
     * 查询采购单列表
     *
     * @param purchase 采购单
     * @return 采购单
     */
    @Override
    public List<Purchase> selectPurchaseList(Purchase purchase) {
        return purchaseMapper.selectPurchaseList(purchase);
    }

    /**
     * 新增采购单
     *
     * @param purchase 采购单
     * @return 结果
     */
    @Transactional
    @Override
    public int insertPurchase(Purchase purchase) {
        commonService.setPurchaseNo(purchase);
        int rows = purchaseMapper.insertPurchase(purchase);
        insertPurchaseDetail(purchase);
        return rows;
    }

    @Transactional
    @Override
    public int insertPurchaseBatch(List<Purchase> purchaseList) {
        return StreamUtil.of(purchaseList)
                .mapToInt(this::insertPurchase)
                .sum();
    }

    /**
     * 修改采购单
     *
     * @param purchase 采购单
     * @return 结果
     */
    @Transactional
    @Override
    public int updatePurchase(Purchase purchase) {
        purchaseMapper.deletePurchaseDetailByPurchaseId(purchase.getId());
        insertPurchaseDetail(purchase);
        return purchaseMapper.updatePurchase(purchase);
    }

    @Transactional
    @Override
    public int updatePurchaseBatch(List<Purchase> purchaseList) {
        return StreamUtil.of(purchaseList)
                .mapToInt(this::updatePurchase)
                .sum();
    }

    /**
     * 批量删除采购单
     *
     * @param ids 需要删除的采购单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deletePurchaseByIds(Long[] ids) {
        purchaseMapper.deletePurchaseDetailByPurchaseIds(ids);
        return purchaseMapper.deletePurchaseByIds(ids);
    }

    /**
     * 删除采购单信息
     *
     * @param id 采购单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deletePurchaseById(Long id) {
        purchaseMapper.deletePurchaseDetailByPurchaseId(id);
        return purchaseMapper.deletePurchaseById(id);
    }

    @Override
    public List<Purchase> reactImportData(List<PurchaseImport> importList) {
        Map<String, Purchase> purchaseMap = new HashMap<>();
        for (PurchaseImport purchaseImport : importList) {
            Purchase purchase;
            if (purchaseMap.containsKey(purchaseImport.getPurchaseOrder())) {
                purchase = purchaseMap.get(purchaseImport.getPurchaseOrder());
            } else {
                purchase = new Purchase();
                purchase.setPurchaseDate(purchaseImport.getPurchaseDate());
                purchase.setPurchaseOrder(purchaseImport.getPurchaseOrder());
                Supplier supplier = importService.getSupplierByName(purchaseImport.getSupplierName());
                purchase.setSupplierId(supplier.getId());
                purchase.setSupplierName(supplier.getName());
                purchase.setStatus(importService.getPurchaseStatusKey(purchaseImport.getStatus()));
                purchase.setPurchaseDetailList(new ArrayList<>());
                purchaseMap.put(purchase.getPurchaseOrder(), purchase);
            }
            purchase.getPurchaseDetailList().add(reactPurchaseDetail(purchaseImport));
        }
        return new ArrayList<>(purchaseMap.values());
    }

    @Override
    public List<PurchaseDetail> reactProductImportData(List<PurchaseProductImport> importList) {
        return StreamUtil.of(importList)
                .map(this::reactPurchaseDetail)
                .collect(Collectors.toList());
    }

    private PurchaseDetail reactPurchaseDetail(PurchaseProductImport purchaseProductImport) {
        PurchaseDetail purchaseDetail = new PurchaseDetail();
        Product product = importService.getProductBySerialNo(purchaseProductImport.getProductNo(), purchaseProductImport.getStoreSku(), purchaseProductImport.getSku(), purchaseProductImport.getJan());
        purchaseDetail.setProductId(product.getId());
        purchaseDetail.setStoreSku(product.getStoreSku());
        purchaseDetail.setSku(product.getSku());
        purchaseDetail.setJan(product.getJan());
        purchaseDetail.setUnitPrice(product.getUnitPrice());
        purchaseDetail.setYear(product.getYear());
        purchaseDetail.setTypeId(product.getTypeId());
        purchaseDetail.setTypeName(product.getTypeName());
        purchaseDetail.setCategoryId(product.getCategoryId());
        purchaseDetail.setCategoryName(product.getCategoryName());
        purchaseDetail.setCount(purchaseProductImport.getCount());
        purchaseDetail.setPreInCount(purchaseProductImport.getPreInCount());
        return purchaseDetail;

    }

    /**
     * 新增采购单详情信息
     *
     * @param purchase 采购单对象
     */
    public void insertPurchaseDetail(Purchase purchase) {
        List<PurchaseDetail> purchaseDetailList = purchase.getPurchaseDetailList();
        Long id = purchase.getId();
        if (StringUtils.isNotNull(purchaseDetailList)) {
            List<PurchaseDetail> list = new ArrayList<PurchaseDetail>();
            for (PurchaseDetail purchaseDetail : purchaseDetailList) {
                purchaseDetail.setPurchaseId(id);
                purchaseDetail.setCreateTime(purchase.getPurchaseDate());
                list.add(purchaseDetail);
            }
            if (!list.isEmpty()) {
                purchaseMapper.batchPurchaseDetail(list);
            }
        }
    }
}
