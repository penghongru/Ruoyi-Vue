package com.ruoyi.store.service.impl;

import com.ruoyi.basic.service.ICompanyService;
import com.ruoyi.basic.service.IProductService;
import com.ruoyi.common.constant.CacheConstants;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.RequestThreadLocalUtil;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.finance.domain.PaymentBill;
import com.ruoyi.finance.service.IPaymentBillService;
import com.ruoyi.purchase.service.IPurchaseOrderService;
import com.ruoyi.sell.service.ISalesOrderService;
import com.ruoyi.store.domain.RelOutboundStorage;
import com.ruoyi.store.domain.StoreOutbound;
import com.ruoyi.store.domain.StoreStorage;
import com.ruoyi.store.domain.StoreStorageWrapper;
import com.ruoyi.store.mapper.StoreStorageMapper;
import com.ruoyi.store.service.IRelOutboundStorageService;
import com.ruoyi.store.service.IStoreOutboundService;
import com.ruoyi.store.service.IStoreStorageService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.utils.FeeUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.beans.Transient;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 入库Service业务层处理
 *
 * @author hongru
 * @date 2023-12-19
 */
@Service
public class StoreStorageServiceImpl implements IStoreStorageService {
    @Resource
    private StoreStorageMapper storeStorageMapper;

    @Resource
    private ISysUserService userService;

    @Resource
    private IPurchaseOrderService purchaseOrderService;

    @Resource
    private ISalesOrderService salesOrderService;

    @Resource
    private ICompanyService companyService;

    @Resource
    private IProductService productService;

    @Resource
    private IRelOutboundStorageService relOutboundStorageService;

    @Resource
    private IStoreOutboundService storeOutboundService;

    @Resource
    private IPaymentBillService paymentBillService;

    @Resource
    private RedisCache redisCache;

    @Override
    public StoreStorageWrapper wrapper(StoreStorage storeStorage) {
        StoreStorageWrapper wrapper = new StoreStorageWrapper();
        wrapper.copySource(storeStorage);
        if (Objects.nonNull(wrapper.getGibberellaPrincipal())) {
            wrapper.setGibberellaPrincipalInfo(userService.selectUserById(wrapper.getGibberellaPrincipal()));
        }
        if (Objects.nonNull(wrapper.getProductId())) {
            wrapper.setProductInfo(productService.selectProductById(wrapper.getProductId()));
        }
        if (Objects.nonNull(wrapper.getFleetId())) {
            wrapper.setFleetInfo(companyService.wrapper(companyService.selectCompanyById(wrapper.getFleetId())));
        }
        if (Objects.nonNull(wrapper.getPrincipal())) {
            wrapper.setPrincipalInfo(userService.selectUserById(wrapper.getPrincipal()));
        }
        if (Objects.nonNull(wrapper.getStoreUnitId())) {
            wrapper.setStoreUnitInfo(companyService.wrapper(companyService.selectCompanyById(wrapper.getStoreUnitId())));
        }
        if (Objects.nonNull(wrapper.getPurchaseOrderId())) {
            wrapper.setPurchaseOrderInfo(purchaseOrderService.wrapper(purchaseOrderService.selectPurchaseOrderById(wrapper.getPurchaseOrderId())));
        }
        if (Objects.nonNull(wrapper.getSalesOrderId())) {
            wrapper.setSalesOrderInfo(salesOrderService.wrapper(salesOrderService.selectSalesOrderById(wrapper.getSalesOrderId())));
        }
        // 计算库存
        RelOutboundStorage relQuery = new RelOutboundStorage();
        relQuery.setStorageId(wrapper.getId());
        long productCount = Optional.of(wrapper).map(StoreStorage::getProductCount).map(Long::parseLong).orElse(0L);
        wrapper.setRelStoreOutboundList(StreamUtil.listStream(relOutboundStorageService.selectRelOutboundStorageList(relQuery))
                .map(RelOutboundStorage::getOutboundId)
                .map(storeOutboundService::selectStoreOutboundById)
                .collect(Collectors.toList()));
        wrapper.setStock(productCount - wrapper.getRelStoreOutboundList().stream()
                .mapToLong(outbound -> Optional.of(outbound).map(StoreOutbound::getProductCount).map(Long::parseLong).orElse(0L)).sum());
        // 计算成本
        double cost = 0L;
        double poundFeeCost = 0L;
        double sieveFeeCost = 0L;
        poundFeeCost += FeeUtil.calculate(wrapper.getPoundFeeType(), Optional.of(wrapper).map(StoreStorage::getPoundFee).map(Double::parseDouble).orElse(0.0), productCount);
        sieveFeeCost += FeeUtil.calculate(wrapper.getSieveFeeType(),  Optional.of(wrapper).map(StoreStorage::getSieveFee).map(Double::parseDouble).orElse(0.0), productCount);
        cost += poundFeeCost;
        cost += sieveFeeCost;
        cost -= Optional.of(wrapper).map(StoreStorage::getDropDeduction).map(Double::parseDouble).orElse(0.0);
        wrapper.setPoundFeeCost(poundFeeCost);
        wrapper.setSieveFeeCost(sieveFeeCost);
        wrapper.setCost(cost);
        return wrapper;
    }

