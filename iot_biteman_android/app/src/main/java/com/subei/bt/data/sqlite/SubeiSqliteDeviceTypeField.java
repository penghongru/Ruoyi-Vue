package com.subei.bt.data.sqlite;

import android.content.Context;

import com.subei.bt.data.EntityIot.DeviceTypeField;
import com.subei.tools.SubeiDb.base.SubeiSqliteBase;

public class SubeiSqliteDeviceTypeField extends SubeiSqliteBase {

    protected static String TAG = "设备分控";

    public SubeiSqliteDeviceTypeField(Context context) {
        super(context, "t_device_type_field", DeviceTypeField.class);
    }

}
