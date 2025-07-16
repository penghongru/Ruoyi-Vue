package com.subei.bt.data.EntityIot;

import android.content.Context;
import android.util.Log;

import com.subei.IotApplication;
import com.subei.bt.api.SubeiAjaxIot;
import com.subei.bt.data.EntityIot.input.InputPostDeviceHexs;
import com.subei.tools.SubeiTask.UtilSubeiTask;
import com.subei.bt.data.Enum.EnumDeviceStatus;
import com.subei.bt.data.SubeiDeviceInfo;
import com.subei.subei_iot.SubeiSocket.SocketServer.Entity.DeviceIotHeart;
import com.subei.subei_iot.SubeiSocket.SocketServer.Entity.DeviceIotSign;
import com.subei.subei_iot.SubeiSocket.SocketServer.SocketServer;
import com.subei.subei_iot.SubeiSocket.SocketServer.SocketServerCallback;
import com.subei.subei_tools.common.SubeiByteUtil;
import com.subei.subei_tools.common.SubeiCommon;
import com.subei.subei_tools.common.SubeiCommonJson;
import com.subei.subei_tools.common.SubeiCommonUtils;
import com.subei.subei_tools.common.SubeiConvert;
import com.subei.subei_tools.common.SubeiReturnMessage;
import com.subei.subei_tools.common.SubeiToastUtils;
import com.subei.subei_tools.commonDate.SubeiDateUtils;
import com.subei.subei_tools.commonDate.UtilsSubeiDate;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


public class _task {

    public abstract static class Callback {
        public abstract void Print(String info);
    }

    public Callback _callback;

    public boolean isReading = false;

    public Date datePost = SubeiDateUtils.getNow();

    public SocketServer socketServer;

    public void InitServer(Callback callback) {

        _callback = callback;

        socketServer = new SocketServer();
        socketServer.StardServer(new SocketServerCallback() {
            @Override
            public String onReceive(String ip, String data) {

                _callback.Print("\n");

                //383030303034313030307C3836313535313035323739323439367C38393836303434303139313843313031383737337C3436303034363039393130383737337C302E3030303030302C302E3030303030307C010308
                //383030303034313030307C3836313535313035323738393137397C38393836303430353139313834313731323633347C3436303034323539303730343433347C3131342E3936343731342C33302E3136393338357C010308
                if (data.startsWith("38303030")) {

                    DeviceIotSign iotSign = new DeviceIotSign(data);
                    DeviceGatways.Item gatewayRow = SubeiDeviceInfo.getInstance().deviceGatways.Sign(iotSign.deviceNo, ip);
                    String gatwayNo = gatewayRow == null ? "*" : gatewayRow.GatwayNo;

                    _callback.Print("【" + SubeiDeviceInfo.getInstance().deviceGatways.Rows.size() + "】接收注册数据---" + iotSign.deviceNo);
                    Log.d("通讯数据", "【" + SubeiDeviceInfo.getInstance().deviceGatways.Rows.size() + "】接收注册数据---" + data + "---" + gatwayNo);

                    //_callback.Print("【" + device.Rows.size() + "】接收注册数据---" + SubeiCommon.getJson(iotSign));
                    Log.d("通讯数据", "【" + SubeiDeviceInfo.getInstance().deviceGatways.Rows.size() + "】接收注册数据---" + SubeiCommonJson.getJson(iotSign));

                }
                //343030303034313030307C3131352E3539333237362C33382E3030353535307C000D
                //343030303034313030307C3131342E3936343731342C33302E3136393338357C0016
                else if (data.startsWith("34303030")) {

                    DeviceIotHeart iotHeart = new DeviceIotHeart(data);
                    DeviceGatways.Item gatewayRow = SubeiDeviceInfo.getInstance().deviceGatways.HeartByIp(ip);
                    String gatwayNo = gatewayRow == null ? "*" : gatewayRow.GatwayNo;

                    //_callback.Print("【" + device.Rows.size() + "】接收心跳数据---" + data);
                    Log.d("通讯数据", "【" + SubeiDeviceInfo.getInstance().deviceGatways.Rows.size() + "】接收心跳数据---" + data + "---" + gatwayNo);

                    //_callback.Print("【" + device.Rows.size() + "】接收心跳数据---" + SubeiCommon.getJson(iotHeart));
                    Log.d("通讯数据", "【" + SubeiDeviceInfo.getInstance().deviceGatways.Rows.size() + "】接收心跳数据---" + SubeiCommonJson.getJson(iotHeart));

                }
                //其它数据
                else {
                    //_callback.Print("【" + device.Rows.size() + "】接收其它数据---" + data);
                    Log.d("通讯数据", "【" + SubeiDeviceInfo.getInstance().deviceGatways.Rows.size() + "】接收其它数据---" + data);
                }

                return data;
            }

            @Override
            public void onDisconnected(String ip) {
                SubeiDeviceInfo.getInstance().deviceGatways.DeleteByIp(ip);
            }
        });

    }

