package com.subei.bt.data.Enum;

public enum EnumDeviceWarnStatus {

    Status1Start("报警中", 1),
    Status2End("结束", 2),;

    // 成员变量
    private String name;
    private int index;

    // 构造方法
    private EnumDeviceWarnStatus(String name, int index) {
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
