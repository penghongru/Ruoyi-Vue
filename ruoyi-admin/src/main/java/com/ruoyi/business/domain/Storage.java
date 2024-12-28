package com.ruoyi.business.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 贮存对象 hw_storage
 *
 * @author hongru
 * @date 2024-11-30
 */
@ApiModel(value = "贮存")
public class Storage extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "平台id")
    @ApiModelProperty(value = "平台id")
    private Long platformConfigId;

    @Excel(name = "贮存标识-浙江,江西,湖南,安徽平台")
    @ApiModelProperty(value = "贮存标识-浙江,江西,湖南,安徽平台")
    private String platformId;

    @Excel(name = "设施名称-广东,浙江,江西,湖南,安徽平台")
    @ApiModelProperty(value = "设施名称-广东,浙江,江西,湖南,安徽平台")
    private String storageName;

    @Excel(name = "设施类型-浙江,江西,湖南,安徽平台")
    @ApiModelProperty(value = "设施类型-浙江,江西,湖南,安徽平台")
    private String storageType;

    @Excel(name = "负责人-江西,湖南,安徽平台")
    @ApiModelProperty(value = "负责人-江西,湖南,安徽平台")
    private String personLiable;

    @Excel(name = "负责人电话-江西,湖南,安徽平台")
    @ApiModelProperty(value = "负责人电话-江西,湖南,安徽平台")
    private String telephone;

    @Excel(name = "设施编码-广东,浙江,江西,湖南,安徽平台")
    @ApiModelProperty(value = "设施编码-广东,浙江,江西,湖南,安徽平台")
    private String facilityCode;

    @Excel(name = "贮存能力-江西,湖南,安徽平台")
    @ApiModelProperty(value = "贮存能力-江西,湖南,安徽平台")
    private String capacity;

    @Excel(name = "贮存能力单位-江西,湖南,安徽平台")
    @ApiModelProperty(value = "贮存能力单位-江西,湖南,安徽平台")
    private String capacityUnit;

    @Excel(name = "设施大小-江西,湖南,安徽平台")
    @ApiModelProperty(value = "设施大小-江西,湖南,安徽平台")
    private String size;

    @Excel(name = "设施大小单位-江西,湖南,安徽平台")
    @ApiModelProperty(value = "设施大小单位-江西,湖南,安徽平台")
    private String sizeUnit;

    @Excel(name = "能力-广东平台")
    @ApiModelProperty(value = "能力-广东平台")
    private String ability;

    @Excel(name = "处置方式大类-广东平台")
    @ApiModelProperty(value = "处置方式大类-广东平台")
    private String bigDealMethod;

    @Excel(name = "处置方式小类-广东平台")
    @ApiModelProperty(value = "处置方式小类-广东平台")
    private String littleDealMethod;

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
    public void setStorageName(String storageName) {
        this.storageName = storageName;
    }

    public String getStorageName() {
        return storageName;
    }
    public void setStorageType(String storageType) {
        this.storageType = storageType;
    }

    public String getStorageType() {
        return storageType;
    }
    public void setPersonLiable(String personLiable) {
        this.personLiable = personLiable;
    }

    public String getPersonLiable() {
        return personLiable;
    }
    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getTelephone() {
        return telephone;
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
    public void setSize(String size) {
        this.size = size;
    }

    public String getSize() {
        return size;
    }
    public void setSizeUnit(String sizeUnit) {
        this.sizeUnit = sizeUnit;
    }

    public String getSizeUnit() {
        return sizeUnit;
    }
    public void setAbility(String ability) {
        this.ability = ability;
    }

    public String getAbility() {
        return ability;
    }
    public void setBigDealMethod(String bigDealMethod) {
        this.bigDealMethod = bigDealMethod;
    }

    public String getBigDealMethod() {
        return bigDealMethod;
    }
    public void setLittleDealMethod(String littleDealMethod) {
        this.littleDealMethod = littleDealMethod;
    }

    public String getLittleDealMethod() {
        return littleDealMethod;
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
                .append("storageName", getStorageName())
                .append("storageType", getStorageType())
                .append("personLiable", getPersonLiable())
                .append("telephone", getTelephone())
                .append("facilityCode", getFacilityCode())
                .append("capacity", getCapacity())
                .append("capacityUnit", getCapacityUnit())
                .append("size", getSize())
                .append("sizeUnit", getSizeUnit())
                .append("ability", getAbility())
                .append("bigDealMethod", getBigDealMethod())
                .append("littleDealMethod", getLittleDealMethod())
                .append("flag", getFlag())
                .append("platformInfo", getPlatformInfo())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
