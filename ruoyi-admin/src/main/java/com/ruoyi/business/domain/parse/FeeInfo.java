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
    @ApiModelProperty("费用类型: 0-固定费用;1-按数量计费;2-按箱计费;3-阶梯按数量计费;4-阶梯按箱计费;")
    private String feeType;
    @ApiModelProperty("计算单位: 0-商品数量;1-产品数量;3-天数;4-商品数量*天数;5-产品数量*天数;6-固定值")
    private String sumType;
    @ApiModelProperty("计费值: 固定费用值/每箱计费值/每单位计费值")
    private Double feeValue;
    @ApiModelProperty("费用收取单位名称")
    private String originName;
    @ApiModelProperty("费用收取单位id")
    private Long originId;
    @ApiModelProperty("阶梯费用信息")
    private List<StepFeeInfo> stepFeeInfos;

    public static List<FeeInfo> parse(String infoStr) {
        return JSONObject.parseObject(infoStr, new TypeReference<List<FeeInfo>>() {
        });
    }


    @ApiModel("阶梯费用模型")
    public static class StepFeeInfo {
        @ApiModelProperty("阶梯开始值")
        private Double stepStart;
        @ApiModelProperty("阶梯结束值")
        private Double stepEnd;
        @ApiModelProperty("当前阶梯名称")
        private String stepName;
        @ApiModelProperty("阶梯计费值: 固定值/每箱计费值/每单位计费值")
        private Double stepFee;

        public StepFeeInfo() {
        }

        public StepFeeInfo(Double stepStart, Double stepEnd, String stepName, Double stepFee) {
            this.stepStart = stepStart;
            this.stepEnd = stepEnd;
            this.stepName = stepName;
            this.stepFee = stepFee;
        }

        public Double getStepStart() {
            return stepStart;
        }

        public void setStepStart(Double stepStart) {
            this.stepStart = stepStart;
        }

        public Double getStepEnd() {
            return stepEnd;
        }

        public void setStepEnd(Double stepEnd) {
            this.stepEnd = stepEnd;
        }

        public String getStepName() {
            return stepName;
        }

        public void setStepName(String stepName) {
            this.stepName = stepName;
        }

        public Double getStepFee() {
            return stepFee;
        }

        public void setStepFee(Double stepFee) {
            this.stepFee = stepFee;
        }
    }


    public String getSumType() {
        return sumType;
    }

    public void setSumType(String sumType) {
        this.sumType = sumType;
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

    public Double getFeeValue() {
        return feeValue;
    }

    public void setFeeValue(Double feeValue) {
        this.feeValue = feeValue;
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

    public List<StepFeeInfo> getStepFeeInfos() {
        return stepFeeInfos;
    }

    public void setStepFeeInfos(List<StepFeeInfo> stepFeeInfos) {
        this.stepFeeInfos = stepFeeInfos;
    }

}
