package com.ruoyi.transport.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.basic.service.impl.AppendixSource;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 集装箱对象 jiayuhua_container
 * 
 * @author hongru
 * @date 2023-12-21
 */
public class Container extends BaseEntity implements AppendixSource {
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 父箱id */
    private Long parentId;

    /** 集装箱编号 */
    @Excel(name = "集装箱编号", sort = 2)
    private String num;

    /** 运输损失 */
    @Excel(name = "运输损失",sort = 3)
    private String dropCount;

    /** 天气 */
    @Excel(name = "天气",sort = 13)
    private String weather;

    /** 集装箱状态 */
    @Excel(name = "集装箱状态",sort = 4)
    private String status;

    /** 海运id */
    private Long seaTransportId;

    /** 商品id */
    private Long productId;

    /** 商品数量 */
    @Excel(name = "商品数量",sort = 7)
    private String productCount;

    /** 商品开票价 */
    @Excel(name = "商品开票价",sort = 8)
    private String productInvoicePrice;

    /** 出库单id */
    private Long outboundId;

    /** 装箱日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "装箱日期", width = 30, dateFormat = "yyyy-MM-dd",sort = 10)
    private Date packageDate;

    /** 装箱地址 */
    @Excel(name = "装箱地址",sort = 11)
    private String packageAddress;

    /** 装箱负责人id */
    private Long packagePrincipal;

    /** 装箱备注 */
    @Excel(name = "装箱备注",sort = 14)
    private String packageRemark;

    /** 质检日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "质检日期", width = 30, dateFormat = "yyyy-MM-dd",sort = 15)
    private Date inspectDate;

    /** 质检封号 */
    @Excel(name = "质检封号",sort = 16)
    private String inspectSealNum;

    /** 集装箱容量 */
    @Excel(name = "集装箱容量",sort = 17)
    private String inspectPackageCapacity;

    /** 集装箱重量 */
    @Excel(name = "集装箱重量",sort = 18)
    private String inspectPackageWeight;

    /** 进港小号 */
    @Excel(name = "进港小号",sort = 19)
    private String inspectInboundTrumpet;

    /** 水分含量 */
    @Excel(name = "水分含量",sort = 20)
    private String inspectMoistureContent;

    /** 霉变与坏死率% */
    @Excel(name = "霉变与坏死率%",sort = 21)
    private String inspectDamageRatio;

    /** 其他粮质情况 */
    @Excel(name = "其他粮质情况",sort = 22)
    private String inspectExtQualityStatus;

    /** 粮质分类 */
    @Excel(name = "粮质分类",sort = 23)
    private String inspectQualityType;

    /** 产地 */
    @Excel(name = "产地",sort = 24)
    private String inspectOrigin;

    /** 是否粘贴 */
    @Excel(name = "是否粘贴",sort = 25)
    private String inspectStick;

    /** 是否打发泡 */
    @Excel(name = "是否打发泡",sort = 26)
    private String inspectFoam;

    /** 是否投药 */
    @Excel(name = "是否投药",sort = 27)
    private String inspectMedic;

    /** 呕吐毒素 */
    @Excel(name = "呕吐毒素",sort = 28)
    private String inspectVomitoxin;

    /** 赤霉毒素 */
    @Excel(name = "赤霉毒素",sort = 29)
    private String inspectGibberellins;

    /** 质检负责人id */
    private Long inspectPrincipal;

    /** 质检备注 */
    @Excel(name = "质检备注",sort = 31)
    private String inspectRemark;

    /** 启运仓库id */
    private Long startStoreId;

    /** 启运仓陆运id */
    private Long startLandTransportId;

    /** 启运磅重日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "启运磅重日期", width = 30, dateFormat = "yyyy-MM-dd",sort = 34)
    private Date startPortPoundDate;

    /** 启运磅单编号 */
    @Excel(name = "启运磅单编号",sort = 35)
    private String startPortPoundNum;

    /** 启运磅重 */
    @Excel(name = "启运磅重",sort = 36)
    private String startPortPoundWeight;

    /** 启运港磅负责人id */
    private Long startPortPoundPrincipal;

    /** 启运港磅备注 */
    @Excel(name = "启运港磅备注",sort = 38)
    private String startPortPoundRemark;

    /** 启运港口id */
    private Long startPortId;

    /** 启运港港杂费 */
    @Excel(name = "启运港港杂费",sort = 40)
    private String startPortChargeFee;

    /** 启运港港杂费类型 */
    @Excel(name = "启运港港杂费类型",sort = 41)
    private String startPortChargeFeeType;

    /** 启运港港杂费归属 */
    @Excel(name = "启运港港杂费归属",sort = 42)
    private String startPortChargeFeeBelongs;

    /** 启运港打单费 */
    @Excel(name = "启运港打单费",sort = 43)
    private String startPortBillFee;

    /** 启运港打单费类型 */
    @Excel(name = "启运港打单费类型",sort = 44)
    private String startPortBillFeeType;

    /** 启运港打单费归属 */
    @Excel(name = "启运港打单费归属",sort = 45)
    private String startPortBillFeeBelongs;

    /** 启运港办单费 */
    @Excel(name = "启运港办单费",sort = 46)
    private String startPortOrderFee;

    /** 启运港办单费类型 */
    @Excel(name = "启运港办单费类型",sort = 47)
    private String startPortOrderFeeType;

    /** 启运港办单费归属 */
    @Excel(name = "启运港办单费归属",sort = 48)
    private String startPortOrderFeeBelongs;

    /** 启运港开票费 */
    @Excel(name = "启运港开票费",sort = 49)
    private String startPortInvoiceFee;

    /** 启运港开票费类型 */
    @Excel(name = "启运港开票费类型",sort = 50)
    private String startPortInvoiceFeeType;

