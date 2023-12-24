package com.ruoyi.transport.service.impl;

import com.ruoyi.basic.service.ICompanyService;
import com.ruoyi.basic.service.IProductService;
import com.ruoyi.common.constant.CacheConstants;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.RequestThreadLocalUtil;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.sell.domain.SalesOrderDetail;
import com.ruoyi.sell.service.ISalesOrderDetailService;
import com.ruoyi.store.service.IStoreOutboundService;
import com.ruoyi.store.service.IStoreStorageService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.transport.domain.Container;
import com.ruoyi.transport.domain.ContainerWrapper;
import com.ruoyi.transport.domain.SeaTransport;
import com.ruoyi.transport.mapper.ContainerMapper;
import com.ruoyi.transport.service.IContainerService;
import com.ruoyi.transport.service.ILandTransportService;
import com.ruoyi.transport.service.ISeaTransportService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;

/**
 * 集装箱Service业务层处理
 *
 * @author hongru
 * @date 2023-12-21
 */
@Service
public class ContainerServiceImpl implements IContainerService {
    @Resource
    private ContainerMapper containerMapper;

    @Resource
    private ICompanyService companyService;

    @Resource
    private ISysUserService userService;

    @Resource
    private IStoreStorageService storageService;

    @Resource
    private IStoreOutboundService outboundService;

    @Resource
    private IProductService productService;

    @Resource
    private ILandTransportService landTransportService;

    @Resource
    private ISeaTransportService seaTransportService;

    @Resource
    private ISalesOrderDetailService salesOrderDetailService;

    @Resource
    private RedisCache redisCache;

    @Override
    public ContainerWrapper wrapper(Container container) {
        ContainerWrapper wrapper = new ContainerWrapper();
        wrapper.copySource(container);
        if (Objects.nonNull(wrapper.getProductId())) {
            wrapper.setProductInfo(productService.selectProductById(wrapper.getProductId()));
        }
        if (Objects.nonNull(wrapper.getOutboundId())) {
            wrapper.setOutboundInfo(outboundService.wrapper(outboundService.selectStoreOutboundById(wrapper.getOutboundId())));
        }
        if (Objects.nonNull(wrapper.getPackagePrincipal())) {
            wrapper.setPackagePrincipalInfo(userService.selectUserById(wrapper.getPackagePrincipal()));
        }
        if (Objects.nonNull(wrapper.getInspectPrincipal())) {
            wrapper.setInspectPrincipalInfo(userService.selectUserById(wrapper.getInspectPrincipal()));
        }
        if (Objects.nonNull(wrapper.getStartStoreId())) {
            wrapper.setStartStoreInfo(companyService.wrapper(companyService.selectCompanyById(wrapper.getStartStoreId())));
        }
        if (Objects.nonNull(wrapper.getStartPortPoundPrincipal())) {
            wrapper.setStartPortPoundPrincipalInfo(userService.selectUserById(wrapper.getStartPortPoundPrincipal()));
        }
        if (Objects.nonNull(wrapper.getStartPortId())) {
            wrapper.setStartPortInfo(companyService.wrapper(companyService.selectCompanyById(wrapper.getStartPortId())));
        }
        if (Objects.nonNull(wrapper.getTargetPortId())) {
            wrapper.setTargetPortInfo(companyService.wrapper(companyService.selectCompanyById(wrapper.getTargetPortId())));
        }
        if (Objects.nonNull(wrapper.getTargetPortPoundPrincipal())) {
            wrapper.setTargetPortPoundPrincipalInfo(userService.selectUserById(wrapper.getTargetPortPoundPrincipal()));
        }
        if (Objects.nonNull(wrapper.getUnloadPrincipal())) {
            wrapper.setUnloadPrincipalInfo(userService.selectUserById(wrapper.getUnloadPrincipal()));
        }
        if (Objects.nonNull(wrapper.getTargetStoreId())) {
            wrapper.setTargetStoreInfo(companyService.wrapper(companyService.selectCompanyById(wrapper.getTargetStoreId())));
        }
        if (Objects.nonNull(wrapper.getStorageId())) {
            wrapper.setStorageInfo(storageService.wrapper(storageService.selectStoreStorageById(wrapper.getStorageId())));
        }
        if (Objects.nonNull(wrapper.getStartLandTransportId())) {
            wrapper.setStartLandTransportInfo(landTransportService.wrapper(landTransportService.selectLandTransportById(wrapper.getStartLandTransportId())));
        }
        if (Objects.nonNull(wrapper.getTargetLandTransportId())) {
            wrapper.setTargetLandTransportInfo(landTransportService.wrapper(landTransportService.selectLandTransportById(wrapper.getTargetLandTransportId())));
        }
        if (Objects.nonNull(wrapper.getSeaTransportId())) {
            wrapper.setSeaTransportInfo(seaTransportService.wrapper(seaTransportService.selectSeaTransportById(wrapper.getSeaTransportId())));
        }
        Object cost = redisCache.getCacheObject(CacheConstants.CONTAINER_CACHE + wrapper.getId());
        if (cost != null) {
            wrapper.setFeeCost((ContainerWrapper.ContainerFeeCost) cost);
        } else {
            ContainerWrapper.ContainerFeeCost feeCost = calculateCost(wrapper);
            wrapper.setFeeCost(feeCost);
            redisCache.setCacheObject(CacheConstants.CONTAINER_CACHE + wrapper.getId(),feeCost);
        }
        return wrapper;
    }

