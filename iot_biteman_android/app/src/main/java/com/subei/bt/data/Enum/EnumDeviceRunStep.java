package com.subei.bt.data.Enum;

public enum EnumDeviceRunStep {

    Step0None("无", 0),
    Step1Water("1注水", 1),
    Step2WaterStir("2搅拌", 2),
    Step3Feed("3施肥", 3),
    Step4FeedClear("4清洗", 4);

    // 成员变量
    private String name;
    private int index;

    // 构造方法
    private EnumDeviceRunStep(String name, int index) {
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
