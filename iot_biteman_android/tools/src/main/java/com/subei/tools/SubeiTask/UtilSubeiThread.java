package com.subei.tools.SubeiTask;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;

import com.subei.subei_tools.common.SubeiReturnMessage;

public class UtilSubeiThread {

    public interface Callback {

        SubeiReturnMessage onTask();

        void onFinish(SubeiReturnMessage result);
    }

    boolean isTask = false;

    public String TaskName = "";

    int TaskSn = 1000;

    SubeiReturnMessage returnMessage;

    public UtilSubeiThread(String name) {
        TaskName = name;
    }

    public void start(int Time,Callback callback) {

        TaskSn++;
        if (TaskSn > 9999) TaskSn = 1000;

        Log.i("任务操作", TaskName + "----开始----" + TaskSn);

        // 用于子线程与主线程通信的Handler
        final Handler mHandler = new Handler(Looper.getMainLooper()) {
            @Override
            public void handleMessage(Message msg) {
                super.handleMessage(msg);
                // 将返回值回调到callBack的参数中
                SubeiReturnMessage ret = (SubeiReturnMessage) msg.obj;
                if (ret == null) {
                    ret = SubeiReturnMessage.GetInfoError("未知错误");
                }

                isTask = false;
                callback.onFinish(ret);
            }
        };

        // 步骤1：采用匿名类，直接 创建 线程类的实例
        new Thread() {
            // 步骤2：复写run（），内容 = 定义线程行为
            @Override
            public void run() {

                while (true) {

                    if (callback == null) {
                        SubeiReturnMessage ret = SubeiReturnMessage.GetInfoError("无任务");
                        mHandler.sendMessage(mHandler.obtainMessage(1, ret));
                    } else {
                        SubeiReturnMessage ret = callback.onTask();
                        mHandler.sendMessage(mHandler.obtainMessage(1, ret));
                    }

                    SystemClock.sleep(Time);

                }
            }
        }.start();
    }

    public void end(){
        isTask=false;
    }

}
