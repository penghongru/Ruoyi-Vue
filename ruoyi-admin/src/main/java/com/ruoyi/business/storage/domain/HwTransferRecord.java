package com.ruoyi.business.storage.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 转移记录对象 hw_transfer_record
 * 
 * @author hongru
 * @date 2024-09-05
 */
@ApiModel(value = "转移记录")
public class HwTransferRecord extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "入库记录id")
    @ApiModelProperty(value = "入库记录id")
    private Long storageReportId;

    @Excel(name = "操作人")
    @ApiModelProperty(value = "操作人")
    private String actionBy;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "操作时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "操作时间")
    private Date actionTime;

    @Excel(name = "拓展信息")
    @ApiModelProperty(value = "拓展信息")
    private String extra;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setStorageReportId(Long storageReportId) {
        this.storageReportId = storageReportId;
    }

    public Long getStorageReportId() {
        return storageReportId;
    }
    public void setActionBy(String actionBy) {
        this.actionBy = actionBy;
    }

    public String getActionBy() {
        return actionBy;
    }
    public void setActionTime(Date actionTime) {
        this.actionTime = actionTime;
    }

    public Date getActionTime() {
        return actionTime;
    }
    public void setExtra(String extra) {
        this.extra = extra;
    }

    public String getExtra() {
        return extra;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("storageReportId", getStorageReportId())
            .append("actionBy", getActionBy())
            .append("actionTime", getActionTime())
            .append("extra", getExtra())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
