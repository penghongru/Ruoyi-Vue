package com.ruoyi.transport.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.basic.service.impl.AppendixSource;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 陆运对象 jiayuhua_land_transport
 * 
 * @author hongru
 * @date 2023-12-21
 */
public class LandTransport extends BaseEntity implements AppendixSource {
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 运单号 */
    @Excel(name = "运单号")
    private String num;

    /** 采购单id */
    @Excel(name = "采购单id")
    private Long purchaseOrderId;

    /** 销售订单id */
    @Excel(name = "销售订单id")
    private Long salesOrderId;

    /** 订车日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "订车日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date orderDate;

    /** 车队id */
    @Excel(name = "车队id")
    private Long fleetId;

    /** 集装箱id */
    @Excel(name = "集装箱id")
    private Long containerId;

    /** 负责人id */
    @Excel(name = "负责人id")
    private Long principal;

    /** 启运点类型 */
    @Excel(name = "启运点类型")
    private String startType;

    /** 启运港口id */
    @Excel(name = "启运港口id")
    private Long startPortId;

    /** 启运仓库id */
    @Excel(name = "启运仓库id")
    private Long startStoreId;

    /** 目的地类型 */
    @Excel(name = "目的地类型")
    private String targetType;

    /** 目的港口id */
    @Excel(name = "目的港口id")
    private Long targetPortId;

    /** 目的仓库id */
    @Excel(name = "目的仓库id")
    private Long targetStoreId;

    /** 所在区域 */
    @Excel(name = "所在区域")
    private String area;

    /** 运输状态 */
    @Excel(name = "运输状态")
    private String status;

    /** 运费 */
    @Excel(name = "运费")
    private String freightFee;

    /** 运费类型 */
    @Excel(name = "运费类型")
    private String freightFeeType;

    /** 火车皮费 */
    @Excel(name = "火车皮费")
    private String trainLeather;

    /** 装货费用 */
    @Excel(name = "装货费用")
    private String packageFee;

    /** 卸货费用 */
    @Excel(name = "卸货费用")
    private String unloadFee;

    /** 其他费用 */
    @Excel(name = "其他费用")
    private String extFee;

    /** 启运港港杂费 */
    @Excel(name = "启运港港杂费")
    private String startPortChargeFee;

    /** 启运港港杂费类型 */
    @Excel(name = "启运港港杂费类型")
    private String startPortChargeFeeType;

    /** 启运港港杂费归属 */
    @Excel(name = "启运港港杂费归属")
    private String startPortChargeFeeBelongs;

    /** 启运港打单费 */
    @Excel(name = "启运港打单费")
    private String startPortBillFee;

    /** 启运港打单费类型 */
    @Excel(name = "启运港打单费类型")
    private String startPortBillFeeType;

    /** 启运港打单费归属 */
    @Excel(name = "启运港打单费归属")
    private String startPortBillFeeBelongs;

    /** 启运港办单费 */
    @Excel(name = "启运港办单费")
    private String startPortOrderFee;

    /** 启运港办单费类型 */
    @Excel(name = "启运港办单费类型")
    private String startPortOrderFeeType;

    /** 启运港办单费归属 */
    @Excel(name = "启运港办单费归属")
    private String startPortOrderFeeBelongs;

    /** 启运港开票费 */
    @Excel(name = "启运港开票费")
    private String startPortInvoiceFee;

    /** 启运港开票费类型 */
    @Excel(name = "启运港开票费类型")
    private String startPortInvoiceFeeType;

    /** 启运港开票费归属 */
    @Excel(name = "启运港开票费归属")
    private String startPortInvoiceFeeBelongs;

    /** 启运港过磅费 */
    @Excel(name = "启运港过磅费")
    private String startPortPoundFee;

    /** 启运港过磅费类型 */
    @Excel(name = "启运港过磅费类型")
    private String startPortPoundFeeType;

    /** 启运港过磅费归属 */
    @Excel(name = "启运港过磅费归属")
    private String startPortPoundFeeBelongs;

    /** 启运港滞箱费 */
    @Excel(name = "启运港滞箱费")
    private String startPortDelayFee;

    /** 启运港滞箱费类型 */
    @Excel(name = "启运港滞箱费类型")
    private String startPortDelayFeeType;

    /** 启运港滞箱费归属 */
    @Excel(name = "启运港滞箱费归属")
    private String startPortDelayFeeBelongs;

    /** 启运港洗箱费 */
    @Excel(name = "启运港洗箱费")
    private String startPortWashFee;

    /** 启运港洗箱费类型 */
    @Excel(name = "启运港洗箱费类型")
    private String startPortWashFeeType;

