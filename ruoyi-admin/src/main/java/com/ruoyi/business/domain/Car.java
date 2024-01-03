package com.ruoyi.business.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 车辆对象 hki_car
 * 
 * @author hongru
 * @date 2024-01-04
 */
public class Car extends BaseEntity{
    private static final long serialVersionUID = 1L;

    /** 车辆id */
    private Long carId;

    /** 客户id */
    @Excel(name = "客户id")
    private Long customerId;

    /** 车牌号 */
    @Excel(name = "车牌号")
    private String numberPlate;

    /** 车架号 */
    @Excel(name = "车架号")
    private String frameNumber;

    /** 发动机号 */
    @Excel(name = "发动机号")
    private String engineNumber;

    /** 核定座位数 */
    @Excel(name = "核定座位数")
    private Long seatsNumber;

    /** 核定载质量 */
    @Excel(name = "核定载质量")
    private String loadQuality;

    /** 排量 */
    @Excel(name = "排量")
    private String displacement;

    /** 功率 */
    @Excel(name = "功率")
    private String power;

    /** 行驶证车主 */
    @Excel(name = "行驶证车主")
    private String drivingLicenseOwner;

    public void setCarId(Long carId){
        this.carId = carId;
    }

    public Long getCarId(){
        return carId;
    }
    public void setCustomerId(Long customerId){
        this.customerId = customerId;
    }

    public Long getCustomerId(){
        return customerId;
    }
    public void setNumberPlate(String numberPlate){
        this.numberPlate = numberPlate;
    }

    public String getNumberPlate(){
        return numberPlate;
    }
    public void setFrameNumber(String frameNumber){
        this.frameNumber = frameNumber;
    }

    public String getFrameNumber(){
        return frameNumber;
    }
    public void setEngineNumber(String engineNumber){
        this.engineNumber = engineNumber;
    }

    public String getEngineNumber(){
        return engineNumber;
    }
    public void setSeatsNumber(Long seatsNumber){
        this.seatsNumber = seatsNumber;
    }

    public Long getSeatsNumber(){
        return seatsNumber;
    }
    public void setLoadQuality(String loadQuality){
        this.loadQuality = loadQuality;
    }

    public String getLoadQuality(){
        return loadQuality;
    }
    public void setDisplacement(String displacement){
        this.displacement = displacement;
    }

    public String getDisplacement(){
        return displacement;
    }
    public void setPower(String power){
        this.power = power;
    }

    public String getPower(){
        return power;
    }
    public void setDrivingLicenseOwner(String drivingLicenseOwner){
        this.drivingLicenseOwner = drivingLicenseOwner;
    }

    public String getDrivingLicenseOwner(){
        return drivingLicenseOwner;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("carId", getCarId())
            .append("customerId", getCustomerId())
            .append("numberPlate", getNumberPlate())
            .append("frameNumber", getFrameNumber())
            .append("engineNumber", getEngineNumber())
            .append("seatsNumber", getSeatsNumber())
            .append("loadQuality", getLoadQuality())
            .append("displacement", getDisplacement())
            .append("power", getPower())
            .append("drivingLicenseOwner", getDrivingLicenseOwner())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
