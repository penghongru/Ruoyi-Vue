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
 * 集装箱称重对象 jyh_container_pound
 * 
 * @author hongru
 * @date 2025-03-03
 */
@ApiModel(value = "集装箱称重")
public class ContainerPound extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "集装箱商品编号")
    private Long id;

    @Excel(name = "集装箱编号")
    @ApiModelProperty(value = "集装箱编号")
    private Long containerId;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "称重日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "称重日期")
    private Date poundDate;

    @Excel(name = "称重重量")
    @ApiModelProperty(value = "称重重量")
    private Double poundWeight;

    @Excel(name = "称重类型")
    @ApiModelProperty(value = "称重类型")
    private String poundType;

    @Excel(name = "称重单位")
    @ApiModelProperty(value = "称重单位")
    private String poundUnit;

    @Excel(name = "称重单位编号")
    @ApiModelProperty(value = "称重单位编号")
    private Long poundCompanyId;

    @Excel(name = "称重单位名称")
    @ApiModelProperty(value = "称重单位名称")
    private String poundCompanyName;

    @Excel(name = "称重费用信息")
    @ApiModelProperty(value = "称重费用信息")
    private String poundFeeInfo;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setContainerId(Long containerId) {
        this.containerId = containerId;
    }

    public Long getContainerId() {
        return containerId;
    }
    public void setPoundDate(Date poundDate) {
        this.poundDate = poundDate;
    }

    public Date getPoundDate() {
        return poundDate;
    }
    public void setPoundWeight(Double poundWeight) {
        this.poundWeight = poundWeight;
    }

    public Double getPoundWeight() {
        return poundWeight;
    }
    public void setPoundType(String poundType) {
        this.poundType = poundType;
    }

    public String getPoundType() {
        return poundType;
    }
    public void setPoundUnit(String poundUnit) {
        this.poundUnit = poundUnit;
    }

    public String getPoundUnit() {
        return poundUnit;
    }
    public void setPoundCompanyId(Long poundCompanyId) {
        this.poundCompanyId = poundCompanyId;
    }

    public Long getPoundCompanyId() {
        return poundCompanyId;
    }
    public void setPoundCompanyName(String poundCompanyName) {
        this.poundCompanyName = poundCompanyName;
    }

    public String getPoundCompanyName() {
        return poundCompanyName;
    }
    public void setPoundFeeInfo(String poundFeeInfo) {
        this.poundFeeInfo = poundFeeInfo;
    }

    public String getPoundFeeInfo() {
        return poundFeeInfo;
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
            .append("containerId", getContainerId())
            .append("poundDate", getPoundDate())
            .append("poundWeight", getPoundWeight())
            .append("poundType", getPoundType())
            .append("poundUnit", getPoundUnit())
            .append("poundCompanyId", getPoundCompanyId())
            .append("poundCompanyName", getPoundCompanyName())
            .append("poundFeeInfo", getPoundFeeInfo())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
