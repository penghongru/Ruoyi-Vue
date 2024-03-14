package com.ruoyi.business.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 仓储协议对象 jiayuhua_storage_agreement
 *
 * @author hongru
 * @date 2024-03-14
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

    @Excel(name = "协议类型: 0-租赁;1-周转")
    @ApiModelProperty(value = "协议类型: 0-租赁;1-周转")
    private String agreementType;

    @Excel(name = "租金")
    @ApiModelProperty(value = "租金")
    private Long rentFee;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "协议开始时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "协议开始时间")
    private Date agreementStartDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "协议结束时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "协议结束时间")
    private Date agreementEndDate;

    @Excel(name = "免费周转天数")
    @ApiModelProperty(value = "免费周转天数")
    private Long freeDays;

    @Excel(name = "超期收费类型: 0-固定收费;1-阶梯收费")
    @ApiModelProperty(value = "超期收费类型: 0-固定收费;1-阶梯收费")
    private String overFeeType;

    @Excel(name = "超期收费规则")
    @ApiModelProperty(value = "超期收费规则")
    private String overFeeUnit;

    @Excel(name = "装箱收费类型: 0-按箱收费;1-按吨收费")
    @ApiModelProperty(value = "装箱收费类型: 0-按箱收费;1-按吨收费")
    private String packageFeeType;

    @Excel(name = "装箱收费单位费用")
    @ApiModelProperty(value = "装箱收费单位费用")
    private Long packageFeeUnit;

    @Excel(name = "库磅收费类型: 0-按箱收费;1-按吨收费")
    @ApiModelProperty(value = "库磅收费类型: 0-按箱收费;1-按吨收费")
    private String poundFeeType;

    @Excel(name = "库磅收费单位费用")
    @ApiModelProperty(value = "库磅收费单位费用")
    private Long poundFeeUnit;

    @Excel(name = "过筛收费类型: 0-按箱收费;1-按吨收费")
    @ApiModelProperty(value = "过筛收费类型: 0-按箱收费;1-按吨收费")
    private String filterFeeType;

    @Excel(name = "过筛收费单位费用")
    @ApiModelProperty(value = "过筛收费单位费用")
    private Long filterFeeUnit;

    @Excel(name = "包到港: 0-否;1-是")
    @ApiModelProperty(value = "包到港: 0-否;1-是")
    private String coverToPort;

    public Long getStorageAgreementId() {
        return storageAgreementId;
    }

    public void setStorageAgreementId(Long storageAgreementId) {
        this.storageAgreementId = storageAgreementId;
    }

    public Long getCompanyId() {
        return companyId;
    }

    public void setCompanyId(Long companyId) {
        this.companyId = companyId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getAgreementType() {
        return agreementType;
    }

    public void setAgreementType(String agreementType) {
        this.agreementType = agreementType;
    }

    public Long getRentFee() {
        return rentFee;
    }

    public void setRentFee(Long rentFee) {
        this.rentFee = rentFee;
    }

    public Date getAgreementStartDate() {
        return agreementStartDate;
    }

    public void setAgreementStartDate(Date agreementStartDate) {
        this.agreementStartDate = agreementStartDate;
    }

    public Date getAgreementEndDate() {
        return agreementEndDate;
    }

    public void setAgreementEndDate(Date agreementEndDate) {
        this.agreementEndDate = agreementEndDate;
    }

    public Long getFreeDays() {
        return freeDays;
    }

    public void setFreeDays(Long freeDays) {
        this.freeDays = freeDays;
    }

    public String getOverFeeType() {
        return overFeeType;
    }

    public void setOverFeeType(String overFeeType) {
        this.overFeeType = overFeeType;
    }

    public String getOverFeeUnit() {
        return overFeeUnit;
    }

    public void setOverFeeUnit(String overFeeUnit) {
        this.overFeeUnit = overFeeUnit;
    }

    public String getPackageFeeType() {
        return packageFeeType;
    }

    public void setPackageFeeType(String packageFeeType) {
        this.packageFeeType = packageFeeType;
    }

    public Long getPackageFeeUnit() {
        return packageFeeUnit;
    }

    public void setPackageFeeUnit(Long packageFeeUnit) {
        this.packageFeeUnit = packageFeeUnit;
    }

    public String getPoundFeeType() {
        return poundFeeType;
    }

    public void setPoundFeeType(String poundFeeType) {
        this.poundFeeType = poundFeeType;
    }

    public Long getPoundFeeUnit() {
        return poundFeeUnit;
    }

    public void setPoundFeeUnit(Long poundFeeUnit) {
        this.poundFeeUnit = poundFeeUnit;
    }

    public String getFilterFeeType() {
        return filterFeeType;
    }

    public void setFilterFeeType(String filterFeeType) {
        this.filterFeeType = filterFeeType;
    }

    public Long getFilterFeeUnit() {
        return filterFeeUnit;
    }

    public void setFilterFeeUnit(Long filterFeeUnit) {
        this.filterFeeUnit = filterFeeUnit;
    }

    public String getCoverToPort() {
        return coverToPort;
    }

    public void setCoverToPort(String coverToPort) {
        this.coverToPort = coverToPort;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("storageAgreementId", getStorageAgreementId())
                .append("companyId", getCompanyId())
                .append("companyName", getCompanyName())
                .append("agreementType", getAgreementType())
                .append("rentFee", getRentFee())
                .append("agreementStartDate", getAgreementStartDate())
                .append("agreementEndDate", getAgreementEndDate())
                .append("freeDays", getFreeDays())
                .append("overFeeType", getOverFeeType())
                .append("overFeeUnit", getOverFeeUnit())
                .append("packageFeeType", getPackageFeeType())
                .append("packageFeeUnit", getPackageFeeUnit())
                .append("poundFeeType", getPoundFeeType())
                .append("poundFeeUnit", getPoundFeeUnit())
                .append("filterFeeType", getFilterFeeType())
                .append("filterFeeUnit", getFilterFeeUnit())
                .append("coverToPort", getCoverToPort())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
