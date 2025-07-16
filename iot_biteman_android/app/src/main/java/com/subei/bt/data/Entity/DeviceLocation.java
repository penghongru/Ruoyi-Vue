package com.subei.bt.data.Entity;

import android.content.Context;

import com.subei.bt.data.sqlite.common.SubeiSqliteDeviceLocation;

import java.text.SimpleDateFormat;
import java.util.Date;


//设备定位
public class DeviceLocation {

    public int ID = 0;
    public String LocationDate = "";
    public String LocationImei = "";
    public String LocationPoint = "";

    //添加
    public static void Add(Context mContext, String Imei, String Location) {

        //日期
        Date date = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String LocationDate = sdf.format(date);

        DeviceLocation o = new DeviceLocation();
        o.LocationDate = LocationDate;
        o.LocationImei = Imei;
        o.LocationPoint = Location;

        SubeiSqliteDeviceLocation dbHelper = new SubeiSqliteDeviceLocation(mContext);
        dbHelper.AddOrUpdate(o);
    }

}
