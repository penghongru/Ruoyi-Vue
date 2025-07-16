package com.subei.bt.data.sqlite;

import android.content.Context;

import com.subei.bt.data.EntityIot.DeviceWarns;
import com.subei.tools.SubeiDb.base.SubeiSqliteBase;

public class SubeiSqliteDeviceWarn extends SubeiSqliteBase {

    protected static String TAG = "设备分控";

    public SubeiSqliteDeviceWarn(Context context) {
        super(context, "t_device_warn", DeviceWarns.Item.class);
    }

}