    /**
     * 查询入库
     *
     * @param id 入库主键
     * @return 入库
     */
    @Override
    public StoreStorage selectStoreStorageById(Long id) {
        return storeStorageMapper.selectStoreStorageById(id);
    }

    /**
     * 查询入库列表
     *
     * @param storeStorage 入库
     * @return 入库
     */
    @Override
    public List<StoreStorage> selectStoreStorageList(StoreStorage storeStorage) {
        return storeStorageMapper.selectStoreStorageList(storeStorage);
    }


    /**
     * 查询入库列表
     *
     * @param ids
     * @return 入库集合
     */
    @Override
    public List<StoreStorage> selectStoreStorageListByIds(Long[] ids) {
        return storeStorageMapper.selectStoreStorageListByIds(ids);
    }

    /**
     * 新增入库
     *
     * @param storeStorage 入库
     * @return 结果
     */
    @Transient
    @Override
    public StoreStorage insertStoreStorage(StoreStorage storeStorage) {
        storeStorage.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeStorage.setCreateTime(DateUtils.getNowDate());
        storeStorage.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeStorage.setUpdateTime(DateUtils.getNowDate());
        storeStorageMapper.insertStoreStorage(storeStorage);
        PaymentBill paymentBill = new PaymentBill();
        paymentBill.setSourceId(storeStorage.getId());
        paymentBill.setPaymentType("入库费用");
        paymentBillService.insertPaymentBill(paymentBill);
        return storeStorage;
    }

    /**
     * 修改入库
     *
     * @param storeStorage 入库
     * @return 结果
     */
    @Override
    public StoreStorage updateStoreStorage(StoreStorage storeStorage) {
        storeStorage.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeStorage.setUpdateTime(DateUtils.getNowDate());
        storeStorageMapper.updateStoreStorage(storeStorage);
        return storeStorage;
    }

    /**
     * 批量删除入库
     *
     * @param ids 需要删除的入库主键
     * @return 结果
     */
    @Transient
    @Override
    public int deleteStoreStorageByIds(Long[] ids) {
        Long[] paymentIds = Stream.of(ids)
                .flatMap(id -> {
                    PaymentBill paymentQuery = new PaymentBill();
                    paymentQuery.setSourceId(id);
                    return StreamUtil.listStream(paymentBillService.selectPaymentBillList(paymentQuery));
                })
                .map(PaymentBill::getId)
                .toArray(Long[]::new);
        paymentBillService.deletePaymentBillByIds(paymentIds);
        return storeStorageMapper.deleteStoreStorageByIds(ids);
    }

    /**
     * 删除入库信息
     *
     * @param id 入库主键
     * @return 结果
     */
    @Transient
    @Override
    public int deleteStoreStorageById(Long id) {
        PaymentBill paymentQuery = new PaymentBill();
        paymentQuery.setSourceId(id);
        Long[] paymentIds = StreamUtil.listStream(paymentBillService.selectPaymentBillList(paymentQuery))
                .map(PaymentBill::getId)
                .toArray(Long[]::new);
        paymentBillService.deletePaymentBillByIds(paymentIds);
        return storeStorageMapper.deleteStoreStorageById(id);
    }

