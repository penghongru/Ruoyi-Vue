package com.subei.tools.SubeiTask.Enum;

public enum EnumTaskType {

     Time("Time", 1), Qty("Qty", 2);

    // 成员变量
    private String name;
    private int index;

    // 构造方法
    private EnumTaskType(String name, int index) {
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
