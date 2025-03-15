package com.ruoyi.shipping.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.func.ServiceFunction;

import java.util.ArrayList;

import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.shipping.domain.DeliveryOrderItem;
import com.ruoyi.shipping.mapper.DeliveryOrderMapper;
import com.ruoyi.shipping.domain.DeliveryOrder;
import com.ruoyi.shipping.domain.wrapper.DeliveryOrderWrapper;
import com.ruoyi.shipping.service.IDeliveryOrderService;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

import com.ruoyi.common.core.service.BaseService;

import org.springframework.transaction.annotation.Transactional;

/**
 * 送货单Service业务层处理
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@Service
public class DeliveryOrderServiceImpl extends BaseService<DeliveryOrderWrapper> implements IDeliveryOrderService {
    @Resource
    private DeliveryOrderMapper deliveryOrderMapper;

    @Override
    public boolean checkCodeUnique(String code) {
        DeliveryOrder query = new DeliveryOrder();
        query.setCode(code);
        return Optional.of(query)
                .map(deliveryOrderMapper::selectDeliveryOrderList)
                .map(List::size)
                .orElse(0) > 0;
    }

    @Override
    public DeliveryOrderWrapper wrapper(DeliveryOrder deliveryOrder) {
        DeliveryOrderWrapper wrapper = new DeliveryOrderWrapper(deliveryOrder);
        // todo 获取子表数据
        return wrapper;
    }

    @Override
    @Transactional
    public int addRel(DeliveryOrderWrapper wrapper, ServiceFunction<DeliveryOrderWrapper> function) {
        int result = function.apply(wrapper);
        // todo 保存子表数据
        return result;
    }

    @Override
    @Transactional
    public void deleteRel(Long id) {
        // todo 删除子表数据
    }

    /**
     * 查询送货单
     *
     * @param id 送货单主键
     * @return 送货单
     */
    @Override
    public DeliveryOrderWrapper selectDeliveryOrderById(Long id) {
        return this.wrapper(deliveryOrderMapper.selectDeliveryOrderById(id));
    }

    /**
     * 查询送货单列表
     *
     * @param deliveryOrder 送货单
     * @return 送货单
     */
    @Override
    public List<DeliveryOrder> selectDeliveryOrderList(DeliveryOrder deliveryOrder) {
        return deliveryOrderMapper.selectDeliveryOrderList(deliveryOrder);
    }

    /**
     * 新增送货单
     *
     * @param deliveryOrder 送货单
     * @return 结果
     */
    @Transactional
    @Override
    public int insertDeliveryOrder(DeliveryOrderWrapper deliveryOrder) {
        return this.addRel(deliveryOrder, wrapper -> {
            int rows = deliveryOrderMapper.insertDeliveryOrder(deliveryOrder);
            insertDeliveryOrderItem(deliveryOrder);
            return rows;
        });
    }

    @Transactional
    @Override
    public int insertDeliveryOrderBatch(List<DeliveryOrderWrapper> deliveryOrderList) {
        return StreamUtil.of(deliveryOrderList)
                .mapToInt(this::insertDeliveryOrder)
                .sum();
    }

    /**
     * 修改送货单
     *
     * @param deliveryOrder 送货单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateDeliveryOrder(DeliveryOrderWrapper deliveryOrder) {
        this.deleteRel(deliveryOrder.getId());
        deliveryOrderMapper.deleteDeliveryOrderItemByOrderId(deliveryOrder.getId());
        insertDeliveryOrderItem(deliveryOrder);
        deliveryOrder.setVersion(deliveryOrder.getVersion() + 1);
        return checkVersion(this.addRel(deliveryOrder, deliveryOrderMapper::updateDeliveryOrder));
    }

    /**
     * 修改送货单 不包含子表数据
     *
     * @param deliveryOrder 送货单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateDeliveryOrderOrigin(DeliveryOrderWrapper deliveryOrder) {
        deliveryOrder.setVersion(deliveryOrder.getVersion() + 1);
        return checkVersion(deliveryOrderMapper.updateDeliveryOrder(deliveryOrder));
    }

    @Transactional
    @Override
    public int updateDeliveryOrderBatch(List<DeliveryOrderWrapper> deliveryOrderList) {
        return StreamUtil.of(deliveryOrderList)
                .mapToInt(this::updateDeliveryOrder)
                .sum();
    }

    /**
     * 批量删除送货单 - (逻辑删除)
     *
     * @param ids 需要删除的送货单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteDeliveryOrderByIds(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return deliveryOrderMapper.deleteDeliveryOrderByIds(ids);
    }

    /**
     * 批量删除送货单 - (物理删除)
     *
     * @param ids 需要删除的送货单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteDeliveryOrderByIdsReal(Long[] ids) {
        deliveryOrderMapper.deleteDeliveryOrderItemByOrderIds(ids);
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return deliveryOrderMapper.deleteDeliveryOrderByIdsReal(ids);
    }

    /**
     * 删除送货单信息 - (逻辑删除)
     *
     * @param id 送货单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteDeliveryOrderById(Long id) {
        this.deleteRel(id);
        return deliveryOrderMapper.deleteDeliveryOrderById(id);
    }

    /**
     * 删除送货单信息 - (物理删除)
     *
     * @param id 送货单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteDeliveryOrderByIdReal(Long id) {
        deliveryOrderMapper.deleteDeliveryOrderItemByOrderId(id);
        this.deleteRel(id);
        return deliveryOrderMapper.deleteDeliveryOrderByIdReal(id);
    }

    /**
     * 新增送货单子信息
     *
     * @param deliveryOrder 送货单对象
     */
    public void insertDeliveryOrderItem(DeliveryOrder deliveryOrder) {
        List<DeliveryOrderItem> deliveryOrderItemList = deliveryOrder.getDeliveryOrderItemList();
        Long id = deliveryOrder.getId();
        if (StringUtils.isNotNull(deliveryOrderItemList)) {
            List<DeliveryOrderItem> list = new ArrayList<DeliveryOrderItem>();
            for (DeliveryOrderItem deliveryOrderItem : deliveryOrderItemList) {
                deliveryOrderItem.setOrderId(id);
                deliveryOrderItem.setCreateBy(deliveryOrder.getCreateBy());
                deliveryOrderItem.setCreateTime(deliveryOrder.getCreateTime());
                deliveryOrderItem.setUpdateBy(deliveryOrder.getUpdateBy());
                deliveryOrderItem.setUpdateTime(deliveryOrder.getUpdateTime());
                list.add(deliveryOrderItem);
            }
            if (!list.isEmpty()) {
                deliveryOrderMapper.batchDeliveryOrderItem(list);
            }
        }
    }
}
