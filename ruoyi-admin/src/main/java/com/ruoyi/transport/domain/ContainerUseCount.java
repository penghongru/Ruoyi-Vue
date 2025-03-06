package com.ruoyi.transport.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 集装箱使用次数对象 jyh_container_use_count
 * 
 * @author hongru
 * @date 2025-03-07
 */
@ApiModel(value = "集装箱使用次数")
public class ContainerUseCount extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "集装箱号")
    private String containerCode;

    @Excel(name = "使用次数")
    @ApiModelProperty(value = "使用次数")
    private Long useCount;

    public void setContainerCode(String containerCode) {
        this.containerCode = containerCode;
    }

    public String getContainerCode() {
        return containerCode;
    }
    public void setUseCount(Long useCount) {
        this.useCount = useCount;
    }

    public Long getUseCount() {
        return useCount;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("containerCode", getContainerCode())
            .append("useCount", getUseCount())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
