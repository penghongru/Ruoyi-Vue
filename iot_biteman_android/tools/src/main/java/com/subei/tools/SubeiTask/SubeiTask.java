package com.subei.tools.SubeiTask;

import android.os.CountDownTimer;

public class SubeiTask {
    public String taskName = "";
    public CountDownTimer taskTimer;

    public SubeiTask(String name, CountDownTimer timer) {
        taskName = name;
        taskTimer = timer;
    }

    public void Start() {
        if (taskTimer != null) taskTimer.start();
    }

    public void Cancel() {
        if (taskTimer != null) taskTimer.cancel();
    }

}
