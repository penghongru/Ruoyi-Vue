package com.subei.tools.System;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;

import androidx.annotation.NonNull;

import com.subei.bt.api.SubeiAjaxIot;
import com.subei.bt.data.SubeiDeviceInfo;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.text.SimpleDateFormat;
import java.util.Date;

public class SubeiCrashUtil implements Thread.UncaughtExceptionHandler {

    private final Thread.UncaughtExceptionHandler uncaughtExceptionHandler;

    public static class CrashUtilTypeClass {
        @SuppressLint("StaticFieldLeak")
        private static final SubeiCrashUtil instance = new SubeiCrashUtil();
    }

    public static SubeiCrashUtil getInstance() {
        return CrashUtilTypeClass.instance;
    }

    private Context context;
    private String rootPath;
    private String defaultLogFileName = "log.txt";

    public SubeiCrashUtil() {
        uncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    public void init(Context context) {
        this.context = context;
        this.rootPath = createFile();
    }

    public void init(Context context, String logFileName) {
        this.context = context;
        this.rootPath = createFile();
        if (!TextUtils.isEmpty(logFileName)) {
            this.defaultLogFileName = logFileName;
        }
    }

    @Override
    public void uncaughtException(@NonNull Thread t, @NonNull Throwable e) {
        if (!handleException(e) && uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(t, e);
        } else {
            try {
                Thread.sleep(3000);
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
            System.exit(0);
        }
    }

    private boolean handleException(Throwable e) {
        if (e == null) {
            return false;
        }
        writeLog(e);
        return true;
    }

    private String createFile() {
        String path = context.getFilesDir().getAbsolutePath().concat("/crash");
        File file = new File(path);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    private void writeLog(Throwable e) {
        if (e == null) {
            return;
        }
        try {
            e.printStackTrace();
            StringBuilder sb = this.getStringBuilderLog(e);
            SubeiAjaxIot.DevicePostErr(SubeiDeviceInfo.getInstance().DeviceImei, sb.toString());
            this.saveLogToTxt(sb);
        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }

    @NonNull
    private StringBuilder getStringBuilderLog(Throwable e) {
        StringBuilder sb = new StringBuilder();
        sb.append(getDate()).append("\n");
        Writer writer = new StringWriter();
        PrintWriter printWriter = new PrintWriter(writer);
        e.printStackTrace(printWriter);
        Throwable cause = e.getCause();
        while (cause != null) {
            cause.printStackTrace(printWriter);
            cause = cause.getCause();
        }
        printWriter.close();
        String result = writer.toString();
        sb.append(result).append("\n");
        return sb;
    }

    private void saveLogToTxt(StringBuilder sb) throws IOException {
        File file = new File(rootPath, defaultLogFileName);
        if (!file.exists()) {
            file.createNewFile();
        }
        FileWriter fileWriter = new FileWriter(file);
        BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
        bufferedWriter.write(sb.toString());
        bufferedWriter.flush();
        bufferedWriter.close();
    }

    public String getLog() {
        try {
            File file = new File(rootPath, defaultLogFileName);
            if (!file.exists()) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            InputStreamReader reader = new InputStreamReader(fileInputStream);
            BufferedReader bufferedReader = new BufferedReader(reader);
            StringBuilder sb = new StringBuilder();
            String bufferText;
            while (((bufferText = bufferedReader.readLine()) != null)) {
                sb.append(bufferText);
            }
            bufferedReader.close();
            reader.close();
            fileInputStream.close();
            return sb.toString();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    private String getDate() {
        @SuppressLint("SimpleDateFormat")
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return simpleDateFormat.format(new Date(System.currentTimeMillis()));
    }
}
