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
 * @date 2024-04-25
 */
@ApiModel(value = "销售区域")
public class SaleArea extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "销售区域ID")
    private Long saleAreaId;

    @Excel(name = "销售区域名称")
    @ApiModelProperty(value = "销售区域名称")
    private String saleAreaName;

    @Excel(name = "港口ID")
    @ApiModelProperty(value = "港口ID")
    private Long portId;

    @Excel(name = "港口名称")
    @ApiModelProperty(value = "港口名称")
    private String portName;

    @Excel(name = "港口负责人")
    @ApiModelProperty(value = "港口负责人")
    private String portLoser;

    @Excel(name = "港口负责人ID")
    @ApiModelProperty(value = "港口负责人ID")
    private Long portLoserId;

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
    public void setPortId(Long portId) {
        this.portId = portId;
    }

    public Long getPortId() {
        return portId;
    }
    public void setPortName(String portName) {
        this.portName = portName;
    }

    public String getPortName() {
        return portName;
    }
    public void setPortLoser(String portLoser) {
        this.portLoser = portLoser;
    }

    public String getPortLoser() {
        return portLoser;
    }
    public void setPortLoserId(Long portLoserId) {
        this.portLoserId = portLoserId;
    }

    public Long getPortLoserId() {
        return portLoserId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("saleAreaId", getSaleAreaId())
                .append("saleAreaName", getSaleAreaName())
                .append("portId", getPortId())
                .append("portName", getPortName())
                .append("portLoser", getPortLoser())
                .append("portLoserId", getPortLoserId())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
