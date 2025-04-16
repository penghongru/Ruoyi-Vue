package com.ruoyi.wechat.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import me.chanjar.weixin.mp.api.WxMpService;
import me.chanjar.weixin.mp.api.impl.WxMpServiceImpl;
import me.chanjar.weixin.mp.config.impl.WxMpDefaultConfigImpl;

import cn.binarywang.wx.miniapp.api.WxMaService;
import cn.binarywang.wx.miniapp.api.impl.WxMaServiceImpl;
import cn.binarywang.wx.miniapp.config.impl.WxMaDefaultConfigImpl;

import com.github.binarywang.wxpay.config.WxPayConfig;
import com.github.binarywang.wxpay.service.WxPayService;
import com.github.binarywang.wxpay.service.impl.WxPayServiceImpl;

import lombok.Data;
import org.springframework.stereotype.Component;

/**
 * 微信相关配置
 */
@Data
@Component
@Configuration
@ConfigurationProperties(prefix = "wechat")
public class WechatConfig {
    
    /**
     * 微信公众号配置
     */
    private Mp mp = new Mp();
    
    /**
     * 微信小程序配置
     */
    private Ma ma = new Ma();
    
    /**
     * 微信支付配置
     */
    private Pay pay = new Pay();

    @Data
    public static class Mp {
        /**
         * 设置微信公众号的appid
         */
        private String appId;

        /**
         * 设置微信公众号的app secret
         */
        private String secret;

        /**
         * 设置微信公众号的token
         */
        private String token;

        /**
         * 设置微信公众号的EncodingAESKey
         */
        private String aesKey;
    }

    @Data
    public static class Ma {
        /**
         * 设置微信小程序的appid
         */
        private String appId;

        /**
         * 设置微信小程序的app secret
         */
        private String secret;
    }

    @Data
    public static class Pay {
        /**
         * 微信支付商户号
         */
        private String mchId;
        
        /**
         * 微信支付商户密钥
         */
        private String mchKey;
        
        /**
         * 服务商模式下的子商户公众账号ID
         */
        private String subAppId;
        
        /**
         * 服务商模式下的子商户号
         */
        private String subMchId;
        
        /**
         * apiclient_cert.p12的绝对路径
         */
        private String keyPath;
        
        /**
         * 微信支付回调地址
         */
        private String notifyUrl;
    }

    @Bean
    public WxMpService wxMpService() {
        WxMpService wxMpService = new WxMpServiceImpl();
        WxMpDefaultConfigImpl config = new WxMpDefaultConfigImpl();
        config.setAppId(mp.getAppId());
        config.setSecret(mp.getSecret());
        config.setToken(mp.getToken());
        config.setAesKey(mp.getAesKey());
        wxMpService.setWxMpConfigStorage(config);
        return wxMpService;
    }

    @Bean
    public WxMaService wxMaService() {
        WxMaService wxMaService = new WxMaServiceImpl();
        WxMaDefaultConfigImpl config = new WxMaDefaultConfigImpl();
        config.setAppid(ma.getAppId());
        config.setSecret(ma.getSecret());
        wxMaService.setWxMaConfig(config);
        return wxMaService;
    }

    @Bean
    public WxPayService wxPayService() {
        WxPayService wxPayService = new WxPayServiceImpl();
        WxPayConfig payConfig = new WxPayConfig();
        payConfig.setAppId(mp.getAppId());
        payConfig.setMchId(pay.getMchId());
        payConfig.setMchKey(pay.getMchKey());
        payConfig.setSubAppId(pay.getSubAppId());
        payConfig.setSubMchId(pay.getSubMchId());
        payConfig.setKeyPath(pay.getKeyPath());
        payConfig.setNotifyUrl(pay.getNotifyUrl());
        wxPayService.setConfig(payConfig);
        return wxPayService;
    }
} 