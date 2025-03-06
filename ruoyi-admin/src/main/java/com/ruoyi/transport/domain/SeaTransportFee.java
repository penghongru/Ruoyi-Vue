package com.ruoyi.transport.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 海运单费用对象 jyh_sea_transport_fee
 * 
 * @author hongru
 * @date 2025-03-07
 */
@ApiModel(value = "海运单费用")
public class SeaTransportFee extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "海运单编号")
    @ApiModelProperty(value = "海运单编号")
    private Long seaTransportOrderId;

    @Excel(name = "海运单号")
    @ApiModelProperty(value = "海运单号")
    private String seaTransportOrderCode;

    @Excel(name = "目的港")
    @ApiModelProperty(value = "目的港")
    private String targetPort;

    @Excel(name = "费用")
    @ApiModelProperty(value = "费用")
    private BigDecimal fee;

    @Excel(name = "计算单位编号")
    @ApiModelProperty(value = "计算单位编号")
    private Long dealCompanyId;

    @Excel(name = "计算单位名称")
    @ApiModelProperty(value = "计算单位名称")
    private String dealCompanyName;

    @Excel(name = "费用名称")
    @ApiModelProperty(value = "费用名称")
    private String feeName;

    @Excel(name = "费用类型,每单位/每箱")
    @ApiModelProperty(value = "费用类型,每单位/每箱")
    private String feeType;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setSeaTransportOrderId(Long seaTransportOrderId) {
        this.seaTransportOrderId = seaTransportOrderId;
    }

    public Long getSeaTransportOrderId() {
        return seaTransportOrderId;
    }
    public void setSeaTransportOrderCode(String seaTransportOrderCode) {
        this.seaTransportOrderCode = seaTransportOrderCode;
    }

    public String getSeaTransportOrderCode() {
        return seaTransportOrderCode;
    }
    public void setTargetPort(String targetPort) {
        this.targetPort = targetPort;
    }

    public String getTargetPort() {
        return targetPort;
    }
    public void setFee(BigDecimal fee) {
        this.fee = fee;
    }

    public BigDecimal getFee() {
        return fee;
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
    public void setFeeName(String feeName) {
        this.feeName = feeName;
    }

    public String getFeeName() {
        return feeName;
    }
    public void setFeeType(String feeType) {
        this.feeType = feeType;
    }

    public String getFeeType() {
        return feeType;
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
            .append("seaTransportOrderId", getSeaTransportOrderId())
            .append("seaTransportOrderCode", getSeaTransportOrderCode())
            .append("targetPort", getTargetPort())
            .append("fee", getFee())
            .append("dealCompanyId", getDealCompanyId())
            .append("dealCompanyName", getDealCompanyName())
            .append("feeName", getFeeName())
            .append("feeType", getFeeType())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
