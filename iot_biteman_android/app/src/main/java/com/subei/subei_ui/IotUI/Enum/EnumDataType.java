package com.subei.subei_ui.IotUI.Enum;

public enum EnumDataType {

    String("字符串", 1),
    Number("数字", 2),
    Date("日期", 3),
    Switch("开关", 10),
    Status("状态", 11),
    AttachPhoto("图片", 50),
    AttachFile("文件", 51);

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
