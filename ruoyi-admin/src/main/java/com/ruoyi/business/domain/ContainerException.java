package com.ruoyi.business.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 集装箱异常对象 jiayuhua_container_exception
 *
 * @author hongru
 * @date 2024-03-14
 */
@ApiModel(value = "集装箱异常")
public class ContainerException extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "集装箱异常ID")
    private Long containerExceptionId;

    @Excel(name = "集装箱id")
    @ApiModelProperty(value = "集装箱id")
    private Long containerId;

    @Excel(name = "集装箱编号")
    @ApiModelProperty(value = "集装箱编号")
    private String containerNo;

    @Excel(name = "异常说明")
    @ApiModelProperty(value = "异常说明")
    private String exceptionTitle;

    @Excel(name = "异常状态: 0-未处理;1-已处理;")
    @ApiModelProperty(value = "异常状态: 0-未处理;1-已处理;")
    private String exceptionStatus;

    public Long getContainerExceptionId() {
        return containerExceptionId;
    }

    public void setContainerExceptionId(Long containerExceptionId) {
        this.containerExceptionId = containerExceptionId;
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

    public String getExceptionTitle() {
        return exceptionTitle;
    }

    public void setExceptionTitle(String exceptionTitle) {
        this.exceptionTitle = exceptionTitle;
    }

    public String getExceptionStatus() {
        return exceptionStatus;
    }

    public void setExceptionStatus(String exceptionStatus) {
        this.exceptionStatus = exceptionStatus;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("containerExceptionId", getContainerExceptionId())
                .append("containerId", getContainerId())
                .append("containerNo", getContainerNo())
                .append("exceptionTitle", getExceptionTitle())
                .append("exceptionStatus", getExceptionStatus())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
