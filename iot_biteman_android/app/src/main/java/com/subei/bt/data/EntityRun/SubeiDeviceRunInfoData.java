package com.subei.bt.data.EntityRun;

import android.util.Log;

import com.subei.subei_tools.commonFile.SubeiJson;

public class SubeiDeviceRunInfoData {

    private static final String path1 = "/sdcard/suwinn/data.json";
    private static final String path2 = "/sdcard/subei/data.json";

    public static void write(String imei) {
        try {
            SubeiJson.WriteFile(path1, imei);
            Log.i("APP运行", imei);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        try {
            SubeiJson.WriteFile(path2, imei);
            Log.i("APP运行", imei);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static String read() {
        String imei = "";
        try {
            imei = SubeiJson.ReadFile(path1);
        } catch (Exception ex) {
        }
        if (imei.length() != 15 || !imei.startsWith("80")) imei = "";
        if (imei.equals("")) {
            try {
                imei = SubeiJson.ReadFile(path2);
            } catch (Exception ex) {
            }
        }
        if (imei.length() != 15 || !imei.startsWith("80")) imei = "";
        return imei;
    }

}
