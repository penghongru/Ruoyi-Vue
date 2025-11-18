/**
 * Copyright 2023 json.cn
 */
package com.subei.bt.data.EntityIot;

import android.util.Log;

import com.subei.bt.data.EntityIot.input.InputPostDeviceHexs;
import com.subei.bt.data.SubeiDeviceInfo;
import com.subei.tools.SubeiAjax.SubeiHttp;
import com.subei.tools.common.SubeiCommonJson;
import com.subei.tools.common.SubeiCommon;

import java.util.ArrayList;
import java.util.List;

/**
 * Auto-generated: 2023-09-22 3:50:8
 *
 * @author json.cn (i@json.cn)
 * @website http://www.json.cn/java2pojo/
 */
public class RootDevice {

    public boolean success;
    public int code;
    public String message;
    public Data data;

    public class Data {
        public List<DeviceType> deviceTypes;
        public List<DeviceItem> devices;
    }

    public class DeviceItem {
        public String deviceId;
        public String deviceNo;
        public String deviceName;
        public String deviceGatwayNoSub;
        public String deviceNo485;
        public String deviceTypeNo;
        public String deviceTypeName;
    }

    public static RootDevice Get() {
        try {
            String url = SubeiCommon.HOST + "/sys/GetDevice?deviceNo=BT" + SubeiDeviceInfo.getInstance().DeviceImei;
            String ret = SubeiHttp.HttpPostJson(url, "");
            Log.d("设备配置", "获得设备配置---" + url + "\r\n" + ret);
            RootDevice root = SubeiCommonJson.fromJson(ret, RootDevice.class);
            return root;
        } catch (Exception ex) {
            return null;
        }
    }

    public static void PostDataHex(List<InputPostDeviceHexs> data) {
        try {
            String url = SubeiCommon.HOST + "/sys/PostDeviceHexs?deviceNo=BT" + SubeiDeviceInfo.getInstance().DeviceImei;
            String ret = SubeiHttp.HttpPostJson(url, SubeiCommonJson.getJson(data));
            Log.d("设备配置", "上报设备数据---" + url + "\r\n"  + SubeiCommonJson.getJson(data) + "\r\n" + ret);
        } catch (Exception ex) {
        }
    }

    public static String GetHex(String deviceTypeNo) {
        List<DeviceTypeField> deviceFields = new ArrayList<>();
        DeviceType deviceType = DeviceType.GetDeviceType(deviceTypeNo);
        if (deviceType != null) {
            return deviceType.deviceTypeHexRead;
        }
        return "";
    }

    public static List<DeviceTapField> GetFields(String deviceTypeNo) {
        List<DeviceTapField> deviceFields = new ArrayList<>();
        DeviceType deviceType = DeviceType.GetDeviceType(deviceTypeNo);
        if (deviceType != null) {
            for (DeviceTypeField field : deviceType.detail_Fields) {
                //////////////////////////////////////////
                DeviceTapField deviceField = new DeviceTapField();
                deviceField.id = field.id;
                deviceField.AtReadIndex = field.deviceTypeAtReadIndex;
                deviceField.AtSeqno = field.deviceTypeAtSeqno;
                deviceField.Code = field.deviceTypeFieldCode;
                deviceField.CodeLink = "";
                deviceField.Name = field.deviceTypeFieldName;
                deviceField.Unit = field.deviceTypeFieldUnit;
                deviceField.Flag = field.deviceTypeFieldFlag;
                deviceField.IsHave = field.deviceTypeFieldIsHave;
                deviceField.IsSetting = field.deviceTypeFieldIsSetting;
                deviceField.IsShow = true;
                deviceField.IsShowMaster = true;
                deviceField.IsChart = false;
                /////////////////////////////////////////////
                deviceField.Rate = field.deviceTypeFieldRate;
                deviceField.RateAdd = 0;
                deviceField.Value = field.deviceTypeFieldValue;
                deviceField.ValueFlag = field.deviceTypeFieldValueFlag;
                deviceField.ValueOption = field.deviceTypeFieldValueOption;
                deviceField.ValueOptions = _Option.GetOptions(field.deviceTypeFieldValueOption);
                deviceField.ValueType = field.deviceTypeFieldValueType;
                deviceField.ValueSeqno = field.deviceTypeFieldValueSeqno;
                deviceField.Length = field.deviceTypeFieldLength;
                deviceField.Start = field.deviceTypeFieldStart;
                deviceField.TypeFieldId = field.deviceTypeFieldId;
                deviceField.TypeId = field.deviceTypeId;
                ///////////////////////////////////
                deviceField.WarnFlag = field.productFieldWarnFlag ? 1 : 0;
                deviceField.WarnLevel1 = field.productFieldWarnLevel1;
                deviceField.WarnLevel2 = field.productFieldWarnLevel2;
                deviceField.WarnLevel3 = field.productFieldWarnLevel3;
                deviceFields.add(deviceField);
            }
        }
        return deviceFields;
    }

}