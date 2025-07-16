package com.subei.bt.data.sqlite;

import android.content.Context;

import com.subei.bt.data.EntityIot.DeviceTaps;
import com.subei.tools.SubeiDb.base.SubeiSqliteBase;

public class SubeiSqliteDeviceTap extends SubeiSqliteBase {

    protected static String TAG = "设备分控";

    public SubeiSqliteDeviceTap(Context context) {
        super(context, "t_device_tap", DeviceTaps.Item.class);
    }

}
