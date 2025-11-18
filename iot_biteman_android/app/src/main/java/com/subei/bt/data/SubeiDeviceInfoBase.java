package com.subei.bt.data;

import com.subei.IotApplication;
import com.subei.subei_ui.IotUI.Entity.EntityBase;
import com.subei.subei_ui.IotUI.Entity.EntityField;
import com.subei.bt.data.Enum.EnumDeviceType;
import com.subei.bt.data.sqlite.SubeiSqliteDeviceBase;

import java.util.List;

//设备
public class SubeiDeviceInfoBase extends EntityBase {

    public static String TAG = "设备信息";

    @EntityField(code = "", name = "ID", value = "", unit = "", type = "")
    public int ID = 0;
    @EntityField(code = "", name = "设备ID", value = "", unit = "", type = "string")
    public int DeviceId = 0;
    @EntityField(code = "", name = "设备名称", value = "", unit = "", type = "string")
    public String DeviceName = "";
    @EntityField(code = "", name = "设备标题", value = "", unit = "", type = "string")
    public String DeviceTitle = "贝腾气质量智控系统";
    @EntityField(code = "", name = "网络图片logo", value = "", unit = "", type = "string")
    public String DevicePhotoLogo = "";
    @EntityField(code = "", name = "网络图片bg", value = "", unit = "", type = "string")
    public String DevicePhotoBg = "";
    @EntityField(code = "", name = "设备类型", value = "", unit = "", type = "string")
    public String DeviceType = "";
    @EntityField(code = "", name = "设备IP", value = "", unit = "", type = "string")
    public String DeviceIP = "";
    @EntityField(code = "", name = "设备密码", value = "", unit = "", type = "string")
    public String DevicePwd = "888888";
    @EntityField(code = "", name = "网络类型", value = "", unit = "", type = "string")
    public String DeviceNetType = "";
    @EntityField(code = "", name = "信号强度", value = "", unit = "", type = "string")
    public String DeviceRssi = "";
    @EntityField(code = "", name = "设备CCID", value = "", unit = "", type = "string")
    public String DeviceCcid = "";

    @EntityField(code = "", name = "设备版本", value = "", unit = "", type = "string")
    public String DeviceVersion = "";

    @EntityField(code = "", name = "设备定位", value = "", unit = "", type = "string")
    public String DeviceLocation = "";

    @EntityField(code = "", name = "设备Cname", value = "", unit = "", type = "string")
    public String DeviceCname = "";

    @EntityField(code = "", name = "设备开关列表", value = "", unit = "", type = "string")
    public String DeviceSwitchOns = "";

    @EntityField(code = "", name = "设备任务错误", value = "", unit = "", type = "string")
    public String DeviceTaskIntroErr = "";

    //是否测试UI
    @EntityField(code = "", name = "是否测试", value = "", unit = "", type = "string")
    public boolean DeviceRunIsTest = false;

    //是否测试UI
    @EntityField(code = "", name = "是否测试UI", value = "", unit = "", type = "string")
    public boolean DeviceRunIsTestUI = false;

    /////////////////////////////////////////////////////////////

    public void Get(){
        SubeiSqliteDeviceBase subeiSqliteDeviceBase = new SubeiSqliteDeviceBase(IotApplication.mContext);
        List<SubeiDeviceInfoBase> infoBases = subeiSqliteDeviceBase.GetRows(SubeiDeviceInfoBase.class);
        if (infoBases.size() > 0) {
            SubeiDeviceInfo.getInstance().deviceInfoBase = infoBases.get(0);
        }
    }

    public void UpdateDeviceType(EnumDeviceType enumDeviceType) {
        SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceType = enumDeviceType.getName();
        SubeiSqliteDeviceBase subeiSqliteDeviceBase = new SubeiSqliteDeviceBase(IotApplication.mContext);
        subeiSqliteDeviceBase.AddOrUpdate(SubeiDeviceInfo.getInstance().deviceInfoBase);
    }

    public void UpdateDevicePhoto() {
        SubeiSqliteDeviceBase subeiSqliteDeviceBase = new SubeiSqliteDeviceBase(IotApplication.mContext);
        subeiSqliteDeviceBase.AddOrUpdate(SubeiDeviceInfo.getInstance().deviceInfoBase);
    }

    public void UpdateDeviceSetup() {
        SubeiSqliteDeviceBase subeiSqliteDeviceBase = new SubeiSqliteDeviceBase(IotApplication.mContext);
        subeiSqliteDeviceBase.AddOrUpdate(SubeiDeviceInfo.getInstance().deviceInfoBase);
    }
}