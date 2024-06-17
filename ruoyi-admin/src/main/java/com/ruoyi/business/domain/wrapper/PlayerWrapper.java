package com.ruoyi.business.domain.wrapper;

import com.ruoyi.business.domain.Player;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.utils.bean.BeanUtils;

public class PlayerWrapper extends Player {
    public PlayerWrapper(Player player) {
        BeanUtils.copyBeanProp(this, player);
    }

    public PlayerWrapper() {
    }

    @Excel(name = "真实得票")
    private double realNote;

    public double getRealNote() {
        return realNote;
    }

    public void setRealNote(double realNote) {
        this.realNote = realNote;
    }
}
