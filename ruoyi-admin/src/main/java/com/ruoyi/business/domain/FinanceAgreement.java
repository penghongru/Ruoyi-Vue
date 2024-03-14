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
 * 融资协议对象 jiayuhua_finance_agreement
 * 
 * @author hongru
 * @date 2024-03-14
 */
@ApiModel(value = "融资协议")
public class FinanceAgreement extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "协议ID")
    private Long financeAgreementId;

    @Excel(name = "融资协议号")
    @ApiModelProperty(value = "融资协议号")
    private String agreementNo;

    @Excel(name = "融资公司id")
    @ApiModelProperty(value = "融资公司id")
    private Long companyId;

    @Excel(name = "融资公司名称")
    @ApiModelProperty(value = "融资公司名称")
    private String companyName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "协议开始时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "协议开始时间")
    private Date agreementStartDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "协议结束时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "协议结束时间")
    private Date agreementEndDate;

    @Excel(name = "融资费用信息")
    @ApiModelProperty(value = "融资费用信息")
    private String feeDetail;

    public void setFinanceAgreementId(Long financeAgreementId) {
        this.financeAgreementId = financeAgreementId;
    }

    public Long getFinanceAgreementId() {
        return financeAgreementId;
    }
    public void setAgreementNo(String agreementNo) {
        this.agreementNo = agreementNo;
    }

    public String getAgreementNo() {
        return agreementNo;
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
    public void setFeeDetail(String feeDetail) {
        this.feeDetail = feeDetail;
    }

    public String getFeeDetail() {
        return feeDetail;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("financeAgreementId", getFinanceAgreementId())
            .append("agreementNo", getAgreementNo())
            .append("companyId", getCompanyId())
            .append("companyName", getCompanyName())
            .append("agreementStartDate", getAgreementStartDate())
            .append("agreementEndDate", getAgreementEndDate())
            .append("feeDetail", getFeeDetail())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