    @Override
    public int countTotal(Date date) {
        return storeStorageMapper.countTotal(date);
    }

    @Transient
    @Override
    public int importStorage(List<Map<String, String>> importInfo) {
        importInfo.forEach(item -> {
            StoreStorage storeStorage = new StoreStorage();
            if (StringUtils.isNotBlank(item.get("num"))) {
                Long id = selectStoreStorageByNum(item.get("num").trim());
                if (id != null) {
                    storeStorage.setId(id);
                }
            }
            storeStorage.setNum(item.getOrDefault("num",""));
            storeStorage.setProductCount(item.getOrDefault("productCount","").trim());
            storeStorage.setPurchaseUnitPrice(item.getOrDefault("purchaseUnitPrice","").trim());
            storeStorage.setPurchaseInvoicePrice(item.getOrDefault("purchaseInvoicePrice","").trim());
            storeStorage.setInvoiceInfo(item.getOrDefault("invoiceInfo","").trim());
            storeStorage.setVomit(item.getOrDefault("vomit","").trim());
            storeStorage.setGibberella(item.getOrDefault("gibberella","").trim());
            storeStorage.setPoundFeeType(item.getOrDefault("poundFeeType","").trim());
            storeStorage.setPoundFee(item.getOrDefault("poundFee","").trim());
            storeStorage.setSieveFeeType(item.getOrDefault("sieveFeeType","").trim());
            storeStorage.setSieveFee(item.getOrDefault("sieveFee","").trim());
            storeStorage.setBelongs(item.getOrDefault("belongs","").trim());
            if (StringUtils.isNotBlank(item.get("storageDate"))) {
                storeStorage.setStorageDate(DateUtils.parseDate(item.get("storageDate").trim()));
            }
            if (StringUtils.isNotBlank(item.get("inspectionDate"))) {
                storeStorage.setInspectionDate(DateUtils.parseDate(item.get("inspectionDate").trim()));
            }
            if (StringUtils.isNotBlank(item.get("principal"))) {
                storeStorage.setPrincipal(Optional.of(userService.selectUserByUserName(item.get("principal").trim())).map(SysUser::getUserId).orElse(0L));
            }
            if (StringUtils.isNotBlank(item.get("gibberellaPrincipalInfo"))) {
                storeStorage.setGibberellaPrincipal(Optional.of(userService.selectUserByUserName(item.get("gibberellaPrincipalInfo").trim())).map(SysUser::getUserId).orElse(0L));
            }
            if (StringUtils.isNotBlank(item.get("purchaseOrderId"))) {
                storeStorage.setPurchaseOrderId(purchaseOrderService.selectPurchaseOrderByOrderNum(item.get("purchaseOrderId").trim()));
            }
            if (StringUtils.isNotBlank(item.get("salesOrderId"))) {
                storeStorage.setSalesOrderId(salesOrderService.selectSalesOrderListByOrderNum(item.get("salesOrderId").trim()));
            }
            if (StringUtils.isNotBlank(item.get("storeUnit"))) {
                storeStorage.setStoreUnitId(companyService.selectCompanyByName(item.get("storeUnit").trim()));
            }
            if (StringUtils.isNotBlank(item.get("fleet"))) {
                storeStorage.setFleetId(companyService.selectCompanyByName(item.get("fleet").trim()));
            }
            if (StringUtils.isNotBlank(item.get("product"))) {
                storeStorage.setProductId(productService.selectProductByName(item.get("product").trim()));
            }
            if (storeStorage.getId() == null) {
                insertStoreStorage(storeStorage);
            } else {
                updateStoreStorage(storeStorage);
                String cacheKey = CacheConstants.CACHE_DIR + String.format("%s_%s", "StoreStorage", storeStorage.getId());
                redisCache.deleteObject(cacheKey);
            }
        });
        StreamUtil.listStream(redisCache.keys(CacheConstants.CACHE_LIST_DIR + String.format("list_%s_*", "StoreStorage")))
                .forEach(redisCache::deleteObject);
        return importInfo.size();
    }

    @Override
    public Long selectStoreStorageByNum(String num) {
        return storeStorageMapper.selectStoreStorageByNum(num);
    }
}
