package com.ruoyi.order.service.impl;

import com.ruoyi.common.core.service.BaseService;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.uuid.Seq;
import com.ruoyi.order.domain.Purchase;
import com.ruoyi.order.domain.wrapper.PurchaseWrapper;
import com.ruoyi.order.mapper.PurchaseMapper;
import com.ruoyi.order.service.IPurchaseService;
import com.ruoyi.stock.domain.InventoryStock;
import com.ruoyi.stock.domain.MaterialList;
import com.ruoyi.stock.domain.wrapper.InventoryStockWrapper;
import com.ruoyi.stock.domain.wrapper.MaterialListWrapper;
import com.ruoyi.stock.service.IInventoryStockService;
import com.ruoyi.stock.service.IMaterialListService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

/**
 * 采购单Service业务层处理
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@Service
public class PurchaseServiceImpl extends BaseService<PurchaseWrapper> implements IPurchaseService {
    @Resource
    private PurchaseMapper purchaseMapper;
    @Resource
    private IInventoryStockService inventoryStockService;
    @Resource
    private IMaterialListService materialListService;

    @Override
    public boolean checkCodeUnique(String code) {
        Purchase query = new Purchase();
        query.setCode(code);
        return Optional.of(query)
                .map(purchaseMapper::selectPurchaseList)
                .map(List::size)
                .orElse(0) > 0;
    }

    @Override
    public PurchaseWrapper wrapper(Purchase purchase) {
        PurchaseWrapper wrapper = new PurchaseWrapper(purchase);
        // todo 获取子表数据
        return wrapper;
    }

    @Override
    @Transactional
    public int addRel(PurchaseWrapper wrapper, ServiceFunction<PurchaseWrapper> function) {
        int result = function.apply(wrapper);
        // todo 保存子表数据
        return result;
    }

    @Override
    @Transactional
    public void deleteRel(Long id) {
        // todo 删除子表数据
    }

    /**
     * 查询采购单
     *
     * @param id 采购单主键
     * @return 采购单
     */
    @Override
    public PurchaseWrapper selectPurchaseById(Long id) {
        return this.wrapper(purchaseMapper.selectPurchaseById(id));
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
    public int insertPurchase(PurchaseWrapper purchase) {
        purchase.setTenantId(getTenantId());
        purchase.setCode(Seq.getId("PO"));
        checkStock(purchase);
        return this.addRel(purchase, purchaseMapper::insertPurchase);
    }

    public void checkStock(PurchaseWrapper purchase) {
        Optional<String> typeOpt = Optional.of(purchase).map(Purchase::getType);
        if (typeOpt.isEmpty()) {
            throw new ServiceException("采购单类型不能为空");
        }
        String type = typeOpt.get();
        boolean stocked;
        if ("现货产品".equals(type)) {
            stocked = Optional.of(purchase)
                    .map(Purchase::getProductId)
                    .map(inventoryStockService::selectInventoryStockById)
                    .map(InventoryStock::getStockQuantity)
                    .map(stock -> stock > 0)
                    .orElse(false);
        } else if ("材料".equals(type)) {
            stocked = Optional.of(purchase)
                    .map(Purchase::getProductId)
                    .map(materialListService::selectMaterialListById)
                    .map(MaterialList::getQuantity)
                    .map(stock -> stock > 0)
                    .orElse(false);
        } else {
            throw new ServiceException("采购单类型不正确");
        }
        purchase.setHasStock(stocked ? 1 : 0);
    }

    @Transactional
    @Override
    public int insertPurchaseBatch(List<PurchaseWrapper> purchaseList) {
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
    public int updatePurchase(PurchaseWrapper purchase) {
        this.deleteRel(purchase.getId());
        purchase.setVersion(purchase.getVersion() + 1);
        return checkVersion(this.addRel(purchase, purchaseMapper::updatePurchase));
    }

    /**
     * 修改采购单 不包含子表数据
     *
     * @param purchase 采购单
     * @return 结果
     */
    @Transactional
    @Override
    public int updatePurchaseOrigin(PurchaseWrapper purchase) {
        purchase.setVersion(purchase.getVersion() + 1);
        return checkVersion(purchaseMapper.updatePurchase(purchase));
    }

    @Transactional
    @Override
    public int updatePurchaseBatch(List<PurchaseWrapper> purchaseList) {
        return StreamUtil.of(purchaseList)
                .mapToInt(this::updatePurchase)
                .sum();
    }

    /**
     * 批量删除采购单 - (逻辑删除)
     *
     * @param ids 需要删除的采购单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deletePurchaseByIds(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return purchaseMapper.deletePurchaseByIds(ids);
    }

    /**
     * 批量删除采购单 - (物理删除)
     *
     * @param ids 需要删除的采购单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deletePurchaseByIdsReal(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return purchaseMapper.deletePurchaseByIdsReal(ids);
    }

    /**
     * 删除采购单信息 - (逻辑删除)
     *
     * @param id 采购单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deletePurchaseById(Long id) {
        this.deleteRel(id);
        return purchaseMapper.deletePurchaseById(id);
    }

    /**
     * 删除采购单信息 - (物理删除)
     *
     * @param id 采购单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deletePurchaseByIdReal(Long id) {
        this.deleteRel(id);
        return purchaseMapper.deletePurchaseByIdReal(id);
    }

    @Transactional
    @Override
    public String purchaseFinish(Long id) {
        Optional.of(id)
                .map(purchaseMapper::selectPurchaseById)
                .map(PurchaseWrapper::new)
                .ifPresent(purchase -> {
                    purchase.setStatus("采购完成");
                    this.updatePurchase(purchase);
                    String type = purchase.getType();
                    if ("现货产品".equals(type)) {
                        InventoryStockWrapper stock = inventoryStockService.selectInventoryStockById(purchase.getProductId());
                        stock.setStockQuantity(stock.getStockQuantity() + purchase.getQuantity().longValue());
                        inventoryStockService.updateInventoryStock(stock);
                    } else if ("材料".equals(type)) {
                        MaterialListWrapper material = materialListService.selectMaterialListById(purchase.getProductId());
                        material.setQuantity(material.getQuantity() + purchase.getQuantity().longValue());
                        materialListService.updateMaterialList(material);
                    }
                });
        return "success";
    }
}
