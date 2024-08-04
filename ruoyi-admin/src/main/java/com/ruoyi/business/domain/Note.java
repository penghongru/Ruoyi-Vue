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
 * 投票对象 tn_note
 *
 * @author hongru
 * @date 2024-08-01
 */
@ApiModel(value = "投票")
public class Note extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "投票id")
    private Long noteId;

    @Excel(name = "轮播图")
    @ApiModelProperty(value = "轮播图")
    private String banner;

    @Excel(name = "标题")
    @ApiModelProperty(value = "标题")
    private String title;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "报名开始时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "报名开始时间")
    private Date joinStartDate;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "报名结束时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "报名结束时间")
    private Date joinEndDate;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "投票开始时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "投票开始时间")
    private Date noteStartDate;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "投票结束时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "投票结束时间")
    private Date noteEndDate;

    @Excel(name = "每人最多投票数量")
    @ApiModelProperty(value = "每人最多投票数量")
    private Long personNoteMaxCount;

    @Excel(name = "每人每天最多投票数量")
    @ApiModelProperty(value = "每人每天最多投票数量")
    private Long personDayNoteMaxCount;

    @Excel(name = "每人对一选手最多投票数量")
    @ApiModelProperty(value = "每人对一选手最多投票数量")
    private Long personOneNoteMaxCount;

    @Excel(name = "报名是否需要审核: 0-不需要;1-需要")
    @ApiModelProperty(value = "报名是否需要审核: 0-不需要;1-需要")
    private String needSure;

    @Excel(name = "公告内容")
    @ApiModelProperty(value = "公告内容")
    private String notice;

    @Excel(name = "投票内容介绍")
    @ApiModelProperty(value = "投票内容介绍")
    private String introduce;

    @Excel(name = "奖品设置")
    @ApiModelProperty(value = "奖品设置")
    private String prizeSet;

    @Excel(name = "排序权重")
    @ApiModelProperty(value = "排序权重")
    private Long sortWeight;

    @Excel(name = "是否自动增长: 0-不自动;1-自动")
    @ApiModelProperty(value = "是否自动增长: 0-不自动;1-自动")
    private String isAuto;

    @Excel(name = "是否可访问: 0-可访问;1-不可访问")
    @ApiModelProperty(value = "是否可访问: 0-可访问;1-不可访问")
    private String isVisible;

    @Excel(name = "业务员ID")
    @ApiModelProperty(value = "业务员ID")
    private Long businessId;

    @Excel(name = "业务员名称")
    @ApiModelProperty(value = "业务员名称")
    private String businessName;

    @Excel(name = "录单员id")
    @ApiModelProperty(value = "录单员id")
    private Long recordId;

    @Excel(name = "录单员名称")
    @ApiModelProperty(value = "录单员名称")
    private String recordName;

    public void setNoteId(Long noteId) {
        this.noteId = noteId;
    }

    public Long getNoteId() {
        return noteId;
    }
    public void setBanner(String banner) {
        this.banner = banner;
    }

    public String getBanner() {
        return banner;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
    public void setJoinStartDate(Date joinStartDate) {
        this.joinStartDate = joinStartDate;
    }

    public Date getJoinStartDate() {
        return joinStartDate;
    }
    public void setJoinEndDate(Date joinEndDate) {
        this.joinEndDate = joinEndDate;
    }

    public Date getJoinEndDate() {
        return joinEndDate;
    }
    public void setNoteStartDate(Date noteStartDate) {
        this.noteStartDate = noteStartDate;
    }

    public Date getNoteStartDate() {
        return noteStartDate;
    }
    public void setNoteEndDate(Date noteEndDate) {
        this.noteEndDate = noteEndDate;
    }

    public Date getNoteEndDate() {
        return noteEndDate;
    }
    public void setPersonNoteMaxCount(Long personNoteMaxCount) {
        this.personNoteMaxCount = personNoteMaxCount;
    }

    public Long getPersonNoteMaxCount() {
        return personNoteMaxCount;
    }
    public void setPersonDayNoteMaxCount(Long personDayNoteMaxCount) {
        this.personDayNoteMaxCount = personDayNoteMaxCount;
    }

    public Long getPersonDayNoteMaxCount() {
        return personDayNoteMaxCount;
    }
    public void setPersonOneNoteMaxCount(Long personOneNoteMaxCount) {
        this.personOneNoteMaxCount = personOneNoteMaxCount;
    }

    public Long getPersonOneNoteMaxCount() {
        return personOneNoteMaxCount;
    }
    public void setNeedSure(String needSure) {
        this.needSure = needSure;
    }

    public String getNeedSure() {
        return needSure;
    }
    public void setNotice(String notice) {
        this.notice = notice;
    }

    public String getNotice() {
        return notice;
    }
    public void setIntroduce(String introduce) {
        this.introduce = introduce;
    }

    public String getIntroduce() {
        return introduce;
    }
    public void setPrizeSet(String prizeSet) {
        this.prizeSet = prizeSet;
    }

    public String getPrizeSet() {
        return prizeSet;
    }
    public void setSortWeight(Long sortWeight) {
        this.sortWeight = sortWeight;
    }

    public Long getSortWeight() {
        return sortWeight;
    }
    public void setIsAuto(String isAuto) {
        this.isAuto = isAuto;
    }

    public String getIsAuto() {
        return isAuto;
    }
    public void setIsVisible(String isVisible) {
        this.isVisible = isVisible;
    }

    public String getIsVisible() {
        return isVisible;
    }
    public void setBusinessId(Long businessId) {
        this.businessId = businessId;
    }

    public Long getBusinessId() {
        return businessId;
    }
    public void setBusinessName(String businessName) {
        this.businessName = businessName;
    }

    public String getBusinessName() {
        return businessName;
    }
    public void setRecordId(Long recordId) {
        this.recordId = recordId;
    }

    public Long getRecordId() {
        return recordId;
    }
    public void setRecordName(String recordName) {
        this.recordName = recordName;
    }

    public String getRecordName() {
        return recordName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("noteId", getNoteId())
                .append("banner", getBanner())
                .append("title", getTitle())
                .append("joinStartDate", getJoinStartDate())
                .append("joinEndDate", getJoinEndDate())
                .append("noteStartDate", getNoteStartDate())
                .append("noteEndDate", getNoteEndDate())
                .append("personNoteMaxCount", getPersonNoteMaxCount())
                .append("personDayNoteMaxCount", getPersonDayNoteMaxCount())
                .append("personOneNoteMaxCount", getPersonOneNoteMaxCount())
                .append("needSure", getNeedSure())
                .append("notice", getNotice())
                .append("introduce", getIntroduce())
                .append("prizeSet", getPrizeSet())
                .append("remark", getRemark())
                .append("sortWeight", getSortWeight())
                .append("isAuto", getIsAuto())
                .append("isVisible", getIsVisible())
                .append("businessId", getBusinessId())
                .append("businessName", getBusinessName())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("recordId", getRecordId())
                .append("recordName", getRecordName())
                .toString();
    }
}
