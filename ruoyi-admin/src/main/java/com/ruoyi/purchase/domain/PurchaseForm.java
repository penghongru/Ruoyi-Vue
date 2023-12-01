package com.ruoyi.purchase.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 采购单对象 jiayuhua_purchase_form
 * 
 * @author hongru
 * @date 2023-12-01
 */
public class PurchaseForm extends BaseEntity{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 合同号 */
    @Excel(name = "合同号")
    private String contractNo;

    /** 采购时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "采购时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date purchaseDate;

    /** 供应商ID */
    private Long supplier;

    /** 供应商 */
    @Excel(name = "供应商")
    private String supplierName;

    /** 供应商负责人ID */
    private Long supplierResponsible;

    /** 供应商负责人 */
    @Excel(name = "供应商负责人")
    private String supplierResponsibleName;

    /** 融资方1 */
    @Excel(name = "融资方1")
    private String financier1;

    /** 融资协议1 */
    @Excel(name = "融资协议1")
    private String financierNo1;

    /** 融资方2 */
    @Excel(name = "融资方2")
    private String financier2;

    /** 融资协议2 */
    @Excel(name = "融资协议2")
    private String financierNo2;

    /** 成本 */
    @Excel(name = "成本")
    private String cost;

    /** 类型 */
    @Excel(name = "类型")
    private String type;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setContractNo(String contractNo){
        this.contractNo = contractNo;
    }

    public String getContractNo(){
        return contractNo;
    }
    public void setPurchaseDate(Date purchaseDate){
        this.purchaseDate = purchaseDate;
    }

    public Date getPurchaseDate(){
        return purchaseDate;
    }
    public void setSupplier(Long supplier){
        this.supplier = supplier;
    }

    public Long getSupplier(){
        return supplier;
    }
    public void setSupplierName(String supplierName){
        this.supplierName = supplierName;
    }

    public String getSupplierName(){
        return supplierName;
    }
    public void setSupplierResponsible(Long supplierResponsible){
        this.supplierResponsible = supplierResponsible;
    }

    public Long getSupplierResponsible(){
        return supplierResponsible;
    }
    public void setSupplierResponsibleName(String supplierResponsibleName){
        this.supplierResponsibleName = supplierResponsibleName;
    }

    public String getSupplierResponsibleName(){
        return supplierResponsibleName;
    }
    public void setFinancier1(String financier1){
        this.financier1 = financier1;
    }

    public String getFinancier1(){
        return financier1;
    }
    public void setFinancierNo1(String financierNo1){
        this.financierNo1 = financierNo1;
    }

    public String getFinancierNo1(){
        return financierNo1;
    }
    public void setFinancier2(String financier2){
        this.financier2 = financier2;
    }

    public String getFinancier2(){
        return financier2;
    }
    public void setFinancierNo2(String financierNo2){
        this.financierNo2 = financierNo2;
    }

    public String getFinancierNo2(){
        return financierNo2;
    }
    public void setCost(String cost){
        this.cost = cost;
    }

    public String getCost(){
        return cost;
    }
    public void setType(String type){
        this.type = type;
    }

    public String getType(){
        return type;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("contractNo", getContractNo())
            .append("purchaseDate", getPurchaseDate())
            .append("supplier", getSupplier())
            .append("supplierName", getSupplierName())
            .append("supplierResponsible", getSupplierResponsible())
            .append("supplierResponsibleName", getSupplierResponsibleName())
            .append("financier1", getFinancier1())
            .append("financierNo1", getFinancierNo1())
            .append("financier2", getFinancier2())
            .append("financierNo2", getFinancierNo2())
            .append("cost", getCost())
            .append("type", getType())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
