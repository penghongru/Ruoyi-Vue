package com.ruoyi.business.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 报名对象 dp_rel_customer_activity
 * 
 * @author hongru
 * @date 2024-06-17
 */
@ApiModel(value = "报名")
public class CustomerActivity extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "报名id")
    private Long relId;

    @Excel(name = "活动id")
    @ApiModelProperty(value = "活动id")
    private Long activityId;

    @Excel(name = "活动id")
    @ApiModelProperty(value = "活动id")
    private Long userId;

    @Excel(name = "活动名称")
    @ApiModelProperty(value = "活动名称")
    private String activityName;

    @Excel(name = "姓名")
    @ApiModelProperty(value = "姓名")
    private String name;

    @Excel(name = "性别")
    @ApiModelProperty(value = "性别")
    private String sex;

    @Excel(name = "手机号码")
    @ApiModelProperty(value = "手机号码")
    private String phone;

    @Excel(name = "身份证号码")
    @ApiModelProperty(value = "身份证号码")
    private String licence;

    @Excel(name = "婚姻状况: 0-未婚;1-离异")
    @ApiModelProperty(value = "婚姻状况: 0-未婚;1-离异")
    private String marry;

    @Excel(name = "微信")
    @ApiModelProperty(value = "微信")
    private String wechat;

    @Excel(name = "qq")
    @ApiModelProperty(value = "qq")
    private String qq;

    @Excel(name = "职业")
    @ApiModelProperty(value = "职业")
    private String job;

    @Excel(name = "学历")
    @ApiModelProperty(value = "学历")
    private String edu;

    @Excel(name = "身高")
    @ApiModelProperty(value = "身高")
    private String height;

    @Excel(name = "状态: 0-未支付;1-已报名")
    @ApiModelProperty(value = "状态: 0-未支付;1-已报名")
    private String status;

    @Excel(name = "报名费用")
    @ApiModelProperty(value = "报名费用")
    private String fee;

    @Excel(name = "是否签到")
    @ApiModelProperty(value = "是否签到")
    private String sign;

    public void setRelId(Long relId) {
        this.relId = relId;
    }

    public Long getRelId() {
        return relId;
    }
    public void setActivityId(Long activityId) {
        this.activityId = activityId;
    }

    public Long getActivityId() {
        return activityId;
    }
    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getUserId() {
        return userId;
    }
    public void setActivityName(String activityName) {
        this.activityName = activityName;
    }

    public String getActivityName() {
        return activityName;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getSex() {
        return sex;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPhone() {
        return phone;
    }
    public void setLicence(String licence) {
        this.licence = licence;
    }

    public String getLicence() {
        return licence;
    }
    public void setMarry(String marry) {
        this.marry = marry;
    }

    public String getMarry() {
        return marry;
    }
    public void setWechat(String wechat) {
        this.wechat = wechat;
    }

    public String getWechat() {
        return wechat;
    }
    public void setQq(String qq) {
        this.qq = qq;
    }

    public String getQq() {
        return qq;
    }
    public void setJob(String job) {
        this.job = job;
    }

    public String getJob() {
        return job;
    }
    public void setEdu(String edu) {
        this.edu = edu;
    }

    public String getEdu() {
        return edu;
    }
    public void setHeight(String height) {
        this.height = height;
    }

    public String getHeight() {
        return height;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
    public void setFee(String fee) {
        this.fee = fee;
    }

    public String getFee() {
        return fee;
    }
    public void setSign(String sign) {
        this.sign = sign;
    }

    public String getSign() {
        return sign;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("relId", getRelId())
            .append("activityId", getActivityId())
            .append("userId", getUserId())
            .append("activityName", getActivityName())
            .append("name", getName())
            .append("sex", getSex())
            .append("phone", getPhone())
            .append("licence", getLicence())
            .append("marry", getMarry())
            .append("wechat", getWechat())
            .append("qq", getQq())
            .append("job", getJob())
            .append("edu", getEdu())
            .append("height", getHeight())
            .append("status", getStatus())
            .append("fee", getFee())
            .append("sign", getSign())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
