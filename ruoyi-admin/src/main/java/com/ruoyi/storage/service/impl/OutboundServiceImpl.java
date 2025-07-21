package com.ruoyi.storage.service.impl;

import com.ruoyi.business.service.ImportService;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.doc.domain.Product;
import com.ruoyi.doc.domain.Store;
import com.ruoyi.order.domain.OrderDetail;
import com.ruoyi.order.mapper.OrderMapper;
import com.ruoyi.order.service.CommonService;
import com.ruoyi.storage.domain.*;
import com.ruoyi.storage.mapper.OutboundMapper;
import com.ruoyi.storage.mapper.StorehouseMapper;
import com.ruoyi.storage.service.IOutboundService;
import com.ruoyi.storage.service.IStorehouseService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 出库Service业务层处理
 *
 * @author hongru
 * @date 2024-07-10
 */
@Service
public class OutboundServiceImpl implements IOutboundService {
    @Resource
    private OutboundMapper outboundMapper;
    @Resource
    private OrderMapper orderMapper;
    @Resource
    private ImportService importService;
    @Resource
    private CommonService commonService;
    @Resource
    private IStorehouseService storehouseService;

    /**
     * 查询出库
     *
     * @param id 出库主键
     * @return 出库
     */
    @Override
    public Outbound selectOutboundById(Long id) {
        return outboundMapper.selectOutboundById(id);
    }

    /**
     * 查询出库列表
     *
     * @param outbound 出库
     * @return 出库
     */
    @Override
    public List<Outbound> selectOutboundList(Outbound outbound) {
        return outboundMapper.selectOutboundList(outbound);
    }

    /**
     * 新增出库
     *
     * @param outbound 出库
     * @return 结果
     */
    @Transactional
    @Override
    public int insertOutbound(Outbound outbound) {
        commonService.setOutboundNo(outbound);
        reactOrder(outbound);
        int rows = outboundMapper.insertOutbound(outbound);
        insertOutboundDetail(outbound);
        storehouseService.updateStock(outbound.getStorehouseId(), StreamUtil.of(outbound.getOutboundDetailList()).map(OutboundDetail::getProductId).collect(Collectors.toList()));
        return rows;
    }

    @Transactional
    public void reactOrder(Outbound outbound) {
        Long storeId = outbound.getStoreId();
        StreamUtil.of(outbound.getOutboundDetailList()).forEach(detail -> {
            reactOrderDetail(detail, storeId);
        });
    }

    @Transactional
    public void reactOrderDetail(OutboundDetail detail, Long storeId) {
        List<OrderDetail> orderDetails = StreamUtil.of(orderMapper.selectOrderDetailByProductId(detail.getProductId(), storeId))
                .sorted(Comparator.comparing(OrderDetail::getId))
                .collect(Collectors.toList());
        for (OrderDetail orderDetail : orderDetails) {
            if (detail.getCount() == null) {
                detail.setCount(0.0);
            }
            if (detail.getCount() <= 0) {
                continue;
            }
            if (orderDetail.getPreOutCount() > detail.getCount()) {
                orderDetail.setPreOutCount(orderDetail.getPreOutCount() - detail.getCount());
            } else {
                orderDetail.setPreOutCount(0.0);
            }
            orderMapper.updateOrderDetail(orderDetail);
        }
    }

    @Transactional
    @Override
    public int insertOutboundBatch(List<Outbound> outboundList) {
        return StreamUtil.of(outboundList)
                .mapToInt(this::insertOutbound)
                .sum();
    }

    /**
     * 修改出库
     *
     * @param outbound 出库
     * @return 结果
     */
    @Transactional
    @Override
    public int updateOutbound(Outbound outbound) {
        outboundMapper.deleteOutboundDetailByOutboundId(outbound.getId());
        insertOutboundDetail(outbound);
        storehouseService.updateStock(outbound.getStorehouseId(), StreamUtil.of(outbound.getOutboundDetailList()).map(OutboundDetail::getProductId).collect(Collectors.toList()));
        return outboundMapper.updateOutbound(outbound);
    }

    @Transactional
    @Override
    public int updateOutboundBatch(List<Outbound> outboundList) {
        return StreamUtil.of(outboundList)
                .mapToInt(this::updateOutbound)
                .sum();
    }

