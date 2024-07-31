package com.ruoyi.framework.web.domain;

public class PublicSettle {
    private String appId;
    private String appSecret;
    private String mchId;
    private String wxPayNotifyUrl;
    private String diamondProp;
    private String notify;
    private String merchantSerialNumber;
    private String apiV3Key;
    private String v3BackNotifyUrl;
    private String serviceCode;
    private String maxPay;
    private String RMB2Diamond;

    public String getServiceCode() {
        return serviceCode;
    }

    public void setServiceCode(String serviceCode) {
        this.serviceCode = serviceCode;
    }

    public String getMaxPay() {
        return maxPay;
    }

    public void setMaxPay(String maxPay) {
        this.maxPay = maxPay;
    }

    public String getRMB2Diamond() {
        return RMB2Diamond;
    }

    public void setRMB2Diamond(String RMB2Diamond) {
        this.RMB2Diamond = RMB2Diamond;
    }

    public String getMerchantSerialNumber() {
        return merchantSerialNumber;
    }

    public void setMerchantSerialNumber(String merchantSerialNumber) {
        this.merchantSerialNumber = merchantSerialNumber;
    }

    public String getApiV3Key() {
        return apiV3Key;
    }

    public void setApiV3Key(String apiV3Key) {
        this.apiV3Key = apiV3Key;
    }

    public String getV3BackNotifyUrl() {
        return v3BackNotifyUrl;
    }

    public void setV3BackNotifyUrl(String v3BackNotifyUrl) {
        this.v3BackNotifyUrl = v3BackNotifyUrl;
    }

    public String getAppId() {
        return appId;
    }

    public void setAppId(String appId) {
        this.appId = appId;
    }

    public String getAppSecret() {
        return appSecret;
    }

    public void setAppSecret(String appSecret) {
        this.appSecret = appSecret;
    }

    public String getMchId() {
        return mchId;
    }

    public void setMchId(String mchId) {
        this.mchId = mchId;
    }

    public String getWxPayNotifyUrl() {
        return wxPayNotifyUrl;
    }

    public void setWxPayNotifyUrl(String wxPayNotifyUrl) {
        this.wxPayNotifyUrl = wxPayNotifyUrl;
    }

    public String getDiamondProp() {
        return diamondProp;
    }

    public void setDiamondProp(String diamondProp) {
        this.diamondProp = diamondProp;
    }

    public String getNotify() {
        return notify;
    }

    public void setNotify(String notify) {
        this.notify = notify;
    }
}
