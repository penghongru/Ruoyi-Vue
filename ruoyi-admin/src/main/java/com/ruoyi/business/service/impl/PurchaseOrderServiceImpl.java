package com.ruoyi.business.service.impl;

import com.ruoyi.business.domain.*;
import com.ruoyi.business.domain.parse.FeeInfo;
import com.ruoyi.business.domain.request.body.ContainerWrapper;
import com.ruoyi.business.domain.request.body.PurchaseOrderWrapper;
import com.ruoyi.business.mapper.*;
import com.ruoyi.business.service.IPurchaseOrderService;
import com.ruoyi.business.utils.CalculateService;
import com.ruoyi.common.utils.StreamUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 采购单Service业务层处理
 *
 * @author hongru
 * @date 2024-03-12
 */
@Service
public class PurchaseOrderServiceImpl implements IPurchaseOrderService {
    @Resource
    private PurchaseOrderMapper purchaseOrderMapper;

    @Resource
    private ContainerMapper containerMapper;

    @Resource
    private FinanceAgreementMapper financeAgreementMapper;

    @Resource
    private StorageOrderMapper storageOrderMapper;

    @Resource
    private CalculateService calculateService;

    @Resource
    private PoundMapper poundMapper;

    /**
     * 查询采购单
     *
     * @param purchaseOrderId 采购单主键
     * @return 采购单
     */
    @Override
    public PurchaseOrderWrapper selectPurchaseOrderByPurchaseOrderId(Long purchaseOrderId) {
        PurchaseOrder purchaseOrder = purchaseOrderMapper.selectPurchaseOrderByPurchaseOrderId(purchaseOrderId);
        PurchaseOrderWrapper purchaseOrderWrapper = new PurchaseOrderWrapper();
        purchaseOrderWrapper.copySource(purchaseOrder);
        purchaseOrderWrapper.setFinanceAgreements(financeAgreementMapper.selectFinanceAgreementByPurchaseOrderId(purchaseOrderId));
        purchaseOrderWrapper.setStorageOrders(storageOrderMapper.selectStorageOrderByPurchaseOrderId(purchaseOrderId));
        calculateService.statisticsPurchaseOrder(purchaseOrderWrapper);
        List<Container> containers = Optional.of(purchaseOrderWrapper)
                .map(PurchaseOrderWrapper::getContainers)
                .map(Collection::stream)
                .orElse(Stream.empty())
                .collect(Collectors.toList());
        if (containers.isEmpty()) {
            return purchaseOrderWrapper;
        }
        double totalPortPound= 0.0,totalStoragePound= 0.0,totalSalesPound = 0.0;
        for (Container container : containers) {
            List<Pound> pounds = poundMapper.selectPoundByContainerId(container.getContainerId());
            if (pounds == null || pounds.isEmpty()) {
                continue;
            }
            Double storagePound = pounds.stream()
                    .filter(pound -> "0".equals(pound.getPoundType()))
                    .max(Comparator.comparing(Pound::getPoundDate))
                    .map(Pound::getPoundWeight)
                    .orElse(0.0);
            totalStoragePound += storagePound;
            Double portPound = pounds.stream()
                    .filter(pound -> "1".equals(pound.getPoundType()))
                    .max(Comparator.comparing(Pound::getPoundDate))
                    .map(Pound::getPoundWeight)
                    .orElse(0.0);
            if (Math.abs(storagePound - portPound) / storagePound > 0.002) {
                container.setPoundException("0");
            }
            totalPortPound += portPound;
            totalSalesPound += pounds.stream()
                    .filter(pound -> "2".equals(pound.getPoundType()))
                    .max(Comparator.comparing(Pound::getPoundDate))
                    .map(Pound::getPoundWeight)
                    .orElse(0.0);
        }
        purchaseOrderWrapper.setContainers(containers);
        purchaseOrderWrapper.setPortPoundTotal(totalPortPound);
        purchaseOrderWrapper.setStoragePoundTotal(totalStoragePound);
        purchaseOrderWrapper.setSalesPoundTotal(totalSalesPound);
        return purchaseOrderWrapper;
    }

