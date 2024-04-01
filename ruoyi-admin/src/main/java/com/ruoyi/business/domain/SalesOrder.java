package com.ruoyi.business.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 销售订单对象 jiayuhua_sales_order
 *
 * @author hongru
 * @date 2024-04-02
 */
@ApiModel(value = "销售订单")
public class SalesOrder extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "销售订单id")
    private Long salesOrderId;

    @Excel(name = "销售订单编号")
    @ApiModelProperty(value = "销售订单编号")
    private String salesOrderNo;

    @Excel(name = "销售客户id")
    @ApiModelProperty(value = "销售客户id")
    private Long companyId;

    @Excel(name = "销售客户名称")
    @ApiModelProperty(value = "销售客户名称")
    private String companyName;

    @Excel(name = "销售订单状态")
    @ApiModelProperty(value = "销售订单状态")
    private String orderStatus;

    @Excel(name = "费用信息")
    @ApiModelProperty(value = "费用信息")
    private String feeInfo;

    @Excel(name = "销售费用信息")
    @ApiModelProperty(value = "销售费用信息")
    private String salesFeeInfo;

    @Excel(name = "销售评分信息")
    @ApiModelProperty(value = "销售评分信息")
    private String rankInfo;

    public void setSalesOrderId(Long salesOrderId) {
        this.salesOrderId = salesOrderId;
    }

    public Long getSalesOrderId() {
        return salesOrderId;
    }
    public void setSalesOrderNo(String salesOrderNo) {
        this.salesOrderNo = salesOrderNo;
    }

    public String getSalesOrderNo() {
        return salesOrderNo;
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
    public void setSalesFeeInfo(String salesFeeInfo) {
        this.salesFeeInfo = salesFeeInfo;
    }

    public String getSalesFeeInfo() {
        return salesFeeInfo;
    }
    public void setRankInfo(String rankInfo) {
        this.rankInfo = rankInfo;
    }

    public String getRankInfo() {
        return rankInfo;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("salesOrderId", getSalesOrderId())
                .append("salesOrderNo", getSalesOrderNo())
                .append("companyId", getCompanyId())
                .append("companyName", getCompanyName())
                .append("orderStatus", getOrderStatus())
                .append("feeInfo", getFeeInfo())
                .append("salesFeeInfo", getSalesFeeInfo())
                .append("rankInfo", getRankInfo())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
