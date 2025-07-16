package com.subei.subei_ui.IotUI.UtilsSwitch.Enum;

public enum EnumHexType {

    String("字符", 10),
    StringAscii("Ascii", 11),
    String2("位序", 12),
    Int("整数",20),
    Int_signed("整数-带符号", 21),
    Float("浮点", 22);

    // 成员变量
    private String name;
    private int index;

    // 构造方法
    private EnumHexType(String name, int index) {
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
