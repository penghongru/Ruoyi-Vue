package com.subei.tools.SubeiTask;

import android.os.CountDownTimer;
import android.util.Log;

import com.subei.subei_tools.common.SubeiReturnMessage;

public class UtilSubeiTimer {

    public interface Task {

        SubeiReturnMessage onTask();

        void onFinish(SubeiReturnMessage result);
    }

    int TaskSn = 1000;
    boolean isTask = false;
    public String TaskName = "";
    CountDownTimer timerDelay = null;

    public UtilSubeiTimer(String name) {
        TaskName = name;
    }

    public void doTask(int timeDelay, Task task) {

        if (isTask) {
            return;
        }

        isTask = true;
        if (TaskSn > 9999) TaskSn = 1000;

        Log.i("任务操作", TaskName + "----开始----" + TaskSn);

        if (timerDelay != null) timerDelay.cancel();
        timerDelay = new CountDownTimer(timeDelay * 1000, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                long sec = millisUntilFinished / 1000;
            }

            @Override
            public void onFinish() {
                new UtilSubeiTask("").doTask(new UtilSubeiTask.Task() {
                    @Override
                    public SubeiReturnMessage onTask() {
                        return task.onTask();
                    }

                    @Override
                    public void onFinish(SubeiReturnMessage result) {
                        isTask = false;
                        task.onFinish(result);
                    }
                });
            }
        };
        timerDelay.start();
    }

}
