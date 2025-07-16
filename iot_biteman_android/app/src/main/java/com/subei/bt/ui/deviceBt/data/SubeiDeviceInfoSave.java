package com.subei.bt.ui.deviceBt.data;

import android.content.Context;

import com.subei.bt.data.SubeiDeviceInfo;
import com.subei.bt.data.Entity.DeviceSetting;
import com.subei.bt.data.eventBus.EventBusDefault;
import com.subei.bt.data.eventBus.EventMessage;
import com.subei.bt.data.sqlite.common.SubeiSqliteDeviceSetting;
import com.subei.subei_tools.common.SubeiReturnMessage;

import org.greenrobot.eventbus.EventBus;

public class SubeiDeviceInfoSave {

    //保存设置
    public static SubeiReturnMessage SaveSetting(Context context) {

        SubeiSqliteDeviceSetting subeiSqliteDeviceSetting = new SubeiSqliteDeviceSetting(context);

        try {

            subeiSqliteDeviceSetting.AddOrUpdate(SubeiDeviceInfo.getInstance().deviceInfoSettings);

            EventMessage message = new EventMessage(EventBusDefault.IotUpdateInfoSetting, "");
            EventBus.getDefault().post(message);

            return SubeiReturnMessage.GetInfoOk("");
        } catch (Exception ex) {
            return SubeiReturnMessage.GetInfoError(ex.getMessage());
        } finally {
            SubeiDeviceInfo.getInstance().deviceInfoSettings = DeviceSetting.GetRows();
        }
    }

}
