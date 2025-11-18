package com.subei.bt.data.Enum;

public enum EnumDeviceType {

    TypeDevice01("水肥机一", 11), TypeDevice01t03("水肥机三", 13);

    // 成员变量
    private String name;
    private int index;

    // 构造方法
    private EnumDeviceType(String name, int index) {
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
