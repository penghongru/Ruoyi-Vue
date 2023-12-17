package com.ruoyi.sell.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.basic.service.impl.AppendixSource;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 销售订单详情对象 jiayuhua_sales_order_detail
 * 
 * @author hongru
 * @date 2023-12-17
 */
public class SalesOrderDetail extends BaseEntity implements AppendixSource {
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 销售订单id */
    @Excel(name = "销售订单id")
    private Long salesOrderId;

    /** 集装箱id */
    @Excel(name = "集装箱id")
    private Long shipPackageId;

    /** 提货日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "提货日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date pickDate;

    /** 销售数量 */
    @Excel(name = "销售数量")
    private String salesCount;

    /** 销售单价 */
    @Excel(name = "销售单价")
    private String salesUnitPrice;

    /** 运输费 */
    @Excel(name = "运输费")
    private String transportFee;

    /** 港杂费 */
    @Excel(name = "港杂费")
    private String portChargeFee;

    /** 堆存费 */
    @Excel(name = "堆存费")
    private String storageFee;

    /** 滞箱费 */
    @Excel(name = "滞箱费")
    private String packageOverFee;

    /** 洗箱费 */
    @Excel(name = "洗箱费")
    private String packageWashFee;

    /** 修箱费 */
    @Excel(name = "修箱费")
    private String packageFixFee;

    /** 过磅费 */
    @Excel(name = "过磅费")
    private String outPoundFee;

    /** 税费 */
    @Excel(name = "税费")
    private String taxFee;

    /** 办单费 */
    @Excel(name = "办单费")
    private String billFee;

    /** 还柜费 */
    @Excel(name = "还柜费")
    private String returnFee;

    /** thc费用 */
    @Excel(name = "thc费用")
    private String thcFee;

    /** 电子信息服务费 */
    @Excel(name = "电子信息服务费")
    private String infoServiceFee;

    /** 拆箱费 */
    @Excel(name = "拆箱费")
    private String unboxFee;

    /** 长途运输费 */
    @Excel(name = "长途运输费")
    private String longTransportFee;

    /** 额外费用 */
    @Excel(name = "额外费用")
    private String extFee;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setSalesOrderId(Long salesOrderId){
        this.salesOrderId = salesOrderId;
    }

    public Long getSalesOrderId(){
        return salesOrderId;
    }
    public void setShipPackageId(Long shipPackageId){
        this.shipPackageId = shipPackageId;
    }

    public Long getShipPackageId(){
        return shipPackageId;
    }
    public void setPickDate(Date pickDate){
        this.pickDate = pickDate;
    }

    public Date getPickDate(){
        return pickDate;
    }
    public void setSalesCount(String salesCount){
        this.salesCount = salesCount;
    }

    public String getSalesCount(){
        return salesCount;
    }
    public void setSalesUnitPrice(String salesUnitPrice){
        this.salesUnitPrice = salesUnitPrice;
    }

    public String getSalesUnitPrice(){
        return salesUnitPrice;
    }
    public void setTransportFee(String transportFee){
        this.transportFee = transportFee;
    }

    public String getTransportFee(){
        return transportFee;
    }
    public void setPortChargeFee(String portChargeFee){
        this.portChargeFee = portChargeFee;
    }

    public String getPortChargeFee(){
        return portChargeFee;
    }
    public void setStorageFee(String storageFee){
        this.storageFee = storageFee;
    }

    public String getStorageFee(){
        return storageFee;
    }
    public void setPackageOverFee(String packageOverFee){
        this.packageOverFee = packageOverFee;
    }

    public String getPackageOverFee(){
        return packageOverFee;
    }
    public void setPackageWashFee(String packageWashFee){
        this.packageWashFee = packageWashFee;
    }

    public String getPackageWashFee(){
        return packageWashFee;
    }
    public void setPackageFixFee(String packageFixFee){
        this.packageFixFee = packageFixFee;
    }

    public String getPackageFixFee(){
        return packageFixFee;
    }
    public void setOutPoundFee(String outPoundFee){
        this.outPoundFee = outPoundFee;
    }

    public String getOutPoundFee(){
        return outPoundFee;
    }
    public void setTaxFee(String taxFee){
        this.taxFee = taxFee;
    }

    public String getTaxFee(){
        return taxFee;
    }
    public void setBillFee(String billFee){
        this.billFee = billFee;
    }

    public String getBillFee(){
        return billFee;
    }
    public void setReturnFee(String returnFee){
        this.returnFee = returnFee;
    }

    public String getReturnFee(){
        return returnFee;
    }
    public void setThcFee(String thcFee){
        this.thcFee = thcFee;
    }

    public String getThcFee(){
        return thcFee;
    }
    public void setInfoServiceFee(String infoServiceFee){
        this.infoServiceFee = infoServiceFee;
    }

    public String getInfoServiceFee(){
        return infoServiceFee;
    }
    public void setUnboxFee(String unboxFee){
        this.unboxFee = unboxFee;
    }

    public String getUnboxFee(){
        return unboxFee;
    }
    public void setLongTransportFee(String longTransportFee){
        this.longTransportFee = longTransportFee;
    }

    public String getLongTransportFee(){
        return longTransportFee;
    }
    public void setExtFee(String extFee){
        this.extFee = extFee;
    }

    public String getExtFee(){
        return extFee;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("salesOrderId", getSalesOrderId())
            .append("shipPackageId", getShipPackageId())
            .append("pickDate", getPickDate())
            .append("salesCount", getSalesCount())
            .append("salesUnitPrice", getSalesUnitPrice())
            .append("transportFee", getTransportFee())
            .append("portChargeFee", getPortChargeFee())
            .append("storageFee", getStorageFee())
            .append("packageOverFee", getPackageOverFee())
            .append("packageWashFee", getPackageWashFee())
            .append("packageFixFee", getPackageFixFee())
            .append("outPoundFee", getOutPoundFee())
            .append("taxFee", getTaxFee())
            .append("billFee", getBillFee())
            .append("returnFee", getReturnFee())
            .append("thcFee", getThcFee())
            .append("infoServiceFee", getInfoServiceFee())
            .append("unboxFee", getUnboxFee())
            .append("longTransportFee", getLongTransportFee())
            .append("extFee", getExtFee())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
