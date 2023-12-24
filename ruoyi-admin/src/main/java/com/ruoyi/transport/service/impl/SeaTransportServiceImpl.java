package com.ruoyi.transport.service.impl;

import com.ruoyi.basic.service.ICompanyService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.RequestThreadLocalUtil;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.finance.domain.PaymentBill;
import com.ruoyi.finance.service.IPaymentBillService;
import com.ruoyi.purchase.service.IPurchaseOrderService;
import com.ruoyi.sell.domain.SalesOrderDetail;
import com.ruoyi.sell.service.ISalesOrderDetailService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.transport.domain.Container;
import com.ruoyi.transport.domain.ContainerWrapper;
import com.ruoyi.transport.domain.SeaTransport;
import com.ruoyi.transport.domain.SeaTransportWrapper;
import com.ruoyi.transport.mapper.SeaTransportMapper;
import com.ruoyi.transport.service.IContainerService;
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
 * 海运Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-21
 */
@Service
public class SeaTransportServiceImpl implements ISeaTransportService {
    @Resource
    private SeaTransportMapper seaTransportMapper;

    @Resource
    private IPurchaseOrderService purchaseOrderService;

    @Resource
    private ICompanyService companyService;

    @Resource
    private ISysUserService sysUserService;

    @Resource
    private IContainerService containerService;

    @Resource
    private IPaymentBillService paymentBillService;

    @Resource
    private ISalesOrderDetailService salesOrderDetailService;

    @Override
    public SeaTransportWrapper wrapper(SeaTransport seaTransport) {
        SeaTransportWrapper wrapper = new SeaTransportWrapper();
        wrapper.copySource(seaTransport);
        if (Objects.nonNull(wrapper.getPurchaseOrderId())) {
            wrapper.setPurchaseOrderInfo(purchaseOrderService.wrapper(purchaseOrderService.selectPurchaseOrderById(wrapper.getPurchaseOrderId())));
        }
        if (Objects.nonNull(wrapper.getShipCompanyId())) {
            wrapper.setShipCompanyInfo(companyService.wrapper(companyService.selectCompanyById(wrapper.getShipCompanyId())));
        }
        if (Objects.nonNull(wrapper.getStartPortId())) {
            wrapper.setStartPortInfo(companyService.wrapper(companyService.selectCompanyById(wrapper.getStartPortId())));
        }
        if (Objects.nonNull(wrapper.getTargetPortId())) {
            wrapper.setTargetPortInfo(companyService.wrapper(companyService.selectCompanyById(wrapper.getTargetPortId())));
        }
        if (Objects.nonNull(wrapper.getPrincipal())) {
            wrapper.setPrincipalInfo(sysUserService.selectUserById(wrapper.getPrincipal()));
        }
        double cost = 0.0;
        double transportCost = 0.0;
        transportCost += Optional.of(wrapper).map(SeaTransport::getFreightFee).map(Double::parseDouble).orElse(0.0);
        transportCost += Optional.of(wrapper).map(SeaTransport::getInsuranceFee).map(Double::parseDouble).orElse(0.0);
        transportCost += Optional.of(wrapper).map(SeaTransport::getProxyFee).map(Double::parseDouble).orElse(0.0);
        transportCost += Optional.of(wrapper).map(SeaTransport::getExtFee).map(Double::parseDouble).orElse(0.0);
        wrapper.setTransportCost(transportCost);
        cost += transportCost;
        Container containerQuery = new Container();
        containerQuery.setSeaTransportId(wrapper.getId());
        List<Container> containerList = containerService.selectContainerList(containerQuery);
        double packageCost = StreamUtil.listStream(containerList)
                        .map(containerService::calculateCost)
                                .mapToDouble(ContainerWrapper.ContainerFeeCost::getCost)
                                        .sum();
        wrapper.setPackageCost(packageCost);
        cost += packageCost;
        wrapper.setCost(cost);
        wrapper.setSales(StreamUtil.listStream(containerList)
                .map(Container::getId)
                .flatMap(containerId -> {
                    SalesOrderDetail salesOrderDetailQuery = new SalesOrderDetail();
                    salesOrderDetailQuery.setShipPackageId(containerId);
                    return StreamUtil.listStream(salesOrderDetailService.selectSalesOrderDetailList(salesOrderDetailQuery));
                })
                .mapToDouble(detail -> Optional.of(detail).map(SalesOrderDetail::getSalesUnitPrice).map(Double::parseDouble).orElse(0.0)
                        * Optional.of(detail).map(SalesOrderDetail::getSalesCount).map(Double::parseDouble).orElse(0.0))
                .sum());
        wrapper.setProfit(wrapper.getSales() - wrapper.getCost());
        return wrapper;
    }

