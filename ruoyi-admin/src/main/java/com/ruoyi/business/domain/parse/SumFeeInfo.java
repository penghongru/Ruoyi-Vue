package com.ruoyi.business.domain.parse;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel("统计费用模型")
public class SumFeeInfo {
    public SumFeeInfo() {
    }

    public SumFeeInfo(String feeName, Double value, String originName, Long originId) {
        this.feeName = feeName;
        this.value = value;
        this.originName = originName;
        this.originId = originId;
    }

    @ApiModelProperty("费用名称")
    private String feeName;
    @ApiModelProperty("阶梯费用值")
    private Double value;
    @ApiModelProperty("费用收取单位名称")
    private String originName;
    @ApiModelProperty("费用收取单位id")
    private Long originId;

    public String getFeeName() {
        return feeName;
    }

    public void setFeeName(String feeName) {
        this.feeName = feeName;
    }

    public Double getValue() {
        return value;
    }

    public void setValue(Double value) {
        this.value = value;
    }

    public String getOriginName() {
        return originName;
    }

    public void setOriginName(String originName) {
        this.originName = originName;
    }

    public Long getOriginId() {
        return originId;
    }

    public void setOriginId(Long originId) {
        this.originId = originId;
    }
}
