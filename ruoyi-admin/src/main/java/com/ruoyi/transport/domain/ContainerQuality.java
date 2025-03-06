package com.ruoyi.transport.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 集装箱质检对象 jyh_container_quality
 * 
 * @author hongru
 * @date 2025-03-07
 */
@ApiModel(value = "集装箱质检")
public class ContainerQuality extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "集装箱号,逗号分隔")
    @ApiModelProperty(value = "集装箱号,逗号分隔")
    private String containerCodes;

    @Excel(name = "水分检测结果")
    @ApiModelProperty(value = "水分检测结果")
    private String moistureResult;

    @Excel(name = "呕吐毒素检测结果")
    @ApiModelProperty(value = "呕吐毒素检测结果")
    private String vomitResult;

    @Excel(name = "霉变检测结果")
    @ApiModelProperty(value = "霉变检测结果")
    private String mildewResult;

    @Excel(name = "赤霉素毒素检测结果")
    @ApiModelProperty(value = "赤霉素毒素检测结果")
    private String gibberellinsResult;

    @Excel(name = "其他质量检测结果信息")
    @ApiModelProperty(value = "其他质量检测结果信息")
    private String extResultInfo;

    @Excel(name = "质量检测人")
    @ApiModelProperty(value = "质量检测人")
    private String checkPerson;

    @Excel(name = "质量检测类型")
    @ApiModelProperty(value = "质量检测类型")
    private String checkType;

    @Excel(name = "质量检测单位编号")
    @ApiModelProperty(value = "质量检测单位编号")
    private Long checkCompanyId;

    @Excel(name = "质量检测单位名称")
    @ApiModelProperty(value = "质量检测单位名称")
    private String checkCompanyName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "质量检测日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "质量检测日期")
    private Date checkDate;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setContainerCodes(String containerCodes) {
        this.containerCodes = containerCodes;
    }

    public String getContainerCodes() {
        return containerCodes;
    }
    public void setMoistureResult(String moistureResult) {
        this.moistureResult = moistureResult;
    }

    public String getMoistureResult() {
        return moistureResult;
    }
    public void setVomitResult(String vomitResult) {
        this.vomitResult = vomitResult;
    }

    public String getVomitResult() {
        return vomitResult;
    }
    public void setMildewResult(String mildewResult) {
        this.mildewResult = mildewResult;
    }

    public String getMildewResult() {
        return mildewResult;
    }
    public void setGibberellinsResult(String gibberellinsResult) {
        this.gibberellinsResult = gibberellinsResult;
    }

    public String getGibberellinsResult() {
        return gibberellinsResult;
    }
    public void setExtResultInfo(String extResultInfo) {
        this.extResultInfo = extResultInfo;
    }

    public String getExtResultInfo() {
        return extResultInfo;
    }
    public void setCheckPerson(String checkPerson) {
        this.checkPerson = checkPerson;
    }

    public String getCheckPerson() {
        return checkPerson;
    }
    public void setCheckType(String checkType) {
        this.checkType = checkType;
    }

    public String getCheckType() {
        return checkType;
    }
    public void setCheckCompanyId(Long checkCompanyId) {
        this.checkCompanyId = checkCompanyId;
    }

    public Long getCheckCompanyId() {
        return checkCompanyId;
    }
    public void setCheckCompanyName(String checkCompanyName) {
        this.checkCompanyName = checkCompanyName;
    }

    public String getCheckCompanyName() {
        return checkCompanyName;
    }
    public void setCheckDate(Date checkDate) {
        this.checkDate = checkDate;
    }

    public Date getCheckDate() {
        return checkDate;
    }
    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("containerCodes", getContainerCodes())
            .append("moistureResult", getMoistureResult())
            .append("vomitResult", getVomitResult())
            .append("mildewResult", getMildewResult())
            .append("gibberellinsResult", getGibberellinsResult())
            .append("extResultInfo", getExtResultInfo())
            .append("checkPerson", getCheckPerson())
            .append("checkType", getCheckType())
            .append("checkCompanyId", getCheckCompanyId())
            .append("checkCompanyName", getCheckCompanyName())
            .append("checkDate", getCheckDate())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
