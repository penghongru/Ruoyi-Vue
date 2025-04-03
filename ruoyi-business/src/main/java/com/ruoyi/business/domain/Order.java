package com.ruoyi.business.domain;

import java.util.List;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.List;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.business.domain.OrderProduct;
import com.ruoyi.business.domain.OrderPayment;

/**
 * 订单对象 bi_order
 * 
 * @author hongru.super@gmail.com
 * @date 2025-04-03
 */
@ApiModel(value = "订单")
public class Order extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "编码")
    @ApiModelProperty(value = "编码")
    private String code;

    @Excel(name = "名称")
    @ApiModelProperty(value = "名称")
    private String name;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "下单时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "下单时间")
    private Date orderDate;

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

    @ApiModelProperty(value = "订单产品")
    private List<OrderProduct> orderProductList;

    @ApiModelProperty(value = "订单付款")
    private List<OrderPayment> orderPaymentList;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    public void setOrderDate(Date orderDate) {
        this.orderDate = orderDate;
    }

    public Date getOrderDate() {
        return orderDate;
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

    public List<OrderProduct> getOrderProductList() {
        return orderProductList;
    }

    public void setOrderProductList(List<OrderProduct> orderProductList) {
        this.orderProductList = orderProductList;
    }

    public List<OrderPayment> getOrderPaymentList() {
        return orderPaymentList;
    }

    public void setOrderPaymentList(List<OrderPayment> orderPaymentList) {
        this.orderPaymentList = orderPaymentList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
           .append("id", getId())
           .append("code", getCode())
           .append("name", getName())
           .append("orderDate", getOrderDate())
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
           .append("orderProductList", getOrderProductList())
           .append("orderPaymentList", getOrderPaymentList())
            .toString();
    }
}
