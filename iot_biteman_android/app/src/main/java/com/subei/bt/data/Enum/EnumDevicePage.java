package com.subei.bt.data.Enum;

public enum EnumDevicePage {

     form_index("form_index", 1), form_indexTest("form_indexTest", 9), form_Home("form_Home", 2), form_banner("form_banner", 3);

    // 成员变量
    private String name;
    private int index;

    // 构造方法
    private EnumDevicePage(String name, int index) {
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
