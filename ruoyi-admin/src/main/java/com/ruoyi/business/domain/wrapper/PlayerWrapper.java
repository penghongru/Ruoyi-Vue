package com.ruoyi.business.domain.wrapper;

import com.ruoyi.business.domain.Player;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.utils.bean.BeanUtils;

import java.util.Date;

public class PlayerWrapper extends Player {
    public PlayerWrapper(Player player) {
        BeanUtils.copyBeanProp(this, player);
    }

    public PlayerWrapper() {
    }

    @Excel(name = "真实得票")
    private double realNote;

    private double totalDiamond;

    private double todayDiamond;

    private String payStatus;
    private Date payDate;
    private Long payDiamond;

    public String getPayStatus() {
        return payStatus;
    }

    public void setPayStatus(String payStatus) {
        this.payStatus = payStatus;
    }

    public Date getPayDate() {
        return payDate;
    }

    public void setPayDate(Date payDate) {
        this.payDate = payDate;
    }

    public double getRealNote() {
        return realNote;
    }

    public void setRealNote(double realNote) {
        this.realNote = realNote;
    }

    public double getTotalDiamond() {
        return totalDiamond;
    }

    public void setTotalDiamond(double totalDiamond) {
        this.totalDiamond = totalDiamond;
    }

    public double getTodayDiamond() {
        return todayDiamond;
    }

    public void setTodayDiamond(double todayDiamond) {
        this.todayDiamond = todayDiamond;
    }

    public Long getPayDiamond() {
        return payDiamond;
    }

    public void setPayDiamond(Long payDiamond) {
        this.payDiamond = payDiamond;
    }
}
