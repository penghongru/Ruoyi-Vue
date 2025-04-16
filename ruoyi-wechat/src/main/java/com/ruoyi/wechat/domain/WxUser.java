package com.ruoyi.wechat.domain;

import lombok.Data;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 微信用户信息
 */
@Data
public class WxUser extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /** 用户ID */
    private Long userId;
    
    /** 微信openid */
    private String openid;
    
    /** 微信unionid */
    private String unionid;
    
    /** 昵称 */
    private String nickname;
    
    /** 性别（0：未知，1：男，2：女） */
    private Integer sex;
    
    /** 头像 */
    private String headimgurl;
    
    /** 国家 */
    private String country;
    
    /** 省份 */
    private String province;
    
    /** 城市 */
    private String city;
    
    /** 语言 */
    private String language;
    
    /** 是否关注公众号（0：未关注，1：已关注） */
    private Integer subscribe;
    
    /** 关注时间 */
    private Long subscribeTime;
    
    /** 来源（0：公众号，1：小程序） */
    private Integer source;
    
    /** 绑定状态（0：未绑定，1：已绑定） */
    private Integer bindStatus;
} 