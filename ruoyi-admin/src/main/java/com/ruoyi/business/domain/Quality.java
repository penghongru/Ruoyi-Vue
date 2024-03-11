package com.ruoyi.business.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 质量对象 jiayuhua_quality
 *
 * @author hongru
 * @date 2024-03-12
 */
public class Quality extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 质量ID
     */
    private Long qualityId;

    /**
     * 集装箱id
     */
    @Excel(name = "集装箱id")
    private Long containerId;

    /**
     * 集装箱编号
     */
    @Excel(name = "集装箱编号")
    private String containerNo;

    /**
     * 水分
     */
    @Excel(name = "水分")
    private Long moisture;

    /**
     * 容重
     */
    @Excel(name = "容重")
    private Long testWeight;

    /**
     * 霉变
     */
    @Excel(name = "霉变")
    private Long mildew;

    /**
     * 毒素
     */
    @Excel(name = "毒素")
    private String toxin;

    /**
     * 费用信息
     */
    @Excel(name = "费用信息")
    private String feeInfo;

    public Long getQualityId() {
        return qualityId;
    }

    public void setQualityId(Long qualityId) {
        this.qualityId = qualityId;
    }

    public Long getContainerId() {
        return containerId;
    }

    public void setContainerId(Long containerId) {
        this.containerId = containerId;
    }

    public String getContainerNo() {
        return containerNo;
    }

    public void setContainerNo(String containerNo) {
        this.containerNo = containerNo;
    }

    public Long getMoisture() {
        return moisture;
    }

    public void setMoisture(Long moisture) {
        this.moisture = moisture;
    }

    public Long getTestWeight() {
        return testWeight;
    }

    public void setTestWeight(Long testWeight) {
        this.testWeight = testWeight;
    }

    public Long getMildew() {
        return mildew;
    }

    public void setMildew(Long mildew) {
        this.mildew = mildew;
    }

    public String getToxin() {
        return toxin;
    }

    public void setToxin(String toxin) {
        this.toxin = toxin;
    }

    public String getFeeInfo() {
        return feeInfo;
    }

    public void setFeeInfo(String feeInfo) {
        this.feeInfo = feeInfo;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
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
