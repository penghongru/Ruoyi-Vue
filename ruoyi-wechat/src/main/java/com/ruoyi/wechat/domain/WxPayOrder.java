package com.ruoyi.wechat.domain;

import lombok.Data;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 微信支付订单信息
 */
@Data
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
} 