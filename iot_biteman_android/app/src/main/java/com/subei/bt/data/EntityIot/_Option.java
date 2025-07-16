package com.subei.bt.data.EntityIot;

import android.util.Log;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.subei.subei_tools.common.SubeiCommon;
import com.subei.subei_tools.common.SubeiCommonJson;
import com.subei.subei_tools.common.SubeiConvert;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class _Option {
    public String label = "";
    public String value = "";

    public _Option() {
    }


    public _Option(String label, String value) {
        this.label = label;
        this.value = value;
    }

    public static List<_Option> GetOptions(String json) {
        try {
            Type type = new TypeToken<List<_Option>>() {
            }.getType();
            Gson gson = new GsonBuilder().setDateFormat("yyyy-MM-dd HH:mm:ss").create();
            List<_Option> options = gson.fromJson(json, type);
            if (options == null) options = new ArrayList<>();
            if (options.size() > 0) {
                Log.d("属性选项", SubeiCommonJson.getJson(options));
            }
            return options;
        } catch (Exception ex) {
            return new ArrayList();
        }
    }

    public static String GetOptionLabel(List<_Option> options, String value, boolean isQty) {
        try {
            if (!isQty) {
                String label = "";
                String labelDefalut = "";
                for (_Option option : options) {
                    if (option.value.equals("00")) {
                        labelDefalut = option.label;
                    }
                    if (option.value.equals(value)) {
                        label = option.label;
                        break;
                    }
                }
                return label.equals("") ? labelDefalut : label;
            } else {
                String label = "";
                String labelDefalut = "";
                int valueQty = SubeiConvert.convertStringToInt(value, 0);
                for (_Option option : options) {
                    int v = SubeiConvert.convertStringToInt(option.value, 0);
                    if (v == 0) {
                        labelDefalut = option.label;
                    }
                    if (v == valueQty) {
                        label = option.label;
                        break;
                    }
                }
                return label.equals("") ? labelDefalut : label;
            }
        } catch (Exception ex) {
            return "";
        }
    }

}
