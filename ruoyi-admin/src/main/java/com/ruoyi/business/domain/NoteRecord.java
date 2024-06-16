package com.ruoyi.business.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 投票记录对象 tn_note_record
 *
 * @author hongru
 * @date 2024-06-16
 */
@ApiModel(value = "投票记录")
public class NoteRecord extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "记录id")
    private Long recordId;

    @Excel(name = "选手id")
    @ApiModelProperty(value = "选手id")
    private Long playerId;

    @Excel(name = "投票id")
    @ApiModelProperty(value = "投票id")
    private Long noteId;

    @Excel(name = "用户id")
    @ApiModelProperty(value = "用户id")
    private Long customerId;

    @Excel(name = "选手名称")
    @ApiModelProperty(value = "选手名称")
    private String playerName;

    @Excel(name = "投票名称")
    @ApiModelProperty(value = "投票名称")
    private String noteName;

    @Excel(name = "钻石")
    @ApiModelProperty(value = "钻石")
    private Long diamondCount;

    @Excel(name = "微信订单号")
    @ApiModelProperty(value = "微信订单号")
    private String wechatOrderId;

    @Excel(name = "IP")
    @ApiModelProperty(value = "IP")
    private String ip;

    @Excel(name = "支付状态: 0-未支付;1-已支付")
    @ApiModelProperty(value = "支付状态: 0-未支付;1-已支付")
    private String status;

    public void setRecordId(Long recordId) {
        this.recordId = recordId;
    }

    public Long getRecordId() {
        return recordId;
    }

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

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setNoteName(String noteName) {
        this.noteName = noteName;
    }

    public String getNoteName() {
        return noteName;
    }

    public void setDiamondCount(Long diamondCount) {
        this.diamondCount = diamondCount;
    }

    public Long getDiamondCount() {
        return diamondCount;
    }

    public void setWechatOrderId(String wechatOrderId) {
        this.wechatOrderId = wechatOrderId;
    }

    public String getWechatOrderId() {
        return wechatOrderId;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public String getIp() {
        return ip;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("recordId", getRecordId())
                .append("playerId", getPlayerId())
                .append("noteId", getNoteId())
                .append("customerId", getCustomerId())
                .append("playerName", getPlayerName())
                .append("noteName", getNoteName())
                .append("diamondCount", getDiamondCount())
                .append("wechatOrderId", getWechatOrderId())
                .append("ip", getIp())
                .append("status", getStatus())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