    //////////////////////////////////////////////////////////////////

    public String WarnCheck(String value, String rule) {

        try {

            if (value == null || value.trim().equals("")) {
                return "";
            }

            if (rule == null || rule.length() <= 1) {
                return "";
            }

            String[] ss = rule.substring(1).split("\\|");
            if (ss.length != 2) {
                return "";
            }

            String warnInfo = "";

            //判断是=
            if (rule.startsWith("=")) {

                double v = SubeiConvert.convertStringToDouble(value, 0);
                double vCheck = SubeiConvert.convertStringToDouble(ss[0], 0);
                warnInfo = v == vCheck ? ss[1] : "";
            }
            //判断是>
            else if (rule.startsWith(">")) {
                double v = SubeiConvert.convertStringToDouble(value, 0);
                double vCheck = SubeiConvert.convertStringToDouble(ss[0], 0);
                warnInfo = v > vCheck ? ss[1] : "";
            }

            SubeiAjaxIot.DevicePostInfo(SubeiDeviceInfo.getInstance().DeviceImei, "设备报警", value + "-" + rule + "-" + warnInfo);
            return warnInfo;
        } catch (Exception ex) {
            SubeiAjaxIot.DevicePostInfo(SubeiDeviceInfo.getInstance().DeviceImei, "设备报警", value + "-" + rule + "-" + ex.getMessage());
            return "";
        }
    }

    ///////////////////////////////////////////////////////////////////

    public void ReadDatas() {

        if (isReading) return;
        isReading = true;
        String tag = "读取数据";


        Log.d(tag, "----------------");
        Log.d(tag, "共" + SubeiDeviceInfo.getInstance().deviceTaps.Rows.size() + "个");
        _callback.Print("--------------------------------" + "共" + SubeiDeviceInfo.getInstance().deviceTaps.Rows.size() + "个");

        new UtilSubeiTask("").doTask(new UtilSubeiTask.Task() {
            @Override
            public SubeiReturnMessage onTask() {


                List<InputPostDeviceHexs> postDeviceHexs = new ArrayList<>();
                for (int i = 0; i < SubeiDeviceInfo.getInstance().deviceTaps.Rows.size(); i++) {

                    DeviceTaps.Item deviceRow = SubeiDeviceInfo.getInstance().deviceTaps.Rows.get(i);
                    DeviceGatways.Item deviceGatwayRow = SubeiDeviceInfo.getInstance().deviceGatways.Get(deviceRow.DeviceGatway);

                    if (deviceGatwayRow == null) {
                        deviceRow.UpdateStstus(EnumDeviceStatus.Status0offLine);
                        Log.d(tag, deviceRow.DeviceGatway + "---网关不存在1---" + deviceRow.DeviceName);
                        continue;
                    }

                    if (deviceGatwayRow.GatwayStatus != 1) {
                        deviceRow.UpdateStstus(EnumDeviceStatus.Status0offLine);
                        Log.d(tag, deviceRow.DeviceGatway + "---网关不存在2---" + deviceRow.DeviceName + "---" + deviceGatwayRow.GatwayStatus);
                        continue;
                    }

                    if (deviceRow.detail_hexs.size() == 0) {
                        Log.d(tag, deviceRow.DeviceGatway + "---无读取命令---" + deviceRow.DeviceName + "---" + SubeiCommonJson.getJson(deviceRow.detail_hexs));
                        continue;
                    }

                    List<String> hexRxs = new ArrayList<>();
                    for (int j = 0; j < deviceRow.detail_hexs.size(); j++) {

                        int atSeqno = j + 1;
                        String hex = deviceRow.detail_hexs.get(j);
                        String tx = hex + SubeiByteUtil.AddCrc_ModBus(hex);
                        String rx = socketServer.sendMessage(deviceGatwayRow.GatwayIp, deviceRow.DeviceName, tx);
                        SubeiDeviceInfo.getInstance().deviceAT.UpdateAt(deviceRow.DeviceGatway, deviceRow.DeviceNo, j + 1, rx);

                        if (rx.startsWith("err")) {
                            hexRxs.add(rx);
                            deviceRow.UpdateStstusErr(rx);
                            Log.e(tag, deviceRow.DeviceGatway + "---" + tx + "---" + rx + "---" + deviceRow.DeviceName);
                            continue;
                        }

                        hexRxs.add(rx);
                        deviceRow.UpdateField(atSeqno, rx);
                        String ret = deviceRow.DeviceGatway + "---" + tx + "---" + rx + "---" + deviceRow.DeviceName + "---" + deviceRow.detail_Fields.size() + "行";
                        _callback.Print(ret);
                        Log.w(tag, ret);
                    }
                    deviceRow.UpdateHexRx(hexRxs);

                    InputPostDeviceHexs postDeviceHex = new InputPostDeviceHexs();
                    postDeviceHex.DeviceNo = deviceRow.DeviceNo;
                    postDeviceHex.DeviceNoCustom = deviceRow.DeviceNoCustom;
                    postDeviceHex.DeviceHex = String.join(",", deviceRow.detail_hexs);
                    postDeviceHex.DeviceHexRx = String.join(",", hexRxs);
                    postDeviceHexs.add(postDeviceHex);

                    /////////////////////////////////////////////////////

                    if (deviceRow.DeviceNoLink != null && !deviceRow.DeviceNoLink.equals("")) {
                        //找到关联设备
                        DeviceTaps.Item deviceRowLink = SubeiDeviceInfo.getInstance().deviceTaps.GetRow(deviceRow.DeviceNoLink);
                        if (deviceRowLink != null) {

                            Log.d("关联字段", deviceRowLink.DeviceName + "-----------------");

                            //找到关联字段
                            List<DeviceTapField> fields = deviceRow.getFieldLinks();
                            for (DeviceTapField field : fields) {
                                DeviceTapField fieldLink = deviceRowLink.getFieldByCode(field.CodeLink);
                                if (fieldLink != null) {
                                    fieldLink.Value = field.Value;
                                    Log.d("关联字段", deviceRowLink.DeviceName + "---【" + fieldLink.Name + "】---" + fieldLink.Value);
                                }
                            }
                        }
                    }

                    /////////////////////////////////////////////////////
                    //判断是否报警
                    try {
                        for (DeviceTapField field : deviceRow.detail_Fields) {
                            //是否需要报警检查
                            if (field.WarnFlag > 0) {

                                if (field.WarnLevel1 == null) field.WarnLevel1 = "";
                                if (field.WarnLevel2 == null) field.WarnLevel2 = "";
                                if (field.WarnLevel3 == null) field.WarnLevel3 = "";

                                int warnLevel = 0;
                                String warnInfo = "";

                                String w3 = WarnCheck(field.Value, field.WarnLevel3);
                                if (!w3.equals("")) {
                                    warnLevel = 3;
                                    warnInfo = w3;
                                }

                                if (warnInfo.equals("")) {
                                    String w2 = WarnCheck(field.Value, field.WarnLevel2);
                                    if (!w2.equals("")) {
                                        warnLevel = 2;
                                        warnInfo = w2;
                                    }
                                }

                                if (warnInfo.equals("")) {
                                    String w1 = WarnCheck(field.Value, field.WarnLevel1);
                                    if (!w1.equals("")) {
                                        warnLevel = 1;
                                        warnInfo = w1;
                                    }
                                }

                                DeviceWarns.Item warnItem = SubeiDeviceInfo.getInstance().deviceWarns.GetWarning(deviceRow.ID, field.Code);
                                //不存在
                                if (warnItem == null) {
                                    if (!warnInfo.equals("")) {
                                        SubeiToastUtils.Toast("报警开始-" + deviceRow.DeviceName + "-" + warnInfo);
                                        SubeiDeviceInfo.getInstance().deviceWarns.Add(IotApplication.mContext, deviceRow, field, warnInfo);
                                        SubeiAjaxIot.DevicePostInfo(SubeiDeviceInfo.getInstance().DeviceImei, "设备报警", SubeiDeviceInfo.getInstance().deviceWarns.Rows.size() + "个-报警开始---" + deviceRow.DeviceName + "-" + field.Code + "---" + warnInfo);
                                    }
                                }
                                //已存在
                                else {
                                    if (warnInfo.equals("")) {
                                        SubeiToastUtils.Toast("报警结束-" + deviceRow.DeviceName + "-" + warnInfo);
                                        SubeiDeviceInfo.getInstance().deviceWarns.UpdateEnd(IotApplication.mContext, warnItem);
                                        SubeiAjaxIot.DevicePostInfo(SubeiDeviceInfo.getInstance().DeviceImei, "设备报警", SubeiDeviceInfo.getInstance().deviceWarns.Rows.size() + "个-报警结束---" + deviceRow.DeviceName + "-" + field.Code + "---" + warnInfo);
                                    }
                                }

                            }
                        }

                    } catch (Exception ex) {
                        SubeiAjaxIot.DevicePostInfo(SubeiDeviceInfo.getInstance().DeviceImei, "设备报警", SubeiDeviceInfo.getInstance().deviceWarns.Rows.size() + "个-报警结束---" + deviceRow.DeviceName + "-" + ex.getMessage() + "\r\n" + ex.getStackTrace());
                    }

                }

                /////////////////////////////////////////////////////
                //例外处理
                UpdateFieldValue("K00102", "K00116", SubeiConvert.toQty(SubeiDeviceInfo.getInstance().deviceTaps.GetDeviceElecV1(), 2));

                if (UtilsSubeiDate.GetDateDiff_BySec(datePost, SubeiDateUtils.getNow()) > 5) {
                    datePost = SubeiDateUtils.getNow();
                    new UtilSubeiTask("").doTask(new UtilSubeiTask.Task() {
                        @Override
                        public SubeiReturnMessage onTask() {
                            RootDevice.PostDataHex(postDeviceHexs);
                            return null;
                        }

                        @Override
                        public void onFinish(SubeiReturnMessage result) {

                        }
                    });
                }
                return null;
            }

            @Override
            public void onFinish(SubeiReturnMessage result) {
                isReading = false;
            }
        });

    }

