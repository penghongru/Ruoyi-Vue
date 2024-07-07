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
 * 押金对象 gw_deposit
 *
 * @author hongru
 * @date 2024-07-08
 */
@ApiModel(value = "押金")
public class GwDeposit extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "押金id")
    private Long depositId;

    @Excel(name = "省id")
    @ApiModelProperty(value = "省id")
    private Long provinceId;

    @Excel(name = "省名")
    @ApiModelProperty(value = "省名")
    private String provinceName;

    @Excel(name = "区域id")
    @ApiModelProperty(value = "区域id")
    private Long areaId;

    @Excel(name = "区域名称")
    @ApiModelProperty(value = "区域名称")
    private String areaName;

    @Excel(name = "门店id")
    @ApiModelProperty(value = "门店id")
    private Long storeId;

    @Excel(name = "门店名称")
    @ApiModelProperty(value = "门店名称")
    private String storeName;

    @Excel(name = "收支类型")
    @ApiModelProperty(value = "收支类型")
    private String type;

    @Excel(name = "明细")
    @ApiModelProperty(value = "明细")
    private String content;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "收支日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "收支日期")
    private Date recordDate;

    @Excel(name = "金额")
    @ApiModelProperty(value = "金额")
    private Double amount;

    @Excel(name = "凭证/发票")
    @ApiModelProperty(value = "凭证/发票")
    private String append;

    @Excel(name = "报单人")
    @ApiModelProperty(value = "报单人")
    private String reportPerson;

    @Excel(name = "审核状态")
    @ApiModelProperty(value = "审核状态")
    private String audit;

    public void setDepositId(Long depositId) {
        this.depositId = depositId;
    }

    public Long getDepositId() {
        return depositId;
    }

    public void setProvinceId(Long provinceId) {
        this.provinceId = provinceId;
    }

    public Long getProvinceId() {
        return provinceId;
    }

    public void setProvinceName(String provinceName) {
        this.provinceName = provinceName;
    }

    public String getProvinceName() {
        return provinceName;
    }

    public void setAreaId(Long areaId) {
        this.areaId = areaId;
    }

    public Long getAreaId() {
        return areaId;
    }

    public void setAreaName(String areaName) {
        this.areaName = areaName;
    }

    public String getAreaName() {
        return areaName;
    }

    public void setStoreId(Long storeId) {
        this.storeId = storeId;
    }

    public Long getStoreId() {
        return storeId;
    }

    public void setStoreName(String storeName) {
        this.storeName = storeName;
    }

    public String getStoreName() {
        return storeName;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void setRecordDate(Date recordDate) {
        this.recordDate = recordDate;
    }

    public Date getRecordDate() {
        return recordDate;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAppend(String append) {
        this.append = append;
    }

    public String getAppend() {
        return append;
    }

    public void setReportPerson(String reportPerson) {
        this.reportPerson = reportPerson;
    }

    public String getReportPerson() {
        return reportPerson;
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
                .append("depositId", getDepositId())
                .append("provinceId", getProvinceId())
                .append("provinceName", getProvinceName())
                .append("areaId", getAreaId())
                .append("areaName", getAreaName())
                .append("storeId", getStoreId())
                .append("storeName", getStoreName())
                .append("type", getType())
                .append("content", getContent())
                .append("recordDate", getRecordDate())
                .append("amount", getAmount())
                .append("append", getAppend())
                .append("reportPerson", getReportPerson())
                .append("audit", getAudit())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