    /** 启运港开票费归属 */
    @Excel(name = "启运港开票费归属",sort = 51)
    private String startPortInvoiceFeeBelongs;

    /** 启运港过磅费 */
    @Excel(name = "启运港过磅费",sort = 52)
    private String startPortPoundFee;

    /** 启运港过磅费类型 */
    @Excel(name = "启运港过磅费类型",sort = 53)
    private String startPortPoundFeeType;

    /** 启运港过磅费归属 */
    @Excel(name = "启运港过磅费归属",sort = 54)
    private String startPortPoundFeeBelongs;

    /** 启运港滞箱费 */
    @Excel(name = "启运港滞箱费",sort = 55)
    private String startPortDelayFee;

    /** 启运港滞箱费类型 */
    @Excel(name = "启运港滞箱费类型",sort = 56)
    private String startPortDelayFeeType;

    /** 启运港滞箱费归属 */
    @Excel(name = "启运港滞箱费归属",sort = 57)
    private String startPortDelayFeeBelongs;

    /** 启运港洗箱费 */
    @Excel(name = "启运港洗箱费",sort = 58)
    private String startPortWashFee;

    /** 启运港洗箱费类型 */
    @Excel(name = "启运港洗箱费类型",sort = 59)
    private String startPortWashFeeType;

    /** 启运港洗箱费归属 */
    @Excel(name = "启运港洗箱费归属",sort = 60)
    private String startPortWashFeeBelongs;

    /** 启运港修箱费 */
    @Excel(name = "启运港修箱费",sort = 61)
    private String startPortFixFee;

    /** 启运港修箱费类型 */
    @Excel(name = "启运港修箱费类型",sort = 62)
    private String startPortFixFeeType;

    /** 启运港修箱费归属 */
    @Excel(name = "启运港修箱费归属",sort = 63)
    private String startPortFixFeeBelongs;

    /** 启运港其他费 */
    @Excel(name = "启运港其他费",sort = 64)
    private String startPortExtFee;

    /** 启运港其他费类型 */
    @Excel(name = "启运港其他费类型",sort = 65)
    private String startPortExtFeeType;

    /** 启运港其他费归属 */
    @Excel(name = "启运港其他费归属",sort = 66)
    private String startPortExtFeeBelongs;

    /** 目的港口id */
    private Long targetPortId;

    /** 目的港港杂费 */
    @Excel(name = "目的港港杂费",sort = 68)
    private String targetPortChargeFee;

    /** 目的港港杂费类型 */
    @Excel(name = "目的港港杂费类型",sort = 69)
    private String targetPortChargeFeeType;

    /** 目的港港杂费归属 */
    @Excel(name = "目的港港杂费归属",sort = 70)
    private String targetPortChargeFeeBelongs;

    /** 目的港打单费 */
    @Excel(name = "目的港打单费",sort = 71)
    private String targetPortBillFee;

    /** 目的港打单费类型 */
    @Excel(name = "目的港打单费类型",sort = 72)
    private String targetPortBillFeeType;

    /** 目的港打单费归属 */
    @Excel(name = "目的港打单费归属",sort = 73)
    private String targetPortBillFeeBelongs;

    /** 目的港办单费 */
    @Excel(name = "目的港办单费",sort = 74)
    private String targetPortOrderFee;

    /** 目的港办单费类型 */
    @Excel(name = "目的港办单费类型",sort = 75)
    private String targetPortOrderFeeType;

    /** 目的港办单费归属 */
    @Excel(name = "目的港办单费归属",sort = 76)
    private String targetPortOrderFeeBelongs;

    /** 目的港开票费 */
    @Excel(name = "目的港开票费",sort = 77)
    private String targetPortInvoiceFee;

    /** 目的港开票费类型 */
    @Excel(name = "目的港开票费类型",sort = 78)
    private String targetPortInvoiceFeeType;

    /** 目的港开票费归属 */
    @Excel(name = "目的港开票费归属",sort = 79)
    private String targetPortInvoiceFeeBelongs;

    /** 目的港过磅费 */
    @Excel(name = "目的港过磅费",sort = 80)
    private String targetPortPoundFee;

    /** 目的港过磅费类型 */
    @Excel(name = "目的港过磅费类型",sort = 81)
    private String targetPortPoundFeeType;

    /** 目的港过磅费归属 */
    @Excel(name = "目的港过磅费归属",sort = 82)
    private String targetPortPoundFeeBelongs;

    /** 目的港滞箱费 */
    @Excel(name = "目的港滞箱费",sort = 83)
    private String targetPortDelayFee;

    /** 目的港滞箱费类型 */
    @Excel(name = "目的港滞箱费类型",sort = 84)
    private String targetPortDelayFeeType;

    /** 目的港滞箱费归属 */
    @Excel(name = "目的港滞箱费归属",sort = 85)
    private String targetPortDelayFeeBelongs;

    /** 目的港洗箱费 */
    @Excel(name = "目的港洗箱费",sort = 86)
    private String targetPortWashFee;

    /** 目的港洗箱费类型 */
    @Excel(name = "目的港洗箱费类型",sort = 87)
    private String targetPortWashFeeType;

    /** 目的港洗箱费归属 */
    @Excel(name = "目的港洗箱费归属",sort = 88)
    private String targetPortWashFeeBelongs;

    /** 目的港修箱费 */
    @Excel(name = "目的港修箱费",sort = 89)
    private String targetPortFixFee;

    /** 目的港修箱费类型 */
    @Excel(name = "目的港修箱费类型",sort = 90)
    private String targetPortFixFeeType;

    /** 目的港修箱费归属 */
    @Excel(name = "目的港修箱费归属",sort = 91)
    private String targetPortFixFeeBelongs;

    /** 目的港还柜费 */
    @Excel(name = "目的港还柜费",sort = 92)
    private String targetPortReturnFee;

