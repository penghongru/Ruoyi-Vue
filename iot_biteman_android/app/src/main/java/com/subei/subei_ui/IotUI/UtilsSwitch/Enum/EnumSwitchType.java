package com.subei.subei_ui.IotUI.UtilsSwitch.Enum;

public enum EnumSwitchType {

     Normal("普通按纽", 1), CountTime("倒计时", 2), CountQty("倒计数", 3), CountQtyFeed("倒计数-施肥", 4);

    // 成员变量
    private String name;
    private int index;

    // 构造方法
    private EnumSwitchType(String name, int index) {
        this.name = name;
        this.index = index;
    }

    //覆盖方法
    @Override
    public String toString() {
        return this.index + "_" + this.name;
    }

    public int getIndex() {
        return index;
    }

    public String getName() {
        return name;
    }
}
