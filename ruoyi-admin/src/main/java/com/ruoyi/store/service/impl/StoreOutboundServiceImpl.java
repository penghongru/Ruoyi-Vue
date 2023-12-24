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
import com.ruoyi.store.domain.*;
import com.ruoyi.store.mapper.StoreOutboundMapper;
import com.ruoyi.store.service.IRelOutboundStorageService;
import com.ruoyi.store.service.IStoreAgreementService;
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
 * 出库Service业务层处理
 *
 * @author hongru
 * @date 2023-12-19
 */
@Service
public class StoreOutboundServiceImpl implements IStoreOutboundService {
    @Resource
    private StoreOutboundMapper storeOutboundMapper;

    @Resource
    private ISysUserService userService;

    @Resource
    private ISalesOrderService salesOrderService;

    @Resource
    private IPurchaseOrderService purchaseOrderService;

    @Resource
    private ICompanyService companyService;

    @Resource
    private IProductService productService;

    @Resource
    private IStoreStorageService storageService;

    @Resource
    private IRelOutboundStorageService relOutboundStorageService;

    @Resource
    private IStoreAgreementService agreementService;

    @Resource
    private IPaymentBillService paymentBillService;

    @Resource
    private RedisCache redisCache;

    @Override
    public List<StoreStorageWrapper> selectStorageOrder(StoreOutboundWrapper storeOutbound, String type) {
        StoreStorage storageQuery = new StoreStorage();
        storageQuery.setProductId(storeOutbound.getProductId());
        List<StoreStorageWrapper> storageList = StreamUtil.listStream(storageService.selectStoreStorageList(storageQuery))
                .map(storeStorage -> storageService.wrapper(storeStorage))
                .collect(Collectors.toList());
        if ("first_in".equals(type)) {
            storageList.sort(Comparator.comparing(StoreStorage::getStorageDate));
        } else if ("price_first".equals(type)) {
            storageList.sort((o1, o2) -> Integer.parseInt(o2.getPurchaseInvoicePrice())  - Integer.parseInt(o1.getPurchaseInvoicePrice()));
        }
        int count = Integer.parseInt(storeOutbound.getProductCount());
        List<StoreStorageWrapper> result = new ArrayList<>();
        for (int i = 0; i < storageList.size(); i++) {
            if (count == 0) {
                // 当前需求已完成
                break;
            }
            StoreStorageWrapper storage = storageList.get(i);
            Long stock = storage.getStock();
            // 判断当入库单是否已配置到当前出库单, 若已配置, 测当前入库单的库存要加上当前出库单从该入库单出库的库存
            if (storeOutbound.getId() != null && storeOutbound.getId() != 0) {
                for (int j = 0; j < storeOutbound.getStoreStorageList().size(); j++) {
                    StoreStorageWrapper rel = storeOutbound.getStoreStorageList().get(i);
                    if (rel.getId().equals(storage.getId())) {
                        stock += rel.getCount();
                    }
                }
            }
            if (stock >= count) {
                // 当前入库单库存可以满足出库需求
                if (storeOutbound.getId() != null) {
                    storage.setOutboundId(storeOutbound.getId());
                }
                storage.setCount(count);
                result.add(storage);
                break;
            } else {
                // 当前出库单库存只能满足部分需求
                if (storeOutbound.getId() != null) {
                    storage.setOutboundId(storeOutbound.getId());
                }
                storage.setCount(stock);
                result.add(storage);
                count -= stock;
            }
        }
        return result;
    }

    @Override
    public int countTotal(Date date) {
        return storeOutboundMapper.countTotal(date);
    }

