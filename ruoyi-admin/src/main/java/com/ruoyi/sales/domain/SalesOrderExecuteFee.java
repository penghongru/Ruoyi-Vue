package com.ruoyi.sales.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 销售执行费用对象 jyh_sales_order_execute_fee
 * 
 * @author hongru
 * @date 2025-03-07
 */
@ApiModel(value = "销售执行费用")
public class SalesOrderExecuteFee extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "销售单执行编号")
    @ApiModelProperty(value = "销售单执行编号")
    private Long salesOrderExecuteId;

    @Excel(name = "费用名称")
    @ApiModelProperty(value = "费用名称")
    private String feeName;

    @Excel(name = "金额")
    @ApiModelProperty(value = "金额")
    private BigDecimal amount;

    @Excel(name = "费用类型")
    @ApiModelProperty(value = "费用类型")
    private String feeType;

    @Excel(name = " 结算单位编号")
    @ApiModelProperty(value = " 结算单位编号")
    private Long dealCompanyId;

    @Excel(name = "结算单位名称")
    @ApiModelProperty(value = "结算单位名称")
    private String dealCompanyName;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setSalesOrderExecuteId(Long salesOrderExecuteId) {
        this.salesOrderExecuteId = salesOrderExecuteId;
    }

    public Long getSalesOrderExecuteId() {
        return salesOrderExecuteId;
    }
    public void setFeeName(String feeName) {
        this.feeName = feeName;
    }

    public String getFeeName() {
        return feeName;
    }
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getAmount() {
        return amount;
    }
    public void setFeeType(String feeType) {
        this.feeType = feeType;
    }

    public String getFeeType() {
        return feeType;
    }
    public void setDealCompanyId(Long dealCompanyId) {
        this.dealCompanyId = dealCompanyId;
    }

    public Long getDealCompanyId() {
        return dealCompanyId;
    }
    public void setDealCompanyName(String dealCompanyName) {
        this.dealCompanyName = dealCompanyName;
    }

    public String getDealCompanyName() {
        return dealCompanyName;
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
            .append("id", getId())
            .append("salesOrderExecuteId", getSalesOrderExecuteId())
            .append("feeName", getFeeName())
            .append("amount", getAmount())
            .append("feeType", getFeeType())
            .append("dealCompanyId", getDealCompanyId())
            .append("dealCompanyName", getDealCompanyName())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
