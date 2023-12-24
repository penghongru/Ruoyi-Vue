package com.ruoyi.transport.service.impl;

import com.ruoyi.basic.service.ICompanyService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.RequestThreadLocalUtil;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.finance.domain.PaymentBill;
import com.ruoyi.finance.service.IPaymentBillService;
import com.ruoyi.purchase.service.IPurchaseOrderService;
import com.ruoyi.sell.domain.SalesOrderDetail;
import com.ruoyi.sell.service.ISalesOrderDetailService;
import com.ruoyi.sell.service.ISalesOrderService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.transport.domain.LandTransport;
import com.ruoyi.transport.domain.LandTransportWrapper;
import com.ruoyi.transport.domain.SeaTransport;
import com.ruoyi.transport.mapper.LandTransportMapper;
import com.ruoyi.transport.service.IContainerService;
import com.ruoyi.transport.service.ILandTransportService;
import com.ruoyi.transport.service.ISeaTransportService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.beans.Transient;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;

/**
 * 陆运Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-21
 */
@Service
public class LandTransportServiceImpl implements ILandTransportService {
    @Resource
    private LandTransportMapper landTransportMapper;

    @Resource
    private IPurchaseOrderService purchaseOrderService;

    @Resource
    private ISalesOrderService salesOrderService;

    @Resource
    private ICompanyService companyService;

    @Resource
    private ISysUserService sysUserService;

    @Resource
    private IContainerService containerService;

    @Resource
    private ISalesOrderDetailService salesOrderDetailService;

    @Resource
    private ISeaTransportService seaTransportService;

    @Resource
    private IPaymentBillService paymentBillService;

    @Override
    public LandTransportWrapper wrapper(LandTransport landTransport) {
        LandTransportWrapper wrapper = new LandTransportWrapper();
        wrapper.copySource(landTransport);
        if (Objects.nonNull(wrapper.getPurchaseOrderId())) {
            wrapper.setPurchaseOrderInfo(purchaseOrderService.wrapper(purchaseOrderService.selectPurchaseOrderById(wrapper.getPurchaseOrderId())));
        }
        if (Objects.nonNull(wrapper.getSalesOrderId())) {
            wrapper.setSalesOrderInfo(salesOrderService.wrapper(salesOrderService.selectSalesOrderById(wrapper.getSalesOrderId())));
        }
        if (Objects.nonNull(wrapper.getFleetId())) {
            wrapper.setFleetInfo(companyService.wrapper(companyService.selectCompanyById(wrapper.getFleetId())));
        }
        if (Objects.nonNull(wrapper.getContainerId())) {
            wrapper.setContainerInfo(containerService.selectContainerById(wrapper.getContainerId()));
        }
        if (Objects.nonNull(wrapper.getPrincipal())) {
            wrapper.setPrincipalInfo(sysUserService.selectUserById(wrapper.getPrincipal()));
        }
        if (Objects.nonNull(wrapper.getStartStoreId())) {
            wrapper.setStartStoreInfo(companyService.wrapper(companyService.selectCompanyById(wrapper.getStartStoreId())));
        }
        if (Objects.nonNull(wrapper.getStartPortId())) {
            wrapper.setStartPortInfo(companyService.wrapper(companyService.selectCompanyById(wrapper.getStartPortId())));
        }
        if (Objects.nonNull(wrapper.getTargetStoreId())) {
            wrapper.setTargetStoreInfo(companyService.wrapper(companyService.selectCompanyById(wrapper.getTargetStoreId())));
        }
        if (Objects.nonNull(wrapper.getTargetPortId())) {
            wrapper.setTargetPortInfo(companyService.wrapper(companyService.selectCompanyById(wrapper.getTargetPortId())));
        }
        calculateCost(wrapper);
        return wrapper;
    }