    /**
     * 查询海运
     * 
     * @param id 海运主键
     * @return 海运
     */
    @Override
    public SeaTransport selectSeaTransportById(Long id) {
        return seaTransportMapper.selectSeaTransportById(id);
    }

    /**
     * 查询海运列表
     * 
     * @param seaTransport 海运
     * @return 海运
     */
    @Override
    public List<SeaTransport> selectSeaTransportList(SeaTransport seaTransport) {
        return seaTransportMapper.selectSeaTransportList(seaTransport);
    }


    /**
     * 查询海运列表
     *
     * @param  ids
     * @return 海运集合
     */
    @Override
    public List<SeaTransport> selectSeaTransportListByIds(Long[] ids){
        return seaTransportMapper.selectSeaTransportListByIds(ids);
    }

    /**
     * 新增海运
     * 
     * @param seaTransport 海运
     * @return 结果
     */
    @Transient
    @Override
    public SeaTransport insertSeaTransport(SeaTransport seaTransport) {
        seaTransport.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        seaTransport.setCreateTime(DateUtils.getNowDate());
        seaTransport.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        seaTransport.setUpdateTime(DateUtils.getNowDate());
        seaTransportMapper.insertSeaTransport(seaTransport);
        PaymentBill paymentBill = new PaymentBill();
        paymentBill.setSourceId(seaTransport.getId());
        paymentBill.setPaymentType("海运费用");
        paymentBillService.insertPaymentBill(paymentBill);
        return seaTransport;
    }

    /**
     * 修改海运
     * 
     * @param seaTransport 海运
     * @return 结果
     */
    @Override
    public SeaTransport updateSeaTransport(SeaTransport seaTransport) {
        seaTransport.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        seaTransport.setUpdateTime(DateUtils.getNowDate());
        seaTransportMapper.updateSeaTransport(seaTransport);
        return seaTransport;
    }

    /**
     * 批量删除海运
     * 
     * @param ids 需要删除的海运主键
     * @return 结果
     */
    @Transient
    @Override
    public int deleteSeaTransportByIds(Long[] ids) {
        Long[] paymentIds = Stream.of(ids)
                .flatMap(id -> {
                    PaymentBill paymentQuery = new PaymentBill();
                    paymentQuery.setSourceId(id);
                    return StreamUtil.listStream(paymentBillService.selectPaymentBillList(paymentQuery));
                })
                .map(PaymentBill::getId)
                .toArray(Long[]::new);
        paymentBillService.deletePaymentBillByIds(paymentIds);
        return seaTransportMapper.deleteSeaTransportByIds(ids);
    }

    /**
     * 删除海运信息
     * 
     * @param id 海运主键
     * @return 结果
     */
    @Transient
    @Override
    public int deleteSeaTransportById(Long id) {
        PaymentBill paymentQuery = new PaymentBill();
        paymentQuery.setSourceId(id);
        Long[] paymentIds = StreamUtil.listStream(paymentBillService.selectPaymentBillList(paymentQuery))
                .map(PaymentBill::getId)
                .toArray(Long[]::new);
        paymentBillService.deletePaymentBillByIds(paymentIds);
        return seaTransportMapper.deleteSeaTransportById(id);
    }

    @Override
    public int countTotal(Date date) {
        return seaTransportMapper.countTotal(date);
    }

    @Override
    public Long selectSeaTransportByVoyage(String voyage) {
        return seaTransportMapper.selectSeaTransportByVoyage(voyage);
    }
}
