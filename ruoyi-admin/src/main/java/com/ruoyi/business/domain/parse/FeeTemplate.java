package com.ruoyi.business.domain.parse;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.List;

@ApiModel("费用模版模型")
public class FeeTemplate {

    @ApiModelProperty("费用类型")
    private List<String> feeTypes;
    @ApiModelProperty("统计乘法参数")
    private List<String> sumTypes;
    @ApiModelProperty("阶梯区分参数")
    private List<String> diffType;
    @ApiModelProperty("默认费用信息")
    private List<FeeInfo> feeInfoList;

    public List<String> getFeeTypes() {
        return feeTypes;
    }

    public void setFeeTypes(List<String> feeTypes) {
        this.feeTypes = feeTypes;
    }

    public List<String> getSumTypes() {
        return sumTypes;
    }

    public void setSumTypes(List<String> sumTypes) {
        this.sumTypes = sumTypes;
    }

    public List<String> getDiffType() {
        return diffType;
    }

    public void setDiffType(List<String> diffType) {
        this.diffType = diffType;
    }

    public List<FeeInfo> getFeeInfoList() {
        return feeInfoList;
    }

    public void setFeeInfoList(List<FeeInfo> feeInfoList) {
        this.feeInfoList = feeInfoList;
    }
}