    @Override
    public int importOutbound(List<Map<String, Object>> importInfo) {
        importInfo.forEach(item -> {
            StoreOutboundWrapper storeOutbound = new StoreOutboundWrapper();
            if (StringUtils.isNotBlank(String.valueOf(item.get("num")))) {
                Long id = selectStoreOutboundByNum(String.valueOf(item.get("num")).trim());
                if (id != null) {
                    storeOutbound.setId(id);
                }
            }
            storeOutbound.setNum(String.valueOf(item.getOrDefault("num","")));
            storeOutbound.setProductCount(String.valueOf(item.getOrDefault("productCount","")).trim());
            storeOutbound.setVomit(String.valueOf(item.getOrDefault("vomit","")).trim());
            storeOutbound.setGibberella(String.valueOf(item.getOrDefault("gibberella","")).trim());
            storeOutbound.setSieveFeeType(String.valueOf(item.getOrDefault("sieveFeeType","")).trim());
            storeOutbound.setSieveFee(String.valueOf(item.getOrDefault("sieveFee","")).trim());
            storeOutbound.setPackageCount(String.valueOf(item.getOrDefault("packageCount","")).trim());
            storeOutbound.setDropCount(String.valueOf(item.getOrDefault("dropCount","")).trim());
            storeOutbound.setLandTransportFee(String.valueOf(item.getOrDefault("landTransportFee","")).trim());
            storeOutbound.setBelongs(String.valueOf(item.getOrDefault("belongs","")).trim());
            storeOutbound.setOutboundType(String.valueOf(item.getOrDefault("outboundType","")).trim());
            if (StringUtils.isNotBlank(String.valueOf(item.get("outboundDate")))) {
                storeOutbound.setOutboundDate(DateUtils.parseDate(String.valueOf(item.get("outboundDate")).trim()));
            }
            if (StringUtils.isNotBlank(String.valueOf(item.get("inspectionDate")))) {
                storeOutbound.setInspectionDate(DateUtils.parseDate(String.valueOf(item.get("inspectionDate")).trim()));
            }
            if (StringUtils.isNotBlank(String.valueOf(item.get("principal")))) {
                storeOutbound.setPrincipal(Optional.of(userService.selectUserByUserName(String.valueOf(item.get("principal")).trim())).map(SysUser::getUserId).orElse(0L));
            }
            if (StringUtils.isNotBlank(String.valueOf(item.get("gibberellaPrincipal")))) {
                storeOutbound.setGibberellaPrincipal(Optional.of(userService.selectUserByUserName(String.valueOf(item.get("gibberellaPrincipal")).trim())).map(SysUser::getUserId).orElse(0L));
            }
            if (StringUtils.isNotBlank(String.valueOf(item.get("purchaseOrderId")))) {
                storeOutbound.setPurchaseOrderId(purchaseOrderService.selectPurchaseOrderByOrderNum(String.valueOf(item.get("purchaseOrderId")).trim()));
            }
            if (StringUtils.isNotBlank(String.valueOf(item.get("salesOrderId")))) {
                storeOutbound.setSalesOrderId(salesOrderService.selectSalesOrderListByOrderNum(String.valueOf(item.get("salesOrderId")).trim()));
            }
            if (StringUtils.isNotBlank(String.valueOf(item.get("storeUnit")))) {
                storeOutbound.setStoreUnitId(companyService.selectCompanyByName(String.valueOf(item.get("storeUnit")).trim()));
            }
            if (StringUtils.isNotBlank(String.valueOf(item.get("product")))) {
                storeOutbound.setProductId(productService.selectProductByName(String.valueOf(item.get("product")).trim()));
            }
            List<Map<String, String>> relMap = (List<Map<String, String>>) item.get("rel");
            List<StoreStorageWrapper> storeStorageWrappers = new ArrayList<>();
            storeOutbound.setStoreStorageList(storeStorageWrappers);
            relMap.forEach(rel -> {
                StoreStorageWrapper storageWrapper = new StoreStorageWrapper();
                storageWrapper.setId(storageService.selectStoreStorageByNum(String.valueOf(rel.get("storage"))));
                storageWrapper.setCount(Optional.of(rel).map(v-> v.get("count")).map(String::valueOf).map(Long::parseLong).orElse(0L));
                storeStorageWrappers.add(storageWrapper);
            });
            if (storeOutbound.getId() == null) {
                insertStoreOutbound(storeOutbound);
            } else {
                updateStoreOutbound(storeOutbound);
                String cacheKey = CacheConstants.CACHE_DIR + String.format("%s_%s", "StoreOutbound", storeOutbound.getId());
                redisCache.deleteObject(cacheKey);
            }
        });
        StreamUtil.listStream(redisCache.keys(CacheConstants.CACHE_LIST_DIR + String.format("list_%s_*", "StoreOutbound")))
                .forEach(redisCache::deleteObject);
        return importInfo.size();
    }

    @Override
    public  Long selectStoreOutboundByNum(String num) {
        return storeOutboundMapper.selectStoreOutboundByNum(num);
    }

