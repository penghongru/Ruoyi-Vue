package com.ruoyi.business.android.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * Android设备日志对象 android_device_log
 * 
 * @author ruoyi
 * @date 2025-01-07
 */
@ApiModel("Android设备日志")
public class AndroidDeviceLog extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    @ApiModelProperty(value = "主键ID")
    private Long id;

    /** 设备IMEI */
    @Excel(name = "设备IMEI")
    @ApiModelProperty(value = "设备IMEI")
    private String deviceImei;

    /** 日志类型(Err=错误日志, Info=信息日志) */
    @Excel(name = "日志类型")
    @ApiModelProperty(value = "日志类型(Err=错误日志, Info=信息日志)")
    private String logType;

    /** 日志内容 */
    @Excel(name = "日志内容")
    @ApiModelProperty(value = "日志内容")
    private String logContent;

    /** 日志时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "日志时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "日志时间")
    private Date logTime;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setDeviceImei(String deviceImei) 
    {
        this.deviceImei = deviceImei;
    }

    public String getDeviceImei() 
    {
        return deviceImei;
    }
    public void setLogType(String logType) 
    {
        this.logType = logType;
    }

    public String getLogType() 
    {
        return logType;
    }
    public void setLogContent(String logContent) 
    {
        this.logContent = logContent;
    }

    public String getLogContent() 
    {
        return logContent;
    }
    public void setLogTime(Date logTime) 
    {
        this.logTime = logTime;
    }

    public Date getLogTime() 
    {
        return logTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("deviceImei", getDeviceImei())
            .append("logType", getLogType())
            .append("logContent", getLogContent())
            .append("logTime", getLogTime())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .toString();
    }
}

