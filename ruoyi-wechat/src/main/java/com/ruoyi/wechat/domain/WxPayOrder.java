package com.ruoyi.wechat.domain;

import lombok.Data;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 微信支付订单信息
 */
public class WxPayOrder extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /** 订单ID */
    private String orderId;
    
    /** 微信支付订单号 */
    private String transactionId;
    
    /** 商户订单号 */
    private String outTradeNo;
    
    /** 商品描述 */
    private String body;
    
    /** 商品详情 */
    private String detail;
    
    /** 订单金额（分） */
    private Integer totalFee;
    
    /** 支付状态（0：未支付，1：支付成功，2：支付失败，3：已退款） */
    private Integer payStatus;
    
    /** 支付时间 */
    private String payTime;
    
    /** 微信openid */
    private String openid;
    
    /** 用户ID */
    private Long userId;
    
    /** 支付来源（0：公众号支付，1：小程序支付，2：H5支付，3：NATIVE支付） */
    private Integer payFrom;
    
    /** 回调状态（0：未回调，1：已回调） */
    private Integer notifyStatus;
    
    /** 回调时间 */
    private String notifyTime;

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getOutTradeNo() {
        return outTradeNo;
    }

    public void setOutTradeNo(String outTradeNo) {
        this.outTradeNo = outTradeNo;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public String getDetail() {
        return detail;
    }

    public void setDetail(String detail) {
        this.detail = detail;
    }

    public Integer getTotalFee() {
        return totalFee;
    }

    public void setTotalFee(Integer totalFee) {
        this.totalFee = totalFee;
    }

    public Integer getPayStatus() {
        return payStatus;
    }

    public void setPayStatus(Integer payStatus) {
        this.payStatus = payStatus;
    }

    public String getPayTime() {
        return payTime;
    }

    public void setPayTime(String payTime) {
        this.payTime = payTime;
    }

    public String getOpenid() {
        return openid;
    }

    public void setOpenid(String openid) {
        this.openid = openid;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Integer getPayFrom() {
        return payFrom;
    }

    public void setPayFrom(Integer payFrom) {
        this.payFrom = payFrom;
    }

    public Integer getNotifyStatus() {
        return notifyStatus;
    }

    public void setNotifyStatus(Integer notifyStatus) {
        this.notifyStatus = notifyStatus;
    }

    public String getNotifyTime() {
        return notifyTime;
    }

    public void setNotifyTime(String notifyTime) {
        this.notifyTime = notifyTime;
    }
}