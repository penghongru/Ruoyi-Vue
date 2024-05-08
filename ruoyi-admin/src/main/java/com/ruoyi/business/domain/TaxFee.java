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
 * 税费对象 jiayuhua_tax_fee
 * 
 * @author hongru
 * @date 2024-05-09
 */
@ApiModel(value = "税费")
public class TaxFee extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "税费ID")
    private Long manageFeeId;

    @Excel(name = "税费名称")
    @ApiModelProperty(value = "税费名称")
    private String title;

    @Excel(name = "费用类型: 0-企业所得税;1-增值税;2-印花税")
    @ApiModelProperty(value = "费用类型: 0-企业所得税;1-增值税;2-印花税")
    private String manageFeeType;

    @Excel(name = "总金额")
    @ApiModelProperty(value = "总金额")
    private Long totalAmount;

    @Excel(name = "实付金额")
    @ApiModelProperty(value = "实付金额")
    private Long paymentAmount;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "费用日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "费用日期")
    private Date feeDate;

    public void setManageFeeId(Long manageFeeId) {
        this.manageFeeId = manageFeeId;
    }

    public Long getManageFeeId() {
        return manageFeeId;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
    public void setManageFeeType(String manageFeeType) {
        this.manageFeeType = manageFeeType;
    }

    public String getManageFeeType() {
        return manageFeeType;
    }
    public void setTotalAmount(Long totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Long getTotalAmount() {
        return totalAmount;
    }
    public void setPaymentAmount(Long paymentAmount) {
        this.paymentAmount = paymentAmount;
    }

    public Long getPaymentAmount() {
        return paymentAmount;
    }
    public void setFeeDate(Date feeDate) {
        this.feeDate = feeDate;
    }

    public Date getFeeDate() {
        return feeDate;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("manageFeeId", getManageFeeId())
            .append("title", getTitle())
            .append("manageFeeType", getManageFeeType())
            .append("totalAmount", getTotalAmount())
            .append("paymentAmount", getPaymentAmount())
            .append("feeDate", getFeeDate())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
