package com.ruoyi.finance.service.impl;

import com.ruoyi.basic.domain.Company;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.RequestThreadLocalUtil;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.finance.domain.PaymentBill;
import com.ruoyi.finance.domain.PaymentBillWrapper;
import com.ruoyi.finance.domain.ReceiveAccountDetail;
import com.ruoyi.finance.mapper.PaymentBillMapper;
import com.ruoyi.finance.service.IPaymentBillService;
import com.ruoyi.finance.service.IReceiveAccountDetailService;
import com.ruoyi.purchase.domain.PurchaseOrder;
import com.ruoyi.purchase.domain.PurchaseOrderWrapper;
import com.ruoyi.purchase.service.IPurchaseOrderService;
import com.ruoyi.store.domain.StoreOutbound;
import com.ruoyi.store.domain.StoreOutboundWrapper;
import com.ruoyi.store.domain.StoreStorage;
import com.ruoyi.store.domain.StoreStorageWrapper;
import com.ruoyi.store.service.IStoreOutboundService;
import com.ruoyi.store.service.IStoreStorageService;
import com.ruoyi.transport.domain.LandTransport;
import com.ruoyi.transport.domain.LandTransportWrapper;
import com.ruoyi.transport.domain.SeaTransport;
import com.ruoyi.transport.domain.SeaTransportWrapper;
import com.ruoyi.transport.service.ILandTransportService;
import com.ruoyi.transport.service.ISeaTransportService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

/**
 * 付款单Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-23
 */
@Service
public class PaymentBillServiceImpl implements IPaymentBillService {
    @Resource
    private PaymentBillMapper paymentBillMapper;

    @Resource
    private IPurchaseOrderService purchaseOrderService;

    @Resource
    private IStoreStorageService storageService;

    @Resource
    private IStoreOutboundService outboundService;

    @Resource
    private ILandTransportService landTransportService;

    @Resource
    private ISeaTransportService seaTransportService;

    @Resource
    private IReceiveAccountDetailService accountDetailService;

    @Override
    public PaymentBillWrapper wrapper(PaymentBill paymentBill) {
        PaymentBillWrapper wrapper = new PaymentBillWrapper();
        wrapper.copySource(paymentBill);
        switch (wrapper.getPaymentType()) {
            case "采购费用":
                wrapper.setPurchaseOrderInfo(purchaseOrderService.wrapper(purchaseOrderService.selectPurchaseOrderById(wrapper.getSourceId())));
                wrapper.setSourceNum(Optional.of(wrapper).map(PaymentBillWrapper::getPurchaseOrderInfo).map(PurchaseOrder::getOrderNum).orElse(""));
                wrapper.setSourceCompanyName(Optional.of(wrapper).map(PaymentBillWrapper::getPurchaseOrderInfo).map(PurchaseOrderWrapper::getSupplierInfo).map(Company::getName).orElse(""));
                break;
            case "入库费用":
                wrapper.setStoreStorageInfo(storageService.wrapper(storageService.selectStoreStorageById(wrapper.getSourceId())));
                wrapper.setSourceNum(Optional.of(wrapper).map(PaymentBillWrapper::getStoreStorageInfo).map(StoreStorage::getNum).orElse(""));
                wrapper.setSourceCompanyName(Optional.of(wrapper).map(PaymentBillWrapper::getStoreStorageInfo).map(StoreStorageWrapper::getStoreUnitInfo).map(Company::getName).orElse(""));
                break;
            case "出库费用":
                wrapper.setStoreOutboundInfo(outboundService.wrapper(outboundService.selectStoreOutboundById(wrapper.getSourceId())));
                wrapper.setSourceNum(Optional.of(wrapper).map(PaymentBillWrapper::getStoreOutboundInfo).map(StoreOutbound::getNum).orElse(""));
                wrapper.setSourceCompanyName(Optional.of(wrapper).map(PaymentBillWrapper::getStoreOutboundInfo).map(StoreOutboundWrapper::getStoreUnitInfo).map(Company::getName).orElse(""));
                break;
            case "陆运费用":
                wrapper.setLandTransportInfo(landTransportService.wrapper(landTransportService.selectLandTransportById(wrapper.getSourceId())));
                wrapper.setSourceNum(Optional.of(wrapper).map(PaymentBillWrapper::getLandTransportInfo).map(LandTransport::getNum).orElse(""));
                wrapper.setSourceCompanyName(Optional.of(wrapper).map(PaymentBillWrapper::getLandTransportInfo).map(LandTransportWrapper::getFleetInfo).map(Company::getName).orElse(""));
                break;
            case "海运费用":
                wrapper.setSeaTransportInfo(seaTransportService.wrapper(seaTransportService.selectSeaTransportById(wrapper.getSourceId())));
                wrapper.setSourceNum(Optional.of(wrapper).map(PaymentBillWrapper::getSeaTransportInfo).map(SeaTransport::getVoyage).orElse(""));
                wrapper.setSourceCompanyName(Optional.of(wrapper).map(PaymentBillWrapper::getSeaTransportInfo).map(SeaTransportWrapper::getShipCompanyInfo).map(Company::getName).orElse(""));
                break;
            default:
                break;
        }
        ReceiveAccountDetail detailQuery = new ReceiveAccountDetail();
        detailQuery.setPaymentId(wrapper.getId());
        wrapper.setPaymentValue(String.valueOf(StreamUtil.listStream(accountDetailService.selectReceiveAccountDetailList(detailQuery))
                .map(ReceiveAccountDetail::getPayment)
                .mapToDouble(Double::parseDouble)
                .sum()));
        return wrapper;
    }


