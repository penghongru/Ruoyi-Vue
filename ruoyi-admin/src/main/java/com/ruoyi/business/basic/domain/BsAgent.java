package com.ruoyi.business.basic.domain;

import com.ruoyi.common.core.domain.entity.SysUser;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 代理商对象 bs_agent
 * 
 * @author hongru
 * @date 2025-02-14
 */
@ApiModel(value = "代理商")
public class BsAgent extends SysUser {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @ApiModelProperty(value = "用户编号")
    private Long userId;

    @Excel(name = "代理商编码")
    @ApiModelProperty(value = "代理商编码")
    private String code;

    @Excel(name = "联系电话")
    @ApiModelProperty(value = "联系电话")
    private String phone;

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

    @Excel(name = "运行数据省市区")
    @ApiModelProperty(value = "运行数据省市区")
    private String areaType;

    @Excel(name = "压缩空气名称")
    @ApiModelProperty(value = "压缩空气名称")
    private String airCompressRatio;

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
    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPhone() {
        return phone;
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
    public void setAreaType(String areaType) {
        this.areaType = areaType;
    }

    public String getAreaType() {
        return areaType;
    }
    public void setAirCompressRatio(String airCompressRatio) {
        this.airCompressRatio = airCompressRatio;
    }

    public String getAirCompressRatio() {
        return airCompressRatio;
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
            .append("phone", getPhone())
            .append("address", getAddress())
            .append("description", getDescription())
            .append("salesId", getSalesId())
            .append("salesName", getSalesName())
            .append("areaType", getAreaType())
            .append("airCompressRatio", getAirCompressRatio())
            .append("coordinate", getCoordinate())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
