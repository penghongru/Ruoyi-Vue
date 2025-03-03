package com.ruoyi.storage.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 入库单对象 jyh_storage_order
 * 
 * @author hongru
 * @date 2025-03-04
 */
@ApiModel(value = "入库单")
public class StorageOrder extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "仓库编号")
    @ApiModelProperty(value = "仓库编号")
    private Long storehouseId;

    @Excel(name = "入库单编码")
    @ApiModelProperty(value = "入库单编码")
    private String code;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "入库日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "入库日期")
    private Date storageDate;

    @Excel(name = "采购单编号")
    @ApiModelProperty(value = "采购单编号")
    private Long purchaseOrderId;

    @Excel(name = "采购单编码")
    @ApiModelProperty(value = "采购单编码")
    private String storageOrderCode;

    @Excel(name = "销售单编号")
    @ApiModelProperty(value = "销售单编号")
    private Long salesOrderId;

    @Excel(name = "销售单编码")
    @ApiModelProperty(value = "销售单编码")
    private String salesOrderCode;

    @Excel(name = "入库单状态")
    @ApiModelProperty(value = "入库单状态")
    private String status;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setStorehouseId(Long storehouseId) {
        this.storehouseId = storehouseId;
    }

    public Long getStorehouseId() {
        return storehouseId;
    }
    public void setCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
    public void setStorageDate(Date storageDate) {
        this.storageDate = storageDate;
    }

    public Date getStorageDate() {
        return storageDate;
    }
    public void setPurchaseOrderId(Long purchaseOrderId) {
        this.purchaseOrderId = purchaseOrderId;
    }

    public Long getPurchaseOrderId() {
        return purchaseOrderId;
    }
    public void setStorageOrderCode(String storageOrderCode) {
        this.storageOrderCode = storageOrderCode;
    }

    public String getStorageOrderCode() {
        return storageOrderCode;
    }
    public void setSalesOrderId(Long salesOrderId) {
        this.salesOrderId = salesOrderId;
    }

    public Long getSalesOrderId() {
        return salesOrderId;
    }
    public void setSalesOrderCode(String salesOrderCode) {
        this.salesOrderCode = salesOrderCode;
    }

    public String getSalesOrderCode() {
        return salesOrderCode;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("storehouseId", getStorehouseId())
            .append("code", getCode())
            .append("storageDate", getStorageDate())
            .append("purchaseOrderId", getPurchaseOrderId())
            .append("storageOrderCode", getStorageOrderCode())
            .append("salesOrderId", getSalesOrderId())
            .append("salesOrderCode", getSalesOrderCode())
            .append("status", getStatus())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
