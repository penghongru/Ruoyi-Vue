package com.ruoyi.business.domain.parse;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel("阶梯费用模型")
public class StepFeeInfo {
    @ApiModelProperty("阶梯开始值")
    private Double start;
    @ApiModelProperty("阶梯结束值")
    private Double end;
    @ApiModelProperty("阶梯费用值")
    private Double value;

    public StepFeeInfo() {
    }

    public Double getStart() {
        return start;
    }

    public void setStart(Double start) {
        this.start = start;
    }

    public Double getEnd() {
        return end;
    }

    public void setEnd(Double end) {
        this.end = end;
    }

    public Double getValue() {
        return value;
    }

    public void setValue(Double value) {
        this.value = value;
    }
}
