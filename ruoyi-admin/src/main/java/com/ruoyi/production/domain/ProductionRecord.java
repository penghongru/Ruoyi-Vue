package com.ruoyi.production.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 生产记录对象 cy_production_record
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@ApiModel(value = "生产记录")
public class ProductionRecord extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "记录单号")
    @ApiModelProperty(value = "记录单号")
    private String code;

    @Excel(name = "生产单号")
    @ApiModelProperty(value = "生产单号")
    private String productionOrderCode;

    @Excel(name = "生产单产品名称")
    @ApiModelProperty(value = "生产单产品名称")
    private String productionProductName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "下单日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "下单日期")
    private Date orderDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "出货日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "出货日期")
    private Date deliveryDate;

    @Excel(name = "下单人")
    @ApiModelProperty(value = "下单人")
    private String orderUser;

    @Excel(name = "客户姓名")
    @ApiModelProperty(value = "客户姓名")
    private String customerName;

    @Excel(name = "出货方式")
    @ApiModelProperty(value = "出货方式")
    private String shippingMethod;

    @Excel(name = "冲压总数量")
    @ApiModelProperty(value = "冲压总数量")
    private Long stampingTotal;

    @Excel(name = "正在冲压数量")
    @ApiModelProperty(value = "正在冲压数量")
    private Long stampingInProgress;

    @Excel(name = "冲压完成数量")
    @ApiModelProperty(value = "冲压完成数量")
    private Long stampingCompleted;

    @Excel(name = "滚轧总数量")
    @ApiModelProperty(value = "滚轧总数量")
    private Long rollingTotal;

    @Excel(name = "正在滚轧数量")
    @ApiModelProperty(value = "正在滚轧数量")
    private Long rollingInProgress;

    @Excel(name = "滚轧完成数量")
    @ApiModelProperty(value = "滚轧完成数量")
    private Long rollingCompleted;

    @Excel(name = "剪板总数量")
    @ApiModelProperty(value = "剪板总数量")
    private Long shearingTotal;

    @Excel(name = "正在剪板数量")
    @ApiModelProperty(value = "正在剪板数量")
    private Long shearingInProgress;

    @Excel(name = "剪板完成数量")
    @ApiModelProperty(value = "剪板完成数量")
    private Long shearingCompleted;

    @Excel(name = "折弯总数量")
    @ApiModelProperty(value = "折弯总数量")
    private Long bendingTotal;

    @Excel(name = "正在折弯数量")
    @ApiModelProperty(value = "正在折弯数量")
    private Long bendingInProgress;

    @Excel(name = "折弯完成数量")
    @ApiModelProperty(value = "折弯完成数量")
    private Long bendingCompleted;

    @Excel(name = "激光切割总数量")
    @ApiModelProperty(value = "激光切割总数量")
    private Long laserCuttingTotal;

    @Excel(name = "正在激光切割数量")
    @ApiModelProperty(value = "正在激光切割数量")
    private Long laserCuttingInProgress;

    @Excel(name = "激光切割完成数量")
    @ApiModelProperty(value = "激光切割完成数量")
    private Long laserCuttingCompleted;

    @Excel(name = "焊接总数量")
    @ApiModelProperty(value = "焊接总数量")
    private Long weldingTotal;

    @Excel(name = "正在焊接数量")
    @ApiModelProperty(value = "正在焊接数量")
    private Long weldingInProgress;

    @Excel(name = "焊接完成数量")
    @ApiModelProperty(value = "焊接完成数量")
    private Long weldingCompleted;

    @Excel(name = "喷涂总数量")
    @ApiModelProperty(value = "喷涂总数量")
    private Long coatingTotal;

    @Excel(name = "正在喷涂数量")
    @ApiModelProperty(value = "正在喷涂数量")
    private Long coatingInProgress;

    @Excel(name = "喷涂完成数量")
    @ApiModelProperty(value = "喷涂完成数量")
    private Long coatingCompleted;

    @Excel(name = "是否备货", readConverterExp = "0=-否,1=-是")
    @ApiModelProperty(value = "是否备货（0-否 1-是）")
    private Integer isPrepared;

    @Excel(name = "是否打包")
    @ApiModelProperty(value = "是否打包")
    private Integer isPacked;

    @Excel(name = "是否装车")
    @ApiModelProperty(value = "是否装车")
    private Integer isLoaded;

    @Excel(name = "是否发车")
    @ApiModelProperty(value = "是否发车")
    private Integer isShipped;

    @Excel(name = "状态")
    @ApiModelProperty(value = "状态")
    private String status;

    @ApiModelProperty(value = "拓展元数据")
    private String metadata;

    @ApiModelProperty(value = "租户ID")
    private String tenantId;

    @ApiModelProperty(value = "版本号")
    private Long version;

    @ApiModelProperty(value = "删除标记")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public void setProductionOrderCode(String productionOrderCode) {
        this.productionOrderCode = productionOrderCode;
    }

    public String getProductionOrderCode() {
        return productionOrderCode;
    }

    public void setProductionProductName(String productionProductName) {
        this.productionProductName = productionProductName;
    }

    public String getProductionProductName() {
        return productionProductName;
    }

    public void setOrderDate(Date orderDate) {
        this.orderDate = orderDate;
    }

    public Date getOrderDate() {
        return orderDate;
    }

    public void setDeliveryDate(Date deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public Date getDeliveryDate() {
        return deliveryDate;
    }

    public void setOrderUser(String orderUser) {
        this.orderUser = orderUser;
    }

    public String getOrderUser() {
        return orderUser;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setShippingMethod(String shippingMethod) {
        this.shippingMethod = shippingMethod;
    }

    public String getShippingMethod() {
        return shippingMethod;
    }

    public void setStampingTotal(Long stampingTotal) {
        this.stampingTotal = stampingTotal;
    }

    public Long getStampingTotal() {
        return stampingTotal;
    }

    public void setStampingInProgress(Long stampingInProgress) {
        this.stampingInProgress = stampingInProgress;
    }

    public Long getStampingInProgress() {
        return stampingInProgress;
    }

    public void setStampingCompleted(Long stampingCompleted) {
        this.stampingCompleted = stampingCompleted;
    }

    public Long getStampingCompleted() {
        return stampingCompleted;
    }

    public void setRollingTotal(Long rollingTotal) {
        this.rollingTotal = rollingTotal;
    }

    public Long getRollingTotal() {
        return rollingTotal;
    }

    public void setRollingInProgress(Long rollingInProgress) {
        this.rollingInProgress = rollingInProgress;
    }

    public Long getRollingInProgress() {
        return rollingInProgress;
    }

    public void setRollingCompleted(Long rollingCompleted) {
        this.rollingCompleted = rollingCompleted;
    }

    public Long getRollingCompleted() {
        return rollingCompleted;
    }

    public void setShearingTotal(Long shearingTotal) {
        this.shearingTotal = shearingTotal;
    }

    public Long getShearingTotal() {
        return shearingTotal;
    }

    public void setShearingInProgress(Long shearingInProgress) {
        this.shearingInProgress = shearingInProgress;
    }

    public Long getShearingInProgress() {
        return shearingInProgress;
    }

    public void setShearingCompleted(Long shearingCompleted) {
        this.shearingCompleted = shearingCompleted;
    }

    public Long getShearingCompleted() {
        return shearingCompleted;
    }

    public void setBendingTotal(Long bendingTotal) {
        this.bendingTotal = bendingTotal;
    }

    public Long getBendingTotal() {
        return bendingTotal;
    }

    public void setBendingInProgress(Long bendingInProgress) {
        this.bendingInProgress = bendingInProgress;
    }

    public Long getBendingInProgress() {
        return bendingInProgress;
    }

    public void setBendingCompleted(Long bendingCompleted) {
        this.bendingCompleted = bendingCompleted;
    }

    public Long getBendingCompleted() {
        return bendingCompleted;
    }

    public void setLaserCuttingTotal(Long laserCuttingTotal) {
        this.laserCuttingTotal = laserCuttingTotal;
    }

    public Long getLaserCuttingTotal() {
        return laserCuttingTotal;
    }

    public void setLaserCuttingInProgress(Long laserCuttingInProgress) {
        this.laserCuttingInProgress = laserCuttingInProgress;
    }

    public Long getLaserCuttingInProgress() {
        return laserCuttingInProgress;
    }

    public void setLaserCuttingCompleted(Long laserCuttingCompleted) {
        this.laserCuttingCompleted = laserCuttingCompleted;
    }

    public Long getLaserCuttingCompleted() {
        return laserCuttingCompleted;
    }

    public void setWeldingTotal(Long weldingTotal) {
        this.weldingTotal = weldingTotal;
    }

    public Long getWeldingTotal() {
        return weldingTotal;
    }

    public void setWeldingInProgress(Long weldingInProgress) {
        this.weldingInProgress = weldingInProgress;
    }

    public Long getWeldingInProgress() {
        return weldingInProgress;
    }

    public void setWeldingCompleted(Long weldingCompleted) {
        this.weldingCompleted = weldingCompleted;
    }

    public Long getWeldingCompleted() {
        return weldingCompleted;
    }

    public void setCoatingTotal(Long coatingTotal) {
        this.coatingTotal = coatingTotal;
    }

    public Long getCoatingTotal() {
        return coatingTotal;
    }

    public void setCoatingInProgress(Long coatingInProgress) {
        this.coatingInProgress = coatingInProgress;
    }

    public Long getCoatingInProgress() {
        return coatingInProgress;
    }

    public void setCoatingCompleted(Long coatingCompleted) {
        this.coatingCompleted = coatingCompleted;
    }

    public Long getCoatingCompleted() {
        return coatingCompleted;
    }

    public void setIsPrepared(Integer isPrepared) {
        this.isPrepared = isPrepared;
    }

    public Integer getIsPrepared() {
        return isPrepared;
    }

    public void setIsPacked(Integer isPacked) {
        this.isPacked = isPacked;
    }

    public Integer getIsPacked() {
        return isPacked;
    }

    public void setIsLoaded(Integer isLoaded) {
        this.isLoaded = isLoaded;
    }

    public Integer getIsLoaded() {
        return isLoaded;
    }

    public void setIsShipped(Integer isShipped) {
        this.isShipped = isShipped;
    }

    public Integer getIsShipped() {
        return isShipped;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setMetadata(String metadata) {
        this.metadata = metadata;
    }

    public String getMetadata() {
        return metadata;
    }

    public void setTenantId(String tenantId) {
        this.tenantId = tenantId;
    }

    public String getTenantId() {
        return tenantId;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    public Long getVersion() {
        return version;
    }

    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("code", getCode())
                .append("productionOrderCode", getProductionOrderCode())
                .append("productionProductName", getProductionProductName())
                .append("orderDate", getOrderDate())
                .append("deliveryDate", getDeliveryDate())
                .append("orderUser", getOrderUser())
                .append("customerName", getCustomerName())
                .append("shippingMethod", getShippingMethod())
                .append("stampingTotal", getStampingTotal())
                .append("stampingInProgress", getStampingInProgress())
                .append("stampingCompleted", getStampingCompleted())
                .append("rollingTotal", getRollingTotal())
                .append("rollingInProgress", getRollingInProgress())
                .append("rollingCompleted", getRollingCompleted())
                .append("shearingTotal", getShearingTotal())
                .append("shearingInProgress", getShearingInProgress())
                .append("shearingCompleted", getShearingCompleted())
                .append("bendingTotal", getBendingTotal())
                .append("bendingInProgress", getBendingInProgress())
                .append("bendingCompleted", getBendingCompleted())
                .append("laserCuttingTotal", getLaserCuttingTotal())
                .append("laserCuttingInProgress", getLaserCuttingInProgress())
                .append("laserCuttingCompleted", getLaserCuttingCompleted())
                .append("weldingTotal", getWeldingTotal())
                .append("weldingInProgress", getWeldingInProgress())
                .append("weldingCompleted", getWeldingCompleted())
                .append("coatingTotal", getCoatingTotal())
                .append("coatingInProgress", getCoatingInProgress())
                .append("coatingCompleted", getCoatingCompleted())
                .append("isPrepared", getIsPrepared())
                .append("isPacked", getIsPacked())
                .append("isLoaded", getIsLoaded())
                .append("isShipped", getIsShipped())
                .append("status", getStatus())
                .append("remark", getRemark())
                .append("metadata", getMetadata())
                .append("tenantId", getTenantId())
                .append("version", getVersion())
                .append("delFlag", getDelFlag())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