    /** 目的港还柜费类型 */
    @Excel(name = "目的港还柜费类型",sort = 93)
    private String targetPortReturnFeeType;

    /** 目的港还柜费归属 */
    @Excel(name = "目的港还柜费归属",sort = 94)
    private String targetPortReturnFeeBelongs;

    /** 目的港thc费 */
    @Excel(name = "目的港thc费",sort = 95)
    private String targetPortThcFee;

    /** 目的港thc费类型 */
    @Excel(name = "目的港thc费类型",sort = 96)
    private String targetPortThcFeeType;

    /** 目的港thc费归属 */
    @Excel(name = "目的港thc费归属",sort = 97)
    private String targetPortThcFeeBelongs;

    /** 目的港电子信息服务费 */
    @Excel(name = "目的港电子信息服务费",sort = 98)
    private String targetPortInfoFee;

    /** 目的港电子信息服务费类型 */
    @Excel(name = "目的港电子信息服务费类型",sort = 99)
    private String targetPortInfoFeeType;

    /** 目的港电子信息服务费归属 */
    @Excel(name = "目的港电子信息服务费归属",sort = 100)
    private String targetPortInfoFeeBelongs;

    /** 目的港其他费 */
    @Excel(name = "目的港其他费",sort = 101)
    private String targetPortExtFee;

    /** 目的港其他费类型 */
    @Excel(name = "目的港其他费类型",sort = 102)
    private String targetPortExtFeeType;

    /** 目的港其他费归属 */
    @Excel(name = "目的港其他费归属",sort = 103)
    private String targetPortExtFeeBelongs;

    /** 目的磅重日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "目的磅重日期", width = 30, dateFormat = "yyyy-MM-dd",sort = 104)
    private Date targetPortPoundDate;

    /** 目的磅单编号 */
    @Excel(name = "目的磅单编号",sort = 105)
    private String targetPortPoundNum;

    /** 目的磅重 */
    @Excel(name = "目的磅重",sort = 106)
    private String targetPortPoundWeight;

    /** 目的港磅负责人id */
    private Long targetPortPoundPrincipal;

    /** 目的港磅备注 */
    @Excel(name = "目的港磅备注",sort = 108)
    private String targetPortPoundRemark;

    /** 卸船日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "卸船日期", width = 30, dateFormat = "yyyy-MM-dd",sort = 109)
    private Date unloadDate;

    /** 免堆期(天) */
    @Excel(name = "免堆期(天)",sort = 110)
    private String unloadFreeDays;

    /** 卸船负责人id */
    private Long unloadPrincipal;

    /** 目的仓库id */
    private Long targetStoreId;

    /** 目的仓陆运id */
    private Long targetLandTransportId;

    /** 入库单id */
    private Long storageId;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setParentId(Long parentId){
        this.parentId = parentId;
    }

    public Long getParentId(){
        return parentId;
    }
    public void setNum(String num){
        this.num = num;
    }

    public String getNum(){
        return num;
    }
    public void setWeather(String weather){
        this.weather = weather;
    }

    public String getWeather(){
        return weather;
    }
    public void setStatus(String status){
        this.status = status;
    }

    public String getStatus(){
        return status;
    }
    public void setSeaTransportId(Long seaTransportId){
        this.seaTransportId = seaTransportId;
    }

