package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 租户管理对象 sys_tenant
 * 
 * @author hongru
 * @date 2024-08-19
 */
@ApiModel(value = "租户管理")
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

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("tenantName", getTenantName())
            .append("jdbcUrl", getJdbcUrl())
            .append("jdbcUsername", getJdbcUsername())
            .append("jdbcPassword", getJdbcPassword())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
