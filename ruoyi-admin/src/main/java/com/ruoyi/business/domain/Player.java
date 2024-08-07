package com.ruoyi.business.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 选手对象 tn_player
 *
 * @author hongru
 * @date 2024-08-07
 */
@ApiModel(value = "选手")
public class Player extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "选手id")
    private Long playerId;

    @Excel(name = "投票id")
    @ApiModelProperty(value = "投票id")
    private Long noteId;

    @Excel(name = "选手名称")
    @ApiModelProperty(value = "选手名称")
    private String playerName;

    @Excel(name = "联系方式")
    @ApiModelProperty(value = "联系方式")
    private String contract;

    @Excel(name = "选手图片")
    @ApiModelProperty(value = "选手图片")
    private String face;

    @Excel(name = "选手介绍")
    @ApiModelProperty(value = "选手介绍")
    private String introduce;

    @Excel(name = "选手状态: 0-正常;1-取消投票资格;2-禁止钻石投票;3-禁止普通投票")
    @ApiModelProperty(value = "选手状态: 0-正常;1-取消投票资格;2-禁止钻石投票;3-禁止普通投票")
    private String status;

    @Excel(name = "虚构投票")
    @ApiModelProperty(value = "虚构投票")
    private Double fakeNote;

    @Excel(name = "选手编号")
    @ApiModelProperty(value = "选手编号")
    private String playerNo;

    public void setPlayerId(Long playerId) {
        this.playerId = playerId;
    }

    public Long getPlayerId() {
        return playerId;
    }
    public void setNoteId(Long noteId) {
        this.noteId = noteId;
    }

    public Long getNoteId() {
        return noteId;
    }
    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public String getPlayerName() {
        return playerName;
    }
    public void setContract(String contract) {
        this.contract = contract;
    }

    public String getContract() {
        return contract;
    }
    public void setFace(String face) {
        this.face = face;
    }

    public String getFace() {
        return face;
    }
    public void setIntroduce(String introduce) {
        this.introduce = introduce;
    }

    public String getIntroduce() {
        return introduce;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
    public void setFakeNote(Double fakeNote) {
        this.fakeNote = fakeNote;
    }

    public Double getFakeNote() {
        return fakeNote;
    }
    public void setPlayerNo(String playerNo) {
        this.playerNo = playerNo;
    }

    public String getPlayerNo() {
        return playerNo;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("playerId", getPlayerId())
                .append("noteId", getNoteId())
                .append("playerName", getPlayerName())
                .append("contract", getContract())
                .append("face", getFace())
                .append("introduce", getIntroduce())
                .append("remark", getRemark())
                .append("status", getStatus())
                .append("fakeNote", getFakeNote())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("playerNo", getPlayerNo())
                .toString();
    }
}
