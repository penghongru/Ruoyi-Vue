package com.subei.bt.api;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

import com.subei.tools.common.SubeiCommon;
import com.subei.tools.common.SubeiReturnMessage;
import com.subei.bt.data.SubeiDeviceInfo;
import com.subei.tools.SubeiAjax.SubeiAjaxCallback;
import com.subei.tools.SubeiAjax.SubeiHttp;

import org.json.JSONObject;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SubeiAjaxMember {

    // 含有5个线程的线程
    private static final ExecutorService executorService = Executors.newFixedThreadPool(5);

    public static String BaseUrl = SubeiCommon.HOST + "/";

    public static void MemberReg(String memberTel,String memberPwd,final SubeiAjaxCallback callback) {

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
                    jo.put("DeviceImei", SubeiDeviceInfo.getInstance().DeviceImei);
                    jo.put("MemberTel", memberTel);
                    jo.put("MemberPwd", memberPwd);

                    String url = BaseUrl + "Member/MemberReg";
                    Log.i("会员注册", url + "---" + jo.toString());

                    String rettext = SubeiHttp.HttpPostJson(url, jo.toString());
                    Log.i("会员注册", "成功---" + rettext);

                    SubeiReturnMessage ret = SubeiReturnMessage.GetInfo(rettext);
                    mHandler.sendMessage(mHandler.obtainMessage(1, ret));

                } catch (Exception ex) {
                    Log.i("会员注册", "失败---" + ex.getMessage());
                    SubeiReturnMessage ret = SubeiReturnMessage.GetInfoError(ex.getMessage());
                    mHandler.sendMessage(mHandler.obtainMessage(1, ret));
                }

            }
        });

    }

    public static void MemberLogin(String memberTel,String memberPwd,final SubeiAjaxCallback callback) {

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
                    jo.put("DeviceImei", SubeiDeviceInfo.getInstance().DeviceImei);
                    jo.put("MemberTel", memberTel);
                    jo.put("MemberPwd", memberPwd);

                    String url = BaseUrl + "Member/MemberLogin";
                    Log.i("会员登录", url + "---" + jo.toString());

                    String rettext = SubeiHttp.HttpPostJson(url, jo.toString());
                    Log.i("会员登录", "成功---" + rettext);

                    SubeiReturnMessage ret = SubeiReturnMessage.GetInfo(rettext);
                    mHandler.sendMessage(mHandler.obtainMessage(1, ret));

                } catch (Exception ex) {
                    Log.i("会员登录", "失败---" + ex.getMessage());
                    SubeiReturnMessage ret = SubeiReturnMessage.GetInfoError(ex.getMessage());
                    mHandler.sendMessage(mHandler.obtainMessage(1, ret));
                }

            }
        });

    }

}
