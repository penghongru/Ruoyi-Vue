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
 * 在库集装箱对象 jyh_storehouse_container
 * 
 * @author hongru
 * @date 2025-03-04
 */
@ApiModel(value = "在库集装箱")
public class StorehouseContainer extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "仓库编号")
    @ApiModelProperty(value = "仓库编号")
    private Long storehouseId;

    @Excel(name = "集装箱编号")
    @ApiModelProperty(value = "集装箱编号")
    private Long containerId;

    @Excel(name = "集装箱编码")
    @ApiModelProperty(value = "集装箱编码")
    private String containerCode;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "入库日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "入库日期")
    private Date storageDate;

    @Excel(name = "入库单编号")
    @ApiModelProperty(value = "入库单编号")
    private Long storageOrderId;

    @Excel(name = "入库单编码")
    @ApiModelProperty(value = "入库单编码")
    private String storageOrderCode;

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
    public void setContainerId(Long containerId) {
        this.containerId = containerId;
    }

    public Long getContainerId() {
        return containerId;
    }
    public void setContainerCode(String containerCode) {
        this.containerCode = containerCode;
    }

    public String getContainerCode() {
        return containerCode;
    }
    public void setStorageDate(Date storageDate) {
        this.storageDate = storageDate;
    }

    public Date getStorageDate() {
        return storageDate;
    }
    public void setStorageOrderId(Long storageOrderId) {
        this.storageOrderId = storageOrderId;
    }

    public Long getStorageOrderId() {
        return storageOrderId;
    }
    public void setStorageOrderCode(String storageOrderCode) {
        this.storageOrderCode = storageOrderCode;
    }

    public String getStorageOrderCode() {
        return storageOrderCode;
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
            .append("containerId", getContainerId())
            .append("containerCode", getContainerCode())
            .append("storageDate", getStorageDate())
            .append("storageOrderId", getStorageOrderId())
            .append("storageOrderCode", getStorageOrderCode())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
