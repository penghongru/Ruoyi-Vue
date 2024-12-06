package com.ruoyi.business.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 出入库对象 gw_storage
 *
 * @author hongru
 * @date 2024-12-06
 */
@ApiModel(value = "出入库")
public class GwStorage extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "仓储id")
    private Long storageId;

    @Excel(name = "省名")
    @ApiModelProperty(value = "省名")
    private String provinceName;

    @Excel(name = "区域名称")
    @ApiModelProperty(value = "区域名称")
    private String areaName;

    @Excel(name = "门店名称")
    @ApiModelProperty(value = "门店名称")
    private String storeName;

    @Excel(name = "物品名称")
    @ApiModelProperty(value = "物品名称")
    private String productName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "日期")
    private Date storageDate;

    @Excel(name = "5L*4桶装")
    @ApiModelProperty(value = "5L*4桶装")
    private Double barreled1Storage;

    @Excel(name = "12升装")
    @ApiModelProperty(value = "12升装")
    private Double barreled2Storage;

    @Excel(name = "15升装")
    @ApiModelProperty(value = "15升装")
    private Double barreled3Storage;

    @Excel(name = "18.9升装")
    @ApiModelProperty(value = "18.9升装")
    private Double barreled4Storage;

    @Excel(name = "5L*4桶装")
    @ApiModelProperty(value = "5L*4桶装")
    private Double barreled1Outbound;

    @Excel(name = "12升装")
    @ApiModelProperty(value = "12升装")
    private Double barreled2Outbound;

    @Excel(name = "15升装")
    @ApiModelProperty(value = "15升装")
    private Double barreled3Outbound;

    @Excel(name = "18.9升装")
    @ApiModelProperty(value = "18.9升装")
    private Double barreled4Outbound;

    @Excel(name = "小瓶水(箱)")
    @ApiModelProperty(value = "小瓶水(箱)")
    private Double bottledStorage;

    @Excel(name = "托盘(个)")
    @ApiModelProperty(value = "托盘(个)")
    private Double trayStorage;

    @Excel(name = "小瓶水(箱)")
    @ApiModelProperty(value = "小瓶水(箱)")
    private Double bottledOutbound;

    @Excel(name = "托盘(个)")
    @ApiModelProperty(value = "托盘(个)")
    private Double trayOutbound;

    @Excel(name = "工厂仓送货单")
    @ApiModelProperty(value = "工厂仓送货单")
    private String factoryBill;

    @Excel(name = "前置仓送货单")
    @ApiModelProperty(value = "前置仓送货单")
    private String preCellBill;

    @Excel(name = "审核状态")
    @ApiModelProperty(value = "审核状态")
    private String audit;

    public void setStorageId(Long storageId) {
        this.storageId = storageId;
    }

    public Long getStorageId() {
        return storageId;
    }
    public void setProvinceName(String provinceName) {
        this.provinceName = provinceName;
    }

    public String getProvinceName() {
        return provinceName;
    }
    public void setAreaName(String areaName) {
        this.areaName = areaName;
    }

    public String getAreaName() {
        return areaName;
    }
    public void setStoreName(String storeName) {
        this.storeName = storeName;
    }

    public String getStoreName() {
        return storeName;
    }
    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductName() {
        return productName;
    }
    public void setStorageDate(Date storageDate) {
        this.storageDate = storageDate;
    }

    public Date getStorageDate() {
        return storageDate;
    }
    public void setBarreled1Storage(Double barreled1Storage) {
        this.barreled1Storage = barreled1Storage;
    }

    public Double getBarreled1Storage() {
        return barreled1Storage;
    }
    public void setBarreled2Storage(Double barreled2Storage) {
        this.barreled2Storage = barreled2Storage;
    }

    public Double getBarreled2Storage() {
        return barreled2Storage;
    }
    public void setBarreled3Storage(Double barreled3Storage) {
        this.barreled3Storage = barreled3Storage;
    }

    public Double getBarreled3Storage() {
        return barreled3Storage;
    }
    public void setBarreled4Storage(Double barreled4Storage) {
        this.barreled4Storage = barreled4Storage;
    }

    public Double getBarreled4Storage() {
        return barreled4Storage;
    }
    public void setBarreled1Outbound(Double barreled1Outbound) {
        this.barreled1Outbound = barreled1Outbound;
    }

    public Double getBarreled1Outbound() {
        return barreled1Outbound;
    }
    public void setBarreled2Outbound(Double barreled2Outbound) {
        this.barreled2Outbound = barreled2Outbound;
    }

    public Double getBarreled2Outbound() {
        return barreled2Outbound;
    }
    public void setBarreled3Outbound(Double barreled3Outbound) {
        this.barreled3Outbound = barreled3Outbound;
    }

    public Double getBarreled3Outbound() {
        return barreled3Outbound;
    }
    public void setBarreled4Outbound(Double barreled4Outbound) {
        this.barreled4Outbound = barreled4Outbound;
    }

    public Double getBarreled4Outbound() {
        return barreled4Outbound;
    }
    public void setBottledStorage(Double bottledStorage) {
        this.bottledStorage = bottledStorage;
    }

    public Double getBottledStorage() {
        return bottledStorage;
    }
    public void setTrayStorage(Double trayStorage) {
        this.trayStorage = trayStorage;
    }

    public Double getTrayStorage() {
        return trayStorage;
    }
    public void setBottledOutbound(Double bottledOutbound) {
        this.bottledOutbound = bottledOutbound;
    }

    public Double getBottledOutbound() {
        return bottledOutbound;
    }
    public void setTrayOutbound(Double trayOutbound) {
        this.trayOutbound = trayOutbound;
    }

    public Double getTrayOutbound() {
        return trayOutbound;
    }

    public void setFactoryBill(String factoryBill) {
        this.factoryBill = factoryBill;
    }

    public String getFactoryBill() {
        return factoryBill;
    }

    public void setPreCellBill(String preCellBill) {
        this.preCellBill = preCellBill;
    }

    public String getPreCellBill() {
        return preCellBill;
    }
    public void setAudit(String audit) {
        this.audit = audit;
    }

    public String getAudit() {
        return audit;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("storageId", getStorageId())
                .append("provinceName", getProvinceName())
                .append("areaName", getAreaName())
                .append("storeName", getStoreName())
                .append("productName", getProductName())
                .append("storageDate", getStorageDate())
                .append("barreled1Storage", getBarreled1Storage())
                .append("barreled2Storage", getBarreled2Storage())
                .append("barreled3Storage", getBarreled3Storage())
                .append("barreled4Storage", getBarreled4Storage())
                .append("barreled1Outbound", getBarreled1Outbound())
                .append("barreled2Outbound", getBarreled2Outbound())
                .append("barreled3Outbound", getBarreled3Outbound())
                .append("barreled4Outbound", getBarreled4Outbound())
                .append("bottledStorage", getBottledStorage())
                .append("trayStorage", getTrayStorage())
                .append("bottledOutbound", getBottledOutbound())
                .append("trayOutbound", getTrayOutbound())
                .append("factoryBill", getFactoryBill())
                .append("preCellBill", getPreCellBill())
                .append("remark", getRemark())
                .append("audit", getAudit())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
