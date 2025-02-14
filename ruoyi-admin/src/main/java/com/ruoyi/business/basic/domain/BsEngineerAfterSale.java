package com.ruoyi.business.basic.domain;

import com.ruoyi.common.core.domain.entity.SysUser;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 售后工程师对象 bs_engineer_after_sale
 * 
 * @author hongru
 * @date 2025-02-14
 */
@ApiModel(value = "售后工程师")
public class BsEngineerAfterSale extends SysUser {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "用户编号")
    @ApiModelProperty(value = "用户编号")
    private Long userId;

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
