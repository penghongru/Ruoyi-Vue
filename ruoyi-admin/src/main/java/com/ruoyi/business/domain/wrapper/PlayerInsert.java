package com.ruoyi.business.domain.wrapper;

import com.ruoyi.business.domain.Player;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.utils.bean.BeanUtils;

import java.util.Date;

public class PlayerInsert extends Player {
    public PlayerInsert(Player player) {
        BeanUtils.copyBeanProp(this, player);
    }

    public PlayerInsert() {
    }
    private String insertType;

    public String getInsertType() {
        return insertType;
    }

    public void setInsertType(String insertType) {
        this.insertType = insertType;
    }
}
