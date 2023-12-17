package com.ruoyi.transport.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.basic.service.impl.AppendixSource;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 集装箱对象 jiayuhua_ship_package
 *
 * @author hongru
 * @date 2023-12-17
 */
public class ShipPackage extends BaseEntity implements AppendixSource {
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 集装箱编号 */
    @Excel(name = "集装箱编号")
    private String packageNum;

    /** 父箱id */
    @Excel(name = "父箱id")
    private Long parentPackageId;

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

    /** 装箱地点 */
    @Excel(name = "装箱负责人")
    private Long packagePrincipal;

    /** 商船预定id */
    @Excel(name = "商船预定id")
    private Long shipOrderId;

    /** 车队id */
    @Excel(name = "车队id")
    private Long fleetId;

    /** 集装箱状态 */
    @Excel(name = "集装箱状态")
    private String status;

    /** 港磅编号 */
    @Excel(name = "港磅编号")
    private String portPoundNum;

    /** 港磅称重日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "港磅称重日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date portPoundDate;

    /** 港磅重量 */
    @Excel(name = "港磅重量")
    private String portPoundWeight;

    /** 港磅负责人id */
    @Excel(name = "港磅负责人id")
    private Long portPoundPrincipal;

    /** 库磅编号 */
    @Excel(name = "库磅编号")
    private String storePoundNum;

    /** 库磅称重日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "库磅称重日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date storePoundDate;

    /** 库磅重量 */
    @Excel(name = "库磅重量")
    private String storePoundWeight;

    /** 库磅负责人id */
    @Excel(name = "库磅负责人id")
    private Long storePoundPrincipal;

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

    /** 卸船日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "卸船日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date unloadDate;

    /** 免堆期 */
    @Excel(name = "免堆期")
    private String freeDay;

    /** 卸船负责人id */
    @Excel(name = "卸船负责人id")
    private Long unloadPrincipal;

    /** 海运费 */
    @Excel(name = "海运费")
    private String seaTransportFee;

    /** 汽运费 */
    @Excel(name = "汽运费")
    private String truckTransportFee;

    /** 港杂费 */
    @Excel(name = "港杂费")
    private String portChargeFee;

    /** 打单费 */
    @Excel(name = "打单费")
    private String orderFee;

    /** 开票费 */
    @Excel(name = "开票费")
    private String billFee;

    /** 利息 */
    @Excel(name = "利息")
    private String interest;

    /** 租金 */
    @Excel(name = "租金")
    private String rent;

    /** 过磅费 */
    @Excel(name = "过磅费")
    private String outPoundFee;

    /** 仓储费 */
    @Excel(name = "仓储费")
    private String storeFee;

    /** 铁路运输费 */
    @Excel(name = "铁路运输费")
    private String railTransportFee;

    /** 保险费 */
    @Excel(name = "保险费")
    private String insuranceFee;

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
    public void setPortPoundNum(String portPoundNum){
        this.portPoundNum = portPoundNum;
    }

    public String getPortPoundNum(){
        return portPoundNum;
    }
    public void setPortPoundDate(Date portPoundDate){
        this.portPoundDate = portPoundDate;
    }

    public Date getPortPoundDate(){
        return portPoundDate;
    }
    public void setPortPoundWeight(String portPoundWeight){
        this.portPoundWeight = portPoundWeight;
    }

    public String getPortPoundWeight(){
        return portPoundWeight;
    }
    public void setPortPoundPrincipal(Long portPoundPrincipal){
        this.portPoundPrincipal = portPoundPrincipal;
    }

    public Long getPortPoundPrincipal(){
        return portPoundPrincipal;
    }
    public void setStorePoundNum(String storePoundNum){
        this.storePoundNum = storePoundNum;
    }

    public String getStorePoundNum(){
        return storePoundNum;
    }
    public void setStorePoundDate(Date storePoundDate){
        this.storePoundDate = storePoundDate;
    }

    public Date getStorePoundDate(){
        return storePoundDate;
    }
    public void setStorePoundWeight(String storePoundWeight){
        this.storePoundWeight = storePoundWeight;
    }

