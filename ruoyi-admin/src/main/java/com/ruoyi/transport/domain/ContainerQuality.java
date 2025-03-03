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
 * 集装箱质检对象 jyh_container_quality
 * 
 * @author hongru
 * @date 2025-03-03
 */
@ApiModel(value = "集装箱质检")
public class ContainerQuality extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "集装箱商品编号")
    private Long id;

    @Excel(name = "集装箱编号")
    @ApiModelProperty(value = "集装箱编号")
    private Long containerId;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "质检日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "质检日期")
    private Date qualityDate;

    @Excel(name = "质检类型")
    @ApiModelProperty(value = "质检类型")
    private String qualityType;

    @Excel(name = "质检费用信息")
    @ApiModelProperty(value = "质检费用信息")
    private String qualityFeeInfo;

    @Excel(name = "质检单位编号")
    @ApiModelProperty(value = "质检单位编号")
    private Long qualityCompanyId;

    @Excel(name = "质检单位名称")
    @ApiModelProperty(value = "质检单位名称")
    private String qualityCompanyName;

    @Excel(name = "质检结果")
    @ApiModelProperty(value = "质检结果")
    private String qualityResult;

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
    public void setQualityDate(Date qualityDate) {
        this.qualityDate = qualityDate;
    }

    public Date getQualityDate() {
        return qualityDate;
    }
    public void setQualityType(String qualityType) {
        this.qualityType = qualityType;
    }

    public String getQualityType() {
        return qualityType;
    }
    public void setQualityFeeInfo(String qualityFeeInfo) {
        this.qualityFeeInfo = qualityFeeInfo;
    }

    public String getQualityFeeInfo() {
        return qualityFeeInfo;
    }
    public void setQualityCompanyId(Long qualityCompanyId) {
        this.qualityCompanyId = qualityCompanyId;
    }

    public Long getQualityCompanyId() {
        return qualityCompanyId;
    }
    public void setQualityCompanyName(String qualityCompanyName) {
        this.qualityCompanyName = qualityCompanyName;
    }

    public String getQualityCompanyName() {
        return qualityCompanyName;
    }
    public void setQualityResult(String qualityResult) {
        this.qualityResult = qualityResult;
    }

    public String getQualityResult() {
        return qualityResult;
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
            .append("qualityDate", getQualityDate())
            .append("qualityType", getQualityType())
            .append("qualityFeeInfo", getQualityFeeInfo())
            .append("qualityCompanyId", getQualityCompanyId())
            .append("qualityCompanyName", getQualityCompanyName())
            .append("qualityResult", getQualityResult())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
