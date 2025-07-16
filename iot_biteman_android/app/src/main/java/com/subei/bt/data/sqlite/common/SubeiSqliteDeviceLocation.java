package com.subei.bt.data.sqlite.common;

import android.content.Context;

import com.subei.bt.api.SubeiAjaxIot;
import com.subei.tools.SubeiDb.base.SubeiSqliteBase;
import com.subei.subei_tools.common.SubeiReturnMessage;
import com.subei.subei_tools.commonLog.SubeiLogs;
import com.subei.bt.data.Entity.DeviceLocation;

import java.util.ArrayList;
import java.util.List;

public class SubeiSqliteDeviceLocation extends SubeiSqliteBase {


    public static String TAG = "设备定位";

    public SubeiSqliteDeviceLocation(Context context) {
        super(context,  "t_device_location", DeviceLocation.class);
    }

    //定位记录-查询
    public void upload() {

        List<DeviceLocation> listLocations = new ArrayList<>();

        try {

            String sql = "select * from " + tableName + " limit 0,100";
            listLocations= GetRows(DeviceLocation.class);

            int count = listLocations.size();
            if (count == 0) return;

            SubeiLogs.e(tableName, "需要上传定位个数" + count + "个");

            SubeiReturnMessage ret = SubeiAjaxIot.DevicePostLocationJson(listLocations);
            if (ret.Status) {
                deleteBatch(listLocations.get(count - 1).ID);
            }

        } catch (Exception ex) {
            SubeiLogs.e(tableName, "上传定位记录失败---" + ex.getMessage());
        }

    }

}
