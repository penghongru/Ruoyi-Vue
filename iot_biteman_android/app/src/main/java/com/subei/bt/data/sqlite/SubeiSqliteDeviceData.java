package com.subei.bt.data.sqlite;

import android.content.Context;

import com.subei.tools.SubeiDb.base.SubeiSqliteBase;

public class SubeiSqliteDeviceData extends SubeiSqliteBase {

    public <T> SubeiSqliteDeviceData(Context context,Class<T> tClass) {
        super(context, "t_device_data", tClass);
    }

}
