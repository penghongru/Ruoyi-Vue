package com.ruoyi.business.basic.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 销售人员对象 bs_sales
 * 
 * @author hongru
 * @date 2025-04-12
 */
@ApiModel(value = "销售人员")
public class BsSales extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @ApiModelProperty(value = "用户编号")
    private Long userId;

    @Excel(name = "员工账号")
    @ApiModelProperty(value = "员工账号")
    private String userName;

    @Excel(name = "员工名称")
    @ApiModelProperty(value = "员工名称")
    private String nickName;

    @ApiModelProperty(value = "角色编号")
    private Long roleId;

    @Excel(name = "角色名称")
    @ApiModelProperty(value = "角色名称")
    private String roleName;

    @ApiModelProperty(value = "部门编号")
    private Long deptId;

    @Excel(name = "部门名称")
    @ApiModelProperty(value = "部门名称")
    private String deptName;

    @Excel(name = "代理商数量")
    @ApiModelProperty(value = "代理商数量")
    private Long agentCount;

    @Excel(name = "客户数量")
    @ApiModelProperty(value = "客户数量")
    private Long customerCount;

    @Excel(name = "空压机数量")
    @ApiModelProperty(value = "空压机数量")
    private Long airCompressCount;

    @Excel(name = "干燥机数量")
    @ApiModelProperty(value = "干燥机数量")
    private Long dryCompressCount;

    @Excel(name = "其他设备数量")
    @ApiModelProperty(value = "其他设备数量")
    private Long extCount;

    @Excel(name = "公众号id")
    @ApiModelProperty(value = "公众号id")
    private String wxPublicId;

    @Excel(name = "居住地址")
    @ApiModelProperty(value = "居住地址")
    private String address;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getUserId() {
        return userId;
    }
    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserName() {
        return userName;
    }
    public void setNickName(String nickName) {
        this.nickName = nickName;
    }

    public String getNickName() {
        return nickName;
    }
    public void setRoleId(Long roleId) {
        this.roleId = roleId;
    }

    public Long getRoleId() {
        return roleId;
    }
    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public String getRoleName() {
        return roleName;
    }
    public void setDeptId(Long deptId) {
        this.deptId = deptId;
    }

    public Long getDeptId() {
        return deptId;
    }
    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public String getDeptName() {
        return deptName;
    }
    public void setAgentCount(Long agentCount) {
        this.agentCount = agentCount;
    }

    public Long getAgentCount() {
        return agentCount;
    }
    public void setCustomerCount(Long customerCount) {
        this.customerCount = customerCount;
    }

    public Long getCustomerCount() {
        return customerCount;
    }
    public void setAirCompressCount(Long airCompressCount) {
        this.airCompressCount = airCompressCount;
    }

    public Long getAirCompressCount() {
        return airCompressCount;
    }
    public void setDryCompressCount(Long dryCompressCount) {
        this.dryCompressCount = dryCompressCount;
    }

    public Long getDryCompressCount() {
        return dryCompressCount;
    }
    public void setExtCount(Long extCount) {
        this.extCount = extCount;
    }

    public Long getExtCount() {
        return extCount;
    }
    public void setWxPublicId(String wxPublicId) {
        this.wxPublicId = wxPublicId;
    }

    public String getWxPublicId() {
        return wxPublicId;
    }
    public void setAddress(String address) {
        this.address = address;
    }

    public String getAddress() {
        return address;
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
            .append("userId", getUserId())
            .append("userName", getUserName())
            .append("nickName", getNickName())
            .append("roleId", getRoleId())
            .append("roleName", getRoleName())
            .append("deptId", getDeptId())
            .append("deptName", getDeptName())
            .append("agentCount", getAgentCount())
            .append("customerCount", getCustomerCount())
            .append("airCompressCount", getAirCompressCount())
            .append("dryCompressCount", getDryCompressCount())
            .append("extCount", getExtCount())
            .append("wxPublicId", getWxPublicId())
            .append("address", getAddress())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
