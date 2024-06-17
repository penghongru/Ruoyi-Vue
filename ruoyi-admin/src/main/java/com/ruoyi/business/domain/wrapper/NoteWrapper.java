package com.ruoyi.business.domain.wrapper;

import com.ruoyi.business.domain.Note;
import com.ruoyi.common.utils.bean.BeanUtils;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;
import org.apache.poi.ss.formula.functions.Na;

@ApiModel
public class NoteWrapper extends Note {
    public NoteWrapper() {
    }

    public NoteWrapper(Note note) {
        BeanUtils.copyBeanProp(this, note);
    }

    @ApiModelProperty("总钻石")
    private double totalDiamond;

    @ApiModelProperty("今日投票")
    private double todayNote;

    @ApiModelProperty("今日金额")
    private double todayCash;

    @ApiModelProperty("总票数")
    private double totalNote;

    @ApiModelProperty("总真实得票")
    private double totalRealNote;

    public double getTotalDiamond() {
        return totalDiamond;
    }

    public void setTotalDiamond(double totalDiamond) {
        this.totalDiamond = totalDiamond;
    }

    public double getTodayNote() {
        return todayNote;
    }

    public void setTodayNote(double todayNote) {
        this.todayNote = todayNote;
    }

    public double getTodayCash() {
        return todayCash;
    }

    public void setTodayCash(double todayCash) {
        this.todayCash = todayCash;
    }

    public double getTotalNote() {
        return totalNote;
    }

    public void setTotalNote(double totalNote) {
        this.totalNote = totalNote;
    }

    public double getTotalRealNote() {
        return totalRealNote;
    }

    public void setTotalRealNote(double totalRealNote) {
        this.totalRealNote = totalRealNote;
    }
}
