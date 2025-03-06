package com.ruoyi.transport.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 海运单对象 jyh_sea_transport_order
 * 
 * @author hongru
 * @date 2025-03-07
 */
@ApiModel(value = "海运单")
public class SeaTransportOrder extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "海运单号")
    @ApiModelProperty(value = "海运单号")
    private String code;

    @Excel(name = "船公司编号")
    @ApiModelProperty(value = "船公司编号")
    private Long shipCompanyId;

    @Excel(name = "船公司名称")
    @ApiModelProperty(value = "船公司名称")
    private String shipCompanyName;

    @Excel(name = "起始港")
    @ApiModelProperty(value = "起始港")
    private String startPort;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "订舱日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "订舱日期")
    private Date orderCabinDate;

    @Excel(name = "订舱数量")
    @ApiModelProperty(value = "订舱数量")
    private Long orderCabinCount;

    @Excel(name = "实际装舱数量")
    @ApiModelProperty(value = "实际装舱数量")
    private Long loadCabinCount;

    @Excel(name = "是否价格保护")
    @ApiModelProperty(value = "是否价格保护")
    private String isPriceProtect;

    @Excel(name = "驳点基础价格")
    @ApiModelProperty(value = "驳点基础价格")
    private BigDecimal moorPrice;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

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
    public void setStartPort(String startPort) {
        this.startPort = startPort;
    }

    public String getStartPort() {
        return startPort;
    }
    public void setOrderCabinDate(Date orderCabinDate) {
        this.orderCabinDate = orderCabinDate;
    }

    public Date getOrderCabinDate() {
        return orderCabinDate;
    }
    public void setOrderCabinCount(Long orderCabinCount) {
        this.orderCabinCount = orderCabinCount;
    }

    public Long getOrderCabinCount() {
        return orderCabinCount;
    }
    public void setLoadCabinCount(Long loadCabinCount) {
        this.loadCabinCount = loadCabinCount;
    }

    public Long getLoadCabinCount() {
        return loadCabinCount;
    }
    public void setIsPriceProtect(String isPriceProtect) {
        this.isPriceProtect = isPriceProtect;
    }

    public String getIsPriceProtect() {
        return isPriceProtect;
    }
    public void setMoorPrice(BigDecimal moorPrice) {
        this.moorPrice = moorPrice;
    }

    public BigDecimal getMoorPrice() {
        return moorPrice;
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
            .append("code", getCode())
            .append("shipCompanyId", getShipCompanyId())
            .append("shipCompanyName", getShipCompanyName())
            .append("startPort", getStartPort())
            .append("orderCabinDate", getOrderCabinDate())
            .append("orderCabinCount", getOrderCabinCount())
            .append("loadCabinCount", getLoadCabinCount())
            .append("isPriceProtect", getIsPriceProtect())
            .append("moorPrice", getMoorPrice())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
