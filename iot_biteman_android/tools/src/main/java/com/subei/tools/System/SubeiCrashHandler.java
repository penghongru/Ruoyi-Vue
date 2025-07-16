package com.subei.tools.System;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;

import com.subei.bt.api.SubeiAjaxIot;
import com.subei.subei_tools.common.SubeiConvert;
import com.subei.bt.data.SubeiDeviceInfo;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Field;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class SubeiCrashHandler {

    public static String TAG = "上报异常";
    // 用来存储设备信息和异常信息
    private static Map<String, String> map = new HashMap<>();

    //使用volatile关键字保其可见性
    volatile private static SubeiCrashHandler instance = null;

    private SubeiCrashHandler() {
    }

    public static SubeiCrashHandler getInstance() {
        try {
            if (instance != null) {//懒汉式

            } else {
                //创建实例之前可能会有一些准备性的耗时工作
                Thread.sleep(300);
                synchronized (SubeiCrashHandler.class) {
                    if (instance == null) {//二次检查
                        instance = new SubeiCrashHandler();
                    }
                }
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return instance;
    }

    public void init(Context context) {
        // 设置该CrashHandler为程序的默认处理器
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() {
            @Override
            public void uncaughtException(Thread thread, Throwable ex) {
                try {
                    if (ex != null) {
                        ex.printStackTrace();
                        saveCrashInfoFile(ex, context);
                        SystemClock.sleep(1000);
                        restartApp();
                    }
                } catch (Exception e) {
                    SystemClock.sleep(1000);
                    // 退出程序
                    android.os.Process.killProcess(android.os.Process.myPid());
                    System.exit(1);
                }
            }
        });
    }

    /**
     * 保存错误信息到文件中
     *
     * @return 返回文件名称, 便于将文件传送到服务器
     */
    private void saveCrashInfoFile(Throwable ex, Context context) {
        try {
            map.put("versionCode", SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceVersion);
            /*收集设备参数信息*/
            Field[] fields = Build.class.getDeclaredFields();
            for (Field field : fields) {
                field.setAccessible(true);
                map.put(field.getName(), field.get(null).toString());
            }
        } catch (Exception e) {

        }

        StringBuffer sb = new StringBuffer();
        try {

            SimpleDateFormat sDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String date = sDateFormat.format(new Date());
            sb.append("\r\n" + date + "\n");
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                sb.append(key + "=" + value + "\n");
            }
            Writer writer = new StringWriter();
            PrintWriter printWriter = new PrintWriter(writer);
            ex.printStackTrace(printWriter);
            Throwable cause = ex.getCause();
            while (cause != null) {
                cause.printStackTrace(printWriter);
                cause = cause.getCause();
            }
            printWriter.flush();
            printWriter.close();
            String result = writer.toString();
            sb.append(result);

            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.M) {
                ActivityManager activityManager = (ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE);
                ActivityManager.MemoryInfo info = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(info);
                long mm = 1024 * 1024;
                sb.append("\n应用在本机能够获取的最大内存：" + SubeiConvert.toQty(Runtime.getRuntime().maxMemory() / mm, 2) + "m")
                        .append("\n系统剩余内存: " + SubeiConvert.toQty(info.availMem / mm, 2) + "m")
                        .append("\n系统是否处于低内存运行：" + info.lowMemory)
                        .append("\n系统总的内存：" + SubeiConvert.toQty(info.totalMem / mm, 2) + "m")
                        .append("\n临界值，达到这个值，进程就要被杀死：" + SubeiConvert.toQty(info.threshold / mm, 2) + "m");
            }
        } catch (Exception e) {
            sb.append("an error occured while writing file...\r\n");
        }
        SubeiAjaxIot.DevicePostErr(SubeiDeviceInfo.getInstance().DeviceImei, sb.toString());
        sb.setLength(0);
    }

    /*重启应用（按需要添加是否重启应用）*/
    public void restartApp() {
        android.os.Process.killProcess(android.os.Process.myPid());
    }

}
