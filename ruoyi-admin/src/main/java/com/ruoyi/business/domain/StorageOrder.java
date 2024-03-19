package com.ruoyi.business.domain;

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
 * 入库单对象 jiayuhua_storage_order
 *
 * @author hongru
 * @date 2024-03-19
 */
@ApiModel(value = "入库单")
public class StorageOrder extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "协议ID")
    private Long storageOrderId;

    @Excel(name = "仓库id")
    @ApiModelProperty(value = "仓库id")
    private Long companyId;

    @Excel(name = "仓库名称")
    @ApiModelProperty(value = "仓库名称")
    private String companyName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "入库日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "入库日期")
    private Date storageDate;

    @Excel(name = "入库单状态:0-待入库;1-已入库;2-已出清")
    @ApiModelProperty(value = "入库单状态:0-待入库;1-已入库;2-已出清")
    private String orderStatus;

    @Excel(name = "费用信息")
    @ApiModelProperty(value = "费用信息")
    private String feeInfo;

    @Excel(name = "损耗")
    @ApiModelProperty(value = "损耗")
    private Long loss;

    @Excel(name = "商品id")
    @ApiModelProperty(value = "商品id")
    private Long productId;

    @Excel(name = "商品名称")
    @ApiModelProperty(value = "商品名称")
    private String productName;

    @ApiModelProperty(value = "仓储公司")
    private List<Company> companyList;

    public void setStorageOrderId(Long storageOrderId) {
        this.storageOrderId = storageOrderId;
    }

    public Long getStorageOrderId() {
        return storageOrderId;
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
    public void setStorageDate(Date storageDate) {
        this.storageDate = storageDate;
    }

    public Date getStorageDate() {
        return storageDate;
    }
    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public String getOrderStatus() {
        return orderStatus;
    }
    public void setFeeInfo(String feeInfo) {
        this.feeInfo = feeInfo;
    }

    public String getFeeInfo() {
        return feeInfo;
    }
    public void setLoss(Long loss) {
        this.loss = loss;
    }

    public Long getLoss() {
        return loss;
    }
    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Long getProductId() {
        return productId;
    }
    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductName() {
        return productName;
    }

    public List<Company> getCompanyList() {
        return companyList;
    }

    public void setCompanyList(List<Company> companyList) {
        this.companyList = companyList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("storageOrderId", getStorageOrderId())
                .append("companyId", getCompanyId())
                .append("companyName", getCompanyName())
                .append("storageDate", getStorageDate())
                .append("orderStatus", getOrderStatus())
                .append("feeInfo", getFeeInfo())
                .append("loss", getLoss())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("productId", getProductId())
                .append("productName", getProductName())
                .append("companyList", getCompanyList())
                .toString();
    }
}