    private void calculateCost(LandTransportWrapper wrapper) {
        LandTransportWrapper.LandTransportFeeCost feeCost = new LandTransportWrapper.LandTransportFeeCost();
        if (Objects.nonNull(wrapper.getFreightFee())) {
            double freightFee = calculateTypeFee(wrapper.getFreightFeeType(), Optional.of(wrapper).map(LandTransport::getFreightFee).map(Double::parseDouble).orElse(0.0), 1, 1);
            feeCost.setFleetFeeCost(freightFee);
            feeCost.setCost(feeCost.getCost() + feeCost.getFleetFeeCost());
        }
        if (Objects.nonNull(wrapper.getTrainLeather())) {
            feeCost.setTrainLeatherCost(Optional.of(wrapper).map(LandTransport::getTrainLeather).map(Double::parseDouble).orElse(0.0));
            feeCost.setCost(feeCost.getCost() + feeCost.getTrainLeatherCost());
        }
        if (Objects.nonNull(wrapper.getPackageFee())) {
            feeCost.setPackageFeeCost(Optional.of(wrapper).map(LandTransport::getPackageFee).map(Double::parseDouble).orElse(0.0));
            feeCost.setCost(feeCost.getCost() + feeCost.getPackageFeeCost());
        }
        if (Objects.nonNull(wrapper.getUnloadFee())) {
            feeCost.setUnloadFeeCost(Optional.of(wrapper).map(LandTransport::getUnloadFee).map(Double::parseDouble).orElse(0.0));
            feeCost.setCost(feeCost.getCost() + feeCost.getUnloadFeeCost());
        }
        if (Objects.nonNull(wrapper.getExtFee())) {
            feeCost.setExtFeeCost(Optional.of(wrapper).map(LandTransport::getExtFee).map(Double::parseDouble).orElse(0.0));
            feeCost.setCost(feeCost.getCost() + feeCost.getExtFeeCost());
        }
        LandTransportServiceImpl.initFee initFee = new LandTransportServiceImpl.initFee();
        initFee.unitCount = wrapper.getContainerInfo().getProductCount();
        initFee.costGet = feeCost::getCost;
        initFee.costSet = feeCost::setCost;
        initFee.northCostGet = feeCost::getNorthCost;
        initFee.northCostSet = feeCost::setNorthCost;
        initFee.southCostGet = feeCost::getSouthCost;
        initFee.southCostSet = feeCost::setSouthCost;
        calculateFee(
                initFee,
                wrapper.getStartPortChargeFeeBelongs(),
                wrapper.getStartPortChargeFeeType(),
                wrapper.getStartPortChargeFee(),
                feeCost::setNorthStartPortChargeCost,
                feeCost::setSouthStartPortChargeCost);
        calculateFee(
                initFee,
                wrapper.getStartPortBillFeeBelongs(),
                wrapper.getStartPortBillFeeType(),
                wrapper.getStartPortBillFee(),
                feeCost::setNorthStartPortBillCost,
                feeCost::setSouthStartPortBillCost);
        calculateFee(
                initFee,
                wrapper.getStartPortOrderFeeBelongs(),
                wrapper.getStartPortOrderFeeType(),
                wrapper.getStartPortOrderFee(),
                feeCost::setNorthStartPortOrderCost,
                feeCost::setSouthStartPortOrderCost);
        calculateFee(
                initFee,
                wrapper.getStartPortInvoiceFeeBelongs(),
                wrapper.getStartPortInvoiceFeeType(),
                wrapper.getStartPortInvoiceFee(),
                feeCost::setNorthStartPortInvoiceCost,
                feeCost::setSouthStartPortInvoiceCost);
        calculateFee(
                initFee,
                wrapper.getStartPortPoundFeeBelongs(),
                wrapper.getStartPortPoundFeeType(),
                wrapper.getStartPortPoundFee(),
                feeCost::setNorthStartPortPoundCost,
                feeCost::setSouthStartPortPoundCost);
        calculateFee(
                initFee,
                wrapper.getStartPortWashFeeBelongs(),
                wrapper.getStartPortWashFeeType(),
                wrapper.getStartPortWashFee(),
                feeCost::setNorthStartPortWashCost,
                feeCost::setSouthStartPortWashCost);
        calculateFee(
                initFee,
                wrapper.getStartPortFixFeeBelongs(),
                wrapper.getStartPortFixFeeType(),
                wrapper.getStartPortFixFee(),
                feeCost::setNorthStartPortFixCost,
                feeCost::setSouthStartPortFixCost);
        calculateFee(
                initFee,
                wrapper.getStartPortExtFeeBelongs(),
                wrapper.getStartPortExtFeeType(),
                wrapper.getStartPortExtFee(),
                feeCost::setNorthStartPortExtCost,
                feeCost::setSouthStartPortExtCost);
        calculateFee(
                initFee,
                wrapper.getTargetPortChargeFeeBelongs(),
                wrapper.getTargetPortChargeFeeType(),
                wrapper.getTargetPortChargeFee(),
                feeCost::setNorthTargetPortChargeCost,
                feeCost::setSouthTargetPortChargeCost);
        calculateFee(
                initFee,
                wrapper.getTargetPortBillFeeBelongs(),
                wrapper.getTargetPortBillFeeType(),
                wrapper.getTargetPortBillFee(),
                feeCost::setNorthTargetPortBillCost,
                feeCost::setSouthTargetPortBillCost);
        calculateFee(
                initFee,
                wrapper.getTargetPortOrderFeeBelongs(),
                wrapper.getTargetPortOrderFeeType(),
                wrapper.getTargetPortOrderFee(),
                feeCost::setNorthTargetPortOrderCost,
                feeCost::setSouthTargetPortOrderCost);
        calculateFee(
                initFee,
                wrapper.getTargetPortInvoiceFeeBelongs(),
                wrapper.getTargetPortInvoiceFeeType(),
                wrapper.getTargetPortInvoiceFee(),
                feeCost::setNorthTargetPortInvoiceCost,
                feeCost::setSouthTargetPortInvoiceCost);
        calculateFee(
                initFee,
                wrapper.getTargetPortPoundFeeBelongs(),
                wrapper.getTargetPortPoundFeeType(),
                wrapper.getTargetPortPoundFee(),
                feeCost::setNorthTargetPortPoundCost,
                feeCost::setSouthTargetPortPoundCost);
        calculateFee(
                initFee,
                wrapper.getTargetPortWashFeeBelongs(),
                wrapper.getTargetPortWashFeeType(),
                wrapper.getTargetPortWashFee(),
                feeCost::setNorthTargetPortWashCost,
                feeCost::setSouthTargetPortWashCost);
        calculateFee(
                initFee,
                wrapper.getTargetPortFixFeeBelongs(),
                wrapper.getTargetPortFixFeeType(),
                wrapper.getTargetPortFixFee(),
                feeCost::setNorthTargetPortFixCost,
                feeCost::setSouthTargetPortFixCost);
        calculateFee(
                initFee,
                wrapper.getTargetPortReturnFeeBelongs(),
                wrapper.getTargetPortReturnFeeType(),
                wrapper.getTargetPortReturnFee(),
                feeCost::setNorthTargetPortReturnCost,
                feeCost::setSouthTargetPortReturnCost);
        calculateFee(
                initFee,
                wrapper.getTargetPortThcFeeBelongs(),
                wrapper.getTargetPortThcFeeType(),
                wrapper.getTargetPortThcFee(),
                feeCost::setNorthTargetPortThcCost,
                feeCost::setSouthTargetPortThcCost);
        calculateFee(
                initFee,
                wrapper.getTargetPortInfoFeeBelongs(),
                wrapper.getTargetPortInfoFeeType(),
                wrapper.getTargetPortInfoFee(),
                feeCost::setNorthTargetPortInfoCost,
                feeCost::setSouthTargetPortInfoCost);
        calculateFee(
                initFee,
                wrapper.getTargetPortExtFeeBelongs(),
                wrapper.getTargetPortExtFeeType(),
                wrapper.getTargetPortExtFee(),
                feeCost::setNorthTargetPortExtCost,
                feeCost::setSouthTargetPortExtCost);
        SalesOrderDetail salesOrderDetailQuery = new SalesOrderDetail();
        salesOrderDetailQuery.setShipPackageId(wrapper.getId());
        Optional<SalesOrderDetail> firstOpt = StreamUtil.listStream(salesOrderDetailService.selectSalesOrderDetailList(salesOrderDetailQuery)).findFirst();
        if (firstOpt.isPresent()) {
            long pickTime = firstOpt.get().getPickDate().getTime();
            long unloadTime = wrapper.getContainerInfo().getUnloadDate().getTime();
            SeaTransport seaTransport = seaTransportService.selectSeaTransportById(wrapper.getContainerInfo().getSeaTransportId());
            if (seaTransport != null && seaTransport.getFreeDays() != null && Optional.of(seaTransport).map(SeaTransport::getFreeDays).map(Double::parseDouble).orElse(0.0) != 0.0) {
                long overDays = ((pickTime - unloadTime) / (24 * 60 * 60 * 1000)) - Optional.of(seaTransport).map(SeaTransport::getFreeDays).map(Long::parseLong).orElse(0L) ;
                if (overDays > 0) {
                    calculateFee(
                            initFee,
                            wrapper.getTargetPortDelayFeeBelongs(),
                            wrapper.getTargetPortDelayFeeType(),
                            wrapper.getTargetPortDelayFee(),
                            feeCost::setNorthTargetPortDelayCost,
                            feeCost::setSouthTargetPortDelayCost,(int) overDays);
                }
            }
        }
        wrapper.setFeeCost(feeCost);
    }

