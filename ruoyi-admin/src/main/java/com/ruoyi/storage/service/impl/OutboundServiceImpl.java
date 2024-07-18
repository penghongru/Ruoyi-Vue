package com.ruoyi.storage.service.impl;

import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.order.domain.OrderDetail;
import com.ruoyi.order.domain.PurchaseDetail;
import com.ruoyi.order.mapper.OrderMapper;
import com.ruoyi.storage.domain.Outbound;
import com.ruoyi.storage.domain.OutboundDetail;
import com.ruoyi.storage.mapper.OutboundMapper;
import com.ruoyi.storage.service.IOutboundService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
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
