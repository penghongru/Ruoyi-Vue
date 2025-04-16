package com.ruoyi.wechat.service;

import com.ruoyi.wechat.domain.WxPayOrder;

/**
 * 微信支付订单Service接口
 */
public interface IWxPayOrderService {
    /**
     * 根据订单ID查询微信支付订单
     * 
     * @param orderId 订单ID
     * @return 微信支付订单信息
     */
    public WxPayOrder selectWxPayOrderById(String orderId);
    
    /**
     * 根据商户订单号查询微信支付订单
     * 
     * @param outTradeNo 商户订单号
     * @return 微信支付订单信息
     */
    public WxPayOrder selectWxPayOrderByOutTradeNo(String outTradeNo);
    
    /**
     * 新增微信支付订单
     * 
     * @param wxPayOrder 微信支付订单信息
     * @return 结果
     */
    public int insertWxPayOrder(WxPayOrder wxPayOrder);
    
    /**
     * 修改微信支付订单
     * 
     * @param wxPayOrder 微信支付订单信息
     * @return 结果
     */
    public int updateWxPayOrder(WxPayOrder wxPayOrder);
} 