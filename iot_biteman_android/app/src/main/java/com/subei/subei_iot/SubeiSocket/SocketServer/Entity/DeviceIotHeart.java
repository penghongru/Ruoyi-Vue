package com.subei.subei_iot.SubeiSocket.SocketServer.Entity;

import com.subei.subei_ui.IotUI.Entity.EntityField;
import com.subei.subei_tools.common.SubeiByteUtil;

public class DeviceIotHeart {

    /// <summary>
    ///
    /// </summary>
    @EntityField(group = "", code = "", name = "设备类型", value = "", unit = "", type = "")
    public String deviceType;
    /// <summary>
    ///
    /// </summary>
    @EntityField(group = "", code = "", name = "GPS", value = "", unit = "", type = "")
    public String deviceGPS;
    /// <summary>
    ///
    /// </summary>
    @EntityField(group = "", code = "", name = "信号强度", value = "", unit = "", type = "")
    public int deviceRssi;

    public DeviceIotHeart(String hex) {

        String[] fields = hex.replace("7C", "|").split("\\|");

        try {
            deviceType = SubeiByteUtil.hexToAscii(hex.substring(12, 12 + 8)); //产品分类
        } catch (Exception ex) {
            deviceType = "";
        }

        deviceGPS = fields.length <= 1 ? "" : SubeiByteUtil.hexToAscii(fields[1]);
        deviceRssi = fields.length <= 2 ? 0 : SubeiByteUtil.hexStr2int(fields[2]);
    }

}
