package com.ruoyi.storage.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.storage.mapper.OutboundOrderMapper;
import com.ruoyi.storage.domain.OutboundOrder;
import com.ruoyi.storage.service.IOutboundOrderService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 出库单Service业务层处理
 *
 * @author hongru
 * @date 2025-03-04
 */
@Service
public class OutboundOrderServiceImpl implements IOutboundOrderService {
    @Resource
    private OutboundOrderMapper outboundOrderMapper;

    /**
     * 查询出库单
     *
     * @param id 出库单主键
     * @return 出库单
     */
    @Override
    public OutboundOrder selectOutboundOrderById(Long id) {
        return outboundOrderMapper.selectOutboundOrderById(id);
    }

    /**
     * 查询出库单列表
     *
     * @param outboundOrder 出库单
     * @return 出库单
     */
    @Override
    public List<OutboundOrder> selectOutboundOrderList(OutboundOrder outboundOrder) {
        return outboundOrderMapper.selectOutboundOrderList(outboundOrder);
    }

    /**
     * 新增出库单
     *
     * @param outboundOrder 出库单
     * @return 结果
     */
    @Override
    public int insertOutboundOrder(OutboundOrder outboundOrder) {
        return outboundOrderMapper.insertOutboundOrder(outboundOrder);
    }

    @Transactional
    @Override
    public int insertOutboundOrderBatch(List<OutboundOrder> outboundOrderList) {
        return StreamUtil.of(outboundOrderList)
                .mapToInt(this::insertOutboundOrder)
                .sum();
    }

    /**
     * 修改出库单
     *
     * @param outboundOrder 出库单
     * @return 结果
     */
    @Override
    public int updateOutboundOrder(OutboundOrder outboundOrder) {
        return outboundOrderMapper.updateOutboundOrder(outboundOrder);
    }

    @Transactional
    @Override
    public int updateOutboundOrderBatch(List<OutboundOrder> outboundOrderList) {
        return StreamUtil.of(outboundOrderList)
                .mapToInt(this::updateOutboundOrder)
                .sum();
    }

    /**
     * 批量删除出库单
     *
     * @param ids 需要删除的出库单主键
     * @return 结果
     */
    @Override
    public int deleteOutboundOrderByIds(Long[] ids) {
        return outboundOrderMapper.deleteOutboundOrderByIds(ids);
    }

    /**
     * 删除出库单信息
     *
     * @param id 出库单主键
     * @return 结果
     */
    @Override
    public int deleteOutboundOrderById(Long id) {
        return outboundOrderMapper.deleteOutboundOrderById(id);
    }
}
