package com.ruoyi.business.basic.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 商品对象 jyh_product
 * 
 * @author hongru
 * @date 2025-03-02
 */
@ApiModel(value = "商品")
public class Product extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "商品编号")
    private Long id;

    @Excel(name = "商品编码")
    @ApiModelProperty(value = "商品编码")
    private String code;

    @Excel(name = "商品名称")
    @ApiModelProperty(value = "商品名称")
    private String name;

    @Excel(name = "年份")
    @ApiModelProperty(value = "年份")
    private String productionDate;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    public void setProductionDate(String productionDate) {
        this.productionDate = productionDate;
    }

    public String getProductionDate() {
        return productionDate;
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
            .append("code", getCode())
            .append("name", getName())
            .append("productionDate", getProductionDate())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