    @Override
    public ContainerWrapper.ContainerFeeCost calculateCost(Container wrapper) {
        ContainerWrapper.ContainerFeeCost feeCost = new ContainerWrapper.ContainerFeeCost();
        initFee initFee = new initFee();
        initFee.unitCount = wrapper.getProductCount();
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
            long unloadTime = wrapper.getUnloadDate().getTime();
            SeaTransport seaTransport = seaTransportService.selectSeaTransportById(wrapper.getSeaTransportId());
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
        return feeCost;
    }

    private void calculateFee(initFee initFee, String belongs, String type, String fee, FeeSet northSet, FeeSet southSet) {
        calculateFee(initFee, belongs, type, fee, northSet, southSet, 1);
    }

    private void calculateFee(initFee initFee, String belongs, String type, String fee, FeeSet northSet, FeeSet southSet, int days) {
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
                              FeeGet costGet,
                              FeeSet costSet,
                              FeeGet northCostGet,
                              FeeSet northCostSet,
                              FeeGet southCostGet,
                              FeeSet southCostSet,
                              FeeSet northSet,
                              FeeSet southSet, int days) {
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
        private FeeGet costGet;
        private FeeSet costSet;
        private FeeGet northCostGet;
        private FeeSet northCostSet;
        private FeeGet southCostGet;
        private FeeSet southCostSet;

        public String getUnitCount() {
            return unitCount;
        }

        public void setUnitCount(String unitCount) {
            this.unitCount = unitCount;
        }

        public FeeGet getCostGet() {
            return costGet;
        }

        public void setCostGet(FeeGet costGet) {
            this.costGet = costGet;
        }

        public FeeSet getCostSet() {
            return costSet;
        }

        public void setCostSet(FeeSet costSet) {
            this.costSet = costSet;
        }

        public FeeGet getNorthCostGet() {
            return northCostGet;
        }

        public void setNorthCostGet(FeeGet northCostGet) {
            this.northCostGet = northCostGet;
        }

        public FeeSet getNorthCostSet() {
            return northCostSet;
        }

        public void setNorthCostSet(FeeSet northCostSet) {
            this.northCostSet = northCostSet;
        }

        public FeeGet getSouthCostGet() {
            return southCostGet;
        }

        public void setSouthCostGet(FeeGet southCostGet) {
            this.southCostGet = southCostGet;
        }

        public FeeSet getSouthCostSet() {
            return southCostSet;
        }

        public void setSouthCostSet(FeeSet southCostSet) {
            this.southCostSet = southCostSet;
        }
    }


