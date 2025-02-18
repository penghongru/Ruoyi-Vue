package com.ruoyi.business.device.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 产品对象 bs_product
 * 
 * @author hongru
 * @date 2025-02-18
 */
@ApiModel(value = "产品")
public class BsProduct extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "产品编号")
    @ApiModelProperty(value = "产品编号")
    private String code;

    @Excel(name = "产品名称")
    @ApiModelProperty(value = "产品名称")
    private String name;

    @Excel(name = "产品标识")
    @ApiModelProperty(value = "产品标识")
    private String flag;

    @Excel(name = "产品描述")
    @ApiModelProperty(value = "产品描述")
    private String description;

    @Excel(name = "产品图片")
    @ApiModelProperty(value = "产品图片")
    private String productImg;

    @Excel(name = "在线图片")
    @ApiModelProperty(value = "在线图片")
    private String onlineImg;

    @Excel(name = "离线图片")
    @ApiModelProperty(value = "离线图片")
    private String offlineImg;

    @Excel(name = "报警图片")
    @ApiModelProperty(value = "报警图片")
    private String alarmImg;

    @Excel(name = "运行图片")
    @ApiModelProperty(value = "运行图片")
    private String runningImg;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    public void setFlag(String flag) {
        this.flag = flag;
    }

    public String getFlag() {
        return flag;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
    public void setProductImg(String productImg) {
        this.productImg = productImg;
    }

    public String getProductImg() {
        return productImg;
    }
    public void setOnlineImg(String onlineImg) {
        this.onlineImg = onlineImg;
    }

    public String getOnlineImg() {
        return onlineImg;
    }
    public void setOfflineImg(String offlineImg) {
        this.offlineImg = offlineImg;
    }

    public String getOfflineImg() {
        return offlineImg;
    }
    public void setAlarmImg(String alarmImg) {
        this.alarmImg = alarmImg;
    }

    public String getAlarmImg() {
        return alarmImg;
    }
    public void setRunningImg(String runningImg) {
        this.runningImg = runningImg;
    }

    public String getRunningImg() {
        return runningImg;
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
            .append("code", getCode())
            .append("name", getName())
            .append("flag", getFlag())
            .append("description", getDescription())
            .append("productImg", getProductImg())
            .append("onlineImg", getOnlineImg())
            .append("offlineImg", getOfflineImg())
            .append("alarmImg", getAlarmImg())
            .append("runningImg", getRunningImg())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
