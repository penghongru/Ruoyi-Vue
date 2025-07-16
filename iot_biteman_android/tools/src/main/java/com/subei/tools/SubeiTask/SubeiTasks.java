package com.subei.tools.SubeiTask;

import android.os.CountDownTimer;

import java.util.ArrayList;
import java.util.List;

public class SubeiTasks {
    public static List<SubeiTask> tasks = new ArrayList<>();

    public static SubeiTask GetTask(String taskName) {
        for (SubeiTask task : tasks) {
            if (task.taskName.equals(taskName)) {
                return task;
            }
        }
        return null;
    }

    public static void TaskStart(String Name) {
        SubeiTask task = GetTask(Name);
        if (task != null) {
            task.Start();
        }
    }

    public static void TaskCancel(String Name) {
        SubeiTask task = GetTask(Name);
        if (task != null) {
            task.Cancel();
        }
    }

    public static void TaskTimer(String Name, CountDownTimer timer) {
        SubeiTask task = GetTask(Name);
        if (task != null) {
            task.taskTimer = timer;
        }
    }
}
