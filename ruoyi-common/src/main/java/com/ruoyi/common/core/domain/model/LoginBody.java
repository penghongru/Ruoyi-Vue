package com.ruoyi.common.core.domain.model;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * 用户登录对象
 *
 * @author ruoyi
 */
@ApiModel("用户登录信息")
public class LoginBody {
    /**
     * 用户名
     */
    @ApiModelProperty(value = "用户名,微信手机号码登录不传")
    private String username;

    /**
     * 用户密码
     */
    @ApiModelProperty(value = "用户密码,微信手机号码登录不传")
    private String password;

    /**
     * 验证码
     */
    @ApiModelProperty(value = "验证码,微信手机号码登录不传")
    private String code;

    /**
     * 唯一标识
     */
    @ApiModelProperty(value = "唯一标识",required = true)
    private String uuid;

    /**
     * 用户类型: 0-后台用户;1-C端用户
     */
    @ApiModelProperty(value = "登录用户类型",example = "0-后台用户;1-C端用户",required = true)
    private String userType = "0";

    /**
     * 微信获取手机号码code
     */
    @ApiModelProperty(value = "微信获取手机号码code,微信手机号码登录必传")
    private String wxPhoneCode = "";

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public String getWxPhoneCode() {
        return wxPhoneCode;
    }

    public void setWxPhoneCode(String wxPhoneCode) {
        this.wxPhoneCode = wxPhoneCode;
    }
}
