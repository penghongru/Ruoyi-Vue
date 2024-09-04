package com.ruoyi.business.doc.domain;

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
 * @date 2024-09-05
 */
@ApiModel(value = "危废")
public class HwWaste extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "名称")
    @ApiModelProperty(value = "名称")
    private String name;

    @Excel(name = "危废代码")
    @ApiModelProperty(value = "危废代码")
    private String serialNo;

    @Excel(name = "危害成分")
    @ApiModelProperty(value = "危害成分")
    private String hazardousIngredients;

    @Excel(name = "危废形态")
    @ApiModelProperty(value = "危废形态")
    private String hazardousForm;

    @Excel(name = "主要成分")
    @ApiModelProperty(value = "主要成分")
    private String mainIngredients;

    @Excel(name = "注意事项")
    @ApiModelProperty(value = "注意事项")
    private String precautions;

    @Excel(name = "危险特性")
    @ApiModelProperty(value = "危险特性")
    private String hazardousIdentity;

    @Excel(name = "单位")
    @ApiModelProperty(value = "单位")
    private String unit;

    @Excel(name = "容器类型")
    @ApiModelProperty(value = "容器类型")
    private String containerType;

    @Excel(name = "容器材质")
    @ApiModelProperty(value = "容器材质")
    private String containerMaterial;

    @Excel(name = "容器容量")
    @ApiModelProperty(value = "容器容量")
    private String containerCapacity;

    @Excel(name = "拓展信息")
    @ApiModelProperty(value = "拓展信息")
    private String extra;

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
    public void setSerialNo(String serialNo) {
        this.serialNo = serialNo;
    }

    public String getSerialNo() {
        return serialNo;
    }
    public void setHazardousIngredients(String hazardousIngredients) {
        this.hazardousIngredients = hazardousIngredients;
    }

    public String getHazardousIngredients() {
        return hazardousIngredients;
    }
    public void setHazardousForm(String hazardousForm) {
        this.hazardousForm = hazardousForm;
    }

    public String getHazardousForm() {
        return hazardousForm;
    }
    public void setMainIngredients(String mainIngredients) {
        this.mainIngredients = mainIngredients;
    }

    public String getMainIngredients() {
        return mainIngredients;
    }
    public void setPrecautions(String precautions) {
        this.precautions = precautions;
    }

    public String getPrecautions() {
        return precautions;
    }
    public void setHazardousIdentity(String hazardousIdentity) {
        this.hazardousIdentity = hazardousIdentity;
    }

    public String getHazardousIdentity() {
        return hazardousIdentity;
    }
    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getUnit() {
        return unit;
    }
    public void setContainerType(String containerType) {
        this.containerType = containerType;
    }

    public String getContainerType() {
        return containerType;
    }
    public void setContainerMaterial(String containerMaterial) {
        this.containerMaterial = containerMaterial;
    }

    public String getContainerMaterial() {
        return containerMaterial;
    }
    public void setContainerCapacity(String containerCapacity) {
        this.containerCapacity = containerCapacity;
    }

    public String getContainerCapacity() {
        return containerCapacity;
    }
    public void setExtra(String extra) {
        this.extra = extra;
    }

    public String getExtra() {
        return extra;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("name", getName())
            .append("serialNo", getSerialNo())
            .append("hazardousIngredients", getHazardousIngredients())
            .append("hazardousForm", getHazardousForm())
            .append("mainIngredients", getMainIngredients())
            .append("precautions", getPrecautions())
            .append("hazardousIdentity", getHazardousIdentity())
            .append("unit", getUnit())
            .append("containerType", getContainerType())
            .append("containerMaterial", getContainerMaterial())
            .append("containerCapacity", getContainerCapacity())
            .append("extra", getExtra())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
