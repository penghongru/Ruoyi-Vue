package com.ruoyi.business.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 产废源对象 hw_waste_source
 *
 * @author hongru
 * @date 2024-11-30
 */
@ApiModel(value = "产废源")
public class WasteSource extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "平台id")
    @ApiModelProperty(value = "平台id")
    private Long platformConfigId;

    @Excel(name = "产废设施id-浙江,江西,湖南,安徽平台")
    @ApiModelProperty(value = "产废设施id-浙江,江西,湖南,安徽平台")
    private String platformId;

    @Excel(name = "产废设施名称-浙江,江西,湖南,安徽平台")
    @ApiModelProperty(value = "产废设施名称-浙江,江西,湖南,安徽平台")
    private String facilityName;

    @Excel(name = "产废设施编码-浙江,江西,湖南,安徽平台")
    @ApiModelProperty(value = "产废设施编码-浙江,江西,湖南,安徽平台")
    private String facilityCode;

    @Excel(name = "生产能力-江西,湖南,安徽平台")
    @ApiModelProperty(value = "生产能力-江西,湖南,安徽平台")
    private String capacity;

    @Excel(name = "计量单位-江西,湖南,安徽平台")
    @ApiModelProperty(value = "计量单位-江西,湖南,安徽平台")
    private String capacityUnit;

    @Excel(name = "对应产废环节名称-浙江平台")
    @ApiModelProperty(value = "对应产废环节名称-浙江平台")
    private String production;

    @Excel(name = "本年度预计产量-浙江平台")
    @ApiModelProperty(value = "本年度预计产量-浙江平台")
    private String produceCount;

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
    public void setFacilityName(String facilityName) {
        this.facilityName = facilityName;
    }

    public String getFacilityName() {
        return facilityName;
    }
    public void setFacilityCode(String facilityCode) {
        this.facilityCode = facilityCode;
    }

    public String getFacilityCode() {
        return facilityCode;
    }
    public void setCapacity(String capacity) {
        this.capacity = capacity;
    }

    public String getCapacity() {
        return capacity;
    }
    public void setCapacityUnit(String capacityUnit) {
        this.capacityUnit = capacityUnit;
    }

    public String getCapacityUnit() {
        return capacityUnit;
    }
    public void setProduction(String production) {
        this.production = production;
    }

    public String getProduction() {
        return production;
    }
    public void setProduceCount(String produceCount) {
        this.produceCount = produceCount;
    }

    public String getProduceCount() {
        return produceCount;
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
                .append("platformConfigId", getPlatformConfigId())
                .append("platformId", getPlatformId())
                .append("facilityName", getFacilityName())
                .append("facilityCode", getFacilityCode())
                .append("capacity", getCapacity())
                .append("capacityUnit", getCapacityUnit())
                .append("production", getProduction())
                .append("produceCount", getProduceCount())
                .append("flag", getFlag())
                .append("platformInfo", getPlatformInfo())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