    private void calculateFee(LandTransportServiceImpl.initFee initFee, String belongs, String type, String fee, ContainerServiceImpl.FeeSet northSet, ContainerServiceImpl.FeeSet southSet) {
        calculateFee(initFee, belongs, type, fee, northSet, southSet, 1);
    }

    private void calculateFee(LandTransportServiceImpl.initFee initFee, String belongs, String type, String fee, ContainerServiceImpl.FeeSet northSet, ContainerServiceImpl.FeeSet southSet, int days) {
        calculateFee(
                belongs,
                type,
                fee,
                initFee.unitCount,
                initFee.costGet,
                initFee.costSet,
                initFee.northCostGet,
                initFee.northCostSet,
                initFee.southCostGet,
                initFee.southCostSet,
                northSet,
                southSet, days);
    }

    private void calculateFee(String belongs,
                              String type,
                              String fee,
                              String unitCount,
                              ContainerServiceImpl.FeeGet costGet,
                              ContainerServiceImpl.FeeSet costSet,
                              ContainerServiceImpl.FeeGet northCostGet,
                              ContainerServiceImpl.FeeSet northCostSet,
                              ContainerServiceImpl.FeeGet southCostGet,
                              ContainerServiceImpl.FeeSet southCostSet,
                              ContainerServiceImpl.FeeSet northSet,
                              ContainerServiceImpl.FeeSet southSet, int days) {
        double result = 0.0;
        if (StringUtils.isAnyEmpty(belongs,type,fee,unitCount)) {
            return;
        }
        switch (belongs) {
            case "南方":
                result = calculateTypeFeeOrigin(type, fee, unitCount, days);
                northSet.set(result);
                costSet.set(costGet.get() + result);
                northCostSet.set(northCostGet.get() + result);
                break;
            case "北方":
                result = calculateTypeFeeOrigin(type, fee, unitCount, days);
                southSet.set(result);
                costSet.set(costGet.get() + result);
                southCostSet.set(southCostGet.get() + result);
                break;
            default:
                break;
        }
    }

