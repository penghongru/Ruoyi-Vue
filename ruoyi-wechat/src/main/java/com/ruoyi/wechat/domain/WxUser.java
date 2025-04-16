package com.ruoyi.wechat.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.List;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 微信用户对象 wx_user
 * 
 * @author hongru.super@gmail.com
 * @date 2025-04-16
 */
@ApiModel(value = "微信用户")
public class WxUser extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "用户ID")
    private Long userId;

    @Excel(name = "编码")
    @ApiModelProperty(value = "编码")
    private String code;

    @Excel(name = "微信openid")
    @ApiModelProperty(value = "微信openid")
    private String openid;

    @Excel(name = "微信unionId")
    @ApiModelProperty(value = "微信unionId")
    private String unionId;

    @Excel(name = "昵称")
    @ApiModelProperty(value = "昵称")
    private String nickname;

    @Excel(name = "性别", readConverterExp = "0=：未知，1：男，2：女")
    @ApiModelProperty(value = "性别（0：未知，1：男，2：女）")
    private Integer sex;

    @Excel(name = "头像")
    @ApiModelProperty(value = "头像")
    private String headImgUrl;

    @Excel(name = "国家")
    @ApiModelProperty(value = "国家")
    private String country;

    @Excel(name = "省份")
    @ApiModelProperty(value = "省份")
    private String province;

    @Excel(name = "城市")
    @ApiModelProperty(value = "城市")
    private String city;

    @Excel(name = "语言")
    @ApiModelProperty(value = "语言")
    private String language;

    @Excel(name = "是否关注公众号", readConverterExp = "0=：未关注，1：已关注")
    @ApiModelProperty(value = "是否关注公众号（0：未关注，1：已关注）")
    private Integer subscribe;

    @Excel(name = "关注时间")
    @ApiModelProperty(value = "关注时间")
    private Long subscribeTime;

    @Excel(name = "来源", readConverterExp = "0=：公众号，1：小程序")
    @ApiModelProperty(value = "来源（0：公众号，1：小程序）")
    private Integer source;

    @Excel(name = "绑定状态", readConverterExp = "0=：未绑定，1：已绑定")
    @ApiModelProperty(value = "绑定状态（0：未绑定，1：已绑定）")
    private Integer bindStatus;

    @Excel(name = "状态")
    @ApiModelProperty(value = "状态")
    private String status;

    @ApiModelProperty(value = "拓展元数据")
    private String metadata;

    @ApiModelProperty(value = "租户id")
    private String tenantId;

    @ApiModelProperty(value = "乐观锁版本号")
    private Long version;

    @ApiModelProperty(value = "删除标记: 0-正常;2-删除")
    private String delFlag;

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getUserId() {
        return userId;
    }
    public void setCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
    public void setOpenid(String openid) {
        this.openid = openid;
    }

    public String getOpenid() {
        return openid;
    }
    public void setUnionId(String unionId) {
        this.unionId = unionId;
    }

    public String getUnionId() {
        return unionId;
    }
    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getNickname() {
        return nickname;
    }
    public void setSex(Integer sex) {
        this.sex = sex;
    }

    public Integer getSex() {
        return sex;
    }
    public void setHeadImgUrl(String headImgUrl) {
        this.headImgUrl = headImgUrl;
    }

    public String getHeadImgUrl() {
        return headImgUrl;
    }
    public void setCountry(String country) {
        this.country = country;
    }

    public String getCountry() {
        return country;
    }
    public void setProvince(String province) {
        this.province = province;
    }

    public String getProvince() {
        return province;
    }
    public void setCity(String city) {
        this.city = city;
    }

    public String getCity() {
        return city;
    }
    public void setLanguage(String language) {
        this.language = language;
    }

    public String getLanguage() {
        return language;
    }
    public void setSubscribe(Integer subscribe) {
        this.subscribe = subscribe;
    }

    public Integer getSubscribe() {
        return subscribe;
    }
    public void setSubscribeTime(Long subscribeTime) {
        this.subscribeTime = subscribeTime;
    }

    public Long getSubscribeTime() {
        return subscribeTime;
    }
    public void setSource(Integer source) {
        this.source = source;
    }

    public Integer getSource() {
        return source;
    }
    public void setBindStatus(Integer bindStatus) {
        this.bindStatus = bindStatus;
    }

    public Integer getBindStatus() {
        return bindStatus;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
    public void setMetadata(String metadata) {
        this.metadata = metadata;
    }

    public String getMetadata() {
        return metadata;
    }
    public void setTenantId(String tenantId) {
        this.tenantId = tenantId;
    }

    public String getTenantId() {
        return tenantId;
    }
    public void setVersion(Long version) {
        this.version = version;
    }

    public Long getVersion() {
        return version;
    }
    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
           .append("userId", getUserId())
           .append("code", getCode())
           .append("openid", getOpenid())
           .append("unionId", getUnionId())
           .append("nickname", getNickname())
           .append("sex", getSex())
           .append("headImgUrl", getHeadImgUrl())
           .append("country", getCountry())
           .append("province", getProvince())
           .append("city", getCity())
           .append("language", getLanguage())
           .append("subscribe", getSubscribe())
           .append("subscribeTime", getSubscribeTime())
           .append("source", getSource())
           .append("bindStatus", getBindStatus())
           .append("status", getStatus())
           .append("remark", getRemark())
           .append("metadata", getMetadata())
           .append("tenantId", getTenantId())
           .append("version", getVersion())
           .append("delFlag", getDelFlag())
           .append("createBy", getCreateBy())
           .append("createTime", getCreateTime())
           .append("updateBy", getUpdateBy())
           .append("updateTime", getUpdateTime())
            .toString();
    }
}
