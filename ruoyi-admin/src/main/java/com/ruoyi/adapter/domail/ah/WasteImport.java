package com.ruoyi.adapter.domail.ah;

import com.ruoyi.common.annotation.Excel;

public class WasteImport {

    @Excel(name = "危废标识")
    private String platformId;

    @Excel(name = "废物名称")
    private String name;

    @Excel(name = "废物大类编码")
    private String bigNo;

    @Excel(name = "废物代码")
    private String littleNo;

    @Excel(name = "废物类型")
    private String type;

    @Excel(name = "废物形态")
    private String pattern;

    @Excel(name = "主要成分")
    private String mainComponents;

    @Excel(name = "有害成分")
    private String dangerous;

    @Excel(name = "注意事项")
    private String emergencyMeasure;

    @Excel(name = "计量单位")
    private String unit;

    public String getBigNo() {
        return bigNo;
    }

    public void setBigNo(String bigNo) {
        this.bigNo = bigNo;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getPattern() {
        return pattern;
    }

    public void setPattern(String pattern) {
        this.pattern = pattern;
    }

    public String getMainComponents() {
        return mainComponents;
    }

    public void setMainComponents(String mainComponents) {
        this.mainComponents = mainComponents;
    }

    public String getDangerous() {
        return dangerous;
    }

    public void setDangerous(String dangerous) {
        this.dangerous = dangerous;
    }

    public String getEmergencyMeasure() {
        return emergencyMeasure;
    }

    public void setEmergencyMeasure(String emergencyMeasure) {
        this.emergencyMeasure = emergencyMeasure;
    }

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