    /**
     * 查询付款单
     * 
     * @param id 付款单主键
     * @return 付款单
     */
    @Override
    public PaymentBill selectPaymentBillById(Long id) {
        return paymentBillMapper.selectPaymentBillById(id);
    }

    /**
     * 查询付款单列表
     * 
     * @param paymentBill 付款单
     * @return 付款单
     */
    @Override
    public List<PaymentBill> selectPaymentBillList(PaymentBill paymentBill) {
        return paymentBillMapper.selectPaymentBillList(paymentBill);
    }


    /**
     * 查询付款单列表
     *
     * @param  ids
     * @return 付款单集合
     */
    @Override
    public List<PaymentBill> selectPaymentBillListByIds(Long[] ids){
        return paymentBillMapper.selectPaymentBillListByIds(ids);
    }

    /**
     * 新增付款单
     * 
     * @param paymentBill 付款单
     * @return 结果
     */
    @Override
    public PaymentBill insertPaymentBill(PaymentBill paymentBill) {
        paymentBill.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        paymentBill.setCreateTime(DateUtils.getNowDate());
        paymentBill.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        paymentBill.setUpdateTime(DateUtils.getNowDate());
        paymentBillMapper.insertPaymentBill(paymentBill);
        return paymentBill;
    }

    /**
     * 修改付款单
     * 
     * @param paymentBill 付款单
     * @return 结果
     */
    @Override
    public PaymentBill updatePaymentBill(PaymentBill paymentBill) {
        paymentBill.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        paymentBill.setUpdateTime(DateUtils.getNowDate());
        paymentBillMapper.updatePaymentBill(paymentBill);
        return paymentBill;
    }

    /**
     * 批量删除付款单
     * 
     * @param ids 需要删除的付款单主键
     * @return 结果
     */
    @Override
    public int deletePaymentBillByIds(Long[] ids) {
        return paymentBillMapper.deletePaymentBillByIds(ids);
    }

    /**
     * 删除付款单信息
     * 
     * @param id 付款单主键
     * @return 结果
     */
    @Override
    public int deletePaymentBillById(Long id) {
        return paymentBillMapper.deletePaymentBillById(id);
    }
}
