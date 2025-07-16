package com.subei.bt.data.sqlite;

import android.content.Context;

import com.subei.bt.data.SubeiDeviceInfoBase;
import com.subei.tools.SubeiDb.base.SubeiSqliteBase;

public class SubeiSqliteDeviceBase extends SubeiSqliteBase {

    public SubeiSqliteDeviceBase(Context context) {
        super(context, "t_device", SubeiDeviceInfoBase.class);
    }

}
