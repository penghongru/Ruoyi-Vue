package com.ruoyi.order.service;

import java.util.List;
import com.ruoyi.order.domain.OrderWriteOff;

/**
 * 订单冲销Service接口
 * 
 * @author hongru
 * @date 2024-07-10
 */
public interface IOrderWriteOffService {
    /**
     * 查询订单冲销
     * 
     * @param id 订单冲销主键
     * @return 订单冲销
     */
    OrderWriteOff selectOrderWriteOffById(Long id);

    /**
     * 查询订单冲销列表
     * 
     * @param orderWriteOff 订单冲销
     * @return 订单冲销集合
     */
    List<OrderWriteOff> selectOrderWriteOffList(OrderWriteOff orderWriteOff);

    /**
     * 新增订单冲销
     * 
     * @param orderWriteOff 订单冲销
     * @return 结果
     */
    int insertOrderWriteOff(OrderWriteOff orderWriteOff);

    /**
     * 批量新增订单冲销
     *
     * @param orderWriteOffList 订单冲销集合
     * @return 结果
     */
    int insertOrderWriteOffBatch(List<OrderWriteOff> orderWriteOffList);

    /**
     * 修改订单冲销
     * 
     * @param orderWriteOff 订单冲销
     * @return 结果
     */
    int updateOrderWriteOff(OrderWriteOff orderWriteOff);

    /**
     * 批量修改订单冲销
     * 
     * @param orderWriteOffList 订单冲销集合
     * @return 结果
     */
    int updateOrderWriteOffBatch(List<OrderWriteOff> orderWriteOffList);

    /**
     * 批量删除订单冲销
     * 
     * @param ids 需要删除的订单冲销主键集合
     * @return 结果
     */
    int deleteOrderWriteOffByIds(Long[] ids);

    /**
     * 删除订单冲销信息
     * 
     * @param id 订单冲销主键
     * @return 结果
     */
    int deleteOrderWriteOffById(Long id);
}
