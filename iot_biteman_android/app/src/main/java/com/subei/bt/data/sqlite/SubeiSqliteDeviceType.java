package com.subei.bt.data.sqlite;

import android.content.Context;

import com.subei.bt.data.EntityIot.DeviceType;
import com.subei.tools.SubeiDb.base.SubeiSqliteBase;

public class SubeiSqliteDeviceType extends SubeiSqliteBase {

    protected static String TAG = "设备分控";

    public SubeiSqliteDeviceType(Context context) {
        super(context, "t_device_type", DeviceType.class);
    }

}
