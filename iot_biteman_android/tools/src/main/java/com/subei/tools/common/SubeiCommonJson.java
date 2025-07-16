package com.subei.tools.common;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.util.ArrayList;
import java.util.List;

public class SubeiCommonJson {

    public static String getJson(Object obj) {
        try {
            Gson gson = new GsonBuilder().setDateFormat("yyyy-MM-dd HH:mm:ss").create();
            return gson.toJson(obj);
        } catch (Exception ex) {
            return "";
        }
    }

    public static <T> T fromJson(String json, Class<T> tClass) {
        try {
            Gson gson = new GsonBuilder().setDateFormat("yyyy-MM-dd HH:mm:ss").create();
            return gson.fromJson(json, tClass);
        } catch (Exception ex) {
            try {
                return tClass.newInstance();
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    public static <T> List<T> fromJsonList(String json, Class<T> tClass) {
        try {
            Gson gson = new GsonBuilder().setDateFormat("yyyy-MM-dd HH:mm:ss").create();
            Object[] array = (Object[]) java.lang.reflect.Array.newInstance(tClass, 0);
            array = new Gson().fromJson(json, array.getClass());
            List<T> list = new ArrayList<>();
            if (array != null && array.length > 0) {
                for (Object anArray : array) {
                    list.add(tClass.cast(anArray));
                }
            }
            return list;
        } catch (Exception ex) {
            return new ArrayList<>();
        }
    }

}