    /** 启运港洗箱费归属 */
    @Excel(name = "启运港洗箱费归属")
    private String startPortWashFeeBelongs;

    /** 启运港修箱费 */
    @Excel(name = "启运港修箱费")
    private String startPortFixFee;

    /** 启运港修箱费类型 */
    @Excel(name = "启运港修箱费类型")
    private String startPortFixFeeType;

    /** 启运港修箱费归属 */
    @Excel(name = "启运港修箱费归属")
    private String startPortFixFeeBelongs;

    /** 启运港其他费 */
    @Excel(name = "启运港其他费")
    private String startPortExtFee;

    /** 启运港其他费类型 */
    @Excel(name = "启运港其他费类型")
    private String startPortExtFeeType;

    /** 启运港其他费归属 */
    @Excel(name = "启运港其他费归属")
    private String startPortExtFeeBelongs;

    /** 目的港港杂费 */
    @Excel(name = "目的港港杂费")
    private String targetPortChargeFee;

    /** 目的港港杂费类型 */
    @Excel(name = "目的港港杂费类型")
    private String targetPortChargeFeeType;

    /** 目的港港杂费归属 */
    @Excel(name = "目的港港杂费归属")
    private String targetPortChargeFeeBelongs;

    /** 目的港打单费 */
    @Excel(name = "目的港打单费")
    private String targetPortBillFee;

    /** 目的港打单费类型 */
    @Excel(name = "目的港打单费类型")
    private String targetPortBillFeeType;

    /** 目的港打单费归属 */
    @Excel(name = "目的港打单费归属")
    private String targetPortBillFeeBelongs;

    /** 目的港办单费 */
    @Excel(name = "目的港办单费")
    private String targetPortOrderFee;

    /** 目的港办单费类型 */
    @Excel(name = "目的港办单费类型")
    private String targetPortOrderFeeType;

    /** 目的港办单费归属 */
    @Excel(name = "目的港办单费归属")
    private String targetPortOrderFeeBelongs;

    /** 目的港开票费 */
    @Excel(name = "目的港开票费")
    private String targetPortInvoiceFee;

    /** 目的港开票费类型 */
    @Excel(name = "目的港开票费类型")
    private String targetPortInvoiceFeeType;

    /** 目的港开票费归属 */
    @Excel(name = "目的港开票费归属")
    private String targetPortInvoiceFeeBelongs;

    /** 目的港过磅费 */
    @Excel(name = "目的港过磅费")
    private String targetPortPoundFee;

    /** 目的港过磅费类型 */
    @Excel(name = "目的港过磅费类型")
    private String targetPortPoundFeeType;

    /** 目的港过磅费归属 */
    @Excel(name = "目的港过磅费归属")
    private String targetPortPoundFeeBelongs;

    /** 目的港滞箱费 */
    @Excel(name = "目的港滞箱费")
    private String targetPortDelayFee;

    /** 目的港滞箱费类型 */
    @Excel(name = "目的港滞箱费类型")
    private String targetPortDelayFeeType;

    /** 目的港滞箱费归属 */
    @Excel(name = "目的港滞箱费归属")
    private String targetPortDelayFeeBelongs;

    /** 目的港洗箱费 */
    @Excel(name = "目的港洗箱费")
    private String targetPortWashFee;

    /** 目的港洗箱费类型 */
    @Excel(name = "目的港洗箱费类型")
    private String targetPortWashFeeType;

    /** 目的港洗箱费归属 */
    @Excel(name = "目的港洗箱费归属")
    private String targetPortWashFeeBelongs;

    /** 目的港修箱费 */
    @Excel(name = "目的港修箱费")
    private String targetPortFixFee;

    /** 目的港修箱费类型 */
    @Excel(name = "目的港修箱费类型")
    private String targetPortFixFeeType;

    /** 目的港修箱费归属 */
    @Excel(name = "目的港修箱费归属")
    private String targetPortFixFeeBelongs;

    /** 目的港还柜费 */
    @Excel(name = "目的港还柜费")
    private String targetPortReturnFee;

    /** 目的港还柜费类型 */
    @Excel(name = "目的港还柜费类型")
    private String targetPortReturnFeeType;

    /** 目的港还柜费归属 */
    @Excel(name = "目的港还柜费归属")
    private String targetPortReturnFeeBelongs;

    /** 目的港thc费 */
    @Excel(name = "目的港thc费")
    private String targetPortThcFee;

    /** 目的港thc费类型 */
    @Excel(name = "目的港thc费类型")
    private String targetPortThcFeeType;

    /** 目的港thc费归属 */
    @Excel(name = "目的港thc费归属")
    private String targetPortThcFeeBelongs;

