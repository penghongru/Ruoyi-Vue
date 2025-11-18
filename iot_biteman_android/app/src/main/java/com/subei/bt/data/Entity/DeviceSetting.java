package com.subei.bt.data.Entity;

import android.util.Log;

import com.subei.IotApplication;
import com.subei.subei_ui.IotUI.Entity.EntityBase;
import com.subei.subei_ui.IotUI.Entity.EntityField;
import com.subei.bt.data.SubeiDeviceInfo;
import com.subei.bt.data.sqlite.common.SubeiSqliteDeviceSetting;

import java.util.ArrayList;
import java.util.List;

//设备数据
public class DeviceSetting extends EntityBase {

    @EntityField(code = "", name = "ID", value = "", unit = "", type = "")
    public int ID = 0;
    @EntityField(code = "", name = "参数分组", value = "", unit = "", type = "")
    public String ParamGroup = "";
    @EntityField(code = "", name = "参数编号", value = "", unit = "", type = "")
    public String ParamCode = "";
    @EntityField(code = "", name = "参数名称", value = "", unit = "", type = "")
    public String ParamName = "";
    @EntityField(code = "", name = "参数值", value = "", unit = "", type = "")
    public String ParamValue = "";

    public DeviceSetting() {
    }

    public DeviceSetting(String group, String code, String Name, String value) {
        ParamGroup = group;
        ParamCode = code;
        ParamName = Name;
        ParamValue = value;
    }

    /////////////////////////////////////////////////////////////////////

    public static String GetValueString(String code) {
        for (DeviceSetting setting : SubeiDeviceInfo.getInstance().deviceInfoSettings) {
            if (setting.ParamCode.equals(code)) {
                return setting.ParamValue;
            }
        }
        return "";
    }

    public static double GetValueDouble(String code) {
        try {
            return Double.parseDouble(GetValueString(code));
        } catch (Exception ex) {
        }
        return 0;
    }

    public static Integer GetValueInt(String code) {
        try {
            return Integer.parseInt(GetValueString(code));
        } catch (Exception ex) {
        }
        return 0;
    }

    public static void SetValue(String code, String value) {
        boolean b = false;
        for (DeviceSetting setting : SubeiDeviceInfo.getInstance().deviceInfoSettings) {
            if (setting.ParamCode.equals(code)) {
                setting.ParamValue = value;
                b = true;
                break;
            }
        }
        if (!b) {
            DeviceSetting setting = new DeviceSetting();
            setting.ParamCode = code;
            setting.ParamValue = value;
            setting.ParamName = code;
            SubeiDeviceInfo.getInstance().deviceInfoSettings.add(setting);
        }
    }

    public static void SetValue(String code, String name, String value) {
        boolean b = false;
        for (DeviceSetting setting : SubeiDeviceInfo.getInstance().deviceInfoSettings) {
            if (setting.ParamCode.equals(code)) {
                setting.ParamValue = value;
                b = true;
                break;
            }
        }
        if (!b) {
            DeviceSetting setting = new DeviceSetting();
            setting.ParamCode = code;
            setting.ParamName = name;
            setting.ParamValue = value;
            SubeiDeviceInfo.getInstance().deviceInfoSettings.add(setting);
        }
    }

    public static void UpdateValue(String code, String value) {
        for (DeviceSetting setting : SubeiDeviceInfo.getInstance().deviceInfoSettings) {
            if (setting.ParamCode.equals(code)) {
                Log.i("远程修改", "设置值修改---" + setting.ParamCode + "---" + setting.ParamValue + "---" + value);
                setting.ParamValue = value;
                break;
            }
        }
    }

    ///////////////////////////////////////////////////////

    public static List<DeviceSetting> GetInit() {

        List<DeviceSetting> rows = new ArrayList<>();
        //
        return rows;
    }

    public static List<DeviceSetting> GetRows() {

        List<DeviceSetting> rowsInit = GetInit();

        SubeiSqliteDeviceSetting sqliteDeviceSetting = new SubeiSqliteDeviceSetting(IotApplication.mContext);
        List<DeviceSetting> rows = sqliteDeviceSetting.GetRows(DeviceSetting.class);

        if (rows.size() == 0 || rowsInit.size() != rows.size()) {
            //
            sqliteDeviceSetting.deleteAll();
            sqliteDeviceSetting.AddOrUpdate(rowsInit);
            rows = sqliteDeviceSetting.GetRows(DeviceSetting.class);
            return rows;
        } else {
            for (DeviceSetting rowInit : rowsInit) {
                for (DeviceSetting row : rows) {
                    if (rowInit.ParamCode.equals(row.ParamCode)) {
                        rowInit.ID = row.ID;
                        rowInit.ParamValue = row.ParamValue;
                        break;
                    }
                }
            }
            sqliteDeviceSetting.AddOrUpdate(rowsInit);
            return rowsInit;
        }
    }

}
