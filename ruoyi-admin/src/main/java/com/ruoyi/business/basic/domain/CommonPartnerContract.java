package com.ruoyi.business.basic.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 其他合作商协议对象 jyh_common_partner_contract
 * 
 * @author hongru
 * @date 2025-03-02
 */
@ApiModel(value = "其他合作商协议")
public class CommonPartnerContract extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "合作商编号")
    @ApiModelProperty(value = "合作商编号")
    private Long partnerId;

    @Excel(name = "合作商名称")
    @ApiModelProperty(value = "合作商名称")
    private String partnerName;

    @Excel(name = "协议编码")
    @ApiModelProperty(value = "协议编码")
    private String code;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "协议有效期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "协议有效期")
    private Date availableTime;

    @Excel(name = "业务项目")
    @ApiModelProperty(value = "业务项目")
    private String businessType;

    @Excel(name = "收费标准")
    @ApiModelProperty(value = "收费标准")
    private String feeInfo;

    @Excel(name = "港口编号")
    @ApiModelProperty(value = "港口编号")
    private Long portId;

    @Excel(name = "港口名称")
    @ApiModelProperty(value = "港口名称")
    private String portName;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setPartnerId(Long partnerId) {
        this.partnerId = partnerId;
    }

    public Long getPartnerId() {
        return partnerId;
    }
    public void setPartnerName(String partnerName) {
        this.partnerName = partnerName;
    }

    public String getPartnerName() {
        return partnerName;
    }
    public void setCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
    public void setAvailableTime(Date availableTime) {
        this.availableTime = availableTime;
    }

    public Date getAvailableTime() {
        return availableTime;
    }
    public void setBusinessType(String businessType) {
        this.businessType = businessType;
    }

    public String getBusinessType() {
        return businessType;
    }
    public void setFeeInfo(String feeInfo) {
        this.feeInfo = feeInfo;
    }

    public String getFeeInfo() {
        return feeInfo;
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
            .append("partnerId", getPartnerId())
            .append("partnerName", getPartnerName())
            .append("code", getCode())
            .append("availableTime", getAvailableTime())
            .append("businessType", getBusinessType())
            .append("feeInfo", getFeeInfo())
            .append("portId", getPortId())
            .append("portName", getPortName())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