    private void sumPoundInfo(PurchaseOrderWrapper purchaseOrder) {
        List<ContainerWrapper> containers = Optional.of(purchaseOrder)
                .map(PurchaseOrderWrapper::getContainers)
                .map(Collection::stream)
                .orElse(Stream.empty())
                .map(ContainerWrapper::new)
                .peek(containerWrapper -> {
                    Pound poundQuery = new Pound();
                    poundQuery.setContainerId(containerWrapper.getContainerId());
                    containerWrapper.setPounds(poundMapper.selectPoundList(poundQuery));
                })
                .collect(Collectors.toList());
        purchaseOrder.setStoragePoundTotal(containers.stream()
                .map(ContainerWrapper::getPounds)
                .flatMap(Collection::stream)
                .filter(pound -> "0".equals(pound.getPoundType()))
                .mapToDouble(Pound::getPoundWeight)
                .sum());
        purchaseOrder.setPortPoundTotal(containers.stream()
                .map(ContainerWrapper::getPounds)
                .flatMap(Collection::stream)
                .filter(pound -> "1".equals(pound.getPoundType()))
                .mapToDouble(Pound::getPoundWeight)
                .sum());
        purchaseOrder.setSalesPoundTotal(containers.stream()
                .map(ContainerWrapper::getPounds)
                .flatMap(Collection::stream)
                .filter(pound -> "2".equals(pound.getPoundType()))
                .mapToDouble(Pound::getPoundWeight)
                .sum());
    }

    /**
     * 查询采购单列表
     *
     * @param purchaseOrder 采购单
     * @return 采购单
     */
    @Override
    public List<PurchaseOrder> selectPurchaseOrderList(PurchaseOrder purchaseOrder) {
        return purchaseOrderMapper.selectPurchaseOrderList(purchaseOrder);
    }

    /**
     * 新增采购单
     *
     * @param purchaseOrder 采购单
     * @return 结果
     */
    @Transactional
    @Override
    public int insertPurchaseOrder(PurchaseOrderWrapper purchaseOrder) {
        int result = purchaseOrderMapper.insertPurchaseOrder(purchaseOrder);
        addRel(purchaseOrder);
        return result;
    }

    @Transactional
    @Override
    public int insertPurchaseOrderBatch(List<PurchaseOrderWrapper> purchaseOrderList) {
        return StreamUtil.of(purchaseOrderList)
                .mapToInt(this::insertPurchaseOrder)
                .sum();
    }

    private Map<String, Double> calculate(PurchaseOrder purchaseOrder) {
        HashMap<String, Double> result = new HashMap<>();
        List<FeeInfo> feeInfos = FeeInfo.parse(purchaseOrder.getFeeInfo());
        // todo 计算采购单费用信息
        return result;
    }

    private void addRel(PurchaseOrderWrapper purchaseOrder) {
        List<Long> containerIds = Optional.of(purchaseOrder)
                .map(PurchaseOrderWrapper::getContainers)
                .map(Collection::stream)
                .orElse(Stream.empty())
                .map(Container::getContainerId)
                .collect(Collectors.toList());
        if (!containerIds.isEmpty()) {
            purchaseOrderMapper.addContainer(purchaseOrder.getPurchaseOrderId(),containerIds);
        }
        List<Long> agreementIds = Optional.of(purchaseOrder)
                .map(PurchaseOrderWrapper::getFinanceAgreements)
                .map(Collection::stream)
                .orElse(Stream.empty())
                .map(FinanceAgreement::getFinanceAgreementId)
                .collect(Collectors.toList());
        if (!agreementIds.isEmpty()) {
            purchaseOrderMapper.addFinance(purchaseOrder.getPurchaseOrderId(),agreementIds);
        }
        List<Long> storageIds = Optional.of(purchaseOrder)
                .map(PurchaseOrderWrapper::getStorageOrders)
                .map(Collection::stream)
                .orElse(Stream.empty())
                .map(StorageOrder::getStorageOrderId)
                .collect(Collectors.toList());
        if (!storageIds.isEmpty()) {
            purchaseOrderMapper.addStorage(purchaseOrder.getPurchaseOrderId(),agreementIds);
        }
    }


