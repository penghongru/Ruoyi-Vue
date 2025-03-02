package com.ruoyi.transport.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;
import java.util.List;

/**
 * 集装箱对象 jyh_container
 * 
 * @author hongru
 * @date 2025-03-02
 */
@ApiModel(value = "集装箱")
public class Container extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "集装箱编号")
    private Long id;

    @Excel(name = "集装箱编码")
    @ApiModelProperty(value = "集装箱编码")
    private String code;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "装货日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "装货日期")
    private Date packageDate;

    @Excel(name = "装货地址")
    @ApiModelProperty(value = "装货地址")
    private String packageAddress;

    @Excel(name = "车牌号")
    @ApiModelProperty(value = "车牌号")
    private String carCode;

    @Excel(name = "进出港小号")
    @ApiModelProperty(value = "进出港小号")
    private String ioPortCode;

    @Excel(name = "封号")
    @ApiModelProperty(value = "封号")
    private String sealCode;

    @Excel(name = "北方港榜重")
    @ApiModelProperty(value = "北方港榜重")
    private Double northPortPound;

    @Excel(name = "(北方出库磅)供应商榜重")
    @ApiModelProperty(value = "(北方出库磅)供应商榜重")
    private Double supplierPound;

    @Excel(name = "采购单价")
    @ApiModelProperty(value = "采购单价")
    private Double purchasePrice;

    @Excel(name = "采购金额")
    @ApiModelProperty(value = "采购金额")
    private Double purchaseAmount;

    @Excel(name = "融资费用")
    @ApiModelProperty(value = "融资费用")
    private Double financeAmount;

    @Excel(name = "海运公司编号")
    @ApiModelProperty(value = "海运公司编号")
    private Long seaTransportId;

    @Excel(name = "海运公司名称")
    @ApiModelProperty(value = "海运公司名称")
    private String seaTransportName;

    @Excel(name = "海运单单号")
    @ApiModelProperty(value = "海运单单号")
    private String seaTransportCode;

    @Excel(name = "陆运公司编号")
    @ApiModelProperty(value = "陆运公司编号")
    private Long landTransportId;

    @Excel(name = "陆运公司名称")
    @ApiModelProperty(value = "陆运公司名称")
    private String landTransportName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "船期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "船期")
    private Date shipDate;

    @Excel(name = "船名航次")
    @ApiModelProperty(value = "船名航次")
    private String shipName;

    @Excel(name = "目的港编号")
    @ApiModelProperty(value = "目的港编号")
    private Long targetPortId;

    @Excel(name = "目的港名称")
    @ApiModelProperty(value = "目的港名称")
    private String targetPortName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "提货日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "提货日期")
    private Date pickDate;

    @Excel(name = "销售订单编号")
    @ApiModelProperty(value = "销售订单编号")
    private Long salesOrderId;

    @Excel(name = "销售订单合同号")
    @ApiModelProperty(value = "销售订单合同号")
    private String salesOrderCode;

    @Excel(name = "状态")
    @ApiModelProperty(value = "状态")
    private String status;

    @Excel(name = "异常描述")
    @ApiModelProperty(value = "异常描述")
    private String errorDesc;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    @ApiModelProperty(value = "集装箱商品")
    private List<ContainerProduct> containerProductList;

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
    public void setPackageDate(Date packageDate) {
        this.packageDate = packageDate;
    }

    public Date getPackageDate() {
        return packageDate;
    }
    public void setPackageAddress(String packageAddress) {
        this.packageAddress = packageAddress;
    }

    public String getPackageAddress() {
        return packageAddress;
    }
    public void setCarCode(String carCode) {
        this.carCode = carCode;
    }

    public String getCarCode() {
        return carCode;
    }
    public void setIoPortCode(String ioPortCode) {
        this.ioPortCode = ioPortCode;
    }

    public String getIoPortCode() {
        return ioPortCode;
    }
    public void setSealCode(String sealCode) {
        this.sealCode = sealCode;
    }

    public String getSealCode() {
        return sealCode;
    }
    public void setNorthPortPound(Double northPortPound) {
        this.northPortPound = northPortPound;
    }

    public Double getNorthPortPound() {
        return northPortPound;
    }
    public void setSupplierPound(Double supplierPound) {
        this.supplierPound = supplierPound;
    }

    public Double getSupplierPound() {
        return supplierPound;
    }
    public void setPurchasePrice(Double purchasePrice) {
        this.purchasePrice = purchasePrice;
    }

    public Double getPurchasePrice() {
        return purchasePrice;
    }
    public void setPurchaseAmount(Double purchaseAmount) {
        this.purchaseAmount = purchaseAmount;
    }

    public Double getPurchaseAmount() {
        return purchaseAmount;
    }
    public void setFinanceAmount(Double financeAmount) {
        this.financeAmount = financeAmount;
    }

    public Double getFinanceAmount() {
        return financeAmount;
    }
    public void setSeaTransportId(Long seaTransportId) {
        this.seaTransportId = seaTransportId;
    }

    public Long getSeaTransportId() {
        return seaTransportId;
    }
    public void setSeaTransportName(String seaTransportName) {
        this.seaTransportName = seaTransportName;
    }

    public String getSeaTransportName() {
        return seaTransportName;
    }
    public void setSeaTransportCode(String seaTransportCode) {
        this.seaTransportCode = seaTransportCode;
    }

    public String getSeaTransportCode() {
        return seaTransportCode;
    }
    public void setLandTransportId(Long landTransportId) {
        this.landTransportId = landTransportId;
    }

    public Long getLandTransportId() {
        return landTransportId;
    }
    public void setLandTransportName(String landTransportName) {
        this.landTransportName = landTransportName;
    }

    public String getLandTransportName() {
        return landTransportName;
    }
    public void setShipDate(Date shipDate) {
        this.shipDate = shipDate;
    }

    public Date getShipDate() {
        return shipDate;
    }
    public void setShipName(String shipName) {
        this.shipName = shipName;
    }

    public String getShipName() {
        return shipName;
    }
    public void setTargetPortId(Long targetPortId) {
        this.targetPortId = targetPortId;
    }

    public Long getTargetPortId() {
        return targetPortId;
    }
    public void setTargetPortName(String targetPortName) {
        this.targetPortName = targetPortName;
    }

    public String getTargetPortName() {
        return targetPortName;
    }
    public void setPickDate(Date pickDate) {
        this.pickDate = pickDate;
    }

    public Date getPickDate() {
        return pickDate;
    }
    public void setSalesOrderId(Long salesOrderId) {
        this.salesOrderId = salesOrderId;
    }

    public Long getSalesOrderId() {
        return salesOrderId;
    }
    public void setSalesOrderCode(String salesOrderCode) {
        this.salesOrderCode = salesOrderCode;
    }

    public String getSalesOrderCode() {
        return salesOrderCode;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
    public void setErrorDesc(String errorDesc) {
        this.errorDesc = errorDesc;
    }

    public String getErrorDesc() {
        return errorDesc;
    }
    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    public List<ContainerProduct> getContainerProductList() {
        return containerProductList;
    }

    public void setContainerProductList(List<ContainerProduct> containerProductList) {
        this.containerProductList = containerProductList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("code", getCode())
            .append("packageDate", getPackageDate())
            .append("packageAddress", getPackageAddress())
            .append("carCode", getCarCode())
            .append("ioPortCode", getIoPortCode())
            .append("sealCode", getSealCode())
            .append("northPortPound", getNorthPortPound())
            .append("supplierPound", getSupplierPound())
            .append("purchasePrice", getPurchasePrice())
            .append("purchaseAmount", getPurchaseAmount())
            .append("financeAmount", getFinanceAmount())
            .append("seaTransportId", getSeaTransportId())
            .append("seaTransportName", getSeaTransportName())
            .append("seaTransportCode", getSeaTransportCode())
            .append("landTransportId", getLandTransportId())
            .append("landTransportName", getLandTransportName())
            .append("shipDate", getShipDate())
            .append("shipName", getShipName())
            .append("targetPortId", getTargetPortId())
            .append("targetPortName", getTargetPortName())
            .append("pickDate", getPickDate())
            .append("salesOrderId", getSalesOrderId())
            .append("salesOrderCode", getSalesOrderCode())
            .append("status", getStatus())
            .append("errorDesc", getErrorDesc())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("containerProductList", getContainerProductList())
            .toString();
    }
}
