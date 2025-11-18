package com.subei.tools.commonLog;

import android.os.Environment;
import android.util.Log;


import com.subei.tools.common.SubeiFileUtils;
import com.subei.tools.commonDate.ConvertDateToStringUtils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class SubeiLogs {

    private static final String filePath_logs = "/sdcard/logs/";
    private static final String filePath_logs_Err = "err/";

    //删除日志
    public static void delete(int day) {
        try {
            SubeiFileUtils.deleteDirectory("/sdcard/logs/", day);
        } catch (Exception ex) {
        }
    }

    //压缩日志
    public static String zip() {
        try {
            String zipDir = Environment.getExternalStorageDirectory().getPath() + "/logs";
            String zipFile = Environment.getExternalStorageDirectory().getPath() + "/logs.zip";
            SubeiZip.zip(zipDir, zipFile);
            return zipFile;
            //SubeiZip.unzip(Environment.getExternalStorageDirectory().getPath() + "/baidu.zip", Environment.getExternalStorageDirectory().getPath());
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return "";
    }

    //写入日志
    private static void write(String path, String tag, String log) {

        try {

            path = filePath_logs + path;

            String fileName = ConvertDateToStringUtils.getStringDate() + ".log";
            if (Environment.getExternalStorageState().equals(Environment.MEDIA_MOUNTED)) {
                File dir = new File(path);
                if (!dir.exists()) {
                    dir.mkdirs();
                }
                FileOutputStream fos = new FileOutputStream(path + fileName, true);
                fos.write(("【" + ConvertDateToStringUtils.getStringDateTime() + "】【" + tag + "】" + log + "\r\n").getBytes());
                fos.close();
            }
        } catch (Exception e) {
        }

    }

    //获得文件列表
    public static List<String> GetLogsOption() {
        List<String> list = new ArrayList<>();
        return list;
    }

    //获得文件列表
    public static List<String> GetLogsList(String type) {

        String path = filePath_logs + type;
        File[] files = new File(path).listFiles();

        List<String> list = new ArrayList<>();
        for (File file : files) {
            list.add(type + "/" + file.getName());
        }

        return list;
    }

    //获得文件列表
    public static String GetLogsInfo(String path) {

        String fileName = filePath_logs + path;
        String content = ""; //文件内容字符串
        //打开文件
        File file = new File(fileName);
        //如果path是传递过来的参数，可以做一个非目录的判断
        if (file.isDirectory()) {
            Log.d("TestFile", "The File doesn't not exist.");
        } else {
            try {
                InputStream instream = new FileInputStream(file);
                if (instream != null) {
                    InputStreamReader inputreader = new InputStreamReader(instream);
                    BufferedReader buffreader = new BufferedReader(inputreader);
                    String line;
                    //分行读取
                    while ((line = buffreader.readLine()) != null) {
                        content += line + "\n";
                    }
                    instream.close();
                }
            } catch (java.io.FileNotFoundException e) {
                Log.d("TestFile", "The File doesn't not exist.");
            } catch (IOException e) {
                Log.d("TestFile", e.getMessage());
            }
        }
        return content;
    }

    //显示日志
    private static void Log(String tag, EnumLogsLevel enumLogsLevel, String info) {

        boolean isShow = true;

        String hideStr = "广播操作";

        if (hideStr.indexOf(tag) > -1) {
            isShow = false;
        }

//        if (tag.equals("设备信息")) {
//            write(filePath_logs_device, tag, info);
//        }

        if (!isShow) {
            return;
        }

        if (enumLogsLevel == EnumLogsLevel.d) {
            Log.d(tag, info);
        }
        //i
        else if (enumLogsLevel == EnumLogsLevel.i) {
            Log.i(tag, info);
        }
        //w
        else if (enumLogsLevel == EnumLogsLevel.w) {
            Log.w(tag, info);
        }
        //e
        else if (enumLogsLevel == EnumLogsLevel.e) {
            Log.e(tag, info);
        }

    }

    public static void d(String tag, String info) {
        Log(tag, EnumLogsLevel.d, info);
    }

    public static void i(String tag, String info) {
        Log(tag, EnumLogsLevel.i, info);
    }

    public static void w(String tag, String info) {
        Log(tag, EnumLogsLevel.w, info);
    }

    public static void e(String tag, String info) {
        Log(tag, EnumLogsLevel.e, info);
        write(filePath_logs_Err, tag, info);
    }

}