    private void deleteRel(Long purchaseOrderId) {
        purchaseOrderMapper.deleteContainer(purchaseOrderId, null);
        purchaseOrderMapper.deleteFinance(purchaseOrderId, null);
        purchaseOrderMapper.deleteStorage(purchaseOrderId, null);
    }

    /**
     * 修改采购单
     *
     * @param purchaseOrder 采购单
     * @return 结果
     */
    @Transactional
    @Override
    public int updatePurchaseOrder(PurchaseOrderWrapper purchaseOrder) {
        deleteRel(purchaseOrder.getPurchaseOrderId());
        int result = purchaseOrderMapper.updatePurchaseOrder(purchaseOrder);
        addRel(purchaseOrder);
        return result;
    }

    @Transactional
    @Override
    public int updatePurchaseOrderBatch(List<PurchaseOrderWrapper> purchaseOrderList) {
        return StreamUtil.of(purchaseOrderList)
                .mapToInt(this::updatePurchaseOrder)
                .sum();
    }

    /**
     * 批量删除采购单
     *
     * @param purchaseOrderIds 需要删除的采购单主键
     * @return 结果
     */
    @Override
    public int deletePurchaseOrderByPurchaseOrderIds(Long[] purchaseOrderIds) {
        for (Long purchaseOrderId : purchaseOrderIds) {
            deleteRel(purchaseOrderId);
        }
        return purchaseOrderMapper.deletePurchaseOrderByPurchaseOrderIds(purchaseOrderIds);
    }

    /**
     * 删除采购单信息
     *
     * @param purchaseOrderId 采购单主键
     * @return 结果
     */
    @Override
    public int deletePurchaseOrderByPurchaseOrderId(Long purchaseOrderId) {
        deleteRel(purchaseOrderId);
        return purchaseOrderMapper.deletePurchaseOrderByPurchaseOrderId(purchaseOrderId);
    }

    @Override
    public int addContainer(Long purchaseOrderId, String containerIds) {
        List<Long> containerIdList = Optional.of(containerIds)
                .map(ids -> ids.split(","))
                .map(Stream::of)
                .orElse(Stream.empty())
                .map(Long::parseLong)
                .collect(Collectors.toList());
        if (containerIdList.isEmpty()) {
            return 0;
        }
        return purchaseOrderMapper.addContainer(purchaseOrderId, containerIdList);
    }

    @Override
    public int deleteContainer(Long purchaseOrderId, String containerIds) {
        List<Long> containerIdList = Optional.of(containerIds)
                .map(ids -> ids.split(","))
                .map(Stream::of)
                .orElse(Stream.empty())
                .map(Long::parseLong)
                .collect(Collectors.toList());
        if (containerIdList.isEmpty()) {
            return 0;
        }
        return purchaseOrderMapper.deleteContainer(purchaseOrderId, containerIdList);
    }

    @Override
    public int addFinance(Long purchaseOrderId, String financeIds) {
        List<Long> financeIdList = Optional.of(financeIds)
                .map(ids -> ids.split(","))
                .map(Stream::of)
                .orElse(Stream.empty())
                .map(Long::parseLong)
                .collect(Collectors.toList());
        if (financeIdList.isEmpty()) {
            return 0;
        }
        return purchaseOrderMapper.addFinance(purchaseOrderId, financeIdList);
    }

    @Override
    public int deleteFinance(Long purchaseOrderId, String financeIds) {
        List<Long> financeIdList = Optional.of(financeIds)
                .map(ids -> ids.split(","))
                .map(Stream::of)
                .orElse(Stream.empty())
                .map(Long::parseLong)
                .collect(Collectors.toList());
        if (financeIdList.isEmpty()) {
            return 0;
        }
        return purchaseOrderMapper.deleteFinance(purchaseOrderId, financeIdList);
    }

    @Override
    public List<FinanceAgreement> selectFinanceAgreementByPurchaseOrderId(Long purchaseOrderId) {
        return financeAgreementMapper.selectFinanceAgreementByPurchaseOrderId(purchaseOrderId);
    }
}
