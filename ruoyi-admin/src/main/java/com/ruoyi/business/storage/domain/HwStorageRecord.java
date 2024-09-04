package com.ruoyi.business.storage.domain;

import java.util.List;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 入库记录对象 hw_storage_record
 * 
 * @author hongru
 * @date 2024-09-05
 */
@ApiModel(value = "入库记录")
public class HwStorageRecord extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "数字识别码")
    @ApiModelProperty(value = "数字识别码")
    private String identifyCode;

    @Excel(name = "入库记录类型")
    @ApiModelProperty(value = "入库记录类型")
    private String type;

    @Excel(name = "打印状态")
    @ApiModelProperty(value = "打印状态")
    private String printFlag;

    @Excel(name = "转移状态")
    @ApiModelProperty(value = "转移状态")
    private String transferFlag;

    @Excel(name = "批次号")
    @ApiModelProperty(value = "批次号")
    private String batchNo;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "入库时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "入库时间")
    private Date storageDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "添加时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "添加时间")
    private Date addDate;

    @Excel(name = "产生源点id")
    @ApiModelProperty(value = "产生源点id")
    private Long generateSourceId;

    @Excel(name = "产生源点名称")
    @ApiModelProperty(value = "产生源点名称")
    private String generateSourceName;

    @Excel(name = "编号")
    @ApiModelProperty(value = "编号")
    private Long wasteId;

    @Excel(name = "名称")
    @ApiModelProperty(value = "名称")
    private String wasteName;

    @Excel(name = "危废代码")
    @ApiModelProperty(value = "危废代码")
    private String serialNo;

    @Excel(name = "危害成分")
    @ApiModelProperty(value = "危害成分")
    private String hazardousIngredients;

    @Excel(name = "危废形态")
    @ApiModelProperty(value = "危废形态")
    private String hazardousForm;

    @Excel(name = "主要成分")
    @ApiModelProperty(value = "主要成分")
    private String mainIngredients;

    @Excel(name = "注意事项")
    @ApiModelProperty(value = "注意事项")
    private String precautions;

    @Excel(name = "危险特性")
    @ApiModelProperty(value = "危险特性")
    private String hazardousIdentity;

    @Excel(name = "单位")
    @ApiModelProperty(value = "单位")
    private String unit;

    @Excel(name = "容器类型")
    @ApiModelProperty(value = "容器类型")
    private String containerType;

    @Excel(name = "容器材质")
    @ApiModelProperty(value = "容器材质")
    private String containerMaterial;

    @Excel(name = "容器容量")
    @ApiModelProperty(value = "容器容量")
    private String containerCapacity;

    @Excel(name = "数量")
    @ApiModelProperty(value = "数量")
    private Double count;

    @Excel(name = "拓展信息")
    @ApiModelProperty(value = "拓展信息")
    private String extra;

    @ApiModelProperty(value = "转移记录")
    private List<HwTransferRecord> hwTransferRecordList;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setIdentifyCode(String identifyCode) {
        this.identifyCode = identifyCode;
    }

    public String getIdentifyCode() {
        return identifyCode;
    }
    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
    public void setPrintFlag(String printFlag) {
        this.printFlag = printFlag;
    }

    public String getPrintFlag() {
        return printFlag;
    }
    public void setTransferFlag(String transferFlag) {
        this.transferFlag = transferFlag;
    }

    public String getTransferFlag() {
        return transferFlag;
    }
    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public String getBatchNo() {
        return batchNo;
    }
    public void setStorageDate(Date storageDate) {
        this.storageDate = storageDate;
    }

    public Date getStorageDate() {
        return storageDate;
    }
    public void setAddDate(Date addDate) {
        this.addDate = addDate;
    }

    public Date getAddDate() {
        return addDate;
    }
    public void setGenerateSourceId(Long generateSourceId) {
        this.generateSourceId = generateSourceId;
    }

    public Long getGenerateSourceId() {
        return generateSourceId;
    }
    public void setGenerateSourceName(String generateSourceName) {
        this.generateSourceName = generateSourceName;
    }

    public String getGenerateSourceName() {
        return generateSourceName;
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
    public void setSerialNo(String serialNo) {
        this.serialNo = serialNo;
    }

    public String getSerialNo() {
        return serialNo;
    }
    public void setHazardousIngredients(String hazardousIngredients) {
        this.hazardousIngredients = hazardousIngredients;
    }

    public String getHazardousIngredients() {
        return hazardousIngredients;
    }
    public void setHazardousForm(String hazardousForm) {
        this.hazardousForm = hazardousForm;
    }

    public String getHazardousForm() {
        return hazardousForm;
    }
    public void setMainIngredients(String mainIngredients) {
        this.mainIngredients = mainIngredients;
    }

    public String getMainIngredients() {
        return mainIngredients;
    }
    public void setPrecautions(String precautions) {
        this.precautions = precautions;
    }

    public String getPrecautions() {
        return precautions;
    }
    public void setHazardousIdentity(String hazardousIdentity) {
        this.hazardousIdentity = hazardousIdentity;
    }

    public String getHazardousIdentity() {
        return hazardousIdentity;
    }
    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getUnit() {
        return unit;
    }
    public void setContainerType(String containerType) {
        this.containerType = containerType;
    }

    public String getContainerType() {
        return containerType;
    }
    public void setContainerMaterial(String containerMaterial) {
        this.containerMaterial = containerMaterial;
    }

    public String getContainerMaterial() {
        return containerMaterial;
    }
    public void setContainerCapacity(String containerCapacity) {
        this.containerCapacity = containerCapacity;
    }

    public String getContainerCapacity() {
        return containerCapacity;
    }
    public void setCount(Double count) {
        this.count = count;
    }

    public Double getCount() {
        return count;
    }
    public void setExtra(String extra) {
        this.extra = extra;
    }

    public String getExtra() {
        return extra;
    }

    public List<HwTransferRecord> getHwTransferRecordList() {
        return hwTransferRecordList;
    }

    public void setHwTransferRecordList(List<HwTransferRecord> hwTransferRecordList) {
        this.hwTransferRecordList = hwTransferRecordList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("identifyCode", getIdentifyCode())
            .append("type", getType())
            .append("printFlag", getPrintFlag())
            .append("transferFlag", getTransferFlag())
            .append("batchNo", getBatchNo())
            .append("storageDate", getStorageDate())
            .append("addDate", getAddDate())
            .append("generateSourceId", getGenerateSourceId())
            .append("generateSourceName", getGenerateSourceName())
            .append("wasteId", getWasteId())
            .append("wasteName", getWasteName())
            .append("serialNo", getSerialNo())
            .append("hazardousIngredients", getHazardousIngredients())
            .append("hazardousForm", getHazardousForm())
            .append("mainIngredients", getMainIngredients())
            .append("precautions", getPrecautions())
            .append("hazardousIdentity", getHazardousIdentity())
            .append("unit", getUnit())
            .append("containerType", getContainerType())
            .append("containerMaterial", getContainerMaterial())
            .append("containerCapacity", getContainerCapacity())
            .append("count", getCount())
            .append("extra", getExtra())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("hwTransferRecordList", getHwTransferRecordList())
            .toString();
    }
}
