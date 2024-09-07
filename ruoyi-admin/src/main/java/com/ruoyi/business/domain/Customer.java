package com.ruoyi.business.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 客户对象 cy_customer
 *
 * @author hongru
 * @date 2024-09-08
 */
@ApiModel(value = "客户")
public class Customer extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "名称")
    @ApiModelProperty(value = "名称")
    private String name;

    @Excel(name = "电话")
    @ApiModelProperty(value = "电话")
    private String phone;

    @Excel(name = "地址")
    @ApiModelProperty(value = "地址")
    private String address;

    @Excel(name = "咨询产品编号")
    @ApiModelProperty(value = "咨询产品编号")
    private Long productId;

    @Excel(name = "咨询产品")
    @ApiModelProperty(value = "咨询产品")
    private String productName;

    @Excel(name = "店铺")
    @ApiModelProperty(value = "店铺")
    private String storeName;

    @Excel(name = "旺旺")
    @ApiModelProperty(value = "旺旺")
    private String wangName;

    @Excel(name = "单号")
    @ApiModelProperty(value = "单号")
    private String orderNo;

    @Excel(name = "交易状态")
    @ApiModelProperty(value = "交易状态")
    private String dealStatus;

    @Excel(name = "备注")
    @ApiModelProperty(value = "备注")
    private String statusRemark;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPhone() {
        return phone;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAddress() {
        return address;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductName() {
        return productName;
    }

    public void setStoreName(String storeName) {
        this.storeName = storeName;
    }

    public String getStoreName() {
        return storeName;
    }

    public void setWangName(String wangName) {
        this.wangName = wangName;
    }

    public String getWangName() {
        return wangName;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }

    public String getOrderNo() {
        return orderNo;
    }

    public void setDealStatus(String dealStatus) {
        this.dealStatus = dealStatus;
    }

    public String getDealStatus() {
        return dealStatus;
    }

    public void setStatusRemark(String statusRemark) {
        this.statusRemark = statusRemark;
    }

    public String getStatusRemark() {
        return statusRemark;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("name", getName())
                .append("phone", getPhone())
                .append("address", getAddress())
                .append("productId", getProductId())
                .append("productName", getProductName())
                .append("storeName", getStoreName())
                .append("wangName", getWangName())
                .append("orderNo", getOrderNo())
                .append("dealStatus", getDealStatus())
                .append("statusRemark", getStatusRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("remark", getRemark())
                .toString();
    }
}
