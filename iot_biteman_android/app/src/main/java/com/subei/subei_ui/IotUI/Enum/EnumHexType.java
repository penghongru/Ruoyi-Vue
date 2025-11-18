package com.subei.subei_ui.IotUI.Enum;

public enum EnumHexType {

    Int("整数", 1),
    Int1("整数带负", 2),
    Float("浮点", 3),
    Str("字符串", 10),
    StrAscii("字符串Ascii", 11),
    Str2("字符串二进制", 12);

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
