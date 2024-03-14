package com.ruoyi.business.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 销售区域对象 jiayuhua_sale_area
 * 
 * @author hongru
 * @date 2024-03-14
 */
@ApiModel(value = "销售区域")
public class SaleArea extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "销售区域ID")
    private Long saleAreaId;

    @Excel(name = "销售区域名称")
    @ApiModelProperty(value = "销售区域名称")
    private String saleAreaName;

    public void setSaleAreaId(Long saleAreaId) {
        this.saleAreaId = saleAreaId;
    }

    public Long getSaleAreaId() {
        return saleAreaId;
    }
    public void setSaleAreaName(String saleAreaName) {
        this.saleAreaName = saleAreaName;
    }

    public String getSaleAreaName() {
        return saleAreaName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("saleAreaId", getSaleAreaId())
            .append("saleAreaName", getSaleAreaName())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
