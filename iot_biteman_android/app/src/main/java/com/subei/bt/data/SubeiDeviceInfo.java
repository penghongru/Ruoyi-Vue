package com.subei.bt.data;

import android.os.Build;
import android.util.Log;

import com.subei.IotApplication;
import com.subei.bt.data.EntityIot.DeviceType;
import com.subei.subei_tools.commonDate.SubeiDateUtils;
import com.subei.subei_ui.IotUI.Entity.EntityBase;
import com.subei.subei_ui.IotUI.Entity.EntityData;
import com.subei.bt.data.EntityIot.DeviceGatways;
import com.subei.bt.data.Entity.DeviceSetting;
import com.subei.bt.data.EntityIot.DeviceWarns;
import com.subei.bt.data.Enum.EnumDeviceRunModel;
import com.subei.bt.data.Enum.EnumDeviceRunStep;
import com.subei.bt.data.Enum.EnumDeviceStatus;
import com.subei.bt.data.EntityIot.DeviceTaps;
import com.subei.bt.data.EntityIot.DeviceAT;
import com.subei.tools.System.SubeiApp;
import com.subei.subei_tools.common.SubeiCommon;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static java.lang.Math.abs;

//设备
public class SubeiDeviceInfo extends EntityBase {

    public static String TAG = "设备信息";

    private volatile static SubeiDeviceInfo uniqueInstance;

    //采用Double CheckLock(DCL)实现单例
    public static SubeiDeviceInfo getInstance() {
        if (uniqueInstance == null) {
            synchronized (SubeiDeviceInfo.class) {
                if (uniqueInstance == null) {

                    uniqueInstance = new SubeiDeviceInfo();

                    //初始化
                    SubeiDeviceInfo.getInstance().DeviceImei = SubeiCommon.Setting.GetDeviceNo();

                    //调取配置
                    SubeiDeviceInfo.getInstance().deviceInfoBase.Get();

                    //设备版本必须读取
                    SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceVersion = SubeiApp.GetApkVersion(IotApplication.mContext);
                    Log.d(SubeiDeviceInfo.TAG, "版本" + SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceVersion + "---androidVersion:" + Build.VERSION.RELEASE);

                    //获取1setting
                    SubeiDeviceInfo.getInstance().deviceInfoSettings = DeviceSetting.GetRows();

                    //获取设备列表
                    SubeiDeviceInfo.getInstance().deviceTaps.Rows = DeviceTaps.GetRows();

                }
            }
        }
        return uniqueInstance;
    }

    public transient boolean DeviceIsFaceOpen = false;

    // 是否登录
    public boolean isLogin = false;

    public boolean isStart = false;

    public String DeviceImei = "";
    public Date DeviceDateFace = SubeiDateUtils.strToDate("2000-01-01");
    public Date DeviceDateBanner = SubeiDateUtils.strToDate("2000-01-01");

    //运行模式
    public EnumDeviceRunModel DeviceRunModel = EnumDeviceRunModel.Model1Hand;    //运行模式
    public EnumDeviceRunStep DeviceRunStep = EnumDeviceRunStep.Step0None;
    public EnumDeviceStatus DeviceStatus = EnumDeviceStatus.Status1Fee;

    public Date DeviceDateSign = null;
    public Date DeviceDateHeart = SubeiDateUtils.getNextDate_AddSec(SubeiDateUtils.getNowDate(), -45);

    ///////////////////////////////////////////////////////////


    //基本数据
    public SubeiDeviceInfoBase deviceInfoBase = new SubeiDeviceInfoBase();

    //设备数据
    public List<EntityData> deviceInfoData = new ArrayList<>();

    //设备设置
    public List<DeviceSetting> deviceInfoSettings = new ArrayList<>();


    //设备AT
    public SubeiDeviceInfoAt deviceInfoDataAt = new SubeiDeviceInfoAt();

    //设备Mqtt
    public List<EntityData> deviceInfoAtSwitch = new ArrayList<>();

    //设备Mqtt
    public transient SubeiDeviceInfoMqtt deviceInfoMqtt = new SubeiDeviceInfoMqtt();

    ///////////////////////////////////

    //设备类型
    public transient List<DeviceType> deviceTypes = new ArrayList();

    //设备网关
    public transient DeviceGatways deviceGatways = new DeviceGatways();

    //设备分控
    public DeviceTaps deviceTaps = new DeviceTaps();

    //设备报警
    public transient DeviceWarns deviceWarns = new DeviceWarns();

    //设备指令
    public transient DeviceAT deviceAT = new DeviceAT();

}