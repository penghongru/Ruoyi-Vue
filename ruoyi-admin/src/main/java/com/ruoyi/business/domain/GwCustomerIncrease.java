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
 * 会员增长对象 gw_customer_increase
 *
 * @author hongru
 * @date 2024-07-08
 */
@ApiModel(value = "会员增长")
public class GwCustomerIncrease extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "会员增长id")
    private Long customerIncreaseId;

    @Excel(name = "省id")
    @ApiModelProperty(value = "省id")
    private Long provinceId;

    @Excel(name = "省名")
    @ApiModelProperty(value = "省名")
    private String provinceName;

    @Excel(name = "区域id")
    @ApiModelProperty(value = "区域id")
    private Long areaId;

    @Excel(name = "区域名称")
    @ApiModelProperty(value = "区域名称")
    private String areaName;

    @Excel(name = "门店id")
    @ApiModelProperty(value = "门店id")
    private Long storeId;

    @Excel(name = "门店名称")
    @ApiModelProperty(value = "门店名称")
    private String storeName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "汇总日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "汇总日期")
    private Date recordDate;

    @Excel(name = "增长数量")
    @ApiModelProperty(value = "增长数量")
    private Double increaseCount;

    public void setCustomerIncreaseId(Long customerIncreaseId) {
        this.customerIncreaseId = customerIncreaseId;
    }

    public Long getCustomerIncreaseId() {
        return customerIncreaseId;
    }

    public void setProvinceId(Long provinceId) {
        this.provinceId = provinceId;
    }

    public Long getProvinceId() {
        return provinceId;
    }

    public void setProvinceName(String provinceName) {
        this.provinceName = provinceName;
    }

    public String getProvinceName() {
        return provinceName;
    }

    public void setAreaId(Long areaId) {
        this.areaId = areaId;
    }

    public Long getAreaId() {
        return areaId;
    }

    public void setAreaName(String areaName) {
        this.areaName = areaName;
    }

    public String getAreaName() {
        return areaName;
    }

    public void setStoreId(Long storeId) {
        this.storeId = storeId;
    }

    public Long getStoreId() {
        return storeId;
    }

    public void setStoreName(String storeName) {
        this.storeName = storeName;
    }

    public String getStoreName() {
        return storeName;
    }

    public void setRecordDate(Date recordDate) {
        this.recordDate = recordDate;
    }

    public Date getRecordDate() {
        return recordDate;
    }

    public void setIncreaseCount(Double increaseCount) {
        this.increaseCount = increaseCount;
    }

    public Double getIncreaseCount() {
        return increaseCount;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("customerIncreaseId", getCustomerIncreaseId())
                .append("provinceId", getProvinceId())
                .append("provinceName", getProvinceName())
                .append("areaId", getAreaId())
                .append("areaName", getAreaName())
                .append("storeId", getStoreId())
                .append("storeName", getStoreName())
                .append("recordDate", getRecordDate())
                .append("increaseCount", getIncreaseCount())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
