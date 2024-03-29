package com.ruoyi.business.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 出库单对象 jiayuhua_outbound_order
 *
 * @author hongru
 * @date 2024-03-29
 */
@ApiModel(value = "出库单")
public class OutboundOrder extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "出库单ID")
    private Long outboundOrderId;

    @Excel(name = "出库单编号")
    @ApiModelProperty(value = "出库单编号")
    private String outboundOrderNo;

    @Excel(name = "仓库id")
    @ApiModelProperty(value = "仓库id")
    private Long companyId;

    @Excel(name = "仓库名称")
    @ApiModelProperty(value = "仓库名称")
    private String companyName;

    @Excel(name = "商品id")
    @ApiModelProperty(value = "商品id")
    private Long productId;

    @Excel(name = "商品名称")
    @ApiModelProperty(value = "商品名称")
    private String productName;

    @Excel(name = "商品总量")
    @ApiModelProperty(value = "商品总量")
    private Long productTotal;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "出库日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "出库日期")
    private Date outboundDate;

    @Excel(name = "入库单状态:0-待入库;1-已入库;2-已出清")
    @ApiModelProperty(value = "入库单状态:0-待入库;1-已入库;2-已出清")
    private String orderStatus;

    @Excel(name = "费用信息")
    @ApiModelProperty(value = "费用信息")
    private String feeInfo;

    public void setOutboundOrderId(Long outboundOrderId) {
        this.outboundOrderId = outboundOrderId;
    }

    public Long getOutboundOrderId() {
        return outboundOrderId;
    }
    public void setOutboundOrderNo(String outboundOrderNo) {
        this.outboundOrderNo = outboundOrderNo;
    }

    public String getOutboundOrderNo() {
        return outboundOrderNo;
    }
    public void setCompanyId(Long companyId) {
        this.companyId = companyId;
    }

    public Long getCompanyId() {
        return companyId;
    }
    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getCompanyName() {
        return companyName;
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
    public void setProductTotal(Long productTotal) {
        this.productTotal = productTotal;
    }

    public Long getProductTotal() {
        return productTotal;
    }
    public void setOutboundDate(Date outboundDate) {
        this.outboundDate = outboundDate;
    }

    public Date getOutboundDate() {
        return outboundDate;
    }
    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public String getOrderStatus() {
        return orderStatus;
    }
    public void setFeeInfo(String feeInfo) {
        this.feeInfo = feeInfo;
    }

    public String getFeeInfo() {
        return feeInfo;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("outboundOrderId", getOutboundOrderId())
                .append("outboundOrderNo", getOutboundOrderNo())
                .append("companyId", getCompanyId())
                .append("companyName", getCompanyName())
                .append("productId", getProductId())
                .append("productName", getProductName())
                .append("productTotal", getProductTotal())
                .append("outboundDate", getOutboundDate())
                .append("orderStatus", getOrderStatus())
                .append("feeInfo", getFeeInfo())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
