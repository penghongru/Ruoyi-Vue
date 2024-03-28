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
 * 仓储协议对象 jiayuhua_storage_agreement
 *
 * @author hongru
 * @date 2024-03-29
 */
@ApiModel(value = "仓储协议")
public class StorageAgreement extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "协议ID")
    private Long storageAgreementId;

    @Excel(name = "仓库公司id")
    @ApiModelProperty(value = "仓库公司id")
    private Long companyId;

    @Excel(name = "仓库名称")
    @ApiModelProperty(value = "仓库名称")
    private String companyName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "协议开始时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "协议开始时间")
    private Date agreementStartDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "协议结束时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "协议结束时间")
    private Date agreementEndDate;

    @Excel(name = "包到港: 0-否;1-是")
    @ApiModelProperty(value = "包到港: 0-否;1-是")
    private String coverToPort;

    @Excel(name = "协议类型: 0-租赁;1-周转")
    @ApiModelProperty(value = "协议类型: 0-租赁;1-周转")
    private String agreementType;

    @Excel(name = "仓储协议费用信息")
    @ApiModelProperty(value = "仓储协议费用信息")
    private String feeDetail;

    public void setStorageAgreementId(Long storageAgreementId) {
        this.storageAgreementId = storageAgreementId;
    }

    public Long getStorageAgreementId() {
        return storageAgreementId;
    }
    public void setCompanyId(Long companyId) {
        this.companyId = companyId;
    }

    public Long getCompanyId() {
        return companyId;
    }
    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getCompanyName() {
        return companyName;
    }
    public void setAgreementStartDate(Date agreementStartDate) {
        this.agreementStartDate = agreementStartDate;
    }

    public Date getAgreementStartDate() {
        return agreementStartDate;
    }
    public void setAgreementEndDate(Date agreementEndDate) {
        this.agreementEndDate = agreementEndDate;
    }

    public Date getAgreementEndDate() {
        return agreementEndDate;
    }
    public void setCoverToPort(String coverToPort) {
        this.coverToPort = coverToPort;
    }

    public String getCoverToPort() {
        return coverToPort;
    }
    public void setAgreementType(String agreementType) {
        this.agreementType = agreementType;
    }

    public String getAgreementType() {
        return agreementType;
    }
    public void setFeeDetail(String feeDetail) {
        this.feeDetail = feeDetail;
    }

    public String getFeeDetail() {
        return feeDetail;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("storageAgreementId", getStorageAgreementId())
                .append("companyId", getCompanyId())
                .append("companyName", getCompanyName())
                .append("agreementStartDate", getAgreementStartDate())
                .append("agreementEndDate", getAgreementEndDate())
                .append("coverToPort", getCoverToPort())
                .append("agreementType", getAgreementType())
                .append("feeDetail", getFeeDetail())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
