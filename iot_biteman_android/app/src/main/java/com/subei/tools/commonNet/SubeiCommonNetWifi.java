package com.subei.tools.commonNet;

import static android.content.Context.WIFI_SERVICE;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;

import com.subei.bt.data.SubeiDeviceInfo;

public class SubeiCommonNetWifi {


    /**
     * 判断是否wifi连接
     *
     * @param context context
     * @return true/false
     */
    public static synchronized boolean isWifiConnected(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        if (connectivityManager != null) {
            NetworkInfo networkInfo = connectivityManager.getActiveNetworkInfo();
            if (networkInfo != null) {
                int networkInfoType = networkInfo.getType();
                if (networkInfoType == ConnectivityManager.TYPE_WIFI || networkInfoType == ConnectivityManager.TYPE_ETHERNET) {
                    return networkInfo.isConnected();
                }
            }
        }
        return false;
    }

    /**
     * 获取当前网络连接的信号强度
     *
     * @param context context
     * @return int
     */
    public static void getNetworkWifiRssi(Context context) {

        if (!isWifiConnected(context)) {
            return;
        }

        // Wifi的连接速度及信号强度：
        try {
            WifiManager wifiManager = null;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                wifiManager = (WifiManager) context.getSystemService(WIFI_SERVICE);
                // WifiInfo wifiInfo = wifiManager.getConnectionInfo();
                WifiInfo info = wifiManager.getConnectionInfo();
                if (info.getBSSID() != null) {
                    // 链接信号强度
                    int strength = WifiManager.calculateSignalLevel(info.getRssi(), 5);
                    // 链接速度
                    int speed = info.getLinkSpeed();
                    // 链接速度单位
                    String units = WifiInfo.LINK_SPEED_UNITS;
                    // Wifi源名称
                    String ssid = info.getSSID();
                    //
                    SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceRssi = info.getRssi() + "";
                }
            }
        } catch (Exception ex) {
        }
    }


}
