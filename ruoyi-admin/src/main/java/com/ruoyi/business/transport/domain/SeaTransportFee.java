package com.ruoyi.business.transport.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 海运公司启运港固定费用对象 jyh_sea_transport_fee
 *
 * @author hongru
 * @date 2025-03-02
 */
public class SeaTransportFee extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /** 费用编号 */
    private Long id;

    /** 海运公司编号 */
    @Excel(name = "海运公司编号")
    private Long seaTransportId;

    /** 港口名称 */
    @Excel(name = "港口名称")
    private String portName;

    /** 港杂费 */
    @Excel(name = "港杂费")
    private String chargeFee;

    /** 打单费 */
    @Excel(name = "打单费")
    private String billFee;

    /** 附加费1 */
    @Excel(name = "附加费1")
    private String extra1Fee;

    /** 附加费2 */
    @Excel(name = "附加费2")
    private String extra2Fee;

    /** 附加费3 */
    @Excel(name = "附加费3")
    private String extra3Fee;

    /** 附加费4 */
    @Excel(name = "附加费4")
    private String extra4Fee;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setSeaTransportId(Long seaTransportId) {
        this.seaTransportId = seaTransportId;
    }

    public Long getSeaTransportId() {
        return seaTransportId;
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
            .append("seaTransportId", getSeaTransportId())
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
