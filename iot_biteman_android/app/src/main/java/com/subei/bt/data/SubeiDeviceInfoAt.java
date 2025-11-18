package com.subei.bt.data;


import com.subei.IotApplication;
import com.subei.subei_ui.IotUI.UtilsSwitch.SubeiSwitchListOn;
import com.subei.bt.data.sqlite.SubeiSqliteDeviceBase;

//设备数据
public class SubeiDeviceInfoAt {

    public SubeiSwitchListOn switchListOn = new SubeiSwitchListOn();
    public void SetSwitch(int switchNo, String switchName, String switchType, boolean status,int time,double qty) {

        try {
            if (status) {
                switchListOn.SwitchOn(switchNo + "", switchName, switchType,time,qty);
            } else {
                switchListOn.SwitchOff(switchNo + "");
            }
            SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceSwitchOns = switchListOn.SiwtchGet();
            SubeiSqliteDeviceBase subeiSqliteDeviceBase = new SubeiSqliteDeviceBase(IotApplication.mContext);
            subeiSqliteDeviceBase.AddOrUpdate(SubeiDeviceInfo.getInstance().deviceInfoBase);
        } catch (Exception ex) {
        }

        if (switchNo < 0) return;

    }

}