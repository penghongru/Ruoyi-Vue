package com.ruoyi.transport.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 海运公司启运港固定费用对象 jyh_ship_company_fee
 * 
 * @author hongru
 * @date 2025-03-04
 */
@ApiModel(value = "海运公司启运港固定费用")
public class ShipCompanyFee extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "费用编号")
    private Long id;

    @Excel(name = "海运公司编号")
    @ApiModelProperty(value = "海运公司编号")
    private Long shipCompanyId;

    @Excel(name = "海运公司名称")
    @ApiModelProperty(value = "海运公司名称")
    private String shipCompanyName;

    @Excel(name = "港口编号")
    @ApiModelProperty(value = "港口编号")
    private Long portId;

    @Excel(name = "港口名称")
    @ApiModelProperty(value = "港口名称")
    private String portName;

    @Excel(name = "港杂费")
    @ApiModelProperty(value = "港杂费")
    private String chargeFee;

    @Excel(name = "打单费")
    @ApiModelProperty(value = "打单费")
    private String billFee;

    @Excel(name = "附加费1")
    @ApiModelProperty(value = "附加费1")
    private String extra1Fee;

    @Excel(name = "附加费2")
    @ApiModelProperty(value = "附加费2")
    private String extra2Fee;

    @Excel(name = "附加费3")
    @ApiModelProperty(value = "附加费3")
    private String extra3Fee;

    @Excel(name = "附加费4")
    @ApiModelProperty(value = "附加费4")
    private String extra4Fee;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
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
    public void setPortId(Long portId) {
        this.portId = portId;
    }

    public Long getPortId() {
        return portId;
    }
    public void setPortName(String portName) {
        this.portName = portName;
    }

    public String getPortName() {
        return portName;
    }
    public void setChargeFee(String chargeFee) {
        this.chargeFee = chargeFee;
    }

    public String getChargeFee() {
        return chargeFee;
    }
    public void setBillFee(String billFee) {
        this.billFee = billFee;
    }

    public String getBillFee() {
        return billFee;
    }
    public void setExtra1Fee(String extra1Fee) {
        this.extra1Fee = extra1Fee;
    }

    public String getExtra1Fee() {
        return extra1Fee;
    }
    public void setExtra2Fee(String extra2Fee) {
        this.extra2Fee = extra2Fee;
    }

    public String getExtra2Fee() {
        return extra2Fee;
    }
    public void setExtra3Fee(String extra3Fee) {
        this.extra3Fee = extra3Fee;
    }

    public String getExtra3Fee() {
        return extra3Fee;
    }
    public void setExtra4Fee(String extra4Fee) {
        this.extra4Fee = extra4Fee;
    }

    public String getExtra4Fee() {
        return extra4Fee;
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
            .append("shipCompanyId", getShipCompanyId())
            .append("shipCompanyName", getShipCompanyName())
            .append("portId", getPortId())
            .append("portName", getPortName())
            .append("chargeFee", getChargeFee())
            .append("billFee", getBillFee())
            .append("extra1Fee", getExtra1Fee())
            .append("extra2Fee", getExtra2Fee())
            .append("extra3Fee", getExtra3Fee())
            .append("extra4Fee", getExtra4Fee())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
