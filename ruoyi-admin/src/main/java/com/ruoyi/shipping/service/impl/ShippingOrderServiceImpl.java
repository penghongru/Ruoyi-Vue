package com.ruoyi.shipping.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.func.ServiceFunction;

import java.util.ArrayList;

import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.shipping.domain.ShippingOrderItem;
import com.ruoyi.shipping.mapper.ShippingOrderMapper;
import com.ruoyi.shipping.domain.ShippingOrder;
import com.ruoyi.shipping.domain.wrapper.ShippingOrderWrapper;
import com.ruoyi.shipping.service.IShippingOrderService;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

import com.ruoyi.common.core.service.BaseService;

import org.springframework.transaction.annotation.Transactional;

/**
 * 出货单Service业务层处理
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@Service
public class ShippingOrderServiceImpl extends BaseService<ShippingOrderWrapper> implements IShippingOrderService {
    @Resource
    private ShippingOrderMapper shippingOrderMapper;

    @Override
    public boolean checkCodeUnique(String code) {
        ShippingOrder query = new ShippingOrder();
        query.setCode(code);
        return Optional.of(query)
                .map(shippingOrderMapper::selectShippingOrderList)
                .map(List::size)
                .orElse(0) > 0;
    }

    @Override
    public ShippingOrderWrapper wrapper(ShippingOrder shippingOrder) {
        ShippingOrderWrapper wrapper = new ShippingOrderWrapper(shippingOrder);
        // todo 获取子表数据
        return wrapper;
    }

    @Override
    @Transactional
    public int addRel(ShippingOrderWrapper wrapper, ServiceFunction<ShippingOrderWrapper> function) {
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
     * 查询出货单
     *
     * @param id 出货单主键
     * @return 出货单
     */
    @Override
    public ShippingOrderWrapper selectShippingOrderById(Long id) {
        return this.wrapper(shippingOrderMapper.selectShippingOrderById(id));
    }

    /**
     * 查询出货单列表
     *
     * @param shippingOrder 出货单
     * @return 出货单
     */
    @Override
    public List<ShippingOrder> selectShippingOrderList(ShippingOrder shippingOrder) {
        return shippingOrderMapper.selectShippingOrderList(shippingOrder);
    }

    /**
     * 新增出货单
     *
     * @param shippingOrder 出货单
     * @return 结果
     */
    @Transactional
    @Override
    public int insertShippingOrder(ShippingOrderWrapper shippingOrder) {
        return this.addRel(shippingOrder, wrapper -> {
            int rows = shippingOrderMapper.insertShippingOrder(shippingOrder);
            insertShippingOrderItem(shippingOrder);
            return rows;
        });
    }

    @Transactional
    @Override
    public int insertShippingOrderBatch(List<ShippingOrderWrapper> shippingOrderList) {
        return StreamUtil.of(shippingOrderList)
                .mapToInt(this::insertShippingOrder)
                .sum();
    }

    /**
     * 修改出货单
     *
     * @param shippingOrder 出货单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateShippingOrder(ShippingOrderWrapper shippingOrder) {
        this.deleteRel(shippingOrder.getId());
        shippingOrderMapper.deleteShippingOrderItemByOrderId(shippingOrder.getId());
        insertShippingOrderItem(shippingOrder);
        shippingOrder.setVersion(shippingOrder.getVersion() + 1);
        return checkVersion(this.addRel(shippingOrder, shippingOrderMapper::updateShippingOrder));
    }

    /**
     * 修改出货单 不包含子表数据
     *
     * @param shippingOrder 出货单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateShippingOrderOrigin(ShippingOrderWrapper shippingOrder) {
        shippingOrder.setVersion(shippingOrder.getVersion() + 1);
        return checkVersion(shippingOrderMapper.updateShippingOrder(shippingOrder));
    }

    @Transactional
    @Override
    public int updateShippingOrderBatch(List<ShippingOrderWrapper> shippingOrderList) {
        return StreamUtil.of(shippingOrderList)
                .mapToInt(this::updateShippingOrder)
                .sum();
    }

    /**
     * 批量删除出货单 - (逻辑删除)
     *
     * @param ids 需要删除的出货单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteShippingOrderByIds(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return shippingOrderMapper.deleteShippingOrderByIds(ids);
    }

    /**
     * 批量删除出货单 - (物理删除)
     *
     * @param ids 需要删除的出货单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteShippingOrderByIdsReal(Long[] ids) {
        shippingOrderMapper.deleteShippingOrderItemByOrderIds(ids);
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return shippingOrderMapper.deleteShippingOrderByIdsReal(ids);
    }

    /**
     * 删除出货单信息 - (逻辑删除)
     *
     * @param id 出货单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteShippingOrderById(Long id) {
        this.deleteRel(id);
        return shippingOrderMapper.deleteShippingOrderById(id);
    }

    /**
     * 删除出货单信息 - (物理删除)
     *
     * @param id 出货单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteShippingOrderByIdReal(Long id) {
        shippingOrderMapper.deleteShippingOrderItemByOrderId(id);
        this.deleteRel(id);
        return shippingOrderMapper.deleteShippingOrderByIdReal(id);
    }

    /**
     * 新增出货单明细信息
     *
     * @param shippingOrder 出货单对象
     */
    public void insertShippingOrderItem(ShippingOrder shippingOrder) {
        List<ShippingOrderItem> shippingOrderItemList = shippingOrder.getShippingOrderItemList();
        Long id = shippingOrder.getId();
        if (StringUtils.isNotNull(shippingOrderItemList)) {
            List<ShippingOrderItem> list = new ArrayList<ShippingOrderItem>();
            for (ShippingOrderItem shippingOrderItem : shippingOrderItemList) {
                shippingOrderItem.setOrderId(id);
                shippingOrderItem.setCreateBy(shippingOrder.getCreateBy());
                shippingOrderItem.setCreateTime(shippingOrder.getCreateTime());
                shippingOrderItem.setUpdateBy(shippingOrder.getUpdateBy());
                shippingOrderItem.setUpdateTime(shippingOrder.getUpdateTime());
                list.add(shippingOrderItem);
            }
            if (!list.isEmpty()) {
                shippingOrderMapper.batchShippingOrderItem(list);
            }
        }
    }
}
