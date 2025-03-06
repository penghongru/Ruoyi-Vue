package com.ruoyi.purchase.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 采购单变更记录对象 jyh_purchase_change
 * 
 * @author hongru
 * @date 2025-03-07
 */
@ApiModel(value = "采购单变更记录")
public class PurchaseChange extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "采购单编号")
    @ApiModelProperty(value = "采购单编号")
    private Long purchaseOrderId;

    @Excel(name = "采购单编码")
    @ApiModelProperty(value = "采购单编码")
    private String purchaseOrderCode;

    @Excel(name = "变更前信息")
    @ApiModelProperty(value = "变更前信息")
    private String beforeInfo;

    @Excel(name = "变更后信息")
    @ApiModelProperty(value = "变更后信息")
    private String afterInfo;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "变更日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "变更日期")
    private Date changeDate;

    @Excel(name = "变更人")
    @ApiModelProperty(value = "变更人")
    private String changer;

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
    public void setPurchaseOrderCode(String purchaseOrderCode) {
        this.purchaseOrderCode = purchaseOrderCode;
    }

    public String getPurchaseOrderCode() {
        return purchaseOrderCode;
    }
    public void setBeforeInfo(String beforeInfo) {
        this.beforeInfo = beforeInfo;
    }

    public String getBeforeInfo() {
        return beforeInfo;
    }
    public void setAfterInfo(String afterInfo) {
        this.afterInfo = afterInfo;
    }

    public String getAfterInfo() {
        return afterInfo;
    }
    public void setChangeDate(Date changeDate) {
        this.changeDate = changeDate;
    }

    public Date getChangeDate() {
        return changeDate;
    }
    public void setChanger(String changer) {
        this.changer = changer;
    }

    public String getChanger() {
        return changer;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("purchaseOrderId", getPurchaseOrderId())
            .append("purchaseOrderCode", getPurchaseOrderCode())
            .append("beforeInfo", getBeforeInfo())
            .append("afterInfo", getAfterInfo())
            .append("changeDate", getChangeDate())
            .append("changer", getChanger())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
