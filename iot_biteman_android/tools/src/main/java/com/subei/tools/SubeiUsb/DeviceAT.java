package com.subei.tools.SubeiUsb;

import com.subei.subei_tools.commonLog.SubeiLogs;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;

public class DeviceAT {


    /**
     * type : at+print
     * at :
     */

    private String type;
    private Object at;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Object getAt() {
        return at;
    }

    public void setAt(Object at) {
        this.at = at;
    }

    //以下为自定义
    public static DeviceAT JsonToEntity(String json) {
        try {
            GsonBuilder builder = new GsonBuilder();
            Gson gson = builder.create();

            Type type = new TypeToken<DeviceAT>() {
            }.getType();
            return gson.fromJson(json, type);
        } catch (Exception ex) {
            SubeiLogs.d("OrdersJson", "err-----" + json);
            return new DeviceAT();
        }
    }

    public String toJson() {
        try {
            GsonBuilder builder = new GsonBuilder();
            Gson gson = builder.create();
            return gson.toJson(this);
        } catch (Exception ex) {
            return "";
        }
    }

}
