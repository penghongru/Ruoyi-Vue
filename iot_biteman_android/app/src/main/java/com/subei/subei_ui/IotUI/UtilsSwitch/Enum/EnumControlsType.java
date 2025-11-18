package com.subei.subei_ui.IotUI.UtilsSwitch.Enum;

public enum EnumControlsType {

    TextView("文本框", 10),
    EditText("编辑框",11),
    ButtonSwitch("开关按纽", 30),
    ButtonImage("图片按纽", 40),
    DataField("数据控件", 60);

    // 成员变量
    private String name;
    private int index;

    // 构造方法
    private EnumControlsType(String name, int index) {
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
