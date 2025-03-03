package com.ruoyi.storage.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 入库集装箱对象 jyh_storage_container
 * 
 * @author hongru
 * @date 2025-03-04
 */
@ApiModel(value = "入库集装箱")
public class StorageContainer extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "入库单编号")
    @ApiModelProperty(value = "入库单编号")
    private Long storageOrderId;

    @Excel(name = "入库单编码")
    @ApiModelProperty(value = "入库单编码")
    private String storageOrderCode;

    @Excel(name = "集装箱编号")
    @ApiModelProperty(value = "集装箱编号")
    private Long containerId;

    @Excel(name = "集装箱编码")
    @ApiModelProperty(value = "集装箱编码")
    private String containerCode;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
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
            .append("storageOrderId", getStorageOrderId())
            .append("storageOrderCode", getStorageOrderCode())
            .append("containerId", getContainerId())
            .append("containerCode", getContainerCode())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
