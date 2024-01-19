package com.ruoyi.project.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 参与者对象 bm_partner
 * 
 * @author hongru
 * @date 2024-01-19
 */
public class Partner extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /** 参与者ID */
    private Long partnerId;

    /** 项目ID */
    @Excel(name = "项目ID")
    private Long projectId;

    /** 用户ID */
    private Long userId;

    @Excel(name = "参与人")
    private String userName;

    /** 参与者类型 */
    @Excel(name = "参与者类型")
    private String partnerType;

    /** 分成方式 */
    @Excel(name = "分成方式")
    private String allocateType;

    /** 分配值 */
    @Excel(name = "分配值")
    private String allocate;

    public void setPartnerId(Long partnerId) {
        this.partnerId = partnerId;
    }

    public Long getPartnerId() {
        return partnerId;
    }
    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public Long getProjectId() {
        return projectId;
    }
    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getUserId() {
        return userId;
    }
    public void setPartnerType(String partnerType) {
        this.partnerType = partnerType;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPartnerType() {
        return partnerType;
    }
    public void setAllocateType(String allocateType) {
        this.allocateType = allocateType;
    }

    public String getAllocateType() {
        return allocateType;
    }
    public void setAllocate(String allocate) {
        this.allocate = allocate;
    }

    public String getAllocate() {
        return allocate;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("partnerId", getPartnerId())
            .append("projectId", getProjectId())
            .append("userId", getUserId())
            .append("userName", getUserName())
            .append("partnerType", getPartnerType())
            .append("allocateType", getAllocateType())
            .append("allocate", getAllocate())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
