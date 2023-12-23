package com.ruoyi.store.service.impl;

import java.beans.Transient;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.ruoyi.basic.service.ICompanyService;
import com.ruoyi.basic.service.IProductService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.finance.domain.PaymentBill;
import com.ruoyi.finance.service.IPaymentBillService;
import com.ruoyi.purchase.service.IPurchaseOrderService;
import com.ruoyi.sell.service.ISalesOrderService;
import com.ruoyi.store.domain.RelOutboundStorage;
import com.ruoyi.store.domain.StoreStorageWrapper;
import com.ruoyi.store.service.IRelOutboundStorageService;
import com.ruoyi.store.service.IStoreOutboundService;
import com.ruoyi.store.service.IStoreUnitService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.transport.service.IFleetService;
import com.ruoyi.utils.FeeUtil;
import org.springframework.stereotype.Service;
import com.ruoyi.store.mapper.StoreStorageMapper;
import com.ruoyi.store.domain.StoreStorage;
import com.ruoyi.store.service.IStoreStorageService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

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
        wrapper.setRelStoreOutboundList(StreamUtil.listStream(relOutboundStorageService.selectRelOutboundStorageList(relQuery))
                .map(RelOutboundStorage::getOutboundId)
                .map(storeOutboundService::selectStoreOutboundById)
                .collect(Collectors.toList()));
        wrapper.setStock(Long.parseLong(wrapper.getProductCount()) - wrapper.getRelStoreOutboundList().stream().mapToLong(outbound -> Long.parseLong(outbound.getProductCount())).sum());
        // 计算成本
        double cost = 0L;
        double poundFeeCost = 0L;
        double sieveFeeCost = 0L;
        poundFeeCost += FeeUtil.calculate(wrapper.getPoundFeeType(), Double.parseDouble(wrapper.getPoundFee()), Double.parseDouble(wrapper.getProductCount()));
        sieveFeeCost += FeeUtil.calculate(wrapper.getSieveFeeType(), Double.parseDouble(wrapper.getSieveFee()), Double.parseDouble(wrapper.getProductCount()));
        cost += poundFeeCost;
        cost += sieveFeeCost;
        cost -= Double.parseDouble(wrapper.getDropDeduction());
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
}
