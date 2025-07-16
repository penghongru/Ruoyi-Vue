package com.subei.bt.data.EntityIot;

import android.util.Log;

import com.subei.subei_tools.commonDate.SubeiDateUtils;

import java.util.ArrayList;
import java.util.List;

public class DeviceAT {

    public class Data {
        public String DeviceGatway;
        public String DeviceNo;
        public String DeviceName;
        public String DeviceType;
        public int DeviceAtSeqno;
        public int DeviceAtCount;
        public String DeviceAtDate;
        public String DeviceAtTx;
        public String DeviceAtRx;

    }

    public List<Data> Rows = new ArrayList<>();

    public void Add(String deviceGatway, String deviceNo, String deviceName, String deviceType, int deviceAtSeqno, String deviceAtTx) {
        Data row = new Data();
        row.DeviceGatway = deviceGatway;
        row.DeviceNo = deviceNo;
        row.DeviceName = deviceName;
        row.DeviceType = deviceType;
        row.DeviceAtSeqno = deviceAtSeqno;
        row.DeviceAtTx = deviceAtTx;
        row.DeviceAtCount = 0;
        Rows.add(row);
    }

    public Data Get(String deviceGatway, String deviceNo, int atSeqno) {
        for (int i = 0; i < Rows.size(); i++) {
            Data row = Rows.get(i);
            if (row.DeviceGatway.equals(deviceGatway) && row.DeviceNo.equals(deviceNo) && row.DeviceAtSeqno == atSeqno) {
                return row;
            }
        }
        return null;
    }

    public void UpdateAt(String deviceGatway, String deviceNo, int atSeqno, String atRx) {
        Data row = Get(deviceGatway, deviceNo, atSeqno);
        if (row != null) {
            row.DeviceAtRx = atRx;
            row.DeviceAtDate = SubeiDateUtils.getStringDate();
            row.DeviceAtCount++;
        } else {
            Log.d("指令不存在", deviceGatway + "-" + deviceNo + "-" + atSeqno + "-" + atRx);
        }
    }


}
