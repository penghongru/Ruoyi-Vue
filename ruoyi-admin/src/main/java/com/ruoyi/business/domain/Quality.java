package com.ruoyi.business.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 质量对象 jiayuhua_quality
 * 
 * @author hongru
 * @date 2024-03-14
 */
@ApiModel(value = "质量")
public class Quality extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "质量ID")
    private Long qualityId;

    @Excel(name = "集装箱id")
    @ApiModelProperty(value = "集装箱id")
    private Long containerId;

    @Excel(name = "集装箱编号")
    @ApiModelProperty(value = "集装箱编号")
    private String containerNo;

    @Excel(name = "水分")
    @ApiModelProperty(value = "水分")
    private Long moisture;

    @Excel(name = "容重")
    @ApiModelProperty(value = "容重")
    private Long testWeight;

    @Excel(name = "霉变")
    @ApiModelProperty(value = "霉变")
    private Long mildew;

    @Excel(name = "毒素")
    @ApiModelProperty(value = "毒素")
    private String toxin;

    @Excel(name = "费用信息")
    @ApiModelProperty(value = "费用信息")
    private String feeInfo;

    public void setQualityId(Long qualityId) {
        this.qualityId = qualityId;
    }

    public Long getQualityId() {
        return qualityId;
    }
    public void setContainerId(Long containerId) {
        this.containerId = containerId;
    }

    public Long getContainerId() {
        return containerId;
    }
    public void setContainerNo(String containerNo) {
        this.containerNo = containerNo;
    }

    public String getContainerNo() {
        return containerNo;
    }
    public void setMoisture(Long moisture) {
        this.moisture = moisture;
    }

    public Long getMoisture() {
        return moisture;
    }
    public void setTestWeight(Long testWeight) {
        this.testWeight = testWeight;
    }

    public Long getTestWeight() {
        return testWeight;
    }
    public void setMildew(Long mildew) {
        this.mildew = mildew;
    }

    public Long getMildew() {
        return mildew;
    }
    public void setToxin(String toxin) {
        this.toxin = toxin;
    }

    public String getToxin() {
        return toxin;
    }
    public void setFeeInfo(String feeInfo) {
        this.feeInfo = feeInfo;
    }

    public String getFeeInfo() {
        return feeInfo;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("qualityId", getQualityId())
            .append("containerId", getContainerId())
            .append("containerNo", getContainerNo())
            .append("moisture", getMoisture())
            .append("testWeight", getTestWeight())
            .append("mildew", getMildew())
            .append("toxin", getToxin())
            .append("feeInfo", getFeeInfo())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
