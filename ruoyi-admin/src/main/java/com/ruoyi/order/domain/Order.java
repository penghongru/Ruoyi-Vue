package com.ruoyi.order.domain;

import java.util.List;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 订单对象 ym_order
 *
 * @author hongru
 * @date 2024-08-23
 */
@ApiModel(value = "订单")
public class Order extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "主键id")
    private Long id;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "订单日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "订单日期")
    private Date orderDate;

    @Excel(name = "单号")
    @ApiModelProperty(value = "单号")
    private String orderNo;

    @Excel(name = "店铺id")
    @ApiModelProperty(value = "店铺id")
    private Long storeId;

    @Excel(name = "店铺名称")
    @ApiModelProperty(value = "店铺名称")
    private String storeName;

    @Excel(name = "负责人id")
    @ApiModelProperty(value = "负责人id")
    private Long responseId;

    @Excel(name = "负责人名称")
    @ApiModelProperty(value = "负责人名称")
    private String responseName;

    @Excel(name = "订单类型")
    @ApiModelProperty(value = "订单类型")
    private String type;

    @Excel(name = "状态")
    @ApiModelProperty(value = "状态")
    private String status;

    @Excel(name = "是否完成", readConverterExp = "0=未完成,1=已完成")
    @ApiModelProperty(value = "是否完成(0:未完成,1:已完成)")
    private String isCompleted;

    @Excel(name = "待出库数量")
    @ApiModelProperty(value = "待出库数量")
    private Long preOutCount;

    @ApiModelProperty(value = "订单详情")
    private List<OrderDetail> orderDetailList;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setOrderDate(Date orderDate) {
        this.orderDate = orderDate;
    }

    public Date getOrderDate() {
        return orderDate;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }

    public String getOrderNo() {
        return orderNo;
    }

    public void setStoreId(Long storeId) {
        this.storeId = storeId;
    }

    public Long getStoreId() {
        return storeId;
    }
    public void setStoreName(String storeName) {
        this.storeName = storeName;
    }

    public String getStoreName() {
        return storeName;
    }
    public void setResponseId(Long responseId) {
        this.responseId = responseId;
    }

    public Long getResponseId() {
        return responseId;
    }
    public void setResponseName(String responseName) {
        this.responseName = responseName;
    }

    public String getResponseName() {
        return responseName;
    }
    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setIsCompleted(String isCompleted) {
        this.isCompleted = isCompleted;
    }

    public String getIsCompleted() {
        return isCompleted;
    }

    public List<OrderDetail> getOrderDetailList() {
        return orderDetailList;
    }

    public void setOrderDetailList(List<OrderDetail> orderDetailList) {
        this.orderDetailList = orderDetailList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("orderDate", getOrderDate())
                .append("orderNo", getOrderNo())
                .append("storeId", getStoreId())
                .append("storeName", getStoreName())
                .append("responseId", getResponseId())
                .append("responseName", getResponseName())
                .append("type", getType())
                .append("status", getStatus())
                .append("isCompleted", getIsCompleted())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("orderDetailList", getOrderDetailList())
                .toString();
    }

    public Long getPreOutCount() {
        return preOutCount;
    }

    public void setPreOutCount(Long preOutCount) {
        this.preOutCount = preOutCount;
    }
}