    @Override
    public StoreOutboundWrapper wrapper(StoreOutbound storeOutbound) {
        StoreOutboundWrapper wrapper = new StoreOutboundWrapper();
        wrapper.copySource(storeOutbound);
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
        if (Objects.nonNull(wrapper.getProductId())) {
            wrapper.setProductInfo(productService.selectProductById(wrapper.getProductId()));
        }
        if (Objects.nonNull(wrapper.getGibberellaPrincipal())) {
            wrapper.setGibberellaPrincipalInfo(userService.selectUserById(wrapper.getGibberellaPrincipal()));
        }
        RelOutboundStorage relQuery = new RelOutboundStorage();
        relQuery.setOutboundId(wrapper.getId());
        List<RelOutboundStorage> relList = relOutboundStorageService.selectRelOutboundStorageList(relQuery);
        wrapper.setStoreStorageList(StreamUtil.listStream(relList)
                        .map(rel -> {
                            StoreStorageWrapper storageWrapper = storageService.wrapper(storageService.selectStoreStorageById(rel.getStorageId()));
                            storageWrapper.setCount(Optional.of(rel).map(RelOutboundStorage::getCount).map(Long::parseLong).orElse(0L));
                            return storageWrapper;
                        })
                .collect(Collectors.toList()));
        // 计算成本
        double cost = 0L;
        double sieveFeeCost = 0L;
        double weighingFeeCost = 0L;
        double packageFeeCost = 0L;
        double overFeeCost = 0L;
        double rentCost = 0L;
        double trailerCost = 0L;
        sieveFeeCost += FeeUtil.calculate(wrapper.getSieveFeeType(),
                Optional.of(wrapper).map(StoreOutboundWrapper::getSieveFee).map(Double::parseDouble).orElse(0.0),
                Optional.of(wrapper).map(StoreOutboundWrapper::getProductCount).map(Double::parseDouble).orElse(0.0));
        cost += sieveFeeCost;
        cost += Optional.of(wrapper).map(StoreOutboundWrapper::getLandTransportFee).map(Double::parseDouble).orElse(0.0);
        StoreAgreement agreementQuery = new StoreAgreement();
        agreementQuery.setStoreId(storeOutbound.getStoreUnitId());
        agreementQuery.setAgreementEndDate(storeOutbound.getOutboundDate());
        agreementQuery.setAgreementStartDate(storeOutbound.getOutboundDate());
        Optional<StoreAgreement> agreementOpt = StreamUtil.listStream(agreementService.selectStoreAgreementList(agreementQuery)).findFirst();
        if (agreementOpt.isPresent()) {
            StoreAgreement agreement = agreementOpt.get();
            weighingFeeCost += FeeUtil.calculate(
                    agreement.getWeighingFeeType(),
                    Optional.of(agreement).map(StoreAgreement::getWeighingFee).map(Double::parseDouble).orElse(0.0),
                    Optional.of(wrapper).map(StoreOutboundWrapper::getProductCount).map(Double::parseDouble).orElse(0.0));
            cost += weighingFeeCost;
            packageFeeCost += FeeUtil.calculate(
                    agreement.getPackageFeeType(),
                    Optional.of(agreement).map(StoreAgreement::getPackageFee).map(Double::parseDouble).orElse(0.0),
                    Optional.of(wrapper).map(StoreOutboundWrapper::getProductCount).map(Double::parseDouble).orElse(0.0),
                    Optional.of(wrapper).map(StoreOutboundWrapper::getPackageCount).map(Double::parseDouble).orElse(0.0));
            cost += packageFeeCost;
            trailerCost += Optional.of(wrapper).map(StoreOutboundWrapper::getSieveFee).map(Double::parseDouble).orElse(0.0);
            cost += trailerCost;
            // 计算超期费用
            if (agreement.getOverFee() != null && Optional.of(agreement).map(StoreAgreement::getOverFee).map(Double::parseDouble).orElse(0.0) != 0) {
                for (int i = 0; i < StreamUtil.listStream(wrapper.getStoreStorageList()).count(); i++) {
                    StoreStorageWrapper rel = wrapper.getStoreStorageList().get(i);
                    int overDays = (int) (((wrapper.getOutboundDate().getTime() - rel.getStorageDate().getTime()) / (24 * 60 * 60 * 1000)) - Integer.parseInt(agreement.getFreeDay()));
                    if (overDays > 0) {
                        overFeeCost += FeeUtil.calculate(
                                agreement.getOverFeeType(),
                                Optional.of(agreement).map(StoreAgreement::getOverFee).map(Double::parseDouble).orElse(0.0),
                                rel.getCount()) * overDays;
                    }
                    cost += overFeeCost;
                }
            }
            // 计算租金
            if (agreement.getRent() != null && Optional.of(agreement).map(StoreAgreement::getRent).map(Double::parseDouble).orElse(0.0) != 0) {
                StoreOutbound outboundQuery = new StoreOutbound();
                outboundQuery.setStoreUnitId(storeOutbound.getStoreUnitId());
                double outboundTotal = StreamUtil.listStream(selectStoreOutboundList(outboundQuery))
                        .map(StoreOutbound::getProductCount)
                        .mapToDouble(Double::parseDouble)
                        .sum();
                rentCost += (Optional.of(agreement).map(StoreAgreement::getRent).map(Double::parseDouble).orElse(0.0) / outboundTotal)
                        *
                        Optional.of(storeOutbound).map(StoreOutbound::getProductCount).map(Double::parseDouble).orElse(0.0);
                cost += rentCost;
            }
        }
        wrapper.setSieveFeeCost(sieveFeeCost);
        wrapper.setWeighingFeeCost(weighingFeeCost);
        wrapper.setPackageFeeCost(packageFeeCost);
        wrapper.setOverFeeCost(overFeeCost);
        wrapper.setRentCost(rentCost);
        wrapper.setTrailerCost(trailerCost);
        wrapper.setCost(cost);
        wrapper.setPayment(cost - rentCost);
        return wrapper;
    }

