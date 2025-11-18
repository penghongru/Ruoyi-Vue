package com.subei.subei_ui.IotUI.UtilsSwitch.Enum;

public enum EnumDataType {

    Qty("数量", 10),
    QtyTotal("累计数量",11),
    Strings("文本", 30),
    Switchs("开关", 31);

    // 成员变量
    private String name;
    private int index;

    // 构造方法
    private EnumDataType(String name, int index) {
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
