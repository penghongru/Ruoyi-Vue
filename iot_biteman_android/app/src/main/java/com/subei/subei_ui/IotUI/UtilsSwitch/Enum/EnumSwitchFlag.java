package com.subei.subei_ui.IotUI.UtilsSwitch.Enum;

public enum EnumSwitchFlag {

     Flag1("单继电器", 1), Flag2("双继电器", 2);

    // 成员变量
    private String name;
    private int index;

    // 构造方法
    private EnumSwitchFlag(String name, int index) {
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
