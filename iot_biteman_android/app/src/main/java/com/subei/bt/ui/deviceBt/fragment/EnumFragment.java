package com.subei.bt.ui.deviceBt.fragment;

public enum EnumFragment {

    fragmentHome1("fragmentHome1", 1),
    fragmentHome2Hard("fragmentHome2Hard", 2),
    fragmentHome3Temp("fragmentHome3Temp", 3),
    fragmentHome4Work("fragmentHome4Work", 4),
    fragmentHome5setting("fragmentHome5setting", 5),
    fragmentHome6export("fragmentHome6export", 6);

    // 成员变量
    private String name;
    private int index;

    // 构造方法
    private EnumFragment(String name, int index) {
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
