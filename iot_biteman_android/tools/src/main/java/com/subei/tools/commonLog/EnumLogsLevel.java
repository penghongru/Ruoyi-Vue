package com.subei.tools.commonLog;

public enum EnumLogsLevel {

    d("debug", 0),
    i("info", 1),
    w("warn", 2),
    e("err", 3);

    // 成员变量
    private String name;
    private int index;

    // 构造方法
    private EnumLogsLevel(String name, int index) {
        this.name = name;
        this.index = index;
    }

    //覆盖方法
    @Override
    public String toString() {
        return this.name;
    }

    public int getIndex() {
        return index;
    }

    public String getName() {
        return name;
    }
}
