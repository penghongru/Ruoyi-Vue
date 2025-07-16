package com.subei.tools.SubeiTask;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

import com.subei.subei_tools.common.SubeiReturnMessage;

public class UtilSubeiTask {

    public interface Task {

        SubeiReturnMessage onTask();

        void onFinish(SubeiReturnMessage result);
    }

    public interface TaskShow {
        void onShow();
    }

    boolean isTask = false;

    public String TaskName = "";

    int TaskSn = 1000;

    SubeiReturnMessage returnMessage;

    public UtilSubeiTask(String name) {
        TaskName = name;
    }

    public void doTask(Task task) {


        if (isTask) {
            return;
        }

        isTask = true;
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
                task.onFinish(ret);
            }
        };

        // 步骤1：采用匿名类，直接 创建 线程类的实例
        new Thread() {
            // 步骤2：复写run（），内容 = 定义线程行为
            @Override
            public void run() {
                if (task == null) {
                    SubeiReturnMessage ret = SubeiReturnMessage.GetInfoError("无任务");
                    mHandler.sendMessage(mHandler.obtainMessage(1, ret));
                } else {
                    SubeiReturnMessage ret = task.onTask();
                    mHandler.sendMessage(mHandler.obtainMessage(1, ret));
                }
            }
        }.start();
    }

    public SubeiReturnMessage doTaskSync(Task task) {

        if (isTask) {
            return SubeiReturnMessage.GetInfoError("已有任务");
        }

        isTask = true;
        TaskSn++;
        if (TaskSn > 9999) TaskSn = 1000;

        Log.i("任务操作", TaskName + "");
        Log.i("任务操作", TaskName + "");
        Log.i("任务操作", TaskName + "----开始----" + TaskSn);

        /////////////////////////////////////////////

        // 用于子线程与主线程通信的Handler
        final Handler mHandler = new Handler(Looper.getMainLooper()) {
            @Override
            public void handleMessage(Message msg) {
                super.handleMessage(msg);
                // 将返回值回调到callBack的参数中
                returnMessage = (SubeiReturnMessage) msg.obj;
                if (returnMessage == null) {
                    returnMessage = SubeiReturnMessage.GetInfoError("未知错误");
                }

                isTask = false;
                task.onFinish(returnMessage);
            }
        };

        // 步骤1：采用匿名类，直接 创建 线程类的实例
        new Thread() {
            // 步骤2：复写run（），内容 = 定义线程行为
            @Override
            public void run() {
                if (task == null) {
                    SubeiReturnMessage ret = SubeiReturnMessage.GetInfoError("无任务");
                    mHandler.sendMessage(mHandler.obtainMessage(1, ret));
                } else {
                    SubeiReturnMessage ret = task.onTask();
                    mHandler.sendMessage(mHandler.obtainMessage(1, ret));
                }
            }
        }.start();

        while (true) {
            if (!isTask) break;
            try {
                Thread.sleep(100);
            } catch (Exception ex) {
            }
        }

        return returnMessage;
    }

    public void doTaskShow(TaskShow task) {

        // 用于子线程与主线程通信的Handler
        final Handler mHandler = new Handler(Looper.getMainLooper()) {
            @Override
            public void handleMessage(Message msg) {
                super.handleMessage(msg);
                task.onShow();
            }
        };

        mHandler.sendMessage(mHandler.obtainMessage(1, ""));
    }

}