    private double calculateTypeFeeOrigin(String type, String fee, String count, int days) {
        return calculateTypeFee(type, Optional.of(fee).map(Double::parseDouble).orElse(0.0), Optional.of(count).map(Double::parseDouble).orElse(0.0), days);
    }

    private double calculateTypeFee(String type, double fee, double count, int days) {
        switch (type) {
            case "每箱":
            case "固定值":
                return fee * days;
            case "每吨":
                return fee * count * days;
            default:
                return 0.0;
        }
    }

    public interface FeeGet {
        double get();
    }

    public interface FeeSet {
        void set(double fee);
    }

    public static class initFee {
        private String unitCount;
        private ContainerServiceImpl.FeeGet costGet;
        private ContainerServiceImpl.FeeSet costSet;
        private ContainerServiceImpl.FeeGet northCostGet;
        private ContainerServiceImpl.FeeSet northCostSet;
        private ContainerServiceImpl.FeeGet southCostGet;
        private ContainerServiceImpl.FeeSet southCostSet;

        public String getUnitCount() {
            return unitCount;
        }

        public void setUnitCount(String unitCount) {
            this.unitCount = unitCount;
        }

        public ContainerServiceImpl.FeeGet getCostGet() {
            return costGet;
        }

        public void setCostGet(ContainerServiceImpl.FeeGet costGet) {
            this.costGet = costGet;
        }

        public ContainerServiceImpl.FeeSet getCostSet() {
            return costSet;
        }

        public void setCostSet(ContainerServiceImpl.FeeSet costSet) {
            this.costSet = costSet;
        }

