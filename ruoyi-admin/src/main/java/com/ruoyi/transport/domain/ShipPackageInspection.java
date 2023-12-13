package com.ruoyi.transport.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.basic.service.impl.AppendixSource;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 装箱质检对象 jiayuhua_ship_package_inspection
 * 
 * @author hongru
 * @date 2023-12-13
 */
public class ShipPackageInspection extends BaseEntity implements AppendixSource {
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 集装箱id */
    @Excel(name = "集装箱id")
    private Long packageId;

    /** 质检日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "质检日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date inspectionDate;

    /** 车号 */
    @Excel(name = "车号")
    private String carNum;

    /** 封号 */
    @Excel(name = "封号")
    private String sealNum;

    /** 进港小号 */
    @Excel(name = "进港小号")
    private String inboundTrumpet;

    /** 箱量 */
    @Excel(name = "箱量")
    private String packageCount;

    /** 箱重 */
    @Excel(name = "箱重")
    private String volume;

    /** 水分% */
    @Excel(name = "水分%")
    private String moisture;

    /** 容重 */
    @Excel(name = "容重")
    private String weight;

    /** 霉变与坏死粒% */
    @Excel(name = "霉变与坏死粒%")
    private String rotten;

    /** 其他粮质情况 */
    @Excel(name = "其他粮质情况")
    private String extQuality;

    /** 粮质分类 */
    @Excel(name = "粮质分类")
    private String qualityType;

    /** 产地 */
    @Excel(name = "产地")
    private String origin;

    /** 海运公司id */
    @Excel(name = "海运公司id")
    private Long shipCompanyId;

    /** 汽运公司id */
    @Excel(name = "汽运公司id")
    private Long fleetId;

    /** 是否粘贴 */
    @Excel(name = "是否粘贴")
    private String stick;

    /** 是否打发泡 */
    @Excel(name = "是否打发泡")
    private String foamFill;

    /** 是否投药 */
    @Excel(name = "是否投药")
    private String medicPut;

    /** 呕吐毒素检测 */
    @Excel(name = "呕吐毒素检测")
    private String vomit;

    /** 赤霉毒素检测 */
    @Excel(name = "赤霉毒素检测")
    private String gibberella;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setPackageId(Long packageId){
        this.packageId = packageId;
    }

    public Long getPackageId(){
        return packageId;
    }
    public void setInspectionDate(Date inspectionDate){
        this.inspectionDate = inspectionDate;
    }

    public Date getInspectionDate(){
        return inspectionDate;
    }
    public void setCarNum(String carNum){
        this.carNum = carNum;
    }

    public String getCarNum(){
        return carNum;
    }
    public void setSealNum(String sealNum){
        this.sealNum = sealNum;
    }

    public String getSealNum(){
        return sealNum;
    }
    public void setInboundTrumpet(String inboundTrumpet){
        this.inboundTrumpet = inboundTrumpet;
    }

    public String getInboundTrumpet(){
        return inboundTrumpet;
    }
    public void setPackageCount(String packageCount){
        this.packageCount = packageCount;
    }

    public String getPackageCount(){
        return packageCount;
    }
    public void setVolume(String volume){
        this.volume = volume;
    }

    public String getVolume(){
        return volume;
    }
    public void setMoisture(String moisture){
        this.moisture = moisture;
    }

    public String getMoisture(){
        return moisture;
    }
    public void setWeight(String weight){
        this.weight = weight;
    }

    public String getWeight(){
        return weight;
    }
    public void setRotten(String rotten){
        this.rotten = rotten;
    }

    public String getRotten(){
        return rotten;
    }
    public void setExtQuality(String extQuality){
        this.extQuality = extQuality;
    }

    public String getExtQuality(){
        return extQuality;
    }
    public void setQualityType(String qualityType){
        this.qualityType = qualityType;
    }

    public String getQualityType(){
        return qualityType;
    }
    public void setOrigin(String origin){
        this.origin = origin;
    }

    public String getOrigin(){
        return origin;
    }
    public void setShipCompanyId(Long shipCompanyId){
        this.shipCompanyId = shipCompanyId;
    }

    public Long getShipCompanyId(){
        return shipCompanyId;
    }
    public void setFleetId(Long fleetId){
        this.fleetId = fleetId;
    }

    public Long getFleetId(){
        return fleetId;
    }
    public void setStick(String stick){
        this.stick = stick;
    }

    public String getStick(){
        return stick;
    }
    public void setFoamFill(String foamFill){
        this.foamFill = foamFill;
    }

    public String getFoamFill(){
        return foamFill;
    }
    public void setMedicPut(String medicPut){
        this.medicPut = medicPut;
    }

    public String getMedicPut(){
        return medicPut;
    }
    public void setVomit(String vomit){
        this.vomit = vomit;
    }

    public String getVomit(){
        return vomit;
    }
    public void setGibberella(String gibberella){
        this.gibberella = gibberella;
    }

    public String getGibberella(){
        return gibberella;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("packageId", getPackageId())
            .append("inspectionDate", getInspectionDate())
            .append("carNum", getCarNum())
            .append("sealNum", getSealNum())
            .append("inboundTrumpet", getInboundTrumpet())
            .append("packageCount", getPackageCount())
            .append("volume", getVolume())
            .append("moisture", getMoisture())
            .append("weight", getWeight())
            .append("rotten", getRotten())
            .append("extQuality", getExtQuality())
            .append("qualityType", getQualityType())
            .append("origin", getOrigin())
            .append("shipCompanyId", getShipCompanyId())
            .append("fleetId", getFleetId())
            .append("stick", getStick())
            .append("foamFill", getFoamFill())
            .append("medicPut", getMedicPut())
            .append("vomit", getVomit())
            .append("gibberella", getGibberella())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
