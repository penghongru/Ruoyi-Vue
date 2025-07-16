package com.subei.tools.SubeiTask;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

import com.subei.subei_tools.common.SubeiReturnMessage;

public class UtilSubeiTaskFlow {

    public interface Task {

        SubeiReturnMessage onTask();

        void onStep(SubeiReturnMessage result);

        void onFinish(SubeiReturnMessage result);
    }

    public boolean isTask = false;

    public String TaskName = "";

    public UtilSubeiTaskFlow(String name) {
        TaskName = name;
        isTask=false;
    }

    public void doTask(int flow, Task task) {

        if (task == null) {
            return;
        }

        if (isTask) {
            return;
        }

        isTask = true;

        // 用于子线程与主线程通信的Handler
        final Handler mHandler = new Handler(Looper.getMainLooper()) {
            @Override
            public void handleMessage(Message msg) {
                super.handleMessage(msg);
                // 将返回值回调到callBack的参数中
                SubeiReturnMessage ret = null;
                if (msg.obj != null) {
                    ret = (SubeiReturnMessage) msg.obj;
                }
                isTask = false;
                task.onFinish(ret);
                Log.i("任务操作", TaskName + "----完成");
            }
        };

        // 步骤1：采用匿名类，直接 创建 线程类的实例
        new Thread() {
            // 步骤2：复写run（），内容 = 定义线程行为
            @Override
            public void run() {

                Log.i("任务操作", TaskName + "----开始");
                SubeiReturnMessage ret = task.onTask();
                mHandler.sendMessage(mHandler.obtainMessage(1, ret));
            }
        }.start();
    }

}