        public ContainerServiceImpl.FeeGet getNorthCostGet() {
            return northCostGet;
        }

        public void setNorthCostGet(ContainerServiceImpl.FeeGet northCostGet) {
            this.northCostGet = northCostGet;
        }

        public ContainerServiceImpl.FeeSet getNorthCostSet() {
            return northCostSet;
        }

        public void setNorthCostSet(ContainerServiceImpl.FeeSet northCostSet) {
            this.northCostSet = northCostSet;
        }

        public ContainerServiceImpl.FeeGet getSouthCostGet() {
            return southCostGet;
        }

        public void setSouthCostGet(ContainerServiceImpl.FeeGet southCostGet) {
            this.southCostGet = southCostGet;
        }

        public ContainerServiceImpl.FeeSet getSouthCostSet() {
            return southCostSet;
        }

        public void setSouthCostSet(ContainerServiceImpl.FeeSet southCostSet) {
            this.southCostSet = southCostSet;
        }
    }



    /**
     * 查询陆运
     * 
     * @param id 陆运主键
     * @return 陆运
     */
    @Override
    public LandTransport selectLandTransportById(Long id) {
        return landTransportMapper.selectLandTransportById(id);
    }

    /**
     * 查询陆运列表
     * 
     * @param landTransport 陆运
     * @return 陆运
     */
    @Override
    public List<LandTransport> selectLandTransportList(LandTransport landTransport) {
        return landTransportMapper.selectLandTransportList(landTransport);
    }


    /**
     * 查询陆运列表
     *
     * @param  ids
     * @return 陆运集合
     */
    @Override
    public List<LandTransport> selectLandTransportListByIds(Long[] ids){
        return landTransportMapper.selectLandTransportListByIds(ids);
    }

    /**
     * 新增陆运
     * 
     * @param landTransport 陆运
     * @return 结果
     */
    @Transient
    @Override
    public LandTransport insertLandTransport(LandTransport landTransport) {
        landTransport.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        landTransport.setCreateTime(DateUtils.getNowDate());
        landTransport.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        landTransport.setUpdateTime(DateUtils.getNowDate());
        landTransportMapper.insertLandTransport(landTransport);
        PaymentBill paymentBill = new PaymentBill();
        paymentBill.setSourceId(landTransport.getId());
        paymentBill.setPaymentType("陆运费用");
        paymentBillService.insertPaymentBill(paymentBill);
        return landTransport;
    }

    /**
     * 修改陆运
     * 
     * @param landTransport 陆运
     * @return 结果
     */
    @Override
    public LandTransport updateLandTransport(LandTransport landTransport) {
        landTransport.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        landTransport.setUpdateTime(DateUtils.getNowDate());
        landTransportMapper.updateLandTransport(landTransport);
        return landTransport;
    }

    /**
     * 批量删除陆运
     * 
     * @param ids 需要删除的陆运主键
     * @return 结果
     */
    @Transient
    @Override
    public int deleteLandTransportByIds(Long[] ids) {
        Long[] paymentIds = Stream.of(ids)
                .flatMap(id -> {
                    PaymentBill paymentQuery = new PaymentBill();
                    paymentQuery.setSourceId(id);
                    return StreamUtil.listStream(paymentBillService.selectPaymentBillList(paymentQuery));
                })
                .map(PaymentBill::getId)
                .toArray(Long[]::new);
        paymentBillService.deletePaymentBillByIds(paymentIds);
        return landTransportMapper.deleteLandTransportByIds(ids);
    }

    /**
     * 删除陆运信息
     * 
     * @param id 陆运主键
     * @return 结果
     */
    @Transient
    @Override
    public int deleteLandTransportById(Long id) {
        PaymentBill paymentQuery = new PaymentBill();
        paymentQuery.setSourceId(id);
        Long[] paymentIds = StreamUtil.listStream(paymentBillService.selectPaymentBillList(paymentQuery))
                .map(PaymentBill::getId)
                .toArray(Long[]::new);
        paymentBillService.deletePaymentBillByIds(paymentIds);
        return landTransportMapper.deleteLandTransportById(id);
    }

    @Override
    public int countTotal(Date date) {
        return landTransportMapper.countTotal(date);
    }

    @Override
    public Long selectLandTransportByNum(String num) {
        return landTransportMapper.selectLandTransportByNum(num);
    }
}
