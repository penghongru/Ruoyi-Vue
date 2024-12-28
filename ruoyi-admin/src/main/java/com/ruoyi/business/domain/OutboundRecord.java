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
 * 出库记录对象 hw_outbound_record
 *
 * @author hongru
 * @date 2024-11-30
 */
@ApiModel(value = "出库记录")
public class OutboundRecord extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "平台id")
    @ApiModelProperty(value = "平台id")
    private Long platformConfigId;

    @Excel(name = "入库记录id")
    @ApiModelProperty(value = "入库记录id")
    private Long recordId;

    @Excel(name = "危废编号")
    @ApiModelProperty(value = "危废编号")
    private Long wasteId;

    @Excel(name = "危废名称")
    @ApiModelProperty(value = "危废名称")
    private String wasteName;

    @Excel(name = "贮存设备编号")
    @ApiModelProperty(value = "贮存设备编号")
    private Long storageId;

    @Excel(name = "贮存设备名称")
    @ApiModelProperty(value = "贮存设备名称")
    private String storageName;

    @Excel(name = "产废源编号")
    @ApiModelProperty(value = "产废源编号")
    private Long wasteSourceId;

    @Excel(name = "产废源名称")
    @ApiModelProperty(value = "产废源名称")
    private String wasteSourceName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "产生时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "产生时间")
    private Date generateDate;

    @Excel(name = "标签打印配置")
    @ApiModelProperty(value = "标签打印配置")
    private String printType;

    @Excel(name = "入库类型: 0-立即入库;1-稍后入库")
    @ApiModelProperty(value = "入库类型: 0-立即入库;1-稍后入库")
    private String type;

    @Excel(name = "单位")
    @ApiModelProperty(value = "单位")
    private String unit;

    @Excel(name = "重量")
    @ApiModelProperty(value = "重量")
    private Double weight;

    @Excel(name = "处置方式")
    @ApiModelProperty(value = "处置方式")
    private String dealMethod;

    @Excel(name = "出库去向信息")
    @ApiModelProperty(value = "出库去向信息")
    private String outboundTarget;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setPlatformConfigId(Long platformConfigId) {
        this.platformConfigId = platformConfigId;
    }

    public Long getPlatformConfigId() {
        return platformConfigId;
    }
    public void setRecordId(Long recordId) {
        this.recordId = recordId;
    }

    public Long getRecordId() {
        return recordId;
    }
    public void setWasteId(Long wasteId) {
        this.wasteId = wasteId;
    }

    public Long getWasteId() {
        return wasteId;
    }
    public void setWasteName(String wasteName) {
        this.wasteName = wasteName;
    }

    public String getWasteName() {
        return wasteName;
    }
    public void setStorageId(Long storageId) {
        this.storageId = storageId;
    }

    public Long getStorageId() {
        return storageId;
    }
    public void setStorageName(String storageName) {
        this.storageName = storageName;
    }

    public String getStorageName() {
        return storageName;
    }
    public void setWasteSourceId(Long wasteSourceId) {
        this.wasteSourceId = wasteSourceId;
    }

    public Long getWasteSourceId() {
        return wasteSourceId;
    }
    public void setWasteSourceName(String wasteSourceName) {
        this.wasteSourceName = wasteSourceName;
    }

    public String getWasteSourceName() {
        return wasteSourceName;
    }
    public void setGenerateDate(Date generateDate) {
        this.generateDate = generateDate;
    }

    public Date getGenerateDate() {
        return generateDate;
    }
    public void setPrintType(String printType) {
        this.printType = printType;
    }

    public String getPrintType() {
        return printType;
    }
    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getUnit() {
        return unit;
    }
    public void setWeight(Double weight) {
        this.weight = weight;
    }

    public Double getWeight() {
        return weight;
    }
    public void setDealMethod(String dealMethod) {
        this.dealMethod = dealMethod;
    }

    public String getDealMethod() {
        return dealMethod;
    }
    public void setOutboundTarget(String outboundTarget) {
        this.outboundTarget = outboundTarget;
    }

    public String getOutboundTarget() {
        return outboundTarget;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("platformConfigId", getPlatformConfigId())
                .append("recordId", getRecordId())
                .append("wasteId", getWasteId())
                .append("wasteName", getWasteName())
                .append("storageId", getStorageId())
                .append("storageName", getStorageName())
                .append("wasteSourceId", getWasteSourceId())
                .append("wasteSourceName", getWasteSourceName())
                .append("generateDate", getGenerateDate())
                .append("printType", getPrintType())
                .append("type", getType())
                .append("unit", getUnit())
                .append("weight", getWeight())
                .append("dealMethod", getDealMethod())
                .append("outboundTarget", getOutboundTarget())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
