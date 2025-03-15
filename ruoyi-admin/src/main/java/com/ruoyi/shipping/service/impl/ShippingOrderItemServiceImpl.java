package com.ruoyi.shipping.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.shipping.mapper.ShippingOrderItemMapper;
import com.ruoyi.shipping.domain.ShippingOrderItem;
import com.ruoyi.shipping.domain.wrapper.ShippingOrderItemWrapper;
import com.ruoyi.shipping.service.IShippingOrderItemService;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

import com.ruoyi.common.core.service.BaseService;

import org.springframework.transaction.annotation.Transactional;

/**
 * 出货单明细Service业务层处理
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@Service
public class ShippingOrderItemServiceImpl extends BaseService<ShippingOrderItemWrapper> implements IShippingOrderItemService {
    @Resource
    private ShippingOrderItemMapper shippingOrderItemMapper;

    @Override
    public boolean checkCodeUnique(String code) {
        ShippingOrderItem query = new ShippingOrderItem();
        query.setCode(code);
        return Optional.of(query)
                .map(shippingOrderItemMapper::selectShippingOrderItemList)
                .map(List::size)
                .orElse(0) > 0;
    }

    @Override
    public ShippingOrderItemWrapper wrapper(ShippingOrderItem shippingOrderItem) {
        ShippingOrderItemWrapper wrapper = new ShippingOrderItemWrapper(shippingOrderItem);
        // todo 获取子表数据
        return wrapper;
    }

    @Override
    @Transactional
    public int addRel(ShippingOrderItemWrapper wrapper, ServiceFunction<ShippingOrderItemWrapper> function) {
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
     * 查询出货单明细
     *
     * @param id 出货单明细主键
     * @return 出货单明细
     */
    @Override
    public ShippingOrderItemWrapper selectShippingOrderItemById(Long id) {
        return this.wrapper(shippingOrderItemMapper.selectShippingOrderItemById(id));
    }

    /**
     * 查询出货单明细列表
     *
     * @param shippingOrderItem 出货单明细
     * @return 出货单明细
     */
    @Override
    public List<ShippingOrderItem> selectShippingOrderItemList(ShippingOrderItem shippingOrderItem) {
        return shippingOrderItemMapper.selectShippingOrderItemList(shippingOrderItem);
    }

    /**
     * 新增出货单明细
     *
     * @param shippingOrderItem 出货单明细
     * @return 结果
     */
    @Transactional
    @Override
    public int insertShippingOrderItem(ShippingOrderItemWrapper shippingOrderItem) {
        shippingOrderItem.setTenantId(getTenantId());
        return this.addRel(shippingOrderItem, shippingOrderItemMapper::insertShippingOrderItem);
    }

    @Transactional
    @Override
    public int insertShippingOrderItemBatch(List<ShippingOrderItemWrapper> shippingOrderItemList) {
        return StreamUtil.of(shippingOrderItemList)
                .mapToInt(this::insertShippingOrderItem)
                .sum();
    }

    /**
     * 修改出货单明细
     *
     * @param shippingOrderItem 出货单明细
     * @return 结果
     */
    @Transactional
    @Override
    public int updateShippingOrderItem(ShippingOrderItemWrapper shippingOrderItem) {
        this.deleteRel(shippingOrderItem.getId());
        shippingOrderItem.setVersion(shippingOrderItem.getVersion() + 1);
        return checkVersion(this.addRel(shippingOrderItem, shippingOrderItemMapper::updateShippingOrderItem));
    }

    /**
     * 修改出货单明细 不包含子表数据
     *
     * @param shippingOrderItem 出货单明细
     * @return 结果
     */
    @Transactional
    @Override
    public int updateShippingOrderItemOrigin(ShippingOrderItemWrapper shippingOrderItem) {
        shippingOrderItem.setVersion(shippingOrderItem.getVersion() + 1);
        return checkVersion(shippingOrderItemMapper.updateShippingOrderItem(shippingOrderItem));
    }

    @Transactional
    @Override
    public int updateShippingOrderItemBatch(List<ShippingOrderItemWrapper> shippingOrderItemList) {
        return StreamUtil.of(shippingOrderItemList)
                .mapToInt(this::updateShippingOrderItem)
                .sum();
    }

    /**
     * 批量删除出货单明细 - (逻辑删除)
     *
     * @param ids 需要删除的出货单明细主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteShippingOrderItemByIds(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return shippingOrderItemMapper.deleteShippingOrderItemByIds(ids);
    }

    /**
     * 批量删除出货单明细 - (物理删除)
     *
     * @param ids 需要删除的出货单明细主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteShippingOrderItemByIdsReal(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return shippingOrderItemMapper.deleteShippingOrderItemByIdsReal(ids);
    }

    /**
     * 删除出货单明细信息 - (逻辑删除)
     *
     * @param id 出货单明细主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteShippingOrderItemById(Long id) {
        this.deleteRel(id);
        return shippingOrderItemMapper.deleteShippingOrderItemById(id);
    }

    /**
     * 删除出货单明细信息 - (物理删除)
     *
     * @param id 出货单明细主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteShippingOrderItemByIdReal(Long id) {
        this.deleteRel(id);
        return shippingOrderItemMapper.deleteShippingOrderItemByIdReal(id);
    }
}
