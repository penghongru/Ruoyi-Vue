package com.subei.bt.data.Enum;

public enum EnumTaskStatus {

    status1todo("待执行",1),

    status2doing("执行中",2),

    status3Finish("执行完成",3),

    status4Err("执行出错",4),

    status9Cancel("已取消",9);

    // 成员变量
    private String name;
    private int index;

    // 构造方法
    private EnumTaskStatus(String name, int index) {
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
