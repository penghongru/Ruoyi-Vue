package com.ruoyi.business.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 拜访记录对象 jiayuhua_visit
 *
 * @author hongru
 * @date 2024-03-01
 */
public class Visit extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 拜访记录ID
     */
    private Long storageAgreementId;

    /**
     * 客户id
     */
    @Excel(name = "客户id")
    private Long companyId;

    /**
     * 客户名称
     */
    @Excel(name = "客户名称")
    private String companyName;

    /**
     * 拜访状态: 0-未拜访;1-已拜访
     */
    @Excel(name = "拜访状态: 0-未拜访;1-已拜访")
    private String visitStatus;

    /**
     * 我司负责人id
     */
    @Excel(name = "我司负责人id")
    private Long responsePersonId;

    /**
     * 我司负责人名称
     */
    @Excel(name = "我司负责人名称")
    private String responsePersonName;

    /**
     * 拜访时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "拜访时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date visitDate;

    public Long getStorageAgreementId() {
        return storageAgreementId;
    }

    public void setStorageAgreementId(Long storageAgreementId) {
        this.storageAgreementId = storageAgreementId;
    }

    public Long getCompanyId() {
        return companyId;
    }

    public void setCompanyId(Long companyId) {
        this.companyId = companyId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getVisitStatus() {
        return visitStatus;
    }

    public void setVisitStatus(String visitStatus) {
        this.visitStatus = visitStatus;
    }

    public Long getResponsePersonId() {
        return responsePersonId;
    }

    public void setResponsePersonId(Long responsePersonId) {
        this.responsePersonId = responsePersonId;
    }

    public String getResponsePersonName() {
        return responsePersonName;
    }

    public void setResponsePersonName(String responsePersonName) {
        this.responsePersonName = responsePersonName;
    }

    public Date getVisitDate() {
        return visitDate;
    }

    public void setVisitDate(Date visitDate) {
        this.visitDate = visitDate;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("storageAgreementId", getStorageAgreementId())
                .append("companyId", getCompanyId())
                .append("companyName", getCompanyName())
                .append("visitStatus", getVisitStatus())
                .append("responsePersonId", getResponsePersonId())
                .append("responsePersonName", getResponsePersonName())
                .append("visitDate", getVisitDate())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
