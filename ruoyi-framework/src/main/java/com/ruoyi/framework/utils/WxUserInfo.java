package com.ruoyi.framework.utils;


public class WxUserInfo {
    //openId
    private String openId;
    //微信昵称

    private String nickname;
    //微信头像地址

    private String avatarUrl;
    //省份

    private String province;
    //城市

    private String city;
    //国家

    private String country;
    //性别

    private String gender;
    //语言

    private String language;

    //用户绑定的手机号
    private String phoneNumber;

    public WxUserInfo(String openId, String nickname, String avatarUrl, String province, String city, String country, String gender, String language, String phoneNumber) {
        this.openId = openId;
        this.nickname = nickname;
        this.avatarUrl = avatarUrl;
        this.province = province;
        this.city = city;
        this.country = country;
        this.gender = gender;
        this.language = language;
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String toString() {
        return "WxUserInfo{" +
                "openId='" + openId + '\'' +
                ", nickname='" + nickname + '\'' +
                ", avatarUrl='" + avatarUrl + '\'' +
                ", province='" + province + '\'' +
                ", city='" + city + '\'' +
                ", country='" + country + '\'' +
                ", gender='" + gender + '\'' +
                ", language='" + language + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                '}';
    }

    public String getOpenId() {
        return openId;
    }

    public void setOpenId(String openId) {
        this.openId = openId;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getAvatarUrl() {
        return avatarUrl;
    }

    public void setAvatarUrl(String avatarUrl) {
        this.avatarUrl = avatarUrl;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
