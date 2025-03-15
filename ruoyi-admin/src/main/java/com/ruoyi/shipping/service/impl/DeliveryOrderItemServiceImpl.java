package com.ruoyi.shipping.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.shipping.mapper.DeliveryOrderItemMapper;
import com.ruoyi.shipping.domain.DeliveryOrderItem;
import com.ruoyi.shipping.domain.wrapper.DeliveryOrderItemWrapper;
import com.ruoyi.shipping.service.IDeliveryOrderItemService;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

import com.ruoyi.common.core.service.BaseService;

import org.springframework.transaction.annotation.Transactional;

/**
 * 送货单子Service业务层处理
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@Service
public class DeliveryOrderItemServiceImpl extends BaseService<DeliveryOrderItemWrapper> implements IDeliveryOrderItemService {
    @Resource
    private DeliveryOrderItemMapper deliveryOrderItemMapper;

    @Override
    public boolean checkCodeUnique(String code) {
        DeliveryOrderItem query = new DeliveryOrderItem();
        query.setCode(code);
        return Optional.of(query)
                .map(deliveryOrderItemMapper::selectDeliveryOrderItemList)
                .map(List::size)
                .orElse(0) > 0;
    }

    @Override
    public DeliveryOrderItemWrapper wrapper(DeliveryOrderItem deliveryOrderItem) {
        DeliveryOrderItemWrapper wrapper = new DeliveryOrderItemWrapper(deliveryOrderItem);
        // todo 获取子表数据
        return wrapper;
    }

    @Override
    @Transactional
    public int addRel(DeliveryOrderItemWrapper wrapper, ServiceFunction<DeliveryOrderItemWrapper> function) {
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
     * 查询送货单子
     *
     * @param id 送货单子主键
     * @return 送货单子
     */
    @Override
    public DeliveryOrderItemWrapper selectDeliveryOrderItemById(Long id) {
        return this.wrapper(deliveryOrderItemMapper.selectDeliveryOrderItemById(id));
    }

    /**
     * 查询送货单子列表
     *
     * @param deliveryOrderItem 送货单子
     * @return 送货单子
     */
    @Override
    public List<DeliveryOrderItem> selectDeliveryOrderItemList(DeliveryOrderItem deliveryOrderItem) {
        return deliveryOrderItemMapper.selectDeliveryOrderItemList(deliveryOrderItem);
    }

    /**
     * 新增送货单子
     *
     * @param deliveryOrderItem 送货单子
     * @return 结果
     */
    @Transactional
    @Override
    public int insertDeliveryOrderItem(DeliveryOrderItemWrapper deliveryOrderItem) {
        deliveryOrderItem.setTenantId(getTenantId());
        return this.addRel(deliveryOrderItem, deliveryOrderItemMapper::insertDeliveryOrderItem);
    }

    @Transactional
    @Override
    public int insertDeliveryOrderItemBatch(List<DeliveryOrderItemWrapper> deliveryOrderItemList) {
        return StreamUtil.of(deliveryOrderItemList)
                .mapToInt(this::insertDeliveryOrderItem)
                .sum();
    }

    /**
     * 修改送货单子
     *
     * @param deliveryOrderItem 送货单子
     * @return 结果
     */
    @Transactional
    @Override
    public int updateDeliveryOrderItem(DeliveryOrderItemWrapper deliveryOrderItem) {
        this.deleteRel(deliveryOrderItem.getId());
        deliveryOrderItem.setVersion(deliveryOrderItem.getVersion() + 1);
        return checkVersion(this.addRel(deliveryOrderItem, deliveryOrderItemMapper::updateDeliveryOrderItem));
    }

    /**
     * 修改送货单子 不包含子表数据
     *
     * @param deliveryOrderItem 送货单子
     * @return 结果
     */
    @Transactional
    @Override
    public int updateDeliveryOrderItemOrigin(DeliveryOrderItemWrapper deliveryOrderItem) {
        deliveryOrderItem.setVersion(deliveryOrderItem.getVersion() + 1);
        return checkVersion(deliveryOrderItemMapper.updateDeliveryOrderItem(deliveryOrderItem));
    }

    @Transactional
    @Override
    public int updateDeliveryOrderItemBatch(List<DeliveryOrderItemWrapper> deliveryOrderItemList) {
        return StreamUtil.of(deliveryOrderItemList)
                .mapToInt(this::updateDeliveryOrderItem)
                .sum();
    }

    /**
     * 批量删除送货单子 - (逻辑删除)
     *
     * @param ids 需要删除的送货单子主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteDeliveryOrderItemByIds(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return deliveryOrderItemMapper.deleteDeliveryOrderItemByIds(ids);
    }

    /**
     * 批量删除送货单子 - (物理删除)
     *
     * @param ids 需要删除的送货单子主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteDeliveryOrderItemByIdsReal(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return deliveryOrderItemMapper.deleteDeliveryOrderItemByIdsReal(ids);
    }

    /**
     * 删除送货单子信息 - (逻辑删除)
     *
     * @param id 送货单子主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteDeliveryOrderItemById(Long id) {
        this.deleteRel(id);
        return deliveryOrderItemMapper.deleteDeliveryOrderItemById(id);
    }

    /**
     * 删除送货单子信息 - (物理删除)
     *
     * @param id 送货单子主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteDeliveryOrderItemByIdReal(Long id) {
        this.deleteRel(id);
        return deliveryOrderItemMapper.deleteDeliveryOrderItemByIdReal(id);
    }
}
