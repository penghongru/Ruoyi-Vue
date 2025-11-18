package com.subei.bt.api;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

import com.subei.tools.common.SubeiCommon;
import com.subei.tools.commonDate.SubeiDateUtils;
import com.subei.tools.common.SubeiReturnMessage;
import com.subei.bt.data.SubeiDeviceInfo;
import com.subei.tools.SubeiAjax.SubeiAjaxCallback;
import com.subei.tools.SubeiAjax.SubeiHttp;

import org.json.JSONObject;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SubeiAjaxMemberFace {

    // 含有5个线程的线程
    private static final ExecutorService executorService = Executors.newFixedThreadPool(5);

    public static String BaseUrl = SubeiCommon.HOST + "/";
    public static String BaseUrl_Face = SubeiCommon.HOST + "";


    //人脸下载
    public static void GetDeviceFace(final SubeiAjaxCallback callback) {

        // 用于子线程与主线程通信的Handler
        final Handler mHandler = new Handler(Looper.getMainLooper()) {
            @Override
            public void handleMessage(Message msg) {
                super.handleMessage(msg);
                // 将返回值回调到callBack的参数中
                if (callback != null) {
                    SubeiReturnMessage ret = (SubeiReturnMessage) msg.obj;
                    if (ret.Status) {
                        callback.onSuccess(ret);
                    } else {
                        callback.onFail(ret);
                    }
                }
            }
        };

        executorService.submit(new Runnable() {
            @Override
            public void run() {

                try {

                    JSONObject jo = new JSONObject();
                    jo.put("deviceImei", SubeiDeviceInfo.getInstance().DeviceImei);
                    jo.put("deviceFaceDate", SubeiDateUtils.dateToStrLong(SubeiDeviceInfo.getInstance().DeviceDateFace));

                    String url = BaseUrl + "DeviceIot/GetDeviceMemberFaces";
                    Log.i("人脸下载", url + "---" + jo.toString());

                    String rettext = SubeiHttp.HttpPostJson(url, jo.toString());
                    Log.i("人脸下载", "成功---" + rettext);

                    SubeiReturnMessage ret = SubeiReturnMessage.GetInfo(rettext);
                    mHandler.sendMessage(mHandler.obtainMessage(1, ret));

                } catch (Exception ex) {
                    Log.i("人脸下载", "失败---" + ex.getMessage());
                    SubeiReturnMessage ret = SubeiReturnMessage.GetInfoError(ex.getMessage());
                    mHandler.sendMessage(mHandler.obtainMessage(1, ret));
                }

            }
        });

    }

    //人脸更新
    public static void DeviceFaceUpdate(final SubeiAjaxCallback callback) {

        // 用于子线程与主线程通信的Handler
        final Handler mHandler = new Handler(Looper.getMainLooper()) {
            @Override
            public void handleMessage(Message msg) {
                super.handleMessage(msg);
                // 将返回值回调到callBack的参数中
                if (callback != null) {
                    SubeiReturnMessage ret = (SubeiReturnMessage) msg.obj;
                    if (ret.Status) {
                        callback.onSuccess(ret);
                    } else {
                        callback.onFail(ret);
                    }
                }
            }
        };

        executorService.submit(new Runnable() {
            @Override
            public void run() {

                try {

                    JSONObject jo = new JSONObject();
                    jo.put("deviceImei", SubeiDeviceInfo.getInstance().DeviceImei);
                    jo.put("deviceFaceDate", SubeiDateUtils.dateToStrLong(SubeiDeviceInfo.getInstance().DeviceDateFace));

                    String url = BaseUrl + "DeviceIot/DeviceFaceUpdate";
                    Log.i("人脸更新", url + "---" + jo.toString());

                    String rettext = SubeiHttp.HttpPostJson(url, jo.toString());
                    Log.i("人脸更新", "成功---" + rettext);

                    SubeiReturnMessage ret = SubeiReturnMessage.GetInfo(rettext);
                    mHandler.sendMessage(mHandler.obtainMessage(1, ret));

                } catch (Exception ex) {
                    Log.i("人脸更新", "失败---" + ex.getMessage());
                    SubeiReturnMessage ret = SubeiReturnMessage.GetInfoError(ex.getMessage());
                    mHandler.sendMessage(mHandler.obtainMessage(1, ret));
                }

            }
        });

    }

}
