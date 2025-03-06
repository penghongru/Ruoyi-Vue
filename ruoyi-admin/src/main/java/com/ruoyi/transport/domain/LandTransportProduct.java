package com.ruoyi.transport.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 陆运单商品对象 jyh_land_transport_product
 * 
 * @author hongru
 * @date 2025-03-07
 */
@ApiModel(value = "陆运单商品")
public class LandTransportProduct extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "陆运单编号")
    @ApiModelProperty(value = "陆运单编号")
    private Long landTransportOrderId;

    @Excel(name = "陆运单号")
    @ApiModelProperty(value = "陆运单号")
    private String landTransportOrderCode;

    @Excel(name = "集装箱箱号")
    @ApiModelProperty(value = "集装箱箱号")
    private String containerCode;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "装箱日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "装箱日期")
    private Date loadDate;

    @Excel(name = "装货地址")
    @ApiModelProperty(value = "装货地址")
    private String loadAddress;

    @Excel(name = "目的地类型")
    @ApiModelProperty(value = "目的地类型")
    private String targetType;

    @Excel(name = "目的港编号")
    @ApiModelProperty(value = "目的港编号")
    private Long targetPortId;

    @Excel(name = "目的港名称")
    @ApiModelProperty(value = "目的港名称")
    private String targetPortName;

    @Excel(name = "目的仓库编号")
    @ApiModelProperty(value = "目的仓库编号")
    private Long targetStorehouseId;

    @Excel(name = "目的仓库名称")
    @ApiModelProperty(value = "目的仓库名称")
    private String targetStorehouseName;

    @Excel(name = "车牌号")
    @ApiModelProperty(value = "车牌号")
    private String carCode;

    @Excel(name = "封号")
    @ApiModelProperty(value = "封号")
    private String titleCode;

    @Excel(name = "北方港磅")
    @ApiModelProperty(value = "北方港磅")
    private Double northPortPound;

    @Excel(name = "北方库磅")
    @ApiModelProperty(value = "北方库磅")
    private Double northStorehousePound;

    @Excel(name = "采购价格")
    @ApiModelProperty(value = "采购价格")
    private Double purchasePrice;

    @Excel(name = "融资费用")
    @ApiModelProperty(value = "融资费用")
    private Double financeAmount;

    @Excel(name = "船公司编号")
    @ApiModelProperty(value = "船公司编号")
    private Long shipCompanyId;

    @Excel(name = "船公司名称")
    @ApiModelProperty(value = "船公司名称")
    private String shipCompanyName;

    @Excel(name = "物流公司编号")
    @ApiModelProperty(value = "物流公司编号")
    private Long logisticsId;

    @Excel(name = "物流公司名称")
    @ApiModelProperty(value = "物流公司名称")
    private String logisticsName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "船期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "船期")
    private Date shipDate;

    @Excel(name = "船名航次")
    @ApiModelProperty(value = "船名航次")
    private String voyageCode;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "提货日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "提货日期")
    private Date pickDate;

    @Excel(name = "销售订单编号")
    @ApiModelProperty(value = "销售订单编号")
    private Long salesOrderId;

    @Excel(name = "销售订单编码")
    @ApiModelProperty(value = "销售订单编码")
    private String salesOrderCode;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setLandTransportOrderId(Long landTransportOrderId) {
        this.landTransportOrderId = landTransportOrderId;
    }

    public Long getLandTransportOrderId() {
        return landTransportOrderId;
    }
    public void setLandTransportOrderCode(String landTransportOrderCode) {
        this.landTransportOrderCode = landTransportOrderCode;
    }

    public String getLandTransportOrderCode() {
        return landTransportOrderCode;
    }
    public void setContainerCode(String containerCode) {
        this.containerCode = containerCode;
    }

    public String getContainerCode() {
        return containerCode;
    }
    public void setLoadDate(Date loadDate) {
        this.loadDate = loadDate;
    }

    public Date getLoadDate() {
        return loadDate;
    }
    public void setLoadAddress(String loadAddress) {
        this.loadAddress = loadAddress;
    }

    public String getLoadAddress() {
        return loadAddress;
    }
    public void setTargetType(String targetType) {
        this.targetType = targetType;
    }

    public String getTargetType() {
        return targetType;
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
    public void setTargetStorehouseId(Long targetStorehouseId) {
        this.targetStorehouseId = targetStorehouseId;
    }

    public Long getTargetStorehouseId() {
        return targetStorehouseId;
    }
    public void setTargetStorehouseName(String targetStorehouseName) {
        this.targetStorehouseName = targetStorehouseName;
    }

    public String getTargetStorehouseName() {
        return targetStorehouseName;
    }
    public void setCarCode(String carCode) {
        this.carCode = carCode;
    }

    public String getCarCode() {
        return carCode;
    }
    public void setTitleCode(String titleCode) {
        this.titleCode = titleCode;
    }

    public String getTitleCode() {
        return titleCode;
    }
    public void setNorthPortPound(Double northPortPound) {
        this.northPortPound = northPortPound;
    }

    public Double getNorthPortPound() {
        return northPortPound;
    }
    public void setNorthStorehousePound(Double northStorehousePound) {
        this.northStorehousePound = northStorehousePound;
    }

    public Double getNorthStorehousePound() {
        return northStorehousePound;
    }
    public void setPurchasePrice(Double purchasePrice) {
        this.purchasePrice = purchasePrice;
    }

    public Double getPurchasePrice() {
        return purchasePrice;
    }
    public void setFinanceAmount(Double financeAmount) {
        this.financeAmount = financeAmount;
    }

    public Double getFinanceAmount() {
        return financeAmount;
    }
    public void setShipCompanyId(Long shipCompanyId) {
        this.shipCompanyId = shipCompanyId;
    }

    public Long getShipCompanyId() {
        return shipCompanyId;
    }
    public void setShipCompanyName(String shipCompanyName) {
        this.shipCompanyName = shipCompanyName;
    }

    public String getShipCompanyName() {
        return shipCompanyName;
    }
    public void setLogisticsId(Long logisticsId) {
        this.logisticsId = logisticsId;
    }

    public Long getLogisticsId() {
        return logisticsId;
    }
    public void setLogisticsName(String logisticsName) {
        this.logisticsName = logisticsName;
    }

    public String getLogisticsName() {
        return logisticsName;
    }
    public void setShipDate(Date shipDate) {
        this.shipDate = shipDate;
    }

    public Date getShipDate() {
        return shipDate;
    }
    public void setVoyageCode(String voyageCode) {
        this.voyageCode = voyageCode;
    }

    public String getVoyageCode() {
        return voyageCode;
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
            .append("landTransportOrderId", getLandTransportOrderId())
            .append("landTransportOrderCode", getLandTransportOrderCode())
            .append("containerCode", getContainerCode())
            .append("loadDate", getLoadDate())
            .append("loadAddress", getLoadAddress())
            .append("targetType", getTargetType())
            .append("targetPortId", getTargetPortId())
            .append("targetPortName", getTargetPortName())
            .append("targetStorehouseId", getTargetStorehouseId())
            .append("targetStorehouseName", getTargetStorehouseName())
            .append("carCode", getCarCode())
            .append("titleCode", getTitleCode())
            .append("northPortPound", getNorthPortPound())
            .append("northStorehousePound", getNorthStorehousePound())
            .append("purchasePrice", getPurchasePrice())
            .append("financeAmount", getFinanceAmount())
            .append("shipCompanyId", getShipCompanyId())
            .append("shipCompanyName", getShipCompanyName())
            .append("logisticsId", getLogisticsId())
            .append("logisticsName", getLogisticsName())
            .append("shipDate", getShipDate())
            .append("voyageCode", getVoyageCode())
            .append("pickDate", getPickDate())
            .append("salesOrderId", getSalesOrderId())
            .append("salesOrderCode", getSalesOrderCode())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
