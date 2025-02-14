package com.ruoyi.business.basic.domain;

import com.ruoyi.common.core.domain.entity.SysUser;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 终端客户对象 bs_end_customer
 * 
 * @author hongru
 * @date 2025-02-14
 */
@ApiModel(value = "终端客户")
public class BsEndCustomer extends SysUser {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "用户编号")
    @ApiModelProperty(value = "用户编号")
    private Long userId;

    @Excel(name = "客户编码")
    @ApiModelProperty(value = "客户编码")
    private String code;

    @Excel(name = "联系地址")
    @ApiModelProperty(value = "联系地址")
    private String address;

    @Excel(name = "描述")
    @ApiModelProperty(value = "描述")
    private String description;

    @Excel(name = "销售人员编号")
    @ApiModelProperty(value = "销售人员编号")
    private Long salesId;

    @Excel(name = "销售人员名称")
    @ApiModelProperty(value = "销售人员名称")
    private String salesName;

    @Excel(name = "代理商编号")
    @ApiModelProperty(value = "代理商编号")
    private Long agentId;

    @Excel(name = "代理商名称")
    @ApiModelProperty(value = "代理商名称")
    private String agentName;

    @Excel(name = "客户级别")
    @ApiModelProperty(value = "客户级别")
    private String level;

    @Excel(name = "客户标识")
    @ApiModelProperty(value = "客户标识")
    private String flag;

    @Excel(name = "组态图片")
    @ApiModelProperty(value = "组态图片")
    private String configImg;

    @Excel(name = "组态链接")
    @ApiModelProperty(value = "组态链接")
    private String configLink;

    @Excel(name = "行业类型")
    @ApiModelProperty(value = "行业类型")
    private String industryType;

    @Excel(name = "坐标")
    @ApiModelProperty(value = "坐标")
    private String coordinate;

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
    public void setCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
    public void setAddress(String address) {
        this.address = address;
    }

    public String getAddress() {
        return address;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
    public void setSalesId(Long salesId) {
        this.salesId = salesId;
    }

    public Long getSalesId() {
        return salesId;
    }
    public void setSalesName(String salesName) {
        this.salesName = salesName;
    }

    public String getSalesName() {
        return salesName;
    }
    public void setAgentId(Long agentId) {
        this.agentId = agentId;
    }

    public Long getAgentId() {
        return agentId;
    }
    public void setAgentName(String agentName) {
        this.agentName = agentName;
    }

    public String getAgentName() {
        return agentName;
    }
    public void setLevel(String level) {
        this.level = level;
    }

    public String getLevel() {
        return level;
    }
    public void setFlag(String flag) {
        this.flag = flag;
    }

    public String getFlag() {
        return flag;
    }
    public void setConfigImg(String configImg) {
        this.configImg = configImg;
    }

    public String getConfigImg() {
        return configImg;
    }
    public void setConfigLink(String configLink) {
        this.configLink = configLink;
    }

    public String getConfigLink() {
        return configLink;
    }
    public void setIndustryType(String industryType) {
        this.industryType = industryType;
    }

    public String getIndustryType() {
        return industryType;
    }
    public void setCoordinate(String coordinate) {
        this.coordinate = coordinate;
    }

    public String getCoordinate() {
        return coordinate;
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
            .append("code", getCode())
            .append("address", getAddress())
            .append("description", getDescription())
            .append("salesId", getSalesId())
            .append("salesName", getSalesName())
            .append("agentId", getAgentId())
            .append("agentName", getAgentName())
            .append("level", getLevel())
            .append("flag", getFlag())
            .append("configImg", getConfigImg())
            .append("configLink", getConfigLink())
            .append("industryType", getIndustryType())
            .append("coordinate", getCoordinate())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
