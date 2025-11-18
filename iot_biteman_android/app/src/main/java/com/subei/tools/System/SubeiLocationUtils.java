package com.subei.tools.System;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;

import androidx.core.app.ActivityCompat;

import com.subei.bt.data.Entity.DeviceLocation;
import com.subei.bt.data.SubeiDeviceInfo;

import java.util.List;

public class SubeiLocationUtils {

    private LocationManager locationManager;
    private String locationProvider;
    private Location location;

    private Context mContext;
    private String mDeviceImei;
    private String mDeviceLocation;


    private volatile static SubeiLocationUtils uniqueInstance;

    public static SubeiLocationUtils getInstance(Context context, String deviceImei) {
        //采用Double CheckLock(DCL)实现单例
        if (uniqueInstance == null) {
            synchronized (SubeiLocationUtils.class) {
                if (uniqueInstance == null) {
                    uniqueInstance = new SubeiLocationUtils();
                    uniqueInstance.mContext = context;
                    uniqueInstance.mDeviceImei = deviceImei;
                    uniqueInstance.getLocation();
                }
            }
        }
        return uniqueInstance;
    }

    private void getLocation() {

        //1.获取位置管理器
        locationManager = (LocationManager) mContext.getSystemService(Context.LOCATION_SERVICE);
        //2.获取位置提供器，GPS或是NetWork
        List<String> providers = locationManager.getProviders(true);

        if (providers.contains(LocationManager.GPS_PROVIDER)) {
            Log.d("location", "如果是GPS定位");
            locationProvider = LocationManager.GPS_PROVIDER;
        } else if (providers.contains(LocationManager.NETWORK_PROVIDER)) {
            Log.d("location", "如果是网络定位");
            locationProvider = LocationManager.NETWORK_PROVIDER;
        } else {
            Log.d("location", "没有可用的位置提供器");
            return;
        }

        // 需要检查权限,否则编译报错,想抽取成方法都不行,还是会报错。只能这样重复 code 了。
        if (Build.VERSION.SDK_INT >= 23 &&
                ActivityCompat.checkSelfPermission(mContext, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED &&
                ActivityCompat.checkSelfPermission(mContext, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            return;
        }
        if (ActivityCompat.checkSelfPermission(mContext, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(mContext, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            return;
        }

        if (locationProvider == null) return;
        Log.d("location", "检查权限ok");

        //3.获取上次的位置，一般第一次运行，此值为null
        Location location = locationManager.getLastKnownLocation(locationProvider);

        try {
            Thread.sleep(2000);
            location = locationManager.getLastKnownLocation(locationProvider);
            Thread.sleep(2000);
            location = locationManager.getLastKnownLocation(locationProvider);

        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        if (location != null) {
            setLocation(location);
            Log.d("location", "lat:" + location.getLatitude());
        }

        // 监视地理位置变化，第二个和第三个参数分别为更新的最短时间minTime和最短距离minDistace
        locationManager.requestLocationUpdates(locationProvider, 0, 0, locationListener);
    }

    private void setLocation(Location location) {

        if (location == null) return;

        try {

            String lat1 = String.format("%.6f", location.getLatitude());
            String lng1 = String.format("%.6f", location.getLatitude());

            String lat2 = "";
            String lng2 = "";

            if (this.location != null) {
                lat2 = String.format("%.6f", this.location.getLatitude());
                lng2 = String.format("%.6f", this.location.getLatitude());
            }

            if (lat1 != lat2 || lng1 != lng2) {

                this.location = location;
                String address = "纬度：" + location.getLatitude() + "经度：" + location.getLongitude();
                Log.d("location", address);

                //提交定位
                mDeviceLocation = location.getLongitude() + "," + location.getLatitude();
                if (!mDeviceLocation.equals("")) {
                    SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceLocation = mDeviceLocation;
                    DeviceLocation.Add(mContext, mDeviceImei, mDeviceLocation);
                }
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    //获取经纬度
    public Location showLocation() {
        return location;
    }

    //LocationListern监听器 参数：地理位置提供器、监听位置变化的时间间隔、位置变化的距离间隔、LocationListener监听器
    private LocationListener locationListener = new LocationListener() {

        /**
         * 当某个位置提供者的状态发生改变时
         */
        @Override
        public void onStatusChanged(String provider, int status, Bundle arg2) {
            Log.d("location", "onStatusChanged");
        }

        /**
         * 某个设备打开时
         */
        @Override
        public void onProviderEnabled(String provider) {
            Log.d("location", "onProviderEnabled");
        }

        /**
         * 某个设备关闭时
         */
        @Override
        public void onProviderDisabled(String provider) {
            Log.d("location", "onProviderDisabled");
        }

        /**
         * 手机位置发生变动
         */
        @Override
        public void onLocationChanged(Location location) {
            Log.d("location", "onLocationChanged");
            location.getAccuracy();//精确度
            setLocation(location);
        }
    };

    // 移除定位监听
    public void removeLocationUpdatesListener() {
        // 需要检查权限,否则编译不过
        if (Build.VERSION.SDK_INT >= 23 &&
                ActivityCompat.checkSelfPermission(mContext, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED &&
                ActivityCompat.checkSelfPermission(mContext, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            return;
        }
        if (locationManager != null) {
            uniqueInstance = null;
            locationManager.removeUpdates(locationListener);
        }
    }


}

