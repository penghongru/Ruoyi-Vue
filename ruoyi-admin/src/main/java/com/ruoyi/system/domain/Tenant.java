package com.ruoyi.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 租户信息对象 sys_tenant
 * 
 * @author hongru
 * @date 2024-08-19
 */
@ApiModel(value = "租户信息")
public class Tenant extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "租户编号")
    private Long id;

    @Excel(name = "租户名称")
    @ApiModelProperty(value = "租户名称")
    private String tenantName;

    @Excel(name = "数据库链接")
    @ApiModelProperty(value = "数据库链接")
    private String jdbcUrl;

    @Excel(name = "数据库用户名")
    @ApiModelProperty(value = "数据库用户名")
    private String jdbcUsername;

    @Excel(name = "数据库密码")
    @ApiModelProperty(value = "数据库密码")
    private String jdbcPassword;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "过期时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "过期时间")
    private Date expireDate;

    @Excel(name = "状态")
    @ApiModelProperty(value = "状态")
    private String status;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setTenantName(String tenantName) {
        this.tenantName = tenantName;
    }

    public String getTenantName() {
        return tenantName;
    }
    public void setJdbcUrl(String jdbcUrl) {
        this.jdbcUrl = jdbcUrl;
    }

    public String getJdbcUrl() {
        return jdbcUrl;
    }
    public void setJdbcUsername(String jdbcUsername) {
        this.jdbcUsername = jdbcUsername;
    }

    public String getJdbcUsername() {
        return jdbcUsername;
    }
    public void setJdbcPassword(String jdbcPassword) {
        this.jdbcPassword = jdbcPassword;
    }

    public String getJdbcPassword() {
        return jdbcPassword;
    }
    public void setExpireDate(Date expireDate) {
        this.expireDate = expireDate;
    }

    public Date getExpireDate() {
        return expireDate;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("tenantName", getTenantName())
            .append("jdbcUrl", getJdbcUrl())
            .append("jdbcUsername", getJdbcUsername())
            .append("jdbcPassword", getJdbcPassword())
            .append("expireDate", getExpireDate())
            .append("status", getStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
