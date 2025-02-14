package com.ruoyi.business.domain;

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
 * 工厂销售收入台账对象 gw_factory_sales_ledger
 *
 * @author hongru
 * @date 2025-02-15
 */
@ApiModel(value = "工厂销售收入台账")
public class GwFactorySalesLedger extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "生产日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "生产日期")
    private Date productDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "出厂日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "出厂日期")
    private Date factoryDate;

    @Excel(name = "产品名称")
    @ApiModelProperty(value = "产品名称")
    private String productName;

    @Excel(name = "规格型号")
    @ApiModelProperty(value = "规格型号")
    private String spec;

    @Excel(name = "单位")
    @ApiModelProperty(value = "单位")
    private String unit;

    @Excel(name = "数量")
    @ApiModelProperty(value = "数量")
    private Double count;

    @Excel(name = "单价")
    @ApiModelProperty(value = "单价")
    private Double unitPrice;

    @Excel(name = "金额")
    @ApiModelProperty(value = "金额")
    private Double amount;

    @Excel(name = "发货目的地")
    @ApiModelProperty(value = "发货目的地")
    private String shipDest;

    @Excel(name = "客户名称")
    @ApiModelProperty(value = "客户名称")
    private String customerName;

    @Excel(name = "发货检查")
    @ApiModelProperty(value = "发货检查")
    private String shipCheck;

    @ApiModelProperty(value = "工厂销售收入台账收款明细")
    private List<GwFactorySalesLedgerDetail> gwFactorySalesLedgerDetailList;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setProductDate(Date productDate) {
        this.productDate = productDate;
    }

    public Date getProductDate() {
        return productDate;
    }
    public void setFactoryDate(Date factoryDate) {
        this.factoryDate = factoryDate;
    }

    public Date getFactoryDate() {
        return factoryDate;
    }
    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductName() {
        return productName;
    }
    public void setSpec(String spec) {
        this.spec = spec;
    }

    public String getSpec() {
        return spec;
    }
    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getUnit() {
        return unit;
    }
    public void setCount(Double count) {
        this.count = count;
    }

    public Double getCount() {
        return count;
    }
    public void setUnitPrice(Double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public Double getUnitPrice() {
        return unitPrice;
    }
    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Double getAmount() {
        return amount;
    }
    public void setShipDest(String shipDest) {
        this.shipDest = shipDest;
    }

    public String getShipDest() {
        return shipDest;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerName() {
        return customerName;
    }
    public void setShipCheck(String shipCheck) {
        this.shipCheck = shipCheck;
    }

    public String getShipCheck() {
        return shipCheck;
    }

    public List<GwFactorySalesLedgerDetail> getGwFactorySalesLedgerDetailList() {
        return gwFactorySalesLedgerDetailList;
    }

    public void setGwFactorySalesLedgerDetailList(List<GwFactorySalesLedgerDetail> gwFactorySalesLedgerDetailList) {
        this.gwFactorySalesLedgerDetailList = gwFactorySalesLedgerDetailList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("productDate", getProductDate())
                .append("factoryDate", getFactoryDate())
                .append("productName", getProductName())
                .append("spec", getSpec())
                .append("unit", getUnit())
                .append("count", getCount())
                .append("unitPrice", getUnitPrice())
                .append("amount", getAmount())
                .append("shipDest", getShipDest())
                .append("customerName", getCustomerName())
                .append("shipCheck", getShipCheck())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("gwFactorySalesLedgerDetailList", getGwFactorySalesLedgerDetailList())
                .toString();
    }
}
