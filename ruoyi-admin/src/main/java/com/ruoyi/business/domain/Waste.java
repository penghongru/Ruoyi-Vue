package com.ruoyi.business.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 危废对象 hw_waste
 * 
 * @author hongru
 * @date 2024-10-01
 */
@ApiModel(value = "危废")
public class Waste extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "名称")
    @ApiModelProperty(value = "名称")
    private String name;

    @Excel(name = "编码")
    @ApiModelProperty(value = "编码")
    private String no;

    @Excel(name = "标签")
    @ApiModelProperty(value = "标签")
    private String tag;

    @Excel(name = "平台标识")
    @ApiModelProperty(value = "平台标识")
    private String flag;

    @Excel(name = "平台数据")
    @ApiModelProperty(value = "平台数据")
    private String platformInfo;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    public void setNo(String no) {
        this.no = no;
    }

    public String getNo() {
        return no;
    }
    public void setTag(String tag) {
        this.tag = tag;
    }

    public String getTag() {
        return tag;
    }
    public void setFlag(String flag) {
        this.flag = flag;
    }

    public String getFlag() {
        return flag;
    }
    public void setPlatformInfo(String platformInfo) {
        this.platformInfo = platformInfo;
    }

    public String getPlatformInfo() {
        return platformInfo;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("name", getName())
            .append("no", getNo())
            .append("tag", getTag())
            .append("flag", getFlag())
            .append("platformInfo", getPlatformInfo())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
