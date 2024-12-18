package com.ruoyi.adapter.domail.ah;

import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;

public class WasteSourceImport {

    @Excel(name = "设施名称")
    private String facilityName;

    @Excel(name = "设施编码")
    private String facilityCode;

    @Excel(name = "生产设施生产能力")
    private String capacity;

    @Excel(name = "计量单位")
    private String capacityUnit;

    public String getFacilityName() {
        return facilityName;
    }

    public void setFacilityName(String facilityName) {
        this.facilityName = facilityName;
    }

    public String getFacilityCode() {
        return facilityCode;
    }

    public void setFacilityCode(String facilityCode) {
        this.facilityCode = facilityCode;
    }

    public String getCapacity() {
        return capacity;
    }

    public void setCapacity(String capacity) {
        this.capacity = capacity;
    }

    public String getCapacityUnit() {
        return capacityUnit;
    }

    public void setCapacityUnit(String capacityUnit) {
        this.capacityUnit = capacityUnit;
    }
}
