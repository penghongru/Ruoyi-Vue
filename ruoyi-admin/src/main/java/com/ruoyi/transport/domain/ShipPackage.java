package com.ruoyi.transport.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 集装箱对象 jiayuhua_ship_package
 * 
 * @author hongru
 * @date 2023-12-13
 */
public class ShipPackage extends BaseEntity{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 集装箱编号 */
    @Excel(name = "集装箱编号")
    private String packageNum;

    /** 父箱id */
    @Excel(name = "父箱id")
    private Long parentPackageId;

    /** 商船公司id */
    @Excel(name = "商船公司id")
    private Long companyId;

    /** 商船id */
    @Excel(name = "商船id")
    private Long shipId;

    /** 商品id */
    @Excel(name = "商品id")
    private Long productId;

    /** 商品数量 */
    @Excel(name = "商品数量")
    private String productCount;

    /** 天气 */
    @Excel(name = "天气")
    private String weather;

    /** 装箱日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "装箱日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date packageDate;

    /** 装箱点类型 */
    @Excel(name = "装箱点类型")
    private String packagePlaceType;

    /** 装箱港口 */
    @Excel(name = "装箱港口")
    private Long packagePortId;

    /** 装箱仓库 */
    @Excel(name = "装箱仓库")
    private Long packageStorageId;

    /** 装箱地点 */
    @Excel(name = "装箱地点")
    private String packagePlace;

    /** 商船预定id */
    @Excel(name = "商船预定id")
    private Long shipOrderId;

    /** 车队id */
    @Excel(name = "车队id")
    private Long fleetId;

    /** 集装箱状态 */
    @Excel(name = "集装箱状态")
    private String status;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setPackageNum(String packageNum){
        this.packageNum = packageNum;
    }

    public String getPackageNum(){
        return packageNum;
    }
    public void setParentPackageId(Long parentPackageId){
        this.parentPackageId = parentPackageId;
    }

    public Long getParentPackageId(){
        return parentPackageId;
    }
    public void setCompanyId(Long companyId){
        this.companyId = companyId;
    }

    public Long getCompanyId(){
        return companyId;
    }
    public void setShipId(Long shipId){
        this.shipId = shipId;
    }

    public Long getShipId(){
        return shipId;
    }
    public void setProductId(Long productId){
        this.productId = productId;
    }

    public Long getProductId(){
        return productId;
    }
    public void setProductCount(String productCount){
        this.productCount = productCount;
    }

    public String getProductCount(){
        return productCount;
    }
    public void setWeather(String weather){
        this.weather = weather;
    }

    public String getWeather(){
        return weather;
    }
    public void setPackageDate(Date packageDate){
        this.packageDate = packageDate;
    }

    public Date getPackageDate(){
        return packageDate;
    }
    public void setPackagePlaceType(String packagePlaceType){
        this.packagePlaceType = packagePlaceType;
    }

    public String getPackagePlaceType(){
        return packagePlaceType;
    }
    public void setPackagePortId(Long packagePortId){
        this.packagePortId = packagePortId;
    }

    public Long getPackagePortId(){
        return packagePortId;
    }
    public void setPackageStorageId(Long packageStorageId){
        this.packageStorageId = packageStorageId;
    }

    public Long getPackageStorageId(){
        return packageStorageId;
    }
    public void setPackagePlace(String packagePlace){
        this.packagePlace = packagePlace;
    }

    public String getPackagePlace(){
        return packagePlace;
    }
    public void setShipOrderId(Long shipOrderId){
        this.shipOrderId = shipOrderId;
    }

    public Long getShipOrderId(){
        return shipOrderId;
    }
    public void setFleetId(Long fleetId){
        this.fleetId = fleetId;
    }

    public Long getFleetId(){
        return fleetId;
    }
    public void setStatus(String status){
        this.status = status;
    }

    public String getStatus(){
        return status;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("packageNum", getPackageNum())
            .append("parentPackageId", getParentPackageId())
            .append("companyId", getCompanyId())
            .append("shipId", getShipId())
            .append("productId", getProductId())
            .append("productCount", getProductCount())
            .append("weather", getWeather())
            .append("packageDate", getPackageDate())
            .append("packagePlaceType", getPackagePlaceType())
            .append("packagePortId", getPackagePortId())
            .append("packageStorageId", getPackageStorageId())
            .append("packagePlace", getPackagePlace())
            .append("shipOrderId", getShipOrderId())
            .append("fleetId", getFleetId())
            .append("status", getStatus())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
