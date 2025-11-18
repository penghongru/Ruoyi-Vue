package com.subei.bt.api;


import static com.subei.tools.common.SubeiCommon.Setting.GetLocalIpAddress;

import android.util.Log;

import com.subei.IotApplication;
import com.subei.bt.data.Entity.DeviceLocation;
import com.subei.bt.data.EntityIot.input.inputPostnfo;
import com.subei.tools.SubeiAjax.SubeiHttp;
import com.subei.tools.common.SubeiCommon;
import com.subei.tools.common.SubeiCommonJson;
import com.subei.tools.common.SubeiReturnMessage;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.List;

public class SubeiAjaxIot {

    static String TAG = "网络操作";
    static String BaseUrl_Base = SubeiCommon.HOST + "/";

    //设备签到
    public static SubeiReturnMessage DeviceIotReg(String DeviceImei, String DeviceLocation, String DeviceVersion, String DeviceVersionSCM) {

        try {

            JSONObject jo = new JSONObject();
            jo.put("deviceType", IotApplication.mContext.getPackageName());
            jo.put("deviceTypeSub", "00000000");
            jo.put("deviceNumber", DeviceImei);
            jo.put("deviceVersion", DeviceVersion);
            jo.put("deviceVersionSCM", DeviceVersionSCM);
            jo.put("devicePackage", IotApplication.mContext.getPackageName());
            jo.put("deviceIp", GetLocalIpAddress());

            String url = BaseUrl_Base + "DeviceAliyun/DeviceReg";
            String rettext = SubeiHttp.HttpPostJson(url, jo.toString());
            Log.d(TAG, "设备注册===结果---" + rettext);

            SubeiReturnMessage ret = SubeiReturnMessage.GetInfo(rettext);
            return ret;

        } catch (Exception ex) {
            SubeiReturnMessage ret = SubeiReturnMessage.GetInfoError(ex.getMessage());
            return ret;
        }
    }

    //设备签到
    public static SubeiReturnMessage DeviceSign(String DeviceImei, String DeviceVer, String DeviceLocation, String DeviceCcid, String DevicePname) {

        try {

            JSONObject jo = new JSONObject();
            jo.put("deviceType", IotApplication.mContext.getPackageName());
            jo.put("deviceImei", DeviceImei);
            jo.put("deviceVer", DeviceVer);
            jo.put("deviceLocation", DeviceLocation);
            jo.put("deviceCcid", DeviceCcid);
            jo.put("deviceName", DevicePname);

            String url = BaseUrl_Base + "DeviceBase/DeviceSign";
            String rettext = SubeiHttp.HttpPostJson(url, jo.toString());
            Log.i(TAG, "设备签到S===链接---" + url + " " + jo.toString());
            Log.i(TAG, "设备签到R===结果---" + rettext);

            SubeiReturnMessage ret = SubeiReturnMessage.GetInfo(rettext);
            return ret;

        } catch (Exception ex) {
            SubeiReturnMessage ret = SubeiReturnMessage.GetInfoError(ex.getMessage());
            return ret;
        }
    }

    //设备心跳
    public static SubeiReturnMessage DeviceHeart(String DeviceImei, String JsonData, String JsonDataSetting, String JsonDataSwitch, String DeviceLocation) {

        try {

            JSONObject jo = new JSONObject();
            jo.put("deviceImei", DeviceImei);
            jo.put("deviceLocation", DeviceLocation);
            jo.put("deviceData", JsonData);
            jo.put("deviceDataSetting", JsonDataSetting);
            jo.put("deviceDataSwitch", JsonDataSwitch);

            String url = BaseUrl_Base + "DeviceBase/DeviceHeartBeat";
            String rettext = SubeiHttp.HttpPostJson(url, jo.toString());
            Log.i(TAG, "设备心跳S===链接---" + url + " " + jo.toString());
            Log.i(TAG, "设备心跳R===结果---" + rettext);

            SubeiReturnMessage ret = SubeiReturnMessage.GetInfo(rettext);
            return ret;

        } catch (Exception ex) {
            SubeiReturnMessage ret = SubeiReturnMessage.GetInfoError(ex.getMessage());
            return ret;
        }
    }

    //设备定位上传
    public static SubeiReturnMessage DevicePostLocationJson(List<DeviceLocation> locations) {

        try {

            if (locations == null || locations.size() == 0) {
                SubeiReturnMessage ret = SubeiReturnMessage.GetInfoError("没有定位");
                return ret;
            }

            JSONArray json = new JSONArray();
            for (DeviceLocation location : locations) {
                JSONObject jo = new JSONObject();
                jo.put("LocationImei", location.LocationImei);
                jo.put("LocationPoint", location.LocationPoint);
                jo.put("LocationDate", location.LocationDate);
                json.put(jo);
            }

            String url = BaseUrl_Base + "DeviceBase/DevicePostLocationJson";
            String rettext = SubeiHttp.HttpPostJson(url, json.toString());
            Log.d(TAG, "上报定位===成功---" + rettext);

            SubeiReturnMessage ret = SubeiReturnMessage.GetInfo(rettext);
            return ret;

        } catch (Exception ex) {
            SubeiReturnMessage ret = SubeiReturnMessage.GetInfoError(ex.getMessage());
            Log.d(TAG, "上报定位===失败---" + ex.getMessage());
            return ret;
        }
    }

    //设备上报
    static SubeiReturnMessage DevicePost(String Imei, String info) {

        try {

            Log.i(TAG, "设备上报文本---" + info);

            String url = BaseUrl_Base + "DeviceIot/DevicePost?imei=" + Imei;
            String rettext = SubeiHttp.HttpPostJson(url, info);
            SubeiReturnMessage ret = SubeiReturnMessage.GetInfo(rettext);
            return ret;

        } catch (Exception ex) {
            SubeiReturnMessage ret = SubeiReturnMessage.GetInfoError(ex.getMessage());
            return ret;
        }

    }

    //设备上报
    public static void DevicePostErr(String Imei, String Err) {

        new Thread(new Runnable() {
            @Override
            public void run() {

                inputPostnfo inputPostnfo = new inputPostnfo();
                inputPostnfo.info = Err;
                inputPostnfo.type = "err";
                DevicePost(Imei, SubeiCommonJson.getJson(inputPostnfo));

            }
        }).start();
    }


    //设备上报
    public static void DevicePostInfo(String Imei, String type, Object info) {

        new Thread(new Runnable() {
            @Override
            public void run() {

                inputPostnfo inputPostnfo = new inputPostnfo();
                inputPostnfo.info = info;
                inputPostnfo.type = type;
                DevicePost(Imei, SubeiCommonJson.getJson(inputPostnfo));

            }
        }).start();
    }


}
