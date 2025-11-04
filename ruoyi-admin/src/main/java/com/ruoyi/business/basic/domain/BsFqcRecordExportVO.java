package com.ruoyi.business.basic.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * FQC不良记录导出VO对象
 * 用于Excel导出，将主子表数据展开为扁平化结构
 * 
 * @author ruoyi
 * @date 2025-09-30
 */
@ApiModel(value = "FQC不良记录导出VO")
public class BsFqcRecordExportVO {

    /** FQC记录编号 */
    @Excel(name = "FQC记录编号", sort = 1)
    @ApiModelProperty(value = "FQC记录编号")
    private String code;

    /** 日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "日期", width = 15, dateFormat = "yyyy-MM-dd", sort = 2)
    @ApiModelProperty(value = "日期")
    private Date recordDay;

    /** 客户名称（不导出，仅用于数据权限过滤） */
    @ApiModelProperty(value = "客户名称")
    private String customerName;

    /** 代理商名称（不导出，仅用于数据权限过滤） */
    @ApiModelProperty(value = "代理商名称")
    private String agentName;

    /** 产成品编号 */
    @Excel(name = "产成品编号", sort = 3)
    @ApiModelProperty(value = "产成品编号")
    private String finishedProductCode;

    /** 产成品名称 */
    @Excel(name = "产成品名称", sort = 4)
    @ApiModelProperty(value = "产成品名称")
    private String finishedProductName;

    /** 规格 */
    @Excel(name = "规格", sort = 5)
    @ApiModelProperty(value = "规格")
    private String spec;

    /** 不良原因 */
    @Excel(name = "不良原因", sort = 6)
    @ApiModelProperty(value = "不良原因")
    private String defectReason;

    /** 不良数量 */
    @Excel(name = "不良数量", sort = 7)
    @ApiModelProperty(value = "不良数量")
    private BigDecimal quantity;

    /** 总数量 */
    @Excel(name = "总数量", sort = 8)
    @ApiModelProperty(value = "总数量")
    private BigDecimal totalValue;

    /** 审批状态 */
    @Excel(name = "审批状态", readConverterExp = "pending=待审批,processing=审批中,approved=已通过,rejected=已驳回,cancelled=已撤销", sort = 9)
    @ApiModelProperty(value = "审批状态")
    private String approvalStatus;

    /** 录入人 */
    @Excel(name = "录入人", sort = 10)
    @ApiModelProperty(value = "录入人")
    private String createBy;

    /** 录入时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "录入时间", width = 20, dateFormat = "yyyy-MM-dd HH:mm:ss", sort = 11)
    @ApiModelProperty(value = "录入时间")
    private Date createTime;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Date getRecordDay() {
        return recordDay;
    }

    public void setRecordDay(Date recordDay) {
        this.recordDay = recordDay;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getAgentName() {
        return agentName;
    }

    public void setAgentName(String agentName) {
        this.agentName = agentName;
    }

    public String getFinishedProductCode() {
        return finishedProductCode;
    }

    public void setFinishedProductCode(String finishedProductCode) {
        this.finishedProductCode = finishedProductCode;
    }

    public String getFinishedProductName() {
        return finishedProductName;
    }

    public void setFinishedProductName(String finishedProductName) {
        this.finishedProductName = finishedProductName;
    }

    public String getSpec() {
        return spec;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    public String getDefectReason() {
        return defectReason;
    }

    public void setDefectReason(String defectReason) {
        this.defectReason = defectReason;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getTotalValue() {
        return totalValue;
    }

    public void setTotalValue(BigDecimal totalValue) {
        this.totalValue = totalValue;
    }

    public String getApprovalStatus() {
        return approvalStatus;
    }

    public void setApprovalStatus(String approvalStatus) {
        this.approvalStatus = approvalStatus;
    }

    public String getCreateBy() {
        return createBy;
    }

    public void setCreateBy(String createBy) {
        this.createBy = createBy;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    @Override
    public String toString() {
        return "BsFqcRecordExportVO{" +
                "code='" + code + '\'' +
                ", recordDay=" + recordDay +
                ", customerName='" + customerName + '\'' +
                ", agentName='" + agentName + '\'' +
                ", finishedProductCode='" + finishedProductCode + '\'' +
                ", finishedProductName='" + finishedProductName + '\'' +
                ", spec='" + spec + '\'' +
                ", defectReason='" + defectReason + '\'' +
                ", quantity=" + quantity +
                ", totalValue=" + totalValue +
                ", approvalStatus='" + approvalStatus + '\'' +
                ", createBy='" + createBy + '\'' +
                ", createTime=" + createTime +
                '}';
    }
}

