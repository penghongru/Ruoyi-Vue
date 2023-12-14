package com.ruoyi.transport.domain;

import com.ruoyi.basic.service.impl.AppendixSource;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 集装箱费用对象 jiayuhua_ship_package_fee
 * 
 * @author hongru
 * @date 2023-12-15
 */
public class ShipPackageFee extends BaseEntity implements AppendixSource {
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 集装箱id */
    @Excel(name = "集装箱id")
    private Long packageId;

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
    public void setPackageId(Long packageId){
        this.packageId = packageId;
    }

    public Long getPackageId(){
        return packageId;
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
            .append("packageId", getPackageId())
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
}
