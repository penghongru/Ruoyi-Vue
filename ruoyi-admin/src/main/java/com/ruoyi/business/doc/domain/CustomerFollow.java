package com.ruoyi.business.doc.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 客户跟进对象 cy_customer_follow
 *
 * @author hongru
 * @date 2024-09-08
 */
@ApiModel(value = "客户跟进")
public class CustomerFollow extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "客户编号")
    @ApiModelProperty(value = "客户编号")
    private Long customerId;

    @Excel(name = "客户名称")
    @ApiModelProperty(value = "客户名称")
    private String customerName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "跟进时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "跟进时间")
    private Date followDate;

    @Excel(name = "标题")
    @ApiModelProperty(value = "标题")
    private String title;

    @Excel(name = "跟进内容")
    @ApiModelProperty(value = "跟进内容")
    private String content;

    @Excel(name = "负责人编号")
    @ApiModelProperty(value = "负责人编号")
    private Long chargeId;

    @Excel(name = "负责人")
    @ApiModelProperty(value = "负责人")
    private String chargeName;

    @Excel(name = "状态")
    @ApiModelProperty(value = "状态")
    private String status;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setFollowDate(Date followDate) {
        this.followDate = followDate;
    }

    public Date getFollowDate() {
        return followDate;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void setChargeId(Long chargeId) {
        this.chargeId = chargeId;
    }

    public Long getChargeId() {
        return chargeId;
    }

    public void setChargeName(String chargeName) {
        this.chargeName = chargeName;
    }

    public String getChargeName() {
        return chargeName;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("customerId", getCustomerId())
                .append("customerName", getCustomerName())
                .append("followDate", getFollowDate())
                .append("title", getTitle())
                .append("content", getContent())
                .append("chargeId", getChargeId())
                .append("chargeName", getChargeName())
                .append("status", getStatus())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("remark", getRemark())
                .toString();
    }
}
