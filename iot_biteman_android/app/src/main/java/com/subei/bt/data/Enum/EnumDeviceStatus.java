package com.subei.bt.data.Enum;

public enum EnumDeviceStatus {

    Status0offLine("离线", 0),
    Status1Fee("停止", 1),
    Status2Run("运行", 2),
    Status3Err("异常", 3);

    // 成员变量
    private String name;
    private int index;

    // 构造方法
    private EnumDeviceStatus(String name, int index) {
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
