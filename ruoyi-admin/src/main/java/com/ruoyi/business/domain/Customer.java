package com.ruoyi.business.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 客户对象 hki_customer
 *
 * @author hongru
 * @date 2024-03-22
 */
public class Customer extends BaseEntity{
    private static final long serialVersionUID = 1L;

    /** 客户id */
    private Long customerId;

    /** 微信openId */
    @Excel(name = "微信openId")
    private String openId;

    /** 微信unionId */
    @Excel(name = "微信unionId")
    private String unionId;

    /** 客户名称 */
    @Excel(name = "客户名称")
    private String customerName;

    /** 证件类型 */
    @Excel(name = "证件类型")
    private String licenceType;

    /** 证件号码 */
    @Excel(name = "证件号码")
    private String licence;

    /** 车牌号 */
    @Excel(name = "车牌号")
    private String numberPlate;

    /** 手机号码 */
    @Excel(name = "手机号码")
    private String phone;

    /** 电子邮箱 */
    @Excel(name = "电子邮箱")
    private String email;

    /** 图片资料 */
    @Excel(name = "图片资料")
    private String imgResource;

    public void setCustomerId(Long customerId){
        this.customerId = customerId;
    }

    public Long getCustomerId(){
        return customerId;
    }
    public void setOpenId(String openId){
        this.openId = openId;
    }

    public String getOpenId(){
        return openId;
    }
    public void setUnionId(String unionId){
        this.unionId = unionId;
    }

    public String getUnionId(){
        return unionId;
    }
    public void setCustomerName(String customerName){
        this.customerName = customerName;
    }

    public String getCustomerName(){
        return customerName;
    }
    public void setLicenceType(String licenceType){
        this.licenceType = licenceType;
    }

    public String getLicenceType(){
        return licenceType;
    }
    public void setLicence(String licence){
        this.licence = licence;
    }

    public String getLicence(){
        return licence;
    }
    public void setNumberPlate(String numberPlate){
        this.numberPlate = numberPlate;
    }

    public String getNumberPlate(){
        return numberPlate;
    }
    public void setPhone(String phone){
        this.phone = phone;
    }

    public String getPhone(){
        return phone;
    }
    public void setEmail(String email){
        this.email = email;
    }

    public String getEmail(){
        return email;
    }
    public void setImgResource(String imgResource){
        this.imgResource = imgResource;
    }

    public String getImgResource(){
        return imgResource;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("customerId", getCustomerId())
                .append("openId", getOpenId())
                .append("unionId", getUnionId())
                .append("customerName", getCustomerName())
                .append("licenceType", getLicenceType())
                .append("licence", getLicence())
                .append("numberPlate", getNumberPlate())
                .append("phone", getPhone())
                .append("email", getEmail())
                .append("imgResource", getImgResource())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
