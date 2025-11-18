package com.subei.bt.data.sqlite;

import android.content.Context;

import com.subei.bt.data.EntityIot.DeviceTapField;
import com.subei.tools.SubeiDb.base.SubeiSqliteBase;

public class SubeiSqliteDeviceTapField extends SubeiSqliteBase {

    protected static String TAG = "设备分控";

    public SubeiSqliteDeviceTapField(Context context) {
        super(context, "t_device_tap_field", DeviceTapField.class);
    }

}
