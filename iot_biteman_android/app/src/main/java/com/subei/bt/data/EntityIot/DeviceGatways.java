package com.subei.bt.data.EntityIot;

import com.subei.subei_tools.commonDate.SubeiDateUtils;
import com.subei.subei_ui.IotUI.Entity.EntityField;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class DeviceGatways {

    //    PE11：E8FDF8D7F957
    //5个设备 智能电表 （斯可络空压机）DB202208150001
    //    智能电表 （寿力空压机）  DB202209140002
    //    智能电表 （朝宇冷干过滤机）DB202305040003
    //    斯可络空压机   0072108-046
    //    寿力空压机      37212050131
    //
    //    PE11：E8FDF8D7FA31
    //1个设备 朝宇冷干过滤机 202110216666
    //
    //    PE11：E8FDF8D7F930
    //2个设备 管道流量计1  VM6-1719033
    //    管道流量计2  LLJ202303310002
    //
    //    PE11:  E8FDF8D7FA39
    //2个设备 管道流量计3  LLJ202303300001
    //    智能电表（装配）DB2023003290002

    //【2023-09-20 07:15:34.3562】1接收签到：383030303034313030307C3836313535313035323739323439367C38393836303434303139313843313031383737337C3436303034363039393130383737337C302E3030303030302C302E3030303030307C010308---
    // [  {    "name": "deviceNet",    "unit": "",    "value": "04",    "hex": ""  },  {    "name": "deviceType",    "unit": "",    "value": "1000",    "hex": ""  },  {    "name": "deviceNo",    "unit": "",    "value": "861551052792496",    "hex": ""  },  {    "name": "deviceCCID",    "unit": "",    "value": "898604401918C1018773",    "hex": ""  },  {    "name": "deviceIMSI",    "unit": "",    "value": "460046099108773",    "hex": ""  },  {    "name": "deviceGPS",    "unit": "",    "value": "0.000000,0.000000",    "hex": ""  },  {    "name": "deviceVer",    "unit": "",    "value": "010308",    "hex": ""  }]

    //【2023-09-20 07:18:44.8003】2接收心跳：343030303034313030307C3131352E3539333237362C33382E3030353535307C000D---
    // [  {    "name": "deviceGPS",    "unit": "",    "value": "115.593276,38.005550",    "hex": ""  },  {    "name": "deviceRssi",    "unit": "",    "value": "13",    "hex": ""  }]

    public class Item {

        @EntityField(code = "", name = "ID", value = "", unit = "")
        public int ID = 0;
        @EntityField(code = "", name = "网关编号", value = "", unit = "")
        public String GatwayNo = "";
        @EntityField(code = "", name = "网关名称", value = "", unit = "")
        public String GatwayName = "";
        @EntityField(code = "", name = "网关IP", value = "", unit = "")
        public String GatwayIp = "";
        @EntityField(code = "", name = "网关状态", value = "", unit = "")
        public int GatwayStatus = 0;
        @EntityField(code = "", name = "签到时间", value = "", unit = "")
        public Date GatwayDateSign;
        @EntityField(code = "", name = "心跳时间", value = "", unit = "")
        public Date GatwayDateHeart;
    }

    public List<Item> Rows = new ArrayList<>();

    public void Add(String gatwayNo, String getwayName) {
        Item row = Get(gatwayNo);
        if (row == null) {
            row = new Item();
            row.GatwayNo = gatwayNo;
            row.GatwayName = getwayName;
            Rows.add(row);
        }
    }

    public Item Get(String deviceGatwayNo) {
        for (int i = 0; i < Rows.size(); i++) {
            if (Rows.get(i).GatwayNo.equals(deviceGatwayNo)) {
                return Rows.get(i);
            }
        }
        return null;
    }

    public Item GetByIp(String deviceGatwayIp) {
        for (int i = 0; i < Rows.size(); i++) {
            if (Rows.get(i).GatwayIp.equals(deviceGatwayIp)) {
                return Rows.get(i);
            }
        }
        return null;
    }

    public Item Sign(String deviceNo, String deviceIp) {
        if (deviceNo.equals("")) return null;
        Item row = Get(deviceNo);
        if (row != null) {
            row.GatwayIp = deviceIp;
            row.GatwayStatus = 1;
            row.GatwayDateSign = SubeiDateUtils.getNow();
            row.GatwayDateHeart = SubeiDateUtils.getNow();
        }
        return row;
    }

    public Item HeartByIp(String deviceIp) {
        Item row = GetByIp(deviceIp);
        if (row != null) {
            row.GatwayStatus = 1;
            row.GatwayDateHeart = SubeiDateUtils.getNow();
        }
        return row;
    }

    public Item DeleteByIp(String deviceIp) {
        Item row = GetByIp(deviceIp);
        if (row != null) {
            row.GatwayStatus = 2;
        }
        return row;
    }

}