    public void ReadDatasAsync() {

        if (isReading) return;
        isReading = true;
        String tag = "读取数据";

        try {

            Log.d(tag, "----------------");
            Log.d(tag, "共" + SubeiDeviceInfo.getInstance().deviceTaps.Rows.size() + "个");
            _callback.Print("--------------------------------" + "共" + SubeiDeviceInfo.getInstance().deviceTaps.Rows.size() + "个");

            for (int i = 0; i < SubeiDeviceInfo.getInstance().deviceTaps.Rows.size(); i++) {

                DeviceTaps.Item deviceRow = SubeiDeviceInfo.getInstance().deviceTaps.Rows.get(i);
                DeviceGatways.Item deviceGatwayRow = SubeiDeviceInfo.getInstance().deviceGatways.Get(deviceRow.DeviceGatway);

                if (deviceGatwayRow == null) {
                    deviceRow.UpdateStstus(EnumDeviceStatus.Status0offLine);
                    Log.w(tag, deviceRow.DeviceGatway + "---网关不存在1---" + deviceRow.DeviceName);
                    continue;
                }

                if (deviceGatwayRow.GatwayStatus != 1) {
                    Log.w(tag, deviceRow.DeviceGatway + "---网关不在线2---" + deviceRow.DeviceName + "---" + deviceGatwayRow.GatwayStatus);
                    deviceRow.UpdateStstus(EnumDeviceStatus.Status0offLine);
                    continue;
                }

                /////////////////////////////////////////////////////////

                List<String> hexRxs = new ArrayList<>();
                for (int j = 0; j < deviceRow.detail_hexs.size(); j++) {

                    int atSeqno = j + 1;
                    String hex = deviceRow.detail_hexs.get(j);
                    String tx = hex + SubeiByteUtil.AddCrc_ModBus(hex);
                    String rx = socketServer.sendMessage(deviceGatwayRow.GatwayIp, deviceRow.DeviceName, tx);
                    if (rx.startsWith("err")) {
                        hexRxs.add(rx);
                        deviceRow.UpdateStstusErr(rx);
                        Log.w(tag, deviceRow.DeviceGatway + "---" + tx + "---" + rx + "---" + deviceRow.DeviceName);
                        continue;
                    }

                    hexRxs.add(rx);
                    deviceRow.UpdateField(atSeqno, rx);
                    SubeiDeviceInfo.getInstance().deviceAT.UpdateAt(deviceRow.DeviceGatway, deviceRow.DeviceNo, j + 1, rx);

                    String ret = deviceRow.DeviceGatway + "---" + tx + "---" + rx + "---" + deviceRow.DeviceName + "---" + deviceRow.detail_Fields.size() + "行";
                    Log.d(tag, ret);
                    _callback.Print(ret);
                }
                deviceRow.UpdateHexRx(hexRxs);

            }

        } finally {
            isReading = false;
        }
    }

    ///////////////////////////////////////////////////////////////////

    public void UpdateFieldValue(String type, String fieldCode, String fielValue) {

        for (int i = 0; i < SubeiDeviceInfo.getInstance().deviceTaps.Rows.size(); i++) {
            DeviceTaps.Item deviceRow = SubeiDeviceInfo.getInstance().deviceTaps.Rows.get(i);
            if (deviceRow.DeviceType.equals(type)) {
                for (DeviceTapField field : deviceRow.detail_Fields) {
                    if (field.Code.equals(fieldCode)) {
                        field.Value = fielValue;
                        return;
                    }
                }
            }
        }
    }

    public static void InitTapsRows(Context context, List<RootDevice.DeviceItem> items) {

        //////////////////////////////////////////////////////////

        if (SubeiDeviceInfo.getInstance().deviceTaps.Rows.size() == 0) {
            //
            List<DeviceTaps.Item> deviceTapRows = new ArrayList<>();
            for (int i = 0; i < items.size(); i++) {
                RootDevice.DeviceItem item = items.get(i);
                deviceTapRows.add(new DeviceTaps.Item(10 + i, item.deviceId, item.deviceNo, item.deviceNo, item.deviceName, "", item.deviceTypeNo, item.deviceGatwayNoSub, item.deviceNo485, "", "", 50, 50));
            }
            //
            DeviceTaps.Save(context, deviceTapRows);
            SubeiDeviceInfo.getInstance().deviceTaps.Rows = DeviceTaps.GetRows();
            //
            for (int i = 0; i < SubeiDeviceInfo.getInstance().deviceTaps.Rows.size(); i++) {
                //
                DeviceTaps.Item tapRow = SubeiDeviceInfo.getInstance().deviceTaps.Rows.get(i);
                List<DeviceTapField> tapFields = RootDevice.GetFields(tapRow.DeviceType);
                for (DeviceTapField tapField : tapFields) {
                    tapField.TapId = tapRow.ID;
                }
                //
                tapRow.UpdateField(RootDevice.GetHex(tapRow.DeviceType), tapFields);
                DeviceTapField.Save(IotApplication.mContext, tapFields);
            }
        }
        //
        else {
            UpdateTapsRows(context, items);
        }

    }

