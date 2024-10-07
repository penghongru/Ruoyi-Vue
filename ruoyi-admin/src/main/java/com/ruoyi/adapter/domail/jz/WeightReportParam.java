package com.ruoyi.adapter.domail.jz;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.List;

@ApiModel("称重上报")
public class WeightReportParam {
    @ApiModelProperty("上报数据列表")
    private List<ReportBody> reportList;

    public List<ReportBody> getReportList() {
        return reportList;
    }

    public void setReportList(List<ReportBody> reportList) {
        this.reportList = reportList;
    }
}
