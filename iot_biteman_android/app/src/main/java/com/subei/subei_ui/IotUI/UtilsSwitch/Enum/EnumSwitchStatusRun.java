package com.subei.subei_ui.IotUI.UtilsSwitch.Enum;

public enum EnumSwitchStatusRun {

    Status1Free("空闲", 1),
    Status2Run("运行", 2),
    StatusStart("开启中", 10),
    StatusStartOk("开启完成", 11),
    StatusEnd("关闭中", 20),
    StatusEndOk("关闭完成", 21);

    // 成员变量
    private String name;
    private int index;

    // 构造方法
    private EnumSwitchStatusRun(String name, int index) {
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
