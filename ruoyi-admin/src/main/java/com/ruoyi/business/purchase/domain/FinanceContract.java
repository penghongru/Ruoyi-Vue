package com.ruoyi.business.purchase.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 融资协议对象 jyh_finance_contract
 * 
 * @author hongru
 * @date 2025-03-02
 */
@ApiModel(value = "融资协议")
public class FinanceContract extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "融资公司编号")
    @ApiModelProperty(value = "融资公司编号")
    private Long financeId;

    @Excel(name = "融资公司名称")
    @ApiModelProperty(value = "融资公司名称")
    private String financeName;

    @Excel(name = "协议编码")
    @ApiModelProperty(value = "协议编码")
    private String code;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "协议有效期开始时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "协议有效期开始时间")
    private Date startTime;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "协议有效期结束时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "协议有效期结束时间")
    private Date endTime;

    @Excel(name = "收费标准")
    @ApiModelProperty(value = "收费标准")
    private String feeInfo;

    @Excel(name = "单位计划量")
    @ApiModelProperty(value = "单位计划量")
    private String planCount;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setFinanceId(Long financeId) {
        this.financeId = financeId;
    }

    public Long getFinanceId() {
        return financeId;
    }
    public void setFinanceName(String financeName) {
        this.financeName = financeName;
    }

    public String getFinanceName() {
        return financeName;
    }
    public void setCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public Date getStartTime() {
        return startTime;
    }
    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }

    public Date getEndTime() {
        return endTime;
    }
    public void setFeeInfo(String feeInfo) {
        this.feeInfo = feeInfo;
    }

    public String getFeeInfo() {
        return feeInfo;
    }
    public void setPlanCount(String planCount) {
        this.planCount = planCount;
    }

    public String getPlanCount() {
        return planCount;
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
            .append("financeId", getFinanceId())
            .append("financeName", getFinanceName())
            .append("code", getCode())
            .append("startTime", getStartTime())
            .append("endTime", getEndTime())
            .append("feeInfo", getFeeInfo())
            .append("planCount", getPlanCount())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