    public static void UpdateTapsRows(Context context, List<RootDevice.DeviceItem> items) {

        List<DeviceTaps.Item> deviceTapRows_Insert = new ArrayList<>();

        for (int i = 0; i < items.size(); i++) {

            //获得远程的
            RootDevice.DeviceItem item = items.get(i);

            //获得本地的
            DeviceTaps.Item tapItem = GetDeviceTapItem(item.deviceId, SubeiDeviceInfo.getInstance().deviceTaps.Rows);
            if (tapItem == null) {
                deviceTapRows_Insert.add(new DeviceTaps.Item(10 + i, item.deviceId, item.deviceNo, item.deviceNo, item.deviceName, "", item.deviceTypeNo, item.deviceGatwayNoSub, item.deviceNo485, "", "", 50, 50));
            }
            //已存在
            else {

                //更新tap
//                tapItem.DeviceSeqno = 10 + i;
//                tapItem.DeviceNo = item.deviceNo;
//                tapItem.DeviceGatway = item.deviceGatwayNoSub;
//                tapItem.DeviceGatway485No = item.deviceNo485;
//                DeviceTaps.Save(context, tapItem);
//
//                //更新tapField
//                List<DeviceTapField> itemFields = RootDevice.GetFields(tapItem.DeviceType);
//                for (DeviceTapField itemField : itemFields) {
//
//                    itemField.TapId = tapItem.ID;
//                    DeviceTapField field = GetDeviceTapItemField(itemField.Code, tapItem.detail_Fields);
//                    if (field != null) {
//                        itemField.IsShow = field.IsShow;
//                        itemField.IsShowMaster = field.IsShowMaster;
//                        itemField.Unit = field.Unit;
//                        itemField.id = field.id;
//                    } else {
//                        itemField.IsShowMaster = false;
//                    }
//                }
//
//                //保存
//                tapItem.UpdateField(RootDevice.GetHex(tapItem.DeviceType), itemFields);
//                DeviceTapField.Save(IotApplication.mContext, itemFields);

            }

        }

        //获取
        DeviceTaps.Save(context, deviceTapRows_Insert);
        SubeiDeviceInfo.getInstance().deviceTaps.Rows = DeviceTaps.GetRows();

    }

    ////////////////////////////////////////////////////////////////////

    static RootDevice.DeviceItem GetDeviceItem(String deviceId, List<RootDevice.DeviceItem> items) {
        //更新编号，名称
        for (int k = 0; k < items.size(); k++) {
            //
            RootDevice.DeviceItem item = items.get(k);
            if (item.deviceId.equals(deviceId)) {
                return item;
            }
        }
        return null;
    }

    static DeviceTaps.Item GetDeviceTapItem(String deviceId, List<DeviceTaps.Item> items) {
        //更新编号，名称
        for (int k = 0; k < items.size(); k++) {
            //
            DeviceTaps.Item item = items.get(k);
            if (item.DeviceID.equals(deviceId)) {
                return item;
            }
        }
        return null;
    }


    static DeviceTapField GetDeviceTapItemField(String Code, List<DeviceTapField> fields) {
        //更新编号，名称
        for (int k = 0; k < fields.size(); k++) {
            //
            DeviceTapField field = fields.get(k);
            if (field.Code.equals(Code)) {
                return field;
            }
        }
        return null;
    }

}
