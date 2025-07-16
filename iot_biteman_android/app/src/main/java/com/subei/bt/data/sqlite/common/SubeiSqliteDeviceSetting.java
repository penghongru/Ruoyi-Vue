package com.subei.bt.data.sqlite.common;

import android.content.Context;

import com.subei.bt.data.Entity.DeviceSetting;
import com.subei.tools.SubeiDb.base.SubeiSqliteBase;

public class SubeiSqliteDeviceSetting extends SubeiSqliteBase {

    public static String TAG = "设备参数";

    public SubeiSqliteDeviceSetting(Context context) {
        super(context, "t_device_setting", DeviceSetting.class);
    }

}
