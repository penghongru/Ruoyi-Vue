package com.subei.bt.ui.deviceBt.data.DeviceUtils;

public class TaskDeviceRead {

    private volatile static TaskDeviceRead uniqueInstance;

    //采用Double CheckLock(DCL)实现单例
    public static TaskDeviceRead getInstance() {
        if (uniqueInstance == null) {
            synchronized (TaskDeviceRead.class) {
                if (uniqueInstance == null) {
                    uniqueInstance = new TaskDeviceRead();
                }
            }
        }
        return uniqueInstance;
    }


}
