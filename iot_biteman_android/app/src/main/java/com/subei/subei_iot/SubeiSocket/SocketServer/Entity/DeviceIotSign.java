package com.subei.subei_iot.SubeiSocket.SocketServer.Entity;

import com.subei.subei_ui.IotUI.Entity.EntityField;
import com.subei.subei_tools.common.SubeiByteUtil;

public class DeviceIotSign {

    /// <summary>
    ///
    /// </summary>
    @EntityField(group = "", code = "", name = "网络方式", value = "", unit = "", type = "")
    public String deviceNet;
    /// <summary>
    ///
    /// </summary>
    @EntityField(group = "", code = "", name = "设备分类", value = "", unit = "", type = "")
    public String deviceType;
    /// <summary>
    ///
    /// </summary>
    @EntityField(group = "", code = "", name = "设备编号", value = "", unit = "", type = "")
    public String deviceNo;
    /// <summary>
    ///
    /// </summary>
    @EntityField(group = "", code = "", name = "CCID", value = "", unit = "", type = "")
    public String deviceCCID;
    /// <summary>
    ///
    /// </summary>
    @EntityField(group = "", code = "", name = "IMSI", value = "", unit = "", type = "")
    public String deviceIMSI;
    /// <summary>
    ///
    /// </summary>
    @EntityField(group = "", code = "", name = "GPS", value = "", unit = "", type = "")
    public String deviceGPS;
    /// <summary>
    ///
    /// </summary>
    @EntityField(group = "", code = "", name = "Ver", value = "", unit = "", type = "")
    public String deviceVer;
    /// <summary>
    ///
    /// </summary>
    @EntityField(group = "", code = "", name = "Hex", value = "", unit = "", type = "")
    public String deviceHex;

    /// <summary>
    ///
    /// </summary>
    public DeviceIotSign(String hex) {

        //8000013000|%MAC|      |     |    |%VER
        //8000030000|%MAC|%ICCID|%IMSI|%GPS|%VER|
        //8000040000|%IMEI|%ICCID|%IMSI|%GPS|%VER
        //383030303034303030337C3836363236323034353736353933397C38393836303434363130313938303139333435327C3436303034363631333930333435327C3131332E3935303536392C32322E3537313438337C010203
        //383030303033303030307C3938443836334146443639307C2549434349447C25494D53497C302E3030303030302C302E3030303030307C012A097C

        String[] fields = hex.replace("7C", "|").split("\\|");
        deviceNo = fields.length <= 1 ? "" : SubeiByteUtil.hexToAscii(fields[1]);

        //处理一些之前没有|分隔的DTU (主要是wifi版本的)
        if (deviceNo.length() > 15) {
            if (deviceNo.startsWith("98")) {
                deviceNo = deviceNo.substring(0, 12);
                deviceHex = deviceNo.substring(12);
            }
        }

        if (fields.length < 2 || hex.length() < 20) {
            return;
        }

        String strCmd = SubeiByteUtil.hexToAscii(hex.substring(0, 8));  //动作类型
        deviceNet = SubeiByteUtil.hexToAscii(hex.substring(8, 8 + 4)); //设备分类 01网口 02 2G 04 4G
        deviceType = SubeiByteUtil.hexToAscii(hex.substring(12, 12 + 8)); //产品分类

        if (deviceNet.startsWith("Y")) {

            deviceCCID = "";
            deviceIMSI = "";
            deviceGPS = "";
            deviceVer = "";

            //最后一段为指令数据
            deviceHex = fields.length > 2 ? fields[2] : "";

        } else {

            deviceCCID = fields.length <= 2 ? "" : SubeiByteUtil.hexToAscii(fields[2]);
            if (deviceCCID.startsWith("%")) deviceCCID = "";
            deviceIMSI = fields.length <= 3 ? "" : SubeiByteUtil.hexToAscii(fields[3]);
            if (deviceIMSI.startsWith("%")) deviceIMSI = "";
            deviceGPS = fields.length <= 4 ? "" : SubeiByteUtil.hexToAscii(fields[4]);
            if (deviceGPS.startsWith("%")) deviceGPS = "";
            deviceVer = fields.length <= 5 ? "" : fields[5];

            //无数据
            deviceHex = "";
        }
    }

}
