package com.subei.subei_ui.IotUI.UtilsSwitch.Enum;

public enum EnumControlsAlign {

     Left("Left", 1), Center("Center", 2), Right("Right", 3);

    // 成员变量
    private String name;
    private int index;

    // 构造方法
    private EnumControlsAlign(String name, int index) {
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
