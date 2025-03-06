package com.ruoyi.transport.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 陆运单对象 jyh_land_transport_order
 * 
 * @author hongru
 * @date 2025-03-07
 */
@ApiModel(value = "陆运单")
public class LandTransportOrder extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "陆运单号")
    @ApiModelProperty(value = "陆运单号")
    private String code;

    @Excel(name = "物流公司编号")
    @ApiModelProperty(value = "物流公司编号")
    private Long logisticsId;

    @Excel(name = "物流公司名称")
    @ApiModelProperty(value = "物流公司名称")
    private String logisticsName;

    @Excel(name = "装货地")
    @ApiModelProperty(value = "装货地")
    private String loadAddress;

    @Excel(name = "目的地")
    @ApiModelProperty(value = "目的地")
    private String startAddress;

    @Excel(name = "是否开票")
    @ApiModelProperty(value = "是否开票")
    private String isBill;

    @Excel(name = "计价单位")
    @ApiModelProperty(value = "计价单位")
    private String valuateUnit;

    @Excel(name = "费用单价")
    @ApiModelProperty(value = "费用单价")
    private BigDecimal unitPrice;

    @Excel(name = "结算磅类型")
    @ApiModelProperty(value = "结算磅类型")
    private String closePoundType;

    @Excel(name = "结算磅")
    @ApiModelProperty(value = "结算磅")
    private BigDecimal closePound;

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
    public void setLoadAddress(String loadAddress) {
        this.loadAddress = loadAddress;
    }

    public String getLoadAddress() {
        return loadAddress;
    }
    public void setStartAddress(String startAddress) {
        this.startAddress = startAddress;
    }

    public String getStartAddress() {
        return startAddress;
    }
    public void setIsBill(String isBill) {
        this.isBill = isBill;
    }

    public String getIsBill() {
        return isBill;
    }
    public void setValuateUnit(String valuateUnit) {
        this.valuateUnit = valuateUnit;
    }

    public String getValuateUnit() {
        return valuateUnit;
    }
    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }
    public void setClosePoundType(String closePoundType) {
        this.closePoundType = closePoundType;
    }

    public String getClosePoundType() {
        return closePoundType;
    }
    public void setClosePound(BigDecimal closePound) {
        this.closePound = closePound;
    }

    public BigDecimal getClosePound() {
        return closePound;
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
            .append("logisticsId", getLogisticsId())
            .append("logisticsName", getLogisticsName())
            .append("loadAddress", getLoadAddress())
            .append("startAddress", getStartAddress())
            .append("isBill", getIsBill())
            .append("valuateUnit", getValuateUnit())
            .append("unitPrice", getUnitPrice())
            .append("closePoundType", getClosePoundType())
            .append("closePound", getClosePound())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
