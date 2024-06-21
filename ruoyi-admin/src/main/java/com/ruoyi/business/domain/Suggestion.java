package com.ruoyi.business.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 投诉对象 tn_suggestion
 * 
 * @author hongru
 * @date 2024-06-21
 */
@ApiModel(value = "投诉")
public class Suggestion extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "投诉id")
    private Long suggestionId;

    @Excel(name = "联系方式")
    @ApiModelProperty(value = "联系方式")
    private String contract;

    @Excel(name = "投诉内容")
    @ApiModelProperty(value = "投诉内容")
    private String content;

    public void setSuggestionId(Long suggestionId) {
        this.suggestionId = suggestionId;
    }

    public Long getSuggestionId() {
        return suggestionId;
    }
    public void setContract(String contract) {
        this.contract = contract;
    }

    public String getContract() {
        return contract;
    }
    public void setContent(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("suggestionId", getSuggestionId())
            .append("contract", getContract())
            .append("content", getContent())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
