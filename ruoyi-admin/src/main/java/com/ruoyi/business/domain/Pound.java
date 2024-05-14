package com.ruoyi.business.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 磅单对象 jiayuhua_pound
 *
 * @author hongru
 * @date 2024-03-14
 */
@ApiModel(value = "磅单")
public class Pound extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "磅单ID")
    private Long poundId;

    @Excel(name = "集装箱ID")
    @ApiModelProperty(value = "集装箱ID")
    private Long containerId;

    @Excel(name = "集装箱箱号")
    @ApiModelProperty(value = "集装箱箱号")
    private String containerNo;

    @Excel(name = "磅单编号")
    @ApiModelProperty(value = "磅单编号")
    private String poundNo;

    @Excel(name = "磅重集装箱数量")
    @ApiModelProperty(value = "磅重集装箱数量")
    private Long poundContainerCount;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "称重时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "称重时间")
    private Date poundDate;

    @Excel(name = "磅重数量")
    @ApiModelProperty(value = "磅重数量")
    private Double poundWeight;

    @Excel(name = "磅重异常")
    @ApiModelProperty(value = "磅重异常")
    private String poundException;

    @Excel(name = "磅单类型: 0-库磅;1-港磅;")
    @ApiModelProperty(value = "磅单类型: 0-库磅;1-港磅;")
    private String poundType;

    @Excel(name = "异常状态: 0-未处理;1-已处理")
    @ApiModelProperty(value = "异常状态: 0-未处理;1-已处理")
    private String exceptionStatus;

    @Excel(name = "负责人id")
    @ApiModelProperty(value = "负责人id")
    private Long principalId;

    @Excel(name = "负责人名称")
    @ApiModelProperty(value = "负责人名称")
    private String principleName;

    public Long getPoundId() {
        return poundId;
    }

    public void setPoundId(Long poundId) {
        this.poundId = poundId;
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

    public String getPoundNo() {
        return poundNo;
    }

    public void setPoundNo(String poundNo) {
        this.poundNo = poundNo;
    }

    public Long getPoundContainerCount() {
        return poundContainerCount;
    }

    public void setPoundContainerCount(Long poundContainerCount) {
        this.poundContainerCount = poundContainerCount;
    }

    public Date getPoundDate() {
        return poundDate;
    }

    public void setPoundDate(Date poundDate) {
        this.poundDate = poundDate;
    }

    public Double getPoundWeight() {
        return poundWeight;
    }

    public void setPoundWeight(Double poundWeight) {
        this.poundWeight = poundWeight;
    }

    public String getPoundException() {
        return poundException;
    }

    public void setPoundException(String poundException) {
        this.poundException = poundException;
    }

    public String getPoundType() {
        return poundType;
    }

    public void setPoundType(String poundType) {
        this.poundType = poundType;
    }

    public String getExceptionStatus() {
        return exceptionStatus;
    }

    public void setExceptionStatus(String exceptionStatus) {
        this.exceptionStatus = exceptionStatus;
    }

    public Long getPrincipalId() {
        return principalId;
    }

    public void setPrincipalId(Long principalId) {
        this.principalId = principalId;
    }

    public String getPrincipleName() {
        return principleName;
    }

    public void setPrincipleName(String principleName) {
        this.principleName = principleName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("poundId", getPoundId())
                .append("containerId", getContainerId())
                .append("containerNo", getContainerNo())
                .append("poundNo", getPoundNo())
                .append("poundContainerCount", getPoundContainerCount())
                .append("poundDate", getPoundDate())
                .append("poundWeight", getPoundWeight())
                .append("poundException", getPoundException())
                .append("poundType", getPoundType())
                .append("exceptionStatus", getExceptionStatus())
                .append("principalId", getPrincipalId())
                .append("principleName", getPrincipleName())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
