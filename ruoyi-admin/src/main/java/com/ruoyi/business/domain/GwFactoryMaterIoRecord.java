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
 * 工厂生产物料出入库记录对象 gw_factory_mater_io_record
 *
 * @author hongru
 * @date 2025-02-20
 */
@ApiModel(value = "工厂生产物料出入库记录")
public class GwFactoryMaterIoRecord extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "物料名称")
    @ApiModelProperty(value = "物料名称")
    private String productName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "出入库日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "出入库日期")
    private Date ioDate;

    @Excel(name = "所属店")
    @ApiModelProperty(value = "所属店")
    private String belong;

    @Excel(name = "单位")
    @ApiModelProperty(value = "单位")
    private String unit;

    @Excel(name = "提货")
    @ApiModelProperty(value = "提货")
    private Double income;

    @Excel(name = "回桶")
    @ApiModelProperty(value = "回桶")
    private Double outgo;

    @Excel(name = "退桶")
    @ApiModelProperty(value = "退桶")
    private Double returned;

    @Excel(name = "线上销售")
    @ApiModelProperty(value = "线上销售")
    private Double stock;

    @Excel(name = "线下销售")
    @ApiModelProperty(value = "线下销售")
    private Double value;

    @Excel(name = "图片")
    @ApiModelProperty(value = "图片")
    private String img;

    @Excel(name = "审核状态")
    @ApiModelProperty(value = "审核状态")
    private String audit;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductName() {
        return productName;
    }
    public void setIoDate(Date ioDate) {
        this.ioDate = ioDate;
    }

    public Date getIoDate() {
        return ioDate;
    }
    public void setBelong(String belong) {
        this.belong = belong;
    }

    public String getBelong() {
        return belong;
    }
    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getUnit() {
        return unit;
    }
    public void setIncome(Double income) {
        this.income = income;
    }

    public Double getIncome() {
        return income;
    }
    public void setOutgo(Double outgo) {
        this.outgo = outgo;
    }

    public Double getOutgo() {
        return outgo;
    }

    public void setReturned(Double returned) {
        this.returned = returned;
    }

    public Double getReturned() {
        return returned;
    }
    public void setStock(Double stock) {
        this.stock = stock;
    }

    public Double getStock() {
        return stock;
    }
    public void setValue(Double value) {
        this.value = value;
    }

    public Double getValue() {
        return value;
    }
    public void setImg(String img) {
        this.img = img;
    }

    public String getImg() {
        return img;
    }
    public void setAudit(String audit) {
        this.audit = audit;
    }

    public String getAudit() {
        return audit;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("productName", getProductName())
                .append("ioDate", getIoDate())
                .append("belong", getBelong())
                .append("unit", getUnit())
                .append("income", getIncome())
                .append("outgo", getOutgo())
                .append("returned", getReturned())
                .append("stock", getStock())
                .append("value", getValue())
                .append("img", getImg())
                .append("audit", getAudit())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
