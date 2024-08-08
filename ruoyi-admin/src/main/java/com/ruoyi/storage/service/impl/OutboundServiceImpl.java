package com.ruoyi.storage.service.impl;

import com.ruoyi.business.service.ImportService;
import com.ruoyi.common.core.domain.entity.SysUser;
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
import com.ruoyi.storage.service.IOutboundService;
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
        return rows;
    }

    @Transactional
    public void reactOrder(Outbound outbound) {
        StreamUtil.of(outbound.getOutboundDetailList())
                .forEach(this::reactOrderDetail);
    }

    @Transactional
    public void reactOrderDetail(OutboundDetail detail) {
        List<OrderDetail> orderDetails = StreamUtil.of(orderMapper.selectOrderDetailByProductId(detail.getProductId()))
                .sorted(Comparator.comparing(OrderDetail::getId))
                .collect(Collectors.toList());
        for (OrderDetail orderDetail : orderDetails) {
            if (detail.getCount() <= 0) {
                break;
            }
            if (orderDetail.getPreOutCount() <= detail.getCount()) {
                detail.setCount(detail.getCount() - orderDetail.getPreOutCount());
                orderDetail.setPreOutCount(0.0);
            } else {
                orderDetail.setPreOutCount(orderDetail.getPreOutCount() - detail.getCount());
                detail.setCount(0.0);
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
        outboundMapper.deleteOutboundDetailByOutboundIds(ids);
        return outboundMapper.deleteOutboundByIds(ids);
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
        outboundMapper.deleteOutboundDetailByOutboundId(id);
        return outboundMapper.deleteOutboundById(id);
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
        return StreamUtil.of(importList)
                .map(this::reactDetail)
                .collect(Collectors.toList());
    }

    private OutboundDetail reactDetail(OutboundProductImport productImport) {
        OutboundDetail outboundDetail = new OutboundDetail();
        Product product = importService.getProductBySerialNo(productImport.getProductNo(), productImport.getStoreSku(), productImport.getSku(), productImport.getJan());
        outboundDetail.setProductId(product.getId());
        outboundDetail.setStoreSku(product.getStoreSku());
        outboundDetail.setSku(product.getSku());
        outboundDetail.setJan(product.getJan());
        outboundDetail.setUnitPrice(product.getUnitPrice());
        outboundDetail.setYear(product.getYear());
        outboundDetail.setTypeId(product.getTypeId());
        outboundDetail.setTypeName(product.getTypeName());
        outboundDetail.setCategoryId(product.getCategoryId());
        outboundDetail.setCategoryName(product.getCategoryName());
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
