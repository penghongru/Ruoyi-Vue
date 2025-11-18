package com.subei.subei_iot.SubeiCamera.Enum;

public enum EnumCaptureState {

    STATE_PREVIEW("显示相机预览", 0),
    //
    STATE_WAITING_LOCK("焦点锁定中", 1),
    //
    STATE_WAITING_PRE_CAPTURE("拍照中", 2),
    //
    STATE_WAITING_NON_PRE_CAPTURE("其它状态", 3),
    //
    STATE_PICTURE_TAKEN("拍照完毕", 4);

    // 成员变量
    private String name;
    private int index;

    // 构造方法
    private EnumCaptureState(String name, int index) {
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