    /**
     * 查询出库
     *
     * @param id 出库主键
     * @return 出库
     */
    @Override
    public StoreOutbound selectStoreOutboundById(Long id) {
        return storeOutboundMapper.selectStoreOutboundById(id);
    }

    /**
     * 查询出库列表
     *
     * @param storeOutbound 出库
     * @return 出库
     */
    @Override
    public List<StoreOutbound> selectStoreOutboundList(StoreOutbound storeOutbound) {
        return storeOutboundMapper.selectStoreOutboundList(storeOutbound);
    }


    /**
     * 查询出库列表
     *
     * @param ids
     * @return 出库集合
     */
    @Override
    public List<StoreOutbound> selectStoreOutboundListByIds(Long[] ids) {
        return storeOutboundMapper.selectStoreOutboundListByIds(ids);
    }

    /**
     * 新增出库
     *
     * @param storeOutbound 出库
     * @return 结果
     */
    @Transient
    @Override
    public StoreOutboundWrapper insertStoreOutbound(StoreOutboundWrapper storeOutbound) {
        storeOutbound.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeOutbound.setCreateTime(DateUtils.getNowDate());
        storeOutbound.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeOutbound.setUpdateTime(DateUtils.getNowDate());
        storeOutboundMapper.insertStoreOutbound(storeOutbound);
        RelOutboundStorage relOutboundStorage = new RelOutboundStorage();
        relOutboundStorage.setOutboundId(storeOutbound.getId());
        for (StoreStorageWrapper wrapper : storeOutbound.getStoreStorageList()) {
            relOutboundStorage.setStorageId(wrapper.getId());
            relOutboundStorage.setCount(String.valueOf(wrapper.getCount()));
            relOutboundStorageService.insertRelOutboundStorage(relOutboundStorage);
        }
        PaymentBill paymentBill = new PaymentBill();
        paymentBill.setSourceId(storeOutbound.getId());
        paymentBill.setPaymentType("出库费用");
        paymentBillService.insertPaymentBill(paymentBill);
        return storeOutbound;
    }

    /**
     * 修改出库
     *
     * @param storeOutbound 出库
     * @return 结果
     */
    @Transient
    @Override
    public StoreOutboundWrapper updateStoreOutbound(StoreOutboundWrapper storeOutbound) {
        storeOutbound.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        storeOutbound.setUpdateTime(DateUtils.getNowDate());
        storeOutboundMapper.updateStoreOutbound(storeOutbound);
        relOutboundStorageService.deleteRelOutboundStorageByOutboundId(storeOutbound.getId());
        RelOutboundStorage relOutboundStorage = new RelOutboundStorage();
        relOutboundStorage.setOutboundId(storeOutbound.getId());
        for (StoreStorageWrapper wrapper : storeOutbound.getStoreStorageList()) {
            relOutboundStorage.setStorageId(wrapper.getId());
            relOutboundStorage.setCount(String.valueOf(wrapper.getCount()));
            relOutboundStorageService.insertRelOutboundStorage(relOutboundStorage);
        }
        return storeOutbound;
    }

    /**
     * 批量删除出库
     *
     * @param ids 需要删除的出库主键
     * @return 结果
     */
    @Transient
    @Override
    public int deleteStoreOutboundByIds(Long[] ids) {
        Long[] paymentIds = Stream.of(ids)
                .flatMap(id -> {
                    PaymentBill paymentQuery = new PaymentBill();
                    paymentQuery.setSourceId(id);
                    return StreamUtil.listStream(paymentBillService.selectPaymentBillList(paymentQuery));
                })
                .map(PaymentBill::getId)
                .toArray(Long[]::new);
        paymentBillService.deletePaymentBillByIds(paymentIds);
        relOutboundStorageService.deleteRelOutboundStorageByOutboundIds(ids);
        return storeOutboundMapper.deleteStoreOutboundByIds(ids);
    }

    /**
     * 删除出库信息
     *
     * @param id 出库主键
     * @return 结果
     */
    @Transient
    @Override
    public int deleteStoreOutboundById(Long id) {
        PaymentBill paymentQuery = new PaymentBill();
        paymentQuery.setSourceId(id);
        Long[] paymentIds = StreamUtil.listStream(paymentBillService.selectPaymentBillList(paymentQuery))
                .map(PaymentBill::getId)
                .toArray(Long[]::new);
        paymentBillService.deletePaymentBillByIds(paymentIds);
        relOutboundStorageService.deleteRelOutboundStorageByOutboundId(id);
        return storeOutboundMapper.deleteStoreOutboundById(id);
    }

}
