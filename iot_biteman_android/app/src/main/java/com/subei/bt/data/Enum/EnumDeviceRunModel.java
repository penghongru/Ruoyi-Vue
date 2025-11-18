package com.subei.bt.data.Enum;

public enum EnumDeviceRunModel {

    Model1Hand("手动模式", 1),
    Model2Auto("自动模式", 2);

    // 成员变量
    private String name;
    private int index;

    // 构造方法
    private EnumDeviceRunModel(String name, int index) {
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
