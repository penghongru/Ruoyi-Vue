package com.ruoyi.adapter.domail.ah;

import com.ruoyi.common.annotation.Excel;

public class WasteImport {

    @Excel(name = "危废标识")
    private String platformId;

    @Excel(name = "废物名称")
    private String name;

    @Excel(name = "废物类型")
    private String littleNo;

    @Excel(name = "计量单位")
    private String unit;

    public String getPlatformId() {
        return platformId;
    }

    public void setPlatformId(String platformId) {
        this.platformId = platformId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLittleNo() {
        return littleNo;
    }

    public void setLittleNo(String littleNo) {
        this.littleNo = littleNo;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }
}