    /** 目的港电子信息服务费 */
    @Excel(name = "目的港电子信息服务费")
    private String targetPortInfoFee;

    /** 目的港电子信息服务费类型 */
    @Excel(name = "目的港电子信息服务费类型")
    private String targetPortInfoFeeType;

    /** 目的港电子信息服务费归属 */
    @Excel(name = "目的港电子信息服务费归属")
    private String targetPortInfoFeeBelongs;

    /** 目的港其他费 */
    @Excel(name = "目的港其他费")
    private String targetPortExtFee;

    /** 目的港其他费类型 */
    @Excel(name = "目的港其他费类型")
    private String targetPortExtFeeType;

    /** 目的港其他费归属 */
    @Excel(name = "目的港其他费归属")
    private String targetPortExtFeeBelongs;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setNum(String num){
        this.num = num;
    }

    public String getNum(){
        return num;
    }
    public void setPurchaseOrderId(Long purchaseOrderId){
        this.purchaseOrderId = purchaseOrderId;
    }

    public Long getPurchaseOrderId(){
        return purchaseOrderId;
    }
    public void setSalesOrderId(Long salesOrderId){
        this.salesOrderId = salesOrderId;
    }

    public Long getSalesOrderId(){
        return salesOrderId;
    }
    public void setOrderDate(Date orderDate){
        this.orderDate = orderDate;
    }

    public Date getOrderDate(){
        return orderDate;
    }
    public void setFleetId(Long fleetId){
        this.fleetId = fleetId;
    }

    public Long getFleetId(){
        return fleetId;
    }
    public void setContainerId(Long containerId){
        this.containerId = containerId;
    }

    public Long getContainerId(){
        return containerId;
    }
    public void setPrincipal(Long principal){
        this.principal = principal;
    }

    public Long getPrincipal(){
        return principal;
    }
    public void setStartType(String startType){
        this.startType = startType;
    }

    public String getStartType(){
        return startType;
    }
    public void setStartPortId(Long startPortId){
        this.startPortId = startPortId;
    }

    public Long getStartPortId(){
        return startPortId;
    }
    public void setStartStoreId(Long startStoreId){
        this.startStoreId = startStoreId;
    }

    public Long getStartStoreId(){
        return startStoreId;
    }
    public void setTargetType(String targetType){
        this.targetType = targetType;
    }

    public String getTargetType(){
        return targetType;
    }
    public void setTargetPortId(Long targetPortId){
        this.targetPortId = targetPortId;
    }

    public Long getTargetPortId(){
        return targetPortId;
    }
    public void setTargetStoreId(Long targetStoreId){
        this.targetStoreId = targetStoreId;
    }

    public Long getTargetStoreId(){
        return targetStoreId;
    }
    public void setArea(String area){
        this.area = area;
    }

    public String getArea(){
        return area;
    }
    public void setStatus(String status){
        this.status = status;
    }

    public String getStatus(){
        return status;
    }
    public void setFreightFee(String freightFee){
        this.freightFee = freightFee;
    }

    public String getFreightFee(){
        return freightFee;
    }
    public void setFreightFeeType(String freightFeeType){
        this.freightFeeType = freightFeeType;
    }

    public String getFreightFeeType(){
        return freightFeeType;
    }
    public void setTrainLeather(String trainLeather){
        this.trainLeather = trainLeather;
    }

    public String getTrainLeather(){
        return trainLeather;
    }
    public void setPackageFee(String packageFee){
        this.packageFee = packageFee;
    }

    public String getPackageFee(){
        return packageFee;
    }
    public void setUnloadFee(String unloadFee){
        this.unloadFee = unloadFee;
    }

    public String getUnloadFee(){
        return unloadFee;
    }
    public void setExtFee(String extFee){
        this.extFee = extFee;
    }

    public String getExtFee(){
        return extFee;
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

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("num", getNum())
            .append("purchaseOrderId", getPurchaseOrderId())
            .append("salesOrderId", getSalesOrderId())
            .append("orderDate", getOrderDate())
            .append("fleetId", getFleetId())
            .append("containerId", getContainerId())
            .append("principal", getPrincipal())
            .append("startType", getStartType())
            .append("startPortId", getStartPortId())
            .append("startStoreId", getStartStoreId())
            .append("targetType", getTargetType())
            .append("targetPortId", getTargetPortId())
            .append("targetStoreId", getTargetStoreId())
            .append("area", getArea())
            .append("status", getStatus())
            .append("freightFee", getFreightFee())
            .append("freightFeeType", getFreightFeeType())
            .append("trainLeather", getTrainLeather())
            .append("packageFee", getPackageFee())
            .append("unloadFee", getUnloadFee())
            .append("extFee", getExtFee())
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
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
