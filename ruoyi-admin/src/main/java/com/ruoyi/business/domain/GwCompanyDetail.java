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
 * 公司明细对象 gw_company_detail
 *
 * @author hongru
 * @date 2024-07-17
 */
@ApiModel(value = "公司明细")
public class GwCompanyDetail extends BaseEntity {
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

    @Excel(name = "收支类型")
    @ApiModelProperty(value = "收支类型")
    private String type;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "日期")
    private Date storageDate;

    @Excel(name = "金额")
    @ApiModelProperty(value = "金额")
    private Double amount;

    @Excel(name = "凭证/发票")
    @ApiModelProperty(value = "凭证/发票")
    private String append;

    @Excel(name = "明细")
    @ApiModelProperty(value = "明细")
    private String detail;

    @Excel(name = "是否有发票")
    @ApiModelProperty(value = "是否有发票")
    private String bill;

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

    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public void setStorageDate(Date storageDate) {
        this.storageDate = storageDate;
    }

    public Date getStorageDate() {
        return storageDate;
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

    public void setDetail(String detail) {
        this.detail = detail;
    }

    public String getDetail() {
        return detail;
    }

    public void setBill(String bill) {
        this.bill = bill;
    }

    public String getBill() {
        return bill;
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
                .append("type", getType())
                .append("storageDate", getStorageDate())
                .append("amount", getAmount())
                .append("append", getAppend())
                .append("detail", getDetail())
                .append("bill", getBill())
                .append("audit", getAudit())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
