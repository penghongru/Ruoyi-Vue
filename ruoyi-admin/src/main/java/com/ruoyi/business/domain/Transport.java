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
 * 运输对象 jiayuhua_transport
 *
 * @author hongru
 * @date 2024-05-09
 */
@ApiModel(value = "运输")
public class Transport extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "运输ID")
    private Long transportId;

    @Excel(name = "运输类型: 0-陆运;1-海运")
    @ApiModelProperty(value = "运输类型: 0-陆运;1-海运")
    private String transportType;

    @Excel(name = "运输状态: 0-装货;1-运输;2-卸货")
    @ApiModelProperty(value = "运输状态: 0-装货;1-运输;2-卸货")
    private String transportStatus;

    @Excel(name = "运输编号")
    @ApiModelProperty(value = "运输编号")
    private String transportNo;

    @Excel(name = "船名")
    @ApiModelProperty(value = "船名")
    private String shipName;

    @Excel(name = "航次")
    @ApiModelProperty(value = "航次")
    private String voyage;

    @Excel(name = "车号")
    @ApiModelProperty(value = "车号")
    private String carPlate;

    @Excel(name = "起点")
    @ApiModelProperty(value = "起点")
    private String startPoint;

    @Excel(name = "终点")
    @ApiModelProperty(value = "终点")
    private String endPoint;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "启运时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "启运时间")
    private Date startDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "到达时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "到达时间")
    private Date endDate;

    @Excel(name = "运输公司id")
    @ApiModelProperty(value = "运输公司id")
    private Long companyId;

    @Excel(name = "运输公司名称")
    @ApiModelProperty(value = "运输公司名称")
    private String companyName;

    @Excel(name = "运价报备")
    @ApiModelProperty(value = "运价报备")
    private String priceReport;

    @Excel(name = "订舱数量")
    @ApiModelProperty(value = "订舱数量")
    private Long bookContainerCount;

    @Excel(name = "费用信息")
    @ApiModelProperty(value = "费用信息")
    private String feeInfo;

    public void setTransportId(Long transportId) {
        this.transportId = transportId;
    }

    public Long getTransportId() {
        return transportId;
    }
    public void setTransportType(String transportType) {
        this.transportType = transportType;
    }

    public String getTransportType() {
        return transportType;
    }
    public void setTransportStatus(String transportStatus) {
        this.transportStatus = transportStatus;
    }

    public String getTransportStatus() {
        return transportStatus;
    }
    public void setTransportNo(String transportNo) {
        this.transportNo = transportNo;
    }

    public String getTransportNo() {
        return transportNo;
    }
    public void setShipName(String shipName) {
        this.shipName = shipName;
    }

    public String getShipName() {
        return shipName;
    }
    public void setVoyage(String voyage) {
        this.voyage = voyage;
    }

    public String getVoyage() {
        return voyage;
    }
    public void setCarPlate(String carPlate) {
        this.carPlate = carPlate;
    }

    public String getCarPlate() {
        return carPlate;
    }
    public void setStartPoint(String startPoint) {
        this.startPoint = startPoint;
    }

    public String getStartPoint() {
        return startPoint;
    }
    public void setEndPoint(String endPoint) {
        this.endPoint = endPoint;
    }

    public String getEndPoint() {
        return endPoint;
    }
    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getStartDate() {
        return startDate;
    }
    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public Date getEndDate() {
        return endDate;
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
    public void setPriceReport(String priceReport) {
        this.priceReport = priceReport;
    }

    public String getPriceReport() {
        return priceReport;
    }
    public void setBookContainerCount(Long bookContainerCount) {
        this.bookContainerCount = bookContainerCount;
    }

    public Long getBookContainerCount() {
        return bookContainerCount;
    }
    public void setFeeInfo(String feeInfo) {
        this.feeInfo = feeInfo;
    }

    public String getFeeInfo() {
        return feeInfo;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("transportId", getTransportId())
                .append("transportType", getTransportType())
                .append("transportStatus", getTransportStatus())
                .append("transportNo", getTransportNo())
                .append("shipName", getShipName())
                .append("voyage", getVoyage())
                .append("carPlate", getCarPlate())
                .append("startPoint", getStartPoint())
                .append("endPoint", getEndPoint())
                .append("startDate", getStartDate())
                .append("endDate", getEndDate())
                .append("companyId", getCompanyId())
                .append("companyName", getCompanyName())
                .append("priceReport", getPriceReport())
                .append("bookContainerCount", getBookContainerCount())
                .append("feeInfo", getFeeInfo())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
