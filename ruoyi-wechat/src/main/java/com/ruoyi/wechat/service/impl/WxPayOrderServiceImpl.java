package com.ruoyi.wechat.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.wechat.mapper.WxPayOrderMapper;
import com.ruoyi.wechat.domain.WxPayOrder;
import com.ruoyi.wechat.service.IWxPayOrderService;

/**
 * 微信支付订单Service业务层处理
 */
@Service
public class WxPayOrderServiceImpl implements IWxPayOrderService {
    @Autowired
    private WxPayOrderMapper wxPayOrderMapper;

    /**
     * 根据订单ID查询微信支付订单
     * 
     * @param orderId 订单ID
     * @return 微信支付订单信息
     */
    @Override
    public WxPayOrder selectWxPayOrderById(String orderId) {
        return wxPayOrderMapper.selectWxPayOrderById(orderId);
    }
    
    /**
     * 根据商户订单号查询微信支付订单
     * 
     * @param outTradeNo 商户订单号
     * @return 微信支付订单信息
     */
    @Override
    public WxPayOrder selectWxPayOrderByOutTradeNo(String outTradeNo) {
        return wxPayOrderMapper.selectWxPayOrderByOutTradeNo(outTradeNo);
    }
    
    /**
     * 新增微信支付订单
     * 
     * @param wxPayOrder 微信支付订单信息
     * @return 结果
     */
    @Override
    public int insertWxPayOrder(WxPayOrder wxPayOrder) {
        return wxPayOrderMapper.insertWxPayOrder(wxPayOrder);
    }
    
    /**
     * 修改微信支付订单
     * 
     * @param wxPayOrder 微信支付订单信息
     * @return 结果
     */
    @Override
    public int updateWxPayOrder(WxPayOrder wxPayOrder) {
        return wxPayOrderMapper.updateWxPayOrder(wxPayOrder);
    }
} 