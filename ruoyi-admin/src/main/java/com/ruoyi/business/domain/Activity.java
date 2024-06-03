package com.ruoyi.business.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 活动对象 activity
 *
 * @author hongru
 * @date 2024-05-28
 */
@ApiModel(value = "活动")
public class Activity extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "活动id")
    private Long activityId;

    @Excel(name = "活动标题")
    @ApiModelProperty(value = "活动标题")
    private String title;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "活动开始时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "活动开始时间")
    private Date startDate;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "活动结束时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "活动结束时间")
    private Date endDate;

    @ApiModelProperty(value = "活动地址")
    private String address;

    @Excel(name = "咨询手机")
    @ApiModelProperty(value = "咨询手机")
    private String phone;

    @Excel(name = "微信")
    @ApiModelProperty(value = "微信")
    private String wechat;

    @Excel(name = "男士费用")
    @ApiModelProperty(value = "男士费用")
    private Long maleFee;

    @Excel(name = "女士费用")
    @ApiModelProperty(value = "女士费用")
    private Long femaleFee;

    @ApiModelProperty(value = "活动内容")
    private String content;

    @Excel(name = "活动类型")
    @ApiModelProperty(value = "活动类型")
    private String type;

    public void setActivityId(Long activityId) {
        this.activityId = activityId;
    }

    public Long getActivityId() {
        return activityId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAddress() {
        return address;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPhone() {
        return phone;
    }

    public void setWechat(String wechat) {
        this.wechat = wechat;
    }

    public String getWechat() {
        return wechat;
    }

    public void setMaleFee(Long maleFee) {
        this.maleFee = maleFee;
    }

    public Long getMaleFee() {
        return maleFee;
    }

    public void setFemaleFee(Long femaleFee) {
        this.femaleFee = femaleFee;
    }

    public Long getFemaleFee() {
        return femaleFee;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("activityId", getActivityId())
                .append("title", getTitle())
                .append("startDate", getStartDate())
                .append("endDate", getEndDate())
                .append("address", getAddress())
                .append("phone", getPhone())
                .append("wechat", getWechat())
                .append("maleFee", getMaleFee())
                .append("femaleFee", getFemaleFee())
                .append("content", getContent())
                .append("type", getType())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
