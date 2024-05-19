package com.ruoyi.business.domain.parse;

import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.TypeReference;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.List;

@ApiModel("费用模型")
public class FeeInfo {

    @ApiModelProperty("费用名称")
    private String feeName;
    @ApiModelProperty("费用类型")
    private String feeType;
    @ApiModelProperty("计算单位")
    private String sumType;
    @ApiModelProperty("费用归属")
    private String ownershipExpenses;
    @ApiModelProperty("费用收取单位名称")
    private String originName;
    @ApiModelProperty("费用收取单位id")
    private Long originId;
    @ApiModelProperty("阶梯区分参数")
    private String diff;
    @ApiModelProperty("阶梯费用信息")
    private List<StepFeeInfo> stepList;

    public static List<FeeInfo> parse(String infoStr) {
        return JSONObject.parseObject(infoStr, new TypeReference<List<FeeInfo>>() {
        });
    }

    public String getDiff() {
        return diff;
    }

    public void setDiff(String diff) {
        this.diff = diff;
    }


    public String getFeeName() {
        return feeName;
    }

    public void setFeeName(String feeName) {
        this.feeName = feeName;
    }

    public String getFeeType() {
        return feeType;
    }

    public void setFeeType(String feeType) {
        this.feeType = feeType;
    }

    public String getSumType() {
        return sumType;
    }

    public void setSumType(String sumType) {
        this.sumType = sumType;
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

    public List<StepFeeInfo> getStepList() {
        return stepList;
    }

    public void setStepList(List<StepFeeInfo> stepList) {
        this.stepList = stepList;
    }

    public String getOwnershipExpenses() {
        return ownershipExpenses;
    }

    public void setOwnershipExpenses(String ownershipExpenses) {
        this.ownershipExpenses = ownershipExpenses;
    }
}
