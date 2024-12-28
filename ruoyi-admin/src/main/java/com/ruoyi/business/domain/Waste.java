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
 * @date 2024-11-30
 */
@ApiModel(value = "危废")
public class Waste extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "平台id")
    @ApiModelProperty(value = "平台id")
    private Long platformConfigId;

    @Excel(name = "产废设施id-江西,湖南,安徽平台")
    @ApiModelProperty(value = "产废设施id-江西,湖南,安徽平台")
    private String platformId;

    @Excel(name = "名称")
    @ApiModelProperty(value = "名称")
    private String name;

    @Excel(name = "大类编码")
    @ApiModelProperty(value = "大类编码")
    private String bigNo;

    @Excel(name = "小类编码")
    @ApiModelProperty(value = "小类编码")
    private String littleNo;

    @Excel(name = "有害物质名称")
    @ApiModelProperty(value = "有害物质名称")
    private String dangerous;

    @Excel(name = "危险特性")
    @ApiModelProperty(value = "危险特性")
    private String dangerFeature;

    @Excel(name = "计划id-浙江平台")
    @ApiModelProperty(value = "计划id-浙江平台")
    private String planId;

    @Excel(name = "台账汇总id-浙江平台")
    @ApiModelProperty(value = "台账汇总id-浙江平台")
    private String ledgerId;

    @Excel(name = "物理形态-广东,江西,湖南,安徽平台")
    @ApiModelProperty(value = "物理形态-广东,江西,湖南,安徽平台")
    private String pattern;

    @Excel(name = "危废类型-江西,湖南,安徽平台")
    @ApiModelProperty(value = "危废类型-江西,湖南,安徽平台")
    private String type;

    @Excel(name = "计量单位-江西,湖南,安徽平台")
    @ApiModelProperty(value = "计量单位-江西,湖南,安徽平台")
    private String unit;

    @Excel(name = "主要成分-江西,湖南,安徽平台")
    @ApiModelProperty(value = "主要成分-江西,湖南,安徽平台")
    private String mainComponents;

    @Excel(name = "危险情况-江西,湖南,安徽平台")
    @ApiModelProperty(value = "危险情况-江西,湖南,安徽平台")
    private String dangerSituation;

    @Excel(name = "注意事项-江西,湖南,安徽平台")
    @ApiModelProperty(value = "注意事项-江西,湖南,安徽平台")
    private String emergencyMeasure;

    @Excel(name = "产生设施编码")
    @ApiModelProperty(value = "产生设施编码")
    private String productionNo;

    @Excel(name = "产生设施名称")
    @ApiModelProperty(value = "产生设施名称")
    private String productionName;

    @Excel(name = "容器编码")
    @ApiModelProperty(value = "容器编码")
    private String containerNo;

    @Excel(name = "容器类型-江西,湖南,安徽平台")
    @ApiModelProperty(value = "容器类型-江西,湖南,安徽平台")
    private String containerType;

    @Excel(name = "容器材质-江西,湖南,安徽平台")
    @ApiModelProperty(value = "容器材质-江西,湖南,安徽平台")
    private String containerMaterial;

    @Excel(name = "容器容量-江西,湖南,安徽平台")
    @ApiModelProperty(value = "容器容量-江西,湖南,安徽平台")
    private String containerSize;

    @Excel(name = "平台标识")
    @ApiModelProperty(value = "平台标识")
    private String flag;

    @Excel(name = "平台数据")
    @ApiModelProperty(value = "平台数据")
    private String platformInfo;

    @Excel(name = "是否可用")
    @ApiModelProperty(value = "是否可用")
    private String available;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setPlatformConfigId(Long platformConfigId) {
        this.platformConfigId = platformConfigId;
    }

    public Long getPlatformConfigId() {
        return platformConfigId;
    }
    public void setPlatformId(String platformId) {
        this.platformId = platformId;
    }

    public String getPlatformId() {
        return platformId;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    public void setBigNo(String bigNo) {
        this.bigNo = bigNo;
    }

    public String getBigNo() {
        return bigNo;
    }
    public void setLittleNo(String littleNo) {
        this.littleNo = littleNo;
    }

    public String getLittleNo() {
        return littleNo;
    }
    public void setDangerous(String dangerous) {
        this.dangerous = dangerous;
    }

    public String getDangerous() {
        return dangerous;
    }
    public void setDangerFeature(String dangerFeature) {
        this.dangerFeature = dangerFeature;
    }

    public String getDangerFeature() {
        return dangerFeature;
    }
    public void setPlanId(String planId) {
        this.planId = planId;
    }

    public String getPlanId() {
        return planId;
    }
    public void setLedgerId(String ledgerId) {
        this.ledgerId = ledgerId;
    }

    public String getLedgerId() {
        return ledgerId;
    }
    public void setPattern(String pattern) {
        this.pattern = pattern;
    }

    public String getPattern() {
        return pattern;
    }
    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getUnit() {
        return unit;
    }
    public void setMainComponents(String mainComponents) {
        this.mainComponents = mainComponents;
    }

    public String getMainComponents() {
        return mainComponents;
    }
    public void setDangerSituation(String dangerSituation) {
        this.dangerSituation = dangerSituation;
    }

    public String getDangerSituation() {
        return dangerSituation;
    }
    public void setEmergencyMeasure(String emergencyMeasure) {
        this.emergencyMeasure = emergencyMeasure;
    }

    public String getEmergencyMeasure() {
        return emergencyMeasure;
    }
    public void setProductionNo(String productionNo) {
        this.productionNo = productionNo;
    }

    public String getProductionNo() {
        return productionNo;
    }
    public void setProductionName(String productionName) {
        this.productionName = productionName;
    }

    public String getProductionName() {
        return productionName;
    }
    public void setContainerNo(String containerNo) {
        this.containerNo = containerNo;
    }

    public String getContainerNo() {
        return containerNo;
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
    public void setContainerSize(String containerSize) {
        this.containerSize = containerSize;
    }

    public String getContainerSize() {
        return containerSize;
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
    public void setAvailable(String available) {
        this.available = available;
    }

    public String getAvailable() {
        return available;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("platformConfigId", getPlatformConfigId())
                .append("platformId", getPlatformId())
                .append("name", getName())
                .append("bigNo", getBigNo())
                .append("littleNo", getLittleNo())
                .append("dangerous", getDangerous())
                .append("dangerFeature", getDangerFeature())
                .append("planId", getPlanId())
                .append("ledgerId", getLedgerId())
                .append("pattern", getPattern())
                .append("type", getType())
                .append("unit", getUnit())
                .append("mainComponents", getMainComponents())
                .append("dangerSituation", getDangerSituation())
                .append("emergencyMeasure", getEmergencyMeasure())
                .append("productionNo", getProductionNo())
                .append("productionName", getProductionName())
                .append("containerNo", getContainerNo())
                .append("containerType", getContainerType())
                .append("containerMaterial", getContainerMaterial())
                .append("containerSize", getContainerSize())
                .append("flag", getFlag())
                .append("platformInfo", getPlatformInfo())
                .append("available", getAvailable())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
