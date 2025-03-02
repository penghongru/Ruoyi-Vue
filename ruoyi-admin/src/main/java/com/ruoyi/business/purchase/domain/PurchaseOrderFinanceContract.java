package com.ruoyi.business.purchase.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 采购订单融资协议对象 jyh_purchase_order_finance_contract
 *
 * @author hongru
 * @date 2025-03-02
 */
@ApiModel(value = "采购订单融资协议")
public class PurchaseOrderFinanceContract extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "采购订单编号")
    private Long id;

    @Excel(name = "采购订单编号")
    @ApiModelProperty(value = "采购订单编号")
    private Long purchaseOrderId;

    @Excel(name = "融资公司编号")
    @ApiModelProperty(value = "融资公司编号")
    private Long financeId;

    @Excel(name = "融资公司名称")
    @ApiModelProperty(value = "融资公司名称")
    private String financeName;

    @Excel(name = "融资协议编号")
    @ApiModelProperty(value = "融资协议编号")
    private Long financeContractId;

    @Excel(name = "融资协议合同号")
    @ApiModelProperty(value = "融资协议合同号")
    private String financeContractCode;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public PurchaseOrderFinanceContract(Long purchaseOrderId) {
        super();
        this.purchaseOrderId = purchaseOrderId;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setPurchaseOrderId(Long purchaseOrderId) {
        this.purchaseOrderId = purchaseOrderId;
    }

    public Long getPurchaseOrderId() {
        return purchaseOrderId;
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

    public void setFinanceContractId(Long financeContractId) {
        this.financeContractId = financeContractId;
    }

    public Long getFinanceContractId() {
        return financeContractId;
    }

    public void setFinanceContractCode(String financeContractCode) {
        this.financeContractCode = financeContractCode;
    }

    public String getFinanceContractCode() {
        return financeContractCode;
    }

    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("purchaseOrderId", getPurchaseOrderId())
                .append("financeId", getFinanceId())
                .append("financeName", getFinanceName())
                .append("financeContractId", getFinanceContractId())
                .append("financeContractCode", getFinanceContractCode())
                .append("remark", getRemark())
                .append("delFlag", getDelFlag())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
