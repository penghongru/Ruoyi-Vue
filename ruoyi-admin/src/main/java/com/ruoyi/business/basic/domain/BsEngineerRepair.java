package com.ruoyi.business.basic.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 维修工程师对象 bs_engineer_repair
 * 
 * @author hongru
 * @date 2025-04-12
 */
@ApiModel(value = "维修工程师")
public class BsEngineerRepair extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "用户编号")
    @ApiModelProperty(value = "用户编号")
    private Long userId;

    @Excel(name = "登陆账号")
    @ApiModelProperty(value = "登陆账号")
    private String userName;

    @Excel(name = "用户名称")
    @ApiModelProperty(value = "用户名称")
    private String nickName;

    @Excel(name = "角色编号")
    @ApiModelProperty(value = "角色编号")
    private Long roleId;

    @Excel(name = "角色名称")
    @ApiModelProperty(value = "角色名称")
    private String roleName;

    @Excel(name = "部门编号")
    @ApiModelProperty(value = "部门编号")
    private Long deptId;

    @Excel(name = "部门名称")
    @ApiModelProperty(value = "部门名称")
    private String deptName;

    @Excel(name = "公众号id")
    @ApiModelProperty(value = "公众号id")
    private String wxPublicId;

    @Excel(name = "年龄")
    @ApiModelProperty(value = "年龄")
    private Long age;

    @Excel(name = "性别")
    @ApiModelProperty(value = "性别")
    private String gender;

    @Excel(name = "联系方式")
    @ApiModelProperty(value = "联系方式")
    private String contract;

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
    public void setWxPublicId(String wxPublicId) {
        this.wxPublicId = wxPublicId;
    }

    public String getWxPublicId() {
        return wxPublicId;
    }
    public void setAge(Long age) {
        this.age = age;
    }

    public Long getAge() {
        return age;
    }
    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getGender() {
        return gender;
    }
    public void setContract(String contract) {
        this.contract = contract;
    }

    public String getContract() {
        return contract;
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
            .append("wxPublicId", getWxPublicId())
            .append("age", getAge())
            .append("gender", getGender())
            .append("contract", getContract())
            .append("address", getAddress())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
