package com.subei.tools.common;


import org.json.JSONArray;
import org.json.JSONObject;

import java.util.List;

public class SubeiReturnMessage {

    public boolean Status = false;
    public String Info = "";
    public SubeiReturnMessage_At InfoAt = null;

    public static SubeiReturnMessage GetInfo(String json) {

        SubeiReturnMessage msg = new SubeiReturnMessage();

        try {

            if (json == null) {
                msg.Status = false;
                msg.Info = "对象为空！";
                return msg;
            }

            JSONObject reader = new JSONObject(json);

            int flag = 0;
            try {
                reader.get("status");
                flag = 1;
            } catch (Exception ex) {
            }

            try {
                reader.get("success");
                flag = 2;
            } catch (Exception ex) {
            }

            if (flag == 1) {

                msg.Info = reader.getString("info");
                msg.Status = reader.getBoolean("status");
                return msg;

            } else if (flag == 2) {

                msg.Status = reader.getBoolean("success");
                if (msg.Status)
                    msg.Info = reader.getString("data");
                else
                    msg.Info = reader.getString("message");
                return msg;

            } else {
                msg.Info = json;
                msg.Status = false;
                return msg;
            }

        } catch (Exception ex) {
            msg.Status = false;
            msg.Info = json;
            return msg;
        }

    }

    public static SubeiReturnMessage GetInfoOk(String info) {
        SubeiReturnMessage ret = new SubeiReturnMessage();
        ret.Status = true;
        ret.Info = info;
        return ret;
    }

    public static SubeiReturnMessage GetInfoError(String err) {
        SubeiReturnMessage ret = new SubeiReturnMessage();
        ret.Status = false;
        ret.Info = err;
        return ret;
    }

    public static SubeiReturnMessage GetInfoAt(String tx, String rx, String atName, double atTime, String atValue) {

        SubeiReturnMessage_At atInfo = new SubeiReturnMessage_At();
        atInfo.tx = tx;
        atInfo.rx = rx;
        atInfo.atName = atName;
        atInfo.atTime = atTime;
        atInfo.atValue = atValue;

        SubeiReturnMessage ret = new SubeiReturnMessage();
        ret.Status = !rx.equals("");
        ret.Info = atValue;
        ret.InfoAt = atInfo;
        return ret;
    }

    public static SubeiReturnMessage GetInfoAtErr(String tx, String rx, String atName, double atTime, String atErr) {

        SubeiReturnMessage_At atInfo = new SubeiReturnMessage_At();
        atInfo.tx = tx;
        atInfo.rx = rx;
        atInfo.atName = atName;
        atInfo.atTime = atTime;
        atInfo.atValue = atErr;

        SubeiReturnMessage ret = new SubeiReturnMessage();
        ret.Status = false;
        ret.Info = atErr;
        ret.InfoAt = atInfo;
        return ret;
    }

    //生成json
    private JSONObject toJsonObject() {

        JSONObject jo = new JSONObject();

        try {

            jo.put("Status", Status);
            jo.put("Info", Info);

            if (InfoAt != null) {
                JSONObject joAt = new JSONObject();
                joAt.put("atName", InfoAt.atName);
                joAt.put("atTime", InfoAt.atTime);
                joAt.put("atValue", InfoAt.atValue);
                joAt.put("tx", InfoAt.tx);
                joAt.put("rx", InfoAt.rx);
                jo.put("InfoAt", joAt);
            }

        } catch (Exception ex) {
        }
        return jo;
    }

    //生成json
    public static String toJson(SubeiReturnMessage ret) {
        return ret.toJsonObject().toString();
    }

    //生成json
    public static String toJsons(List<SubeiReturnMessage> rets) {
        try {

            JSONArray ja = new JSONArray();
            for (SubeiReturnMessage ret : rets) {
                ja.put(ret.toJsonObject());
            }
            return ja.toString();

        } catch (Exception ex) {
            return "";
        }
    }

}