    /**
     * 查询集装箱
     *
     * @param id 集装箱主键
     * @return 集装箱
     */
    @Override
    public Container selectContainerById(Long id) {
        return containerMapper.selectContainerById(id);
    }

    /**
     * 查询集装箱列表
     *
     * @param container 集装箱
     * @return 集装箱
     */
    @Override
    public List<Container> selectContainerList(Container container) {
        return containerMapper.selectContainerList(container);
    }


    /**
     * 查询集装箱列表
     *
     * @param ids
     * @return 集装箱集合
     */
    @Override
    public List<Container> selectContainerListByIds(Long[] ids) {
        return containerMapper.selectContainerListByIds(ids);
    }

    /**
     * 新增集装箱
     *
     * @param container 集装箱
     * @return 结果
     */
    @Override
    public Container insertContainer(Container container) {
        container.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        container.setCreateTime(DateUtils.getNowDate());
        container.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        container.setUpdateTime(DateUtils.getNowDate());
        containerMapper.insertContainer(container);
        return container;
    }

    /**
     * 修改集装箱
     *
     * @param container 集装箱
     * @return 结果
     */
    @Override
    public Container updateContainer(Container container) {
        container.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        container.setUpdateTime(DateUtils.getNowDate());
        containerMapper.updateContainer(container);
        redisCache.deleteObject(CacheConstants.CONTAINER_CACHE + container.getId());
        return container;
    }

    /**
     * 批量删除集装箱
     *
     * @param ids 需要删除的集装箱主键
     * @return 结果
     */
    @Override
    public int deleteContainerByIds(Long[] ids) {
        for (Long id : ids) {
            redisCache.deleteObject(CacheConstants.CONTAINER_CACHE + id);
        }
        return containerMapper.deleteContainerByIds(ids);
    }

    /**
     * 删除集装箱信息
     *
     * @param id 集装箱主键
     * @return 结果
     */
    @Override
    public int deleteContainerById(Long id) {
        redisCache.deleteObject(CacheConstants.CONTAINER_CACHE + id);
        return containerMapper.deleteContainerById(id);
    }

    @Override
    public int countTotal(Date date) {
        return containerMapper.countTotal(date);
    }