    public Long getSeaTransportId(){
        return seaTransportId;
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
    public void setProductInvoicePrice(String productInvoicePrice){
        this.productInvoicePrice = productInvoicePrice;
    }

    public String getProductInvoicePrice(){
        return productInvoicePrice;
    }
    public void setOutboundId(Long outboundId){
        this.outboundId = outboundId;
    }

    public Long getOutboundId(){
        return outboundId;
    }
    public void setPackageDate(Date packageDate){
        this.packageDate = packageDate;
    }

    public Date getPackageDate(){
        return packageDate;
    }
    public void setPackageAddress(String packageAddress){
        this.packageAddress = packageAddress;
    }

    public String getPackageAddress(){
        return packageAddress;
    }
    public void setPackagePrincipal(Long packagePrincipal){
        this.packagePrincipal = packagePrincipal;
    }

    public Long getPackagePrincipal(){
        return packagePrincipal;
    }
    public void setPackageRemark(String packageRemark){
        this.packageRemark = packageRemark;
    }

    public String getPackageRemark(){
        return packageRemark;
    }
    public void setInspectDate(Date inspectDate){
        this.inspectDate = inspectDate;
    }

    public Date getInspectDate(){
        return inspectDate;
    }
    public void setInspectSealNum(String inspectSealNum){
        this.inspectSealNum = inspectSealNum;
    }

    public String getInspectSealNum(){
        return inspectSealNum;
    }
    public void setInspectPackageCapacity(String inspectPackageCapacity){
        this.inspectPackageCapacity = inspectPackageCapacity;
    }

    public String getInspectPackageCapacity(){
        return inspectPackageCapacity;
    }
    public void setInspectPackageWeight(String inspectPackageWeight){
        this.inspectPackageWeight = inspectPackageWeight;
    }

    public String getInspectPackageWeight(){
        return inspectPackageWeight;
    }
    public void setInspectInboundTrumpet(String inspectInboundTrumpet){
        this.inspectInboundTrumpet = inspectInboundTrumpet;
    }

    public String getInspectInboundTrumpet(){
        return inspectInboundTrumpet;
    }
    public void setInspectMoistureContent(String inspectMoistureContent){
        this.inspectMoistureContent = inspectMoistureContent;
    }

    public String getInspectMoistureContent(){
        return inspectMoistureContent;
    }
    public void setInspectDamageRatio(String inspectDamageRatio){
        this.inspectDamageRatio = inspectDamageRatio;
    }

    public String getInspectDamageRatio(){
        return inspectDamageRatio;
    }
    public void setInspectExtQualityStatus(String inspectExtQualityStatus){
        this.inspectExtQualityStatus = inspectExtQualityStatus;
    }

    public String getInspectExtQualityStatus(){
        return inspectExtQualityStatus;
    }
    public void setInspectQualityType(String inspectQualityType){
        this.inspectQualityType = inspectQualityType;
    }

    public String getInspectQualityType(){
        return inspectQualityType;
    }
    public void setInspectOrigin(String inspectOrigin){
        this.inspectOrigin = inspectOrigin;
    }

    public String getInspectOrigin(){
        return inspectOrigin;
    }
    public void setInspectStick(String inspectStick){
        this.inspectStick = inspectStick;
    }

    public String getInspectStick(){
        return inspectStick;
    }
    public void setInspectFoam(String inspectFoam){
        this.inspectFoam = inspectFoam;
    }

    public String getInspectFoam(){
        return inspectFoam;
    }
    public void setInspectMedic(String inspectMedic){
        this.inspectMedic = inspectMedic;
    }

    public String getInspectMedic(){
        return inspectMedic;
    }
    public void setInspectVomitoxin(String inspectVomitoxin){
        this.inspectVomitoxin = inspectVomitoxin;
    }

    public String getInspectVomitoxin(){
        return inspectVomitoxin;
    }
    public void setInspectGibberellins(String inspectGibberellins){
        this.inspectGibberellins = inspectGibberellins;
    }

    public String getInspectGibberellins(){
        return inspectGibberellins;
    }
    public void setInspectPrincipal(Long inspectPrincipal){
        this.inspectPrincipal = inspectPrincipal;
    }

    public Long getInspectPrincipal(){
        return inspectPrincipal;
    }
    public void setInspectRemark(String inspectRemark){
        this.inspectRemark = inspectRemark;
    }

    public String getInspectRemark(){
        return inspectRemark;
    }
    public void setStartStoreId(Long startStoreId){
        this.startStoreId = startStoreId;
    }

    public Long getStartStoreId(){
        return startStoreId;
    }
    public void setStartLandTransportId(Long startLandTransportId){
        this.startLandTransportId = startLandTransportId;
    }

    public Long getStartLandTransportId(){
        return startLandTransportId;
    }
    public void setStartPortPoundDate(Date startPortPoundDate){
        this.startPortPoundDate = startPortPoundDate;
    }

    public Date getStartPortPoundDate(){
        return startPortPoundDate;
    }
    public void setStartPortPoundNum(String startPortPoundNum){
        this.startPortPoundNum = startPortPoundNum;
    }

    public String getStartPortPoundNum(){
        return startPortPoundNum;
    }
    public void setStartPortPoundWeight(String startPortPoundWeight){
        this.startPortPoundWeight = startPortPoundWeight;
    }

    public String getStartPortPoundWeight(){
        return startPortPoundWeight;
    }
    public void setStartPortPoundPrincipal(Long startPortPoundPrincipal){
        this.startPortPoundPrincipal = startPortPoundPrincipal;
    }

    public Long getStartPortPoundPrincipal(){
        return startPortPoundPrincipal;
    }
    public void setStartPortPoundRemark(String startPortPoundRemark){
        this.startPortPoundRemark = startPortPoundRemark;
    }

    public String getStartPortPoundRemark(){
        return startPortPoundRemark;
    }
    public void setStartPortId(Long startPortId){
        this.startPortId = startPortId;
    }

    public Long getStartPortId(){
        return startPortId;
    }
    public void setStartPortChargeFee(String startPortChargeFee){
        this.startPortChargeFee = startPortChargeFee;
    }

    public String getStartPortChargeFee(){
        return startPortChargeFee;
    }
    public void setStartPortChargeFeeType(String startPortChargeFeeType){
        this.startPortChargeFeeType = startPortChargeFeeType;
    }

    public String getStartPortChargeFeeType(){
        return startPortChargeFeeType;
    }
    public void setStartPortChargeFeeBelongs(String startPortChargeFeeBelongs){
        this.startPortChargeFeeBelongs = startPortChargeFeeBelongs;
    }

    public String getStartPortChargeFeeBelongs(){
        return startPortChargeFeeBelongs;
    }
    public void setStartPortBillFee(String startPortBillFee){
        this.startPortBillFee = startPortBillFee;
    }

    public String getStartPortBillFee(){
        return startPortBillFee;
    }
    public void setStartPortBillFeeType(String startPortBillFeeType){
        this.startPortBillFeeType = startPortBillFeeType;
    }

    public String getStartPortBillFeeType(){
        return startPortBillFeeType;
    }
    public void setStartPortBillFeeBelongs(String startPortBillFeeBelongs){
        this.startPortBillFeeBelongs = startPortBillFeeBelongs;
    }

    public String getStartPortBillFeeBelongs(){
        return startPortBillFeeBelongs;
    }
    public void setStartPortOrderFee(String startPortOrderFee){
        this.startPortOrderFee = startPortOrderFee;
    }

    public String getStartPortOrderFee(){
        return startPortOrderFee;
    }
    public void setStartPortOrderFeeType(String startPortOrderFeeType){
        this.startPortOrderFeeType = startPortOrderFeeType;
    }

    public String getStartPortOrderFeeType(){
        return startPortOrderFeeType;
    }
    public void setStartPortOrderFeeBelongs(String startPortOrderFeeBelongs){
        this.startPortOrderFeeBelongs = startPortOrderFeeBelongs;
    }

    public String getStartPortOrderFeeBelongs(){
        return startPortOrderFeeBelongs;
    }
    public void setStartPortInvoiceFee(String startPortInvoiceFee){
        this.startPortInvoiceFee = startPortInvoiceFee;
    }

    public String getStartPortInvoiceFee(){
        return startPortInvoiceFee;
    }
    public void setStartPortInvoiceFeeType(String startPortInvoiceFeeType){
        this.startPortInvoiceFeeType = startPortInvoiceFeeType;
    }

    public String getStartPortInvoiceFeeType(){
        return startPortInvoiceFeeType;
    }
    public void setStartPortInvoiceFeeBelongs(String startPortInvoiceFeeBelongs){
        this.startPortInvoiceFeeBelongs = startPortInvoiceFeeBelongs;
    }

    public String getStartPortInvoiceFeeBelongs(){
        return startPortInvoiceFeeBelongs;
    }
    public void setStartPortPoundFee(String startPortPoundFee){
        this.startPortPoundFee = startPortPoundFee;
    }

    public String getStartPortPoundFee(){
        return startPortPoundFee;
    }
    public void setStartPortPoundFeeType(String startPortPoundFeeType){
        this.startPortPoundFeeType = startPortPoundFeeType;
    }

    public String getStartPortPoundFeeType(){
        return startPortPoundFeeType;
    }
    public void setStartPortPoundFeeBelongs(String startPortPoundFeeBelongs){
        this.startPortPoundFeeBelongs = startPortPoundFeeBelongs;
    }

    public String getStartPortPoundFeeBelongs(){
        return startPortPoundFeeBelongs;
    }
    public void setStartPortDelayFee(String startPortDelayFee){
        this.startPortDelayFee = startPortDelayFee;
    }

    public String getStartPortDelayFee(){
        return startPortDelayFee;
    }
    public void setStartPortDelayFeeType(String startPortDelayFeeType){
        this.startPortDelayFeeType = startPortDelayFeeType;
    }

    public String getStartPortDelayFeeType(){
        return startPortDelayFeeType;
    }
    public void setStartPortDelayFeeBelongs(String startPortDelayFeeBelongs){
        this.startPortDelayFeeBelongs = startPortDelayFeeBelongs;
    }

    public String getStartPortDelayFeeBelongs(){
        return startPortDelayFeeBelongs;
    }
    public void setStartPortWashFee(String startPortWashFee){
        this.startPortWashFee = startPortWashFee;
    }

    public String getStartPortWashFee(){
        return startPortWashFee;
    }
    public void setStartPortWashFeeType(String startPortWashFeeType){
        this.startPortWashFeeType = startPortWashFeeType;
    }

    public String getStartPortWashFeeType(){
        return startPortWashFeeType;
    }
    public void setStartPortWashFeeBelongs(String startPortWashFeeBelongs){
        this.startPortWashFeeBelongs = startPortWashFeeBelongs;
    }

    public String getStartPortWashFeeBelongs(){
        return startPortWashFeeBelongs;
    }
    public void setStartPortFixFee(String startPortFixFee){
        this.startPortFixFee = startPortFixFee;
    }

    public String getStartPortFixFee(){
        return startPortFixFee;
    }
    public void setStartPortFixFeeType(String startPortFixFeeType){
        this.startPortFixFeeType = startPortFixFeeType;
    }

    public String getStartPortFixFeeType(){
        return startPortFixFeeType;
    }
    public void setStartPortFixFeeBelongs(String startPortFixFeeBelongs){
        this.startPortFixFeeBelongs = startPortFixFeeBelongs;
    }

    public String getStartPortFixFeeBelongs(){
        return startPortFixFeeBelongs;
    }
    public void setStartPortExtFee(String startPortExtFee){
        this.startPortExtFee = startPortExtFee;
    }

    public String getStartPortExtFee(){
        return startPortExtFee;
    }
    public void setStartPortExtFeeType(String startPortExtFeeType){
        this.startPortExtFeeType = startPortExtFeeType;
    }

    public String getStartPortExtFeeType(){
        return startPortExtFeeType;
    }
    public void setStartPortExtFeeBelongs(String startPortExtFeeBelongs){
        this.startPortExtFeeBelongs = startPortExtFeeBelongs;
    }

    public String getStartPortExtFeeBelongs(){
        return startPortExtFeeBelongs;
    }
    public void setTargetPortId(Long targetPortId){
        this.targetPortId = targetPortId;
    }

    public Long getTargetPortId(){
        return targetPortId;
    }
    public void setTargetPortChargeFee(String targetPortChargeFee){
        this.targetPortChargeFee = targetPortChargeFee;
    }

    public String getTargetPortChargeFee(){
        return targetPortChargeFee;
    }
    public void setTargetPortChargeFeeType(String targetPortChargeFeeType){
        this.targetPortChargeFeeType = targetPortChargeFeeType;
    }

    public String getTargetPortChargeFeeType(){
        return targetPortChargeFeeType;
    }
    public void setTargetPortChargeFeeBelongs(String targetPortChargeFeeBelongs){
        this.targetPortChargeFeeBelongs = targetPortChargeFeeBelongs;
    }

    public String getTargetPortChargeFeeBelongs(){
        return targetPortChargeFeeBelongs;
    }
    public void setTargetPortBillFee(String targetPortBillFee){
        this.targetPortBillFee = targetPortBillFee;
    }

    public String getTargetPortBillFee(){
        return targetPortBillFee;
    }
    public void setTargetPortBillFeeType(String targetPortBillFeeType){
        this.targetPortBillFeeType = targetPortBillFeeType;
    }

    public String getTargetPortBillFeeType(){
        return targetPortBillFeeType;
    }
    public void setTargetPortBillFeeBelongs(String targetPortBillFeeBelongs){
        this.targetPortBillFeeBelongs = targetPortBillFeeBelongs;
    }

    public String getTargetPortBillFeeBelongs(){
        return targetPortBillFeeBelongs;
    }
    public void setTargetPortOrderFee(String targetPortOrderFee){
        this.targetPortOrderFee = targetPortOrderFee;
    }

    public String getTargetPortOrderFee(){
        return targetPortOrderFee;
    }
    public void setTargetPortOrderFeeType(String targetPortOrderFeeType){
        this.targetPortOrderFeeType = targetPortOrderFeeType;
    }

    public String getTargetPortOrderFeeType(){
        return targetPortOrderFeeType;
    }
    public void setTargetPortOrderFeeBelongs(String targetPortOrderFeeBelongs){
        this.targetPortOrderFeeBelongs = targetPortOrderFeeBelongs;
    }

    public String getTargetPortOrderFeeBelongs(){
        return targetPortOrderFeeBelongs;
    }
    public void setTargetPortInvoiceFee(String targetPortInvoiceFee){
        this.targetPortInvoiceFee = targetPortInvoiceFee;
    }

    public String getTargetPortInvoiceFee(){
        return targetPortInvoiceFee;
    }
    public void setTargetPortInvoiceFeeType(String targetPortInvoiceFeeType){
        this.targetPortInvoiceFeeType = targetPortInvoiceFeeType;
    }

    public String getTargetPortInvoiceFeeType(){
        return targetPortInvoiceFeeType;
    }
    public void setTargetPortInvoiceFeeBelongs(String targetPortInvoiceFeeBelongs){
        this.targetPortInvoiceFeeBelongs = targetPortInvoiceFeeBelongs;
    }

    public String getTargetPortInvoiceFeeBelongs(){
        return targetPortInvoiceFeeBelongs;
    }
    public void setTargetPortPoundFee(String targetPortPoundFee){
        this.targetPortPoundFee = targetPortPoundFee;
    }

    public String getTargetPortPoundFee(){
        return targetPortPoundFee;
    }
    public void setTargetPortPoundFeeType(String targetPortPoundFeeType){
        this.targetPortPoundFeeType = targetPortPoundFeeType;
    }

    public String getTargetPortPoundFeeType(){
        return targetPortPoundFeeType;
    }
    public void setTargetPortPoundFeeBelongs(String targetPortPoundFeeBelongs){
        this.targetPortPoundFeeBelongs = targetPortPoundFeeBelongs;
    }

    public String getTargetPortPoundFeeBelongs(){
        return targetPortPoundFeeBelongs;
    }
    public void setTargetPortDelayFee(String targetPortDelayFee){
        this.targetPortDelayFee = targetPortDelayFee;
    }

    public String getTargetPortDelayFee(){
        return targetPortDelayFee;
    }
    public void setTargetPortDelayFeeType(String targetPortDelayFeeType){
        this.targetPortDelayFeeType = targetPortDelayFeeType;
    }

    public String getTargetPortDelayFeeType(){
        return targetPortDelayFeeType;
    }
    public void setTargetPortDelayFeeBelongs(String targetPortDelayFeeBelongs){
        this.targetPortDelayFeeBelongs = targetPortDelayFeeBelongs;
    }

    public String getTargetPortDelayFeeBelongs(){
        return targetPortDelayFeeBelongs;
    }
    public void setTargetPortWashFee(String targetPortWashFee){
        this.targetPortWashFee = targetPortWashFee;
    }

    public String getTargetPortWashFee(){
        return targetPortWashFee;
    }
    public void setTargetPortWashFeeType(String targetPortWashFeeType){
        this.targetPortWashFeeType = targetPortWashFeeType;
    }

    public String getTargetPortWashFeeType(){
        return targetPortWashFeeType;
    }
    public void setTargetPortWashFeeBelongs(String targetPortWashFeeBelongs){
        this.targetPortWashFeeBelongs = targetPortWashFeeBelongs;
    }

    public String getTargetPortWashFeeBelongs(){
        return targetPortWashFeeBelongs;
    }
    public void setTargetPortFixFee(String targetPortFixFee){
        this.targetPortFixFee = targetPortFixFee;
    }

    public String getTargetPortFixFee(){
        return targetPortFixFee;
    }
    public void setTargetPortFixFeeType(String targetPortFixFeeType){
        this.targetPortFixFeeType = targetPortFixFeeType;
    }

    public String getTargetPortFixFeeType(){
        return targetPortFixFeeType;
    }
    public void setTargetPortFixFeeBelongs(String targetPortFixFeeBelongs){
        this.targetPortFixFeeBelongs = targetPortFixFeeBelongs;
    }

    public String getTargetPortFixFeeBelongs(){
        return targetPortFixFeeBelongs;
    }
    public void setTargetPortReturnFee(String targetPortReturnFee){
        this.targetPortReturnFee = targetPortReturnFee;
    }

    public String getTargetPortReturnFee(){
        return targetPortReturnFee;
    }
    public void setTargetPortReturnFeeType(String targetPortReturnFeeType){
        this.targetPortReturnFeeType = targetPortReturnFeeType;
    }

    public String getTargetPortReturnFeeType(){
        return targetPortReturnFeeType;
    }
    public void setTargetPortReturnFeeBelongs(String targetPortReturnFeeBelongs){
        this.targetPortReturnFeeBelongs = targetPortReturnFeeBelongs;
    }

    public String getTargetPortReturnFeeBelongs(){
        return targetPortReturnFeeBelongs;
    }
    public void setTargetPortThcFee(String targetPortThcFee){
        this.targetPortThcFee = targetPortThcFee;
    }

    public String getTargetPortThcFee(){
        return targetPortThcFee;
    }
    public void setTargetPortThcFeeType(String targetPortThcFeeType){
        this.targetPortThcFeeType = targetPortThcFeeType;
    }

    public String getTargetPortThcFeeType(){
        return targetPortThcFeeType;
    }
    public void setTargetPortThcFeeBelongs(String targetPortThcFeeBelongs){
        this.targetPortThcFeeBelongs = targetPortThcFeeBelongs;
    }

    public String getTargetPortThcFeeBelongs(){
        return targetPortThcFeeBelongs;
    }
    public void setTargetPortInfoFee(String targetPortInfoFee){
        this.targetPortInfoFee = targetPortInfoFee;
    }

    public String getTargetPortInfoFee(){
        return targetPortInfoFee;
    }
    public void setTargetPortInfoFeeType(String targetPortInfoFeeType){
        this.targetPortInfoFeeType = targetPortInfoFeeType;
    }

    public String getTargetPortInfoFeeType(){
        return targetPortInfoFeeType;
    }
    public void setTargetPortInfoFeeBelongs(String targetPortInfoFeeBelongs){
        this.targetPortInfoFeeBelongs = targetPortInfoFeeBelongs;
    }

    public String getTargetPortInfoFeeBelongs(){
        return targetPortInfoFeeBelongs;
    }
    public void setTargetPortExtFee(String targetPortExtFee){
        this.targetPortExtFee = targetPortExtFee;
    }

    public String getTargetPortExtFee(){
        return targetPortExtFee;
    }
    public void setTargetPortExtFeeType(String targetPortExtFeeType){
        this.targetPortExtFeeType = targetPortExtFeeType;
    }

    public String getTargetPortExtFeeType(){
        return targetPortExtFeeType;
    }
    public void setTargetPortExtFeeBelongs(String targetPortExtFeeBelongs){
        this.targetPortExtFeeBelongs = targetPortExtFeeBelongs;
    }

    public String getTargetPortExtFeeBelongs(){
        return targetPortExtFeeBelongs;
    }
    public void setTargetPortPoundDate(Date targetPortPoundDate){
        this.targetPortPoundDate = targetPortPoundDate;
    }

    public Date getTargetPortPoundDate(){
        return targetPortPoundDate;
    }
    public void setTargetPortPoundNum(String targetPortPoundNum){
        this.targetPortPoundNum = targetPortPoundNum;
    }

    public String getTargetPortPoundNum(){
        return targetPortPoundNum;
    }
    public void setTargetPortPoundWeight(String targetPortPoundWeight){
        this.targetPortPoundWeight = targetPortPoundWeight;
    }

    public String getTargetPortPoundWeight(){
        return targetPortPoundWeight;
    }
    public void setTargetPortPoundPrincipal(Long targetPortPoundPrincipal){
        this.targetPortPoundPrincipal = targetPortPoundPrincipal;
    }

    public Long getTargetPortPoundPrincipal(){
        return targetPortPoundPrincipal;
    }
    public void setTargetPortPoundRemark(String targetPortPoundRemark){
        this.targetPortPoundRemark = targetPortPoundRemark;
    }

    public String getTargetPortPoundRemark(){
        return targetPortPoundRemark;
    }
    public void setUnloadDate(Date unloadDate){
        this.unloadDate = unloadDate;
    }

    public Date getUnloadDate(){
        return unloadDate;
    }
    public void setUnloadFreeDays(String unloadFreeDays){
        this.unloadFreeDays = unloadFreeDays;
    }

    public String getUnloadFreeDays(){
        return unloadFreeDays;
    }
    public void setUnloadPrincipal(Long unloadPrincipal){
        this.unloadPrincipal = unloadPrincipal;
    }

    public Long getUnloadPrincipal(){
        return unloadPrincipal;
    }
    public void setTargetStoreId(Long targetStoreId){
        this.targetStoreId = targetStoreId;
    }

    public Long getTargetStoreId(){
        return targetStoreId;
    }
    public void setTargetLandTransportId(Long targetLandTransportId){
        this.targetLandTransportId = targetLandTransportId;
    }

    public Long getTargetLandTransportId(){
        return targetLandTransportId;
    }
    public void setStorageId(Long storageId){
        this.storageId = storageId;
    }

    public Long getStorageId(){
        return storageId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("parentId", getParentId())
            .append("num", getNum())
            .append("weather", getWeather())
            .append("status", getStatus())
            .append("seaTransportId", getSeaTransportId())
            .append("productId", getProductId())
            .append("productCount", getProductCount())
            .append("productInvoicePrice", getProductInvoicePrice())
            .append("outboundId", getOutboundId())
            .append("packageDate", getPackageDate())
            .append("packageAddress", getPackageAddress())
            .append("packagePrincipal", getPackagePrincipal())
            .append("packageRemark", getPackageRemark())
            .append("inspectDate", getInspectDate())
            .append("inspectSealNum", getInspectSealNum())
            .append("inspectPackageCapacity", getInspectPackageCapacity())
            .append("inspectPackageWeight", getInspectPackageWeight())
            .append("inspectInboundTrumpet", getInspectInboundTrumpet())
            .append("inspectMoistureContent", getInspectMoistureContent())
            .append("inspectDamageRatio", getInspectDamageRatio())
            .append("inspectExtQualityStatus", getInspectExtQualityStatus())
            .append("inspectQualityType", getInspectQualityType())
            .append("inspectOrigin", getInspectOrigin())
            .append("inspectStick", getInspectStick())
            .append("inspectFoam", getInspectFoam())
            .append("inspectMedic", getInspectMedic())
            .append("inspectVomitoxin", getInspectVomitoxin())
            .append("inspectGibberellins", getInspectGibberellins())
            .append("inspectPrincipal", getInspectPrincipal())
            .append("inspectRemark", getInspectRemark())
            .append("startStoreId", getStartStoreId())
            .append("startLandTransportId", getStartLandTransportId())
            .append("startPortPoundDate", getStartPortPoundDate())
            .append("startPortPoundNum", getStartPortPoundNum())
            .append("startPortPoundWeight", getStartPortPoundWeight())
            .append("startPortPoundPrincipal", getStartPortPoundPrincipal())
            .append("startPortPoundRemark", getStartPortPoundRemark())
            .append("startPortId", getStartPortId())
            .append("startPortChargeFee", getStartPortChargeFee())
            .append("startPortChargeFeeType", getStartPortChargeFeeType())
            .append("startPortChargeFeeBelongs", getStartPortChargeFeeBelongs())
            .append("startPortBillFee", getStartPortBillFee())
            .append("startPortBillFeeType", getStartPortBillFeeType())
            .append("startPortBillFeeBelongs", getStartPortBillFeeBelongs())
            .append("startPortOrderFee", getStartPortOrderFee())
            .append("startPortOrderFeeType", getStartPortOrderFeeType())
            .append("startPortOrderFeeBelongs", getStartPortOrderFeeBelongs())
            .append("startPortInvoiceFee", getStartPortInvoiceFee())
            .append("startPortInvoiceFeeType", getStartPortInvoiceFeeType())
            .append("startPortInvoiceFeeBelongs", getStartPortInvoiceFeeBelongs())
            .append("startPortPoundFee", getStartPortPoundFee())
            .append("startPortPoundFeeType", getStartPortPoundFeeType())
            .append("startPortPoundFeeBelongs", getStartPortPoundFeeBelongs())
            .append("startPortDelayFee", getStartPortDelayFee())
            .append("startPortDelayFeeType", getStartPortDelayFeeType())
            .append("startPortDelayFeeBelongs", getStartPortDelayFeeBelongs())
            .append("startPortWashFee", getStartPortWashFee())
            .append("startPortWashFeeType", getStartPortWashFeeType())
            .append("startPortWashFeeBelongs", getStartPortWashFeeBelongs())
            .append("startPortFixFee", getStartPortFixFee())
            .append("startPortFixFeeType", getStartPortFixFeeType())
            .append("startPortFixFeeBelongs", getStartPortFixFeeBelongs())
            .append("startPortExtFee", getStartPortExtFee())
            .append("startPortExtFeeType", getStartPortExtFeeType())
            .append("startPortExtFeeBelongs", getStartPortExtFeeBelongs())
            .append("targetPortId", getTargetPortId())
            .append("targetPortChargeFee", getTargetPortChargeFee())
            .append("targetPortChargeFeeType", getTargetPortChargeFeeType())
            .append("targetPortChargeFeeBelongs", getTargetPortChargeFeeBelongs())
            .append("targetPortBillFee", getTargetPortBillFee())
            .append("targetPortBillFeeType", getTargetPortBillFeeType())
            .append("targetPortBillFeeBelongs", getTargetPortBillFeeBelongs())
            .append("targetPortOrderFee", getTargetPortOrderFee())
            .append("targetPortOrderFeeType", getTargetPortOrderFeeType())
            .append("targetPortOrderFeeBelongs", getTargetPortOrderFeeBelongs())
            .append("targetPortInvoiceFee", getTargetPortInvoiceFee())
            .append("targetPortInvoiceFeeType", getTargetPortInvoiceFeeType())
            .append("targetPortInvoiceFeeBelongs", getTargetPortInvoiceFeeBelongs())
            .append("targetPortPoundFee", getTargetPortPoundFee())
            .append("targetPortPoundFeeType", getTargetPortPoundFeeType())
            .append("targetPortPoundFeeBelongs", getTargetPortPoundFeeBelongs())
            .append("targetPortDelayFee", getTargetPortDelayFee())
            .append("targetPortDelayFeeType", getTargetPortDelayFeeType())
            .append("targetPortDelayFeeBelongs", getTargetPortDelayFeeBelongs())
            .append("targetPortWashFee", getTargetPortWashFee())
            .append("targetPortWashFeeType", getTargetPortWashFeeType())
            .append("targetPortWashFeeBelongs", getTargetPortWashFeeBelongs())
            .append("targetPortFixFee", getTargetPortFixFee())
            .append("targetPortFixFeeType", getTargetPortFixFeeType())
            .append("targetPortFixFeeBelongs", getTargetPortFixFeeBelongs())
            .append("targetPortReturnFee", getTargetPortReturnFee())
            .append("targetPortReturnFeeType", getTargetPortReturnFeeType())
            .append("targetPortReturnFeeBelongs", getTargetPortReturnFeeBelongs())
            .append("targetPortThcFee", getTargetPortThcFee())
            .append("targetPortThcFeeType", getTargetPortThcFeeType())
            .append("targetPortThcFeeBelongs", getTargetPortThcFeeBelongs())
            .append("targetPortInfoFee", getTargetPortInfoFee())
            .append("targetPortInfoFeeType", getTargetPortInfoFeeType())
            .append("targetPortInfoFeeBelongs", getTargetPortInfoFeeBelongs())
            .append("targetPortExtFee", getTargetPortExtFee())
            .append("targetPortExtFeeType", getTargetPortExtFeeType())
            .append("targetPortExtFeeBelongs", getTargetPortExtFeeBelongs())
            .append("targetPortPoundDate", getTargetPortPoundDate())
            .append("targetPortPoundNum", getTargetPortPoundNum())
            .append("targetPortPoundWeight", getTargetPortPoundWeight())
            .append("targetPortPoundPrincipal", getTargetPortPoundPrincipal())
            .append("targetPortPoundRemark", getTargetPortPoundRemark())
            .append("unloadDate", getUnloadDate())
            .append("unloadFreeDays", getUnloadFreeDays())
            .append("unloadPrincipal", getUnloadPrincipal())
            .append("targetStoreId", getTargetStoreId())
            .append("targetLandTransportId", getTargetLandTransportId())
            .append("storageId", getStorageId())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }

    public String getDropCount() {
        return dropCount;
    }

    public void setDropCount(String dropCount) {
        this.dropCount = dropCount;
    }
}