    /**
     * 批量删除出库
     *
     * @param ids 需要删除的出库主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteOutboundByIds(Long[] ids) {
        Map<Long, List<Long>> stockMap = new HashMap<>();
        for (Long id : ids) {
            stockMap.put(id, Optional.ofNullable(selectOutboundById(id)).map(Outbound::getOutboundDetailList).orElse(Collections.emptyList()).stream().map(OutboundDetail::getProductId).collect(Collectors.toList()));
        }
        outboundMapper.deleteOutboundDetailByOutboundIds(ids);
        int row = outboundMapper.deleteOutboundByIds(ids);
        stockMap.forEach((storehouseId, productIds) -> storehouseService.updateStock(storehouseId, productIds));
        return row;
    }

    /**
     * 删除出库信息
     *
     * @param id 出库主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteOutboundById(Long id) {
        Outbound outbound = selectOutboundById(id);
        Long storehouseId = outbound.getStorehouseId();
        List<Long> productIds = StreamUtil.of(outbound.getOutboundDetailList()).map(OutboundDetail::getProductId).collect(Collectors.toList());
        outboundMapper.deleteOutboundDetailByOutboundId(id);
        int row = outboundMapper.deleteOutboundById(id);
        storehouseService.updateStock(storehouseId, productIds);
        return row;
    }

    @Override
    public List<Outbound> reactImportData(List<OutboundImport> importList) {
        Map<String, Outbound> outboundMap = new HashMap<>();
        for (OutboundImport outboundImport : importList) {
            Outbound outbound;
            if (outboundMap.containsKey(outboundImport.getOutboundNo())) {
                outbound = outboundMap.get(outboundImport.getOutboundNo());
            } else {
                outbound = new Outbound();
                outbound.setOutboundNo(outboundImport.getOutboundNo());
                outbound.setPackageNo(outboundImport.getPackageNo());
                outbound.setWeight(outboundImport.getWeight());
                Storehouse storehouse = importService.getStorehouseByName(outboundImport.getStorehouseName());
                outbound.setStorehouseId(storehouse.getId());
                outbound.setStorehouseName(storehouse.getName());
                SysUser response = importService.getResponseUserByNickName(outboundImport.getResponseName());
                outbound.setResponseId(response.getUserId());
                outbound.setResponseName(response.getNickName());
                Store store = importService.getStoreByName(outboundImport.getStoreName());
                outbound.setStoreId(store.getId());
                outbound.setStoreName(store.getName());
                outbound.setDeliveryType(importService.getOutboundDeliveryMethodKey(outboundImport.getDeliveryType()));
                outbound.setOutboundDate(outboundImport.getOutboundDate());
                outbound.setOutboundDetailList(new ArrayList<>());
                outboundMap.put(outbound.getOutboundNo(), outbound);
            }
            outbound.getOutboundDetailList().add(reactDetail(outboundImport));
        }
        return new ArrayList<>(outboundMap.values());
    }

    @Override
    public List<OutboundDetail> reactProductImportData(List<OutboundProductImport> importList) {
        if (importList == null || importList.isEmpty()) {
            return new ArrayList<>();
        }

        // 提取所有SKU
        List<String> skuList = importList.stream()
                .map(OutboundProductImport::getSku)
                .distinct()
                .collect(Collectors.toList());

        // 批量获取产品信息
        Map<String, Product> productMap = importService.getProductsBySkuBatch(skuList);

        // 转换为OutboundDetail
        return importList.stream()
                .map(importItem -> reactDetail(importItem, productMap.get(importItem.getSku())))
                .collect(Collectors.toList());
    }

    private OutboundDetail reactDetail(OutboundProductImport productImport, Product product) {
        if (product == null) {
            throw new ServiceException("未找到对应 sku:" + productImport.getSku());
        }

        OutboundDetail outboundDetail = new OutboundDetail();
        BeanUtils.copyBeanProp(outboundDetail, product);
        outboundDetail.setProductId(product.getId());
        outboundDetail.setId(null);
        outboundDetail.setCount(productImport.getCount());
        return outboundDetail;
    }

    // 保留原方法以兼容其他调用
    private OutboundDetail reactDetail(OutboundProductImport productImport) {
        OutboundDetail outboundDetail = new OutboundDetail();
        Product product = importService.getProductBySku(productImport.getSku());
        BeanUtils.copyBeanProp(outboundDetail, product);
        outboundDetail.setProductId(product.getId());
        outboundDetail.setId(null);
        outboundDetail.setCount(productImport.getCount());
        return outboundDetail;
    }

    /**
     * 新增入库详情信息
     *
     * @param outbound 出库对象
     */
    public void insertOutboundDetail(Outbound outbound) {
        List<OutboundDetail> outboundDetailList = outbound.getOutboundDetailList();
        Long id = outbound.getId();
        if (StringUtils.isNotNull(outboundDetailList)) {
            List<OutboundDetail> list = new ArrayList<OutboundDetail>();
            for (OutboundDetail outboundDetail : outboundDetailList) {
                outboundDetail.setOutboundId(id);
                outboundDetail.setCreateTime(outbound.getOutboundDate());
                list.add(outboundDetail);
            }
            if (!list.isEmpty()) {
                outboundMapper.batchOutboundDetail(list);
            }
        }
    }
}
