package com.ruoyi.storage.domain;

import java.util.List;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 退货对象 ym_returned
 *
 * @author hongru
 * @date 2024-07-10
 */
@ApiModel(value = "退货")
public class Returned extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "主键id")
    private Long id;

    @Excel(name = "退货单号")
    @ApiModelProperty(value = "退货单号")
    private String returnedNo;

    @Excel(name = "仓库id")
    @ApiModelProperty(value = "仓库id")
    private Long storehouseId;

    @Excel(name = "仓库名称")
    @ApiModelProperty(value = "仓库名称")
    private String storehouseName;

    @Excel(name = "负责人id")
    @ApiModelProperty(value = "负责人id")
    private Long responseId;

    @Excel(name = "负责人名称")
    @ApiModelProperty(value = "负责人名称")
    private String responseName;

    @Excel(name = "供应商id")
    @ApiModelProperty(value = "供应商id")
    private Long supplierId;

    @Excel(name = "供应商名称")
    @ApiModelProperty(value = "供应商名称")
    private String supplierName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "退货日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "退货日期")
    private Date returnedDate;

    @ApiModelProperty(value = "退货详情")
    private List<ReturnedDetail> returnedDetailList;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setReturnedNo(String returnedNo) {
        this.returnedNo = returnedNo;
    }

    public String getReturnedNo() {
        return returnedNo;
    }

    public void setStorehouseId(Long storehouseId) {
        this.storehouseId = storehouseId;
    }

    public Long getStorehouseId() {
        return storehouseId;
    }

    public void setStorehouseName(String storehouseName) {
        this.storehouseName = storehouseName;
    }

    public String getStorehouseName() {
        return storehouseName;
    }

    public void setResponseId(Long responseId) {
        this.responseId = responseId;
    }

    public Long getResponseId() {
        return responseId;
    }

    public void setResponseName(String responseName) {
        this.responseName = responseName;
    }

    public String getResponseName() {
        return responseName;
    }

    public void setSupplierId(Long supplierId) {
        this.supplierId = supplierId;
    }

    public Long getSupplierId() {
        return supplierId;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setReturnedDate(Date returnedDate) {
        this.returnedDate = returnedDate;
    }

    public Date getReturnedDate() {
        return returnedDate;
    }

    public List<ReturnedDetail> getReturnedDetailList() {
        return returnedDetailList;
    }

    public void setReturnedDetailList(List<ReturnedDetail> returnedDetailList) {
        this.returnedDetailList = returnedDetailList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("returnedNo", getReturnedNo())
                .append("storehouseId", getStorehouseId())
                .append("storehouseName", getStorehouseName())
                .append("responseId", getResponseId())
                .append("responseName", getResponseName())
                .append("supplierId", getSupplierId())
                .append("supplierName", getSupplierName())
                .append("returnedDate", getReturnedDate())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("returnedDetailList", getReturnedDetailList())
                .toString();
    }
}
