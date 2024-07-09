package com.ruoyi.order.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.order.mapper.OrderWriteOffMapper;
import com.ruoyi.order.domain.OrderWriteOff;
import com.ruoyi.order.service.IOrderWriteOffService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 订单冲销Service业务层处理
 * 
 * @author hongru
 * @date 2024-07-10
 */
@Service
public class OrderWriteOffServiceImpl implements IOrderWriteOffService {
    @Resource
    private OrderWriteOffMapper orderWriteOffMapper;

    /**
     * 查询订单冲销
     * 
     * @param id 订单冲销主键
     * @return 订单冲销
     */
    @Override
    public OrderWriteOff selectOrderWriteOffById(Long id) {
        return orderWriteOffMapper.selectOrderWriteOffById(id);
    }

    /**
     * 查询订单冲销列表
     * 
     * @param orderWriteOff 订单冲销
     * @return 订单冲销
     */
    @Override
    public List<OrderWriteOff> selectOrderWriteOffList(OrderWriteOff orderWriteOff) {
        return orderWriteOffMapper.selectOrderWriteOffList(orderWriteOff);
    }

    /**
     * 新增订单冲销
     * 
     * @param orderWriteOff 订单冲销
     * @return 结果
     */
    @Override
    public int insertOrderWriteOff(OrderWriteOff orderWriteOff) {
        return orderWriteOffMapper.insertOrderWriteOff(orderWriteOff);
    }

    @Transactional
    @Override
    public int insertOrderWriteOffBatch(List<OrderWriteOff> orderWriteOffList) {
        return StreamUtil.of(orderWriteOffList)
                .mapToInt(this::insertOrderWriteOff)
                .sum();
    }

    /**
     * 修改订单冲销
     * 
     * @param orderWriteOff 订单冲销
     * @return 结果
     */
    @Override
    public int updateOrderWriteOff(OrderWriteOff orderWriteOff) {
        return orderWriteOffMapper.updateOrderWriteOff(orderWriteOff);
    }

    @Transactional
    @Override
    public int updateOrderWriteOffBatch(List<OrderWriteOff> orderWriteOffList) {
        return StreamUtil.of(orderWriteOffList)
                .mapToInt(this::updateOrderWriteOff)
                .sum();
    }

    /**
     * 批量删除订单冲销
     * 
     * @param ids 需要删除的订单冲销主键
     * @return 结果
     */
    @Override
    public int deleteOrderWriteOffByIds(Long[] ids) {
        return orderWriteOffMapper.deleteOrderWriteOffByIds(ids);
    }

    /**
     * 删除订单冲销信息
     * 
     * @param id 订单冲销主键
     * @return 结果
     */
    @Override
    public int deleteOrderWriteOffById(Long id) {
        return orderWriteOffMapper.deleteOrderWriteOffById(id);
    }
}