    public String getStorePoundWeight(){
        return storePoundWeight;
    }
    public void setStorePoundPrincipal(Long storePoundPrincipal){
        this.storePoundPrincipal = storePoundPrincipal;
    }

    public Long getStorePoundPrincipal(){
        return storePoundPrincipal;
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
    public void setUnloadDate(Date unloadDate){
        this.unloadDate = unloadDate;
    }

    public Date getUnloadDate(){
        return unloadDate;
    }
    public void setFreeDay(String freeDay){
        this.freeDay = freeDay;
    }

    public String getFreeDay(){
        return freeDay;
    }
    public void setUnloadPrincipal(Long unloadPrincipal){
        this.unloadPrincipal = unloadPrincipal;
    }

    public Long getUnloadPrincipal(){
        return unloadPrincipal;
    }
    public void setSeaTransportFee(String seaTransportFee){
        this.seaTransportFee = seaTransportFee;
    }

    public String getSeaTransportFee(){
        return seaTransportFee;
    }
    public void setTruckTransportFee(String truckTransportFee){
        this.truckTransportFee = truckTransportFee;
    }

    public String getTruckTransportFee(){
        return truckTransportFee;
    }
    public void setPortChargeFee(String portChargeFee){
        this.portChargeFee = portChargeFee;
    }

    public String getPortChargeFee(){
        return portChargeFee;
    }
    public void setOrderFee(String orderFee){
        this.orderFee = orderFee;
    }

    public String getOrderFee(){
        return orderFee;
    }
    public void setBillFee(String billFee){
        this.billFee = billFee;
    }

    public String getBillFee(){
        return billFee;
    }
    public void setInterest(String interest){
        this.interest = interest;
    }

    public String getInterest(){
        return interest;
    }
    public void setRent(String rent){
        this.rent = rent;
    }

    public String getRent(){
        return rent;
    }
    public void setOutPoundFee(String outPoundFee){
        this.outPoundFee = outPoundFee;
    }

    public String getOutPoundFee(){
        return outPoundFee;
    }
    public void setStoreFee(String storeFee){
        this.storeFee = storeFee;
    }

    public String getStoreFee(){
        return storeFee;
    }
    public void setRailTransportFee(String railTransportFee){
        this.railTransportFee = railTransportFee;
    }

    public String getRailTransportFee(){
        return railTransportFee;
    }
    public void setInsuranceFee(String insuranceFee){
        this.insuranceFee = insuranceFee;
    }

    public String getInsuranceFee(){
        return insuranceFee;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("packageNum", getPackageNum())
                .append("parentPackageId", getParentPackageId())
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
                .append("portPoundNum", getPortPoundNum())
                .append("portPoundDate", getPortPoundDate())
                .append("portPoundWeight", getPortPoundWeight())
                .append("portPoundPrincipal", getPortPoundPrincipal())
                .append("storePoundNum", getStorePoundNum())
                .append("storePoundDate", getStorePoundDate())
                .append("storePoundWeight", getStorePoundWeight())
                .append("storePoundPrincipal", getStorePoundPrincipal())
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
                .append("stick", getStick())
                .append("foamFill", getFoamFill())
                .append("medicPut", getMedicPut())
                .append("vomit", getVomit())
                .append("gibberella", getGibberella())
                .append("unloadDate", getUnloadDate())
                .append("freeDay", getFreeDay())
                .append("unloadPrincipal", getUnloadPrincipal())
                .append("seaTransportFee", getSeaTransportFee())
                .append("truckTransportFee", getTruckTransportFee())
                .append("portChargeFee", getPortChargeFee())
                .append("orderFee", getOrderFee())
                .append("billFee", getBillFee())
                .append("interest", getInterest())
                .append("rent", getRent())
                .append("outPoundFee", getOutPoundFee())
                .append("storeFee", getStoreFee())
                .append("railTransportFee", getRailTransportFee())
                .append("insuranceFee", getInsuranceFee())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }

    public Long getPackagePrincipal() {
        return packagePrincipal;
    }

    public void setPackagePrincipal(Long packagePrincipal) {
        this.packagePrincipal = packagePrincipal;
    }
}