    @Override
    public int importContainer(List<Map<String, String>> importInfo) {
        importInfo.forEach(item -> {
            Container container = new Container();
            if (StringUtils.isNotBlank(item.get("num"))) {
                Long id = selectContainerByNum(item.get("num").trim());
                if (id != null) {
                    container.setId(id);
                }
            }
            container.setNum(item.getOrDefault("num",""));
            container.setStatus(item.getOrDefault("status",""));
            container.setProductCount(item.getOrDefault("productCount",""));
            container.setProductInvoicePrice(item.getOrDefault("productInvoicePrice",""));
            container.setDropCount(item.getOrDefault("dropCount",""));
            container.setWeather(item.getOrDefault("weather",""));
            container.setPackageAddress(item.getOrDefault("packageAddress",""));
            container.setInspectSealNum(item.getOrDefault("inspectSealNum",""));
            container.setInspectPackageCapacity(item.getOrDefault("inspectPackageCapacity",""));
            container.setInspectPackageWeight(item.getOrDefault("inspectPackageWeight",""));
            container.setInspectInboundTrumpet(item.getOrDefault("inspectInboundTrumpet",""));
            container.setInspectMoistureContent(item.getOrDefault("inspectMoistureContent",""));
            container.setInspectDamageRatio(item.getOrDefault("inspectDamageRatio",""));
            container.setInspectExtQualityStatus(item.getOrDefault("inspectExtQualityStatus",""));
            container.setInspectQualityType(item.getOrDefault("inspectQualityType",""));
            container.setInspectOrigin(item.getOrDefault("inspectOrigin",""));
            container.setInspectStick(item.getOrDefault("inspectStick",""));
            container.setInspectFoam(item.getOrDefault("inspectFoam",""));
            container.setInspectMedic(item.getOrDefault("inspectMedic",""));
            container.setInspectVomitoxin(item.getOrDefault("inspectVomitoxin",""));
            container.setInspectGibberellins(item.getOrDefault("inspectGibberellins",""));
            container.setStartPortPoundNum(item.getOrDefault("startPortPoundNum",""));
            container.setStartPortPoundWeight(item.getOrDefault("startPortPoundWeight",""));
            container.setStartPortChargeFee(item.getOrDefault("startPortChargeFee",""));
            container.setStartPortChargeFeeType(item.getOrDefault("startPortChargeFeeType",""));
            container.setStartPortChargeFeeBelongs(item.getOrDefault("startPortChargeFeeBelongs",""));
            container.setStartPortBillFee(item.getOrDefault("startPortBillFee",""));
            container.setStartPortBillFeeType(item.getOrDefault("startPortBillFeeType",""));
            container.setStartPortBillFeeBelongs(item.getOrDefault("startPortBillFeeBelongs",""));
            container.setStartPortOrderFee(item.getOrDefault("startPortOrderFee",""));
            container.setStartPortOrderFeeType(item.getOrDefault("startPortOrderFeeType",""));
            container.setStartPortOrderFeeBelongs(item.getOrDefault("startPortOrderFeeBelongs",""));
            container.setStartPortInvoiceFee(item.getOrDefault("startPortInvoiceFee",""));
            container.setStartPortInvoiceFeeType(item.getOrDefault("startPortInvoiceFeeType",""));
            container.setStartPortInvoiceFeeBelongs(item.getOrDefault("startPortInvoiceFeeBelongs",""));
            container.setStartPortPoundFee(item.getOrDefault("startPortPoundFee",""));
            container.setStartPortPoundFeeType(item.getOrDefault("startPortPoundFeeType",""));
            container.setStartPortPoundFeeBelongs(item.getOrDefault("startPortPoundFeeBelongs",""));
            container.setStartPortWashFee(item.getOrDefault("startPortWashFee",""));
            container.setStartPortWashFeeType(item.getOrDefault("startPortWashFeeType",""));
            container.setStartPortWashFeeBelongs(item.getOrDefault("startPortWashFeeBelongs",""));
            container.setStartPortFixFee(item.getOrDefault("startPortFixFee",""));
            container.setStartPortFixFeeType(item.getOrDefault("startPortFixFeeType",""));
            container.setStartPortFixFeeBelongs(item.getOrDefault("startPortFixFeeBelongs",""));
            container.setStartPortExtFee(item.getOrDefault("startPortExtFee",""));
            container.setStartPortExtFeeType(item.getOrDefault("startPortExtFeeType",""));
            container.setStartPortExtFeeBelongs(item.getOrDefault("startPortExtFeeBelongs",""));
            container.setTargetPortChargeFee(item.getOrDefault("targetPortChargeFee",""));
            container.setTargetPortChargeFeeType(item.getOrDefault("targetPortChargeFeeType",""));
            container.setTargetPortChargeFeeBelongs(item.getOrDefault("targetPortChargeFeeBelongs",""));
            container.setTargetPortBillFee(item.getOrDefault("targetPortBillFee",""));
            container.setTargetPortBillFeeType(item.getOrDefault("targetPortBillFeeType",""));
            container.setTargetPortBillFeeBelongs(item.getOrDefault("targetPortBillFeeBelongs",""));
            container.setTargetPortOrderFee(item.getOrDefault("targetPortOrderFee",""));
            container.setTargetPortOrderFeeType(item.getOrDefault("targetPortOrderFeeType",""));
            container.setTargetPortOrderFeeBelongs(item.getOrDefault("targetPortOrderFeeBelongs",""));
            container.setTargetPortInvoiceFee(item.getOrDefault("targetPortInvoiceFee",""));
            container.setTargetPortInvoiceFeeType(item.getOrDefault("targetPortInvoiceFeeType",""));
            container.setTargetPortInvoiceFeeBelongs(item.getOrDefault("targetPortInvoiceFeeBelongs",""));
            container.setTargetPortPoundFee(item.getOrDefault("targetPortPoundFee",""));
            container.setTargetPortPoundFeeType(item.getOrDefault("targetPortPoundFeeType",""));
            container.setTargetPortPoundFeeBelongs(item.getOrDefault("targetPortPoundFeeBelongs",""));
            container.setTargetPortDelayFee(item.getOrDefault("targetPortDelayFee",""));
            container.setTargetPortDelayFeeType(item.getOrDefault("targetPortDelayFeeType",""));
            container.setTargetPortDelayFeeBelongs(item.getOrDefault("targetPortDelayFeeBelongs",""));
            container.setTargetPortWashFee(item.getOrDefault("targetPortWashFee",""));
            container.setTargetPortWashFeeType(item.getOrDefault("targetPortWashFeeType",""));
            container.setTargetPortWashFeeBelongs(item.getOrDefault("targetPortWashFeeBelongs",""));
            container.setTargetPortFixFee(item.getOrDefault("targetPortFixFee",""));
            container.setTargetPortFixFeeType(item.getOrDefault("targetPortFixFeeType",""));
            container.setTargetPortFixFeeBelongs(item.getOrDefault("targetPortFixFeeBelongs",""));
            container.setTargetPortReturnFee(item.getOrDefault("targetPortReturnFee",""));
            container.setTargetPortReturnFeeType(item.getOrDefault("targetPortReturnFeeType",""));
            container.setTargetPortReturnFeeBelongs(item.getOrDefault("targetPortReturnFeeBelongs",""));
            container.setTargetPortThcFee(item.getOrDefault("targetPortThcFee",""));
            container.setTargetPortThcFeeType(item.getOrDefault("targetPortThcFeeType",""));
            container.setTargetPortThcFeeBelongs(item.getOrDefault("targetPortThcFeeBelongs",""));
            container.setTargetPortInfoFee(item.getOrDefault("targetPortInfoFee",""));
            container.setTargetPortInfoFeeType(item.getOrDefault("targetPortInfoFeeType",""));
            container.setTargetPortInfoFeeBelongs(item.getOrDefault("targetPortInfoFeeBelongs",""));
            container.setTargetPortExtFee(item.getOrDefault("targetPortExtFee",""));
            container.setTargetPortExtFeeType(item.getOrDefault("targetPortExtFeeType",""));
            container.setTargetPortExtFeeBelongs(item.getOrDefault("targetPortExtFeeBelongs",""));
            container.setTargetPortExtFeeBelongs(item.getOrDefault("targetPortExtFeeBelongs",""));
            container.setUnloadFreeDays(item.getOrDefault("unloadFreeDays",""));
            container.setTargetPortPoundNum(item.getOrDefault("targetPortPoundNum",""));
            container.setTargetPortPoundWeight(item.getOrDefault("targetPortPoundWeight",""));
            if (StringUtils.isNotBlank(item.get("seaTransport"))) {
                container.setSeaTransportId(seaTransportService.selectSeaTransportByVoyage(item.get("seaTransport").trim()));
            }
            if (StringUtils.isNotBlank(item.get("product"))) {
                container.setSeaTransportId(productService.selectProductByName(item.get("product").trim()));
            }
            if (StringUtils.isNotBlank(item.get("outbound"))) {
                container.setSeaTransportId(outboundService.selectStoreOutboundByNum(item.get("outbound").trim()));
            }
            if (StringUtils.isNotBlank(item.get("packageDate"))) {
                container.setPackageDate(DateUtils.parseDate(item.get("packageDate").trim()));
            }
            if (StringUtils.isNotBlank(item.get("inspectDate"))) {
                container.setInspectDate(DateUtils.parseDate(item.get("inspectDate").trim()));
            }
            if (StringUtils.isNotBlank(item.get("startPortPoundDate"))) {
                container.setStartPortPoundDate(DateUtils.parseDate(item.get("startPortPoundDate").trim()));
            }
            if (StringUtils.isNotBlank(item.get("targetPortPoundDate"))) {
                container.setTargetPortPoundDate(DateUtils.parseDate(item.get("targetPortPoundDate").trim()));
            }
            if (StringUtils.isNotBlank(item.get("unloadDate"))) {
                container.setUnloadDate(DateUtils.parseDate(item.get("unloadDate").trim()));
            }
            if (StringUtils.isNotBlank(item.get("packagePrincipal"))) {
                container.setPackagePrincipal(Optional.of(userService.selectUserByUserName(item.get("packagePrincipal"))).map(SysUser::getUserId).orElse(0L));
            }
            if (StringUtils.isNotBlank(item.get("inspectPrincipal"))) {
                container.setInspectPrincipal(Optional.of(userService.selectUserByUserName(item.get("inspectPrincipal"))).map(SysUser::getUserId).orElse(0L));
            }
            if (StringUtils.isNotBlank(item.get("startPortPoundPrincipal"))) {
                container.setStartPortPoundPrincipal(Optional.of(userService.selectUserByUserName(item.get("startPortPoundPrincipal"))).map(SysUser::getUserId).orElse(0L));
            }
            if (StringUtils.isNotBlank(item.get("targetPortPoundPrincipal"))) {
                container.setTargetPortPoundPrincipal(Optional.of(userService.selectUserByUserName(item.get("targetPortPoundPrincipal"))).map(SysUser::getUserId).orElse(0L));
            }
            if (StringUtils.isNotBlank(item.get("unloadPrincipal"))) {
                container.setUnloadPrincipal(Optional.of(userService.selectUserByUserName(item.get("unloadPrincipal"))).map(SysUser::getUserId).orElse(0L));
            }
            if (StringUtils.isNotBlank(item.get("startStore"))) {
                container.setStartStoreId(companyService.selectCompanyByName(item.get("startStore").trim()));
            }
            if (StringUtils.isNotBlank(item.get("startPort"))) {
                container.setStartPortId(companyService.selectCompanyByName(item.get("startPort").trim()));
            }
            if (StringUtils.isNotBlank(item.get("targetPort"))) {
                container.setTargetPortId(companyService.selectCompanyByName(item.get("targetPort").trim()));
            }
            if (StringUtils.isNotBlank(item.get("targetStore"))) {
                container.setTargetStoreId(companyService.selectCompanyByName(item.get("targetStore").trim()));
            }
            if (StringUtils.isNotBlank(item.get("storage"))) {
                container.setStorageId(storageService.selectStoreStorageByNum(item.get("storage").trim()));
            }
            if (StringUtils.isNotBlank(item.get("startLandTransport"))) {
                container.setStartLandTransportId(landTransportService.selectLandTransportByNum(item.get("startLandTransport").trim()));
            }
            if (StringUtils.isNotBlank(item.get("targetLandTransport"))) {
                container.setTargetLandTransportId(landTransportService.selectLandTransportByNum(item.get("targetLandTransport").trim()));
            }
            if (container.getId() == null) {
                insertContainer(container);
            } else {
                updateContainer(container);
                String cacheKey = CacheConstants.CACHE_DIR + String.format("%s_%s", "Container", container.getId());
                redisCache.deleteObject(cacheKey);
            }
        });
        StreamUtil.listStream(redisCache.keys(CacheConstants.CACHE_LIST_DIR + String.format("list_%s_*", "Container")))
                .forEach(redisCache::deleteObject);
        return importInfo.size();
    }

    @Override
    public Long selectContainerByNum(String num) {
        return containerMapper.selectContainerByNum(num);
    }
}
