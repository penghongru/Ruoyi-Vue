package com.subei.bt.ui.deviceBt;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.widget.RelativeLayout;

import androidx.fragment.app.FragmentTransaction;

import java.net.Socket;

import com.subei.bt.R;
import com.subei.bt.base.BaseActivity;
import com.subei.bt.base.BaseFragment;
import com.subei.bt.api.entity.Input.InputDeviceInfoSetting;
import com.subei.bt.data.EntityIot._Hex;
import com.subei.bt.data.EntityIot.DeviceGatways;
import com.subei.bt.ui.deviceBt.fragment.EnumFragment;
import com.subei.bt.ui.deviceBt.fragment.FragmentHeader;
import com.subei.bt.ui.deviceBt.fragment.FragmentHome1;
import com.subei.bt.ui.deviceBt.fragment.FragmentHome2Data;
import com.subei.bt.ui.deviceBt.fragment.FragmentHome3Device;
import com.subei.bt.ui.deviceBt.fragment.FragmentHome4Work;
import com.subei.bt.ui.deviceBt.fragment.FragmentHome5Devicewarn;
import com.subei.bt.ui.deviceBt.fragment.FragmentHome6Export;
import com.subei.bt.ui.deviceBt.fragment.FragmentMenu;
import com.subei.subei_iot.SubeiCamera.view.Camera2FragmentPhoto;
import com.subei.tools.common.SubeiCommonJson;
import com.subei.tools.common.SubeiCommonUtils;
import com.subei.tools.common.SubeiConvert;
import com.subei.tools.commonNet.SubeiNetUtils;
import com.subei.subei_ui.Activity.ActivityLauncher;
import com.subei.tools.SubeiTask.UtilSubeiTask;
import com.subei.tools.SubeiTask.UtilSubeiTimer;
import com.subei.subei_ui.IotUI.Entity.EntityData;
import com.subei.bt.data.EntityIot.DeviceTapField;
import com.subei.bt.data.EntityIot.DeviceTaps;
import com.subei.bt.data.Enum.EnumDeviceStatus;
import com.subei.bt.data.SubeiDeviceInfo;
import com.subei.bt.data.Entity.DeviceSetting;
import com.subei.bt.data.SubeiDeviceIot;
import com.subei.bt.data.SubeiDeviceIotTcp;
import com.subei.bt.data.eventBus.EventBusDefault;
import com.subei.bt.data.eventBus.EventMessage;
import com.subei.bt.ui.deviceBt.data.SubeiDeviceData;
import com.subei.bt.ui.deviceBt.data.SubeiDeviceInfoSave;
import com.subei.bt.data.EntityIot._task;
import com.subei.tools.common.SubeiCommon;
import com.subei.tools.common.SubeiReturnMessage;
import com.subei.tools.commonMusic.SubeiSpeechUtils;
import com.subei.subei_ui.IotUI.SubeiUiUtils;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends BaseActivity {

    //region 初始化

    public static final String TAG = "MainActivity";

    Handler mMainHandler = new Handler(); //每隔1s循环执行run方法

    RelativeLayout r_main;

    RelativeLayout btn_test;

    // 上次数据采集时间
    private java.util.Date lastDataCollectionTime = null;

    //endregion

    //region 定时任务

    //检查任务-每秒
    Runnable r = new Runnable() {
        @Override
        public void run() {

            if (!SubeiNetUtils.isConnected(MainActivity.this)) {
                SubeiCommon.Toast(MainActivity.this, "无网络请检查");
                finish();
            }

            // 定时数据采集 - 每60秒执行一次
            // 检查距离上次采集是否已经过了60秒
            long diff = 0;
            if (lastDataCollectionTime != null) {
                diff = com.subei.tools.commonDate.UtilsSubeiDate.GetDateDiff_BySec(lastDataCollectionTime, com.subei.tools.commonDate.UtilsSubeiDate.getNow());
            }

            if (lastDataCollectionTime == null || diff >= 60) {
                lastDataCollectionTime = com.subei.tools.commonDate.UtilsSubeiDate.getNow();
                test.ReadDatas();
            }

            if (SubeiDeviceInfo.getInstance().DeviceDateSign != null) {
                try {
                    //上报数据
                    List<EntityData> entityFields = SubeiDeviceData.getInstance().GetFields();
                    String jsonData = "[]"; //SubeiCommon.getJson(entityFields);
                    //
                    String jsonDataSetting = ""; //SubeiCommon.getJson(SubeiDeviceInfo.getInstance().deviceInfoSettings);
                    //
                    String jsonDataSwtich = ""; // SubeiCommon.getJson(SubeiDeviceInfo.getInstance().deviceInfoDataAt.switchListOn.ListSwitchs_On);
                    //
                    SubeiDeviceIot.getInstance().TaskDeviceHeart(jsonData, jsonDataSetting, jsonDataSwtich);
                } catch (Exception ex) {
                }
            }

            //每隔1s循环执行run方法
            mMainHandler.postDelayed(r, 1 * 1000);

        }
    };

    //endregion

    //region 设备操作

    String TaskDeviceHexTran(String tx) {

        String rx = "";

        String[] strs = tx.replace("AT+HexTran=", "").split(",");
        if (strs.length != 3) {
            return "err:错误的参数";
        }

        int seqno = SubeiConvert.convertStringToInt(strs[0], 1);
        String deviceTypeNo = strs[1];
        String deviceHex = strs[2];

        boolean b = false;
        for (DeviceTaps.Item item : SubeiDeviceInfo.getInstance().deviceTaps.Rows) {
            if (item.DeviceType.equals(deviceTypeNo)) {
                List<DeviceTapField> fields = new ArrayList<>();
                for (int i = 0; i < item.detail_Fields.size(); i++) {
                    if (item.detail_Fields.get(i).AtSeqno == seqno) {
                        fields.add(item.detail_Fields.get(i));
                    }
                }
                rx = SubeiCommonJson.getJson(_Hex.GetHexFields(seqno, deviceHex, fields));
                b = true;
                break;
            }
        }

        if (!b) {
            return "err:找不到设备分类-" + deviceTypeNo + "-" + seqno;
        }

        Log.d(TAG, "回复消息---" + rx);
        return rx;

    }

    String TaskDeviceSwitchOn(String switchName) {

        boolean b = LastFragmentMame == EnumFragment.fragmentHome2Hard;
        if (!b) {
            fragmentMenu.changeTab(EnumFragment.fragmentHome2Hard);
            SystemClock.sleep(500);
        }

        EventMessage message = new EventMessage(EventBusDefault.IotSwitchOn, switchName);
        EventBus.getDefault().post(message);
        return "ok-打开" + switchName;
    }

    String TaskDeviceSwitchOff(String switchName) {

        boolean b = LastFragmentMame == EnumFragment.fragmentHome2Hard;
        if (!b) {
            fragmentMenu.changeTab(EnumFragment.fragmentHome2Hard);
            SystemClock.sleep(500);
        }

        EventMessage message = new EventMessage(EventBusDefault.IotSwitchOff, switchName);
        EventBus.getDefault().post(message);
        return "ok-关闭" + switchName;
    }

    String TaskDeviceSetting(String info) {
        try {

            InputDeviceInfoSetting input = SubeiCommonJson.fromJson(info, InputDeviceInfoSetting.class);
            Log.i("远程修改", "=======================================");

            for (InputDeviceInfoSetting.Item item : input.SettingItems) {
                DeviceSetting.UpdateValue(item.ParamCode, item.ParamValue);
            }

            SubeiReturnMessage ret = SubeiDeviceInfoSave.SaveSetting(MainActivity.this);
            if (!ret.Status) {
                SubeiCommon.Toast(MainActivity.this, ret.Info);
                return "err:" + ret.Info;
            }

            EventMessage message = new EventMessage(EventBusDefault.IotUpdateInfoSetting, "");
            EventBus.getDefault().post(message);

            SubeiCommon.Toast(MainActivity.this, "远程更新设置成功");
            SubeiSpeechUtils.getInstance(MainActivity.this).speakText("远程更新设置成功");
            return "ok";

        } catch (Exception ex) {
            SubeiCommon.Toast(MainActivity.this, ex.getMessage());
            return "err:处理错误";
        }
    }

    String TaskDeviceSettingTaps(String info) {
        try {

            DeviceTaps input = SubeiCommonJson.fromJson(info, DeviceTaps.class);
            Log.i("远程修改", "=======================================");

            if (input.Rows.size() == 0) {
                SubeiCommon.Toast(MainActivity.this, "无分控信息");
                return "err:无分控信息";
            }

            for (DeviceTaps.Item _tapItem : input.Rows) {
                _tapItem.DeviceStatus = "";
                _tapItem.DeviceStatusName = "";
                _tapItem.DeviceStatusErr = "";
                _tapItem.DeviceWarnIntro = "";
                _tapItem.DeviceDateRead = "";
            }

            String tapName = "";
            for (DeviceTaps.Item _tapItem : input.Rows) {

                tapName = _tapItem.DeviceName;
                DeviceTaps.Item deviceTapItem = SubeiDeviceInfo.getInstance().deviceTaps.GetRow(_tapItem.DeviceNo);
                //
                _tapItem.ID = deviceTapItem == null ? 0 : deviceTapItem.ID;
                _tapItem.DeviceID = deviceTapItem.DeviceID;
                //
                DeviceTaps.Save(MainActivity.this, _tapItem);
            }

            SubeiDeviceInfo.getInstance().deviceTaps.Rows = DeviceTaps.GetRows();

            SubeiCommon.Toast(MainActivity.this, tapName + "-远程更新成功");
            SubeiSpeechUtils.getInstance(MainActivity.this).speakText(tapName + "-远程更新成功");
            return "ok";

        } catch (Exception ex) {
            ex.printStackTrace();
            SubeiCommon.Toast(MainActivity.this, ex.getMessage());
            return "err:处理错误---" + ex.getMessage();
        }
    }


    String TaskDeviceSettingTaps(String deviceTapNo, String info) {
        try {

            DeviceTaps input = SubeiCommonJson.fromJson(info, DeviceTaps.class);
            Log.i("远程修改", "=======================================");

            if (input.Rows.size() == 0) {
                SubeiCommon.Toast(MainActivity.this, "无分控信息");
                return "err:无分控信息";
            }

            for (DeviceTaps.Item _tapItem : input.Rows) {
                _tapItem.DeviceStatus = "";
                _tapItem.DeviceStatusName = "";
                _tapItem.DeviceStatusErr = "";
                _tapItem.DeviceWarnIntro = "";
                _tapItem.DeviceDateRead = "";
            }

            String tapName = "";
            for (DeviceTaps.Item _tapItem : input.Rows) {

                tapName = _tapItem.DeviceName;
                DeviceTaps.Item deviceTapItem = SubeiDeviceInfo.getInstance().deviceTaps.GetRow(deviceTapNo);
                //
                _tapItem.ID = deviceTapItem == null ? 0 : deviceTapItem.ID;
                _tapItem.DeviceID = deviceTapItem.DeviceID;
                //
                DeviceTaps.Save(MainActivity.this, _tapItem);
            }

            SubeiDeviceInfo.getInstance().deviceTaps.Rows = DeviceTaps.GetRows();

            SubeiCommon.Toast(MainActivity.this, tapName + "-远程更新成功");
            SubeiSpeechUtils.getInstance(MainActivity.this).speakText(tapName + "-远程更新成功");
            return "ok";

        } catch (Exception ex) {
            ex.printStackTrace();
            SubeiCommon.Toast(MainActivity.this, ex.getMessage());
            return "err:处理错误---" + ex.getMessage();
        }
    }

    String TaskDeviceSettingTapFields(String deviceTapNo, String info) {
        try {

            List<DeviceTapField> _tapItemFields = SubeiCommonJson.fromJsonList(info, DeviceTapField.class);
            Log.i("远程修改", "=======================================");

            if (_tapItemFields.size() == 0) {
                SubeiCommon.Toast(MainActivity.this, "无属性信息");
                return "err:无属性信息";
            }

            DeviceTaps.Item deviceTapItem = SubeiDeviceInfo.getInstance().deviceTaps.GetRow(deviceTapNo);
            if (deviceTapItem == null) {
                return "err:找不到分控";
            }

            for (DeviceTapField _tapItemField : _tapItemFields) {

                _tapItemField.id = 0;
                _tapItemField.TapId = deviceTapItem.ID;

                if (_tapItemField.WarnFlag == 1) {
                    Log.d("报警管理", SubeiCommonJson.getJson(_tapItemField));
                }
            }

            //
            DeviceTapField.deleteBatchByTapId(deviceTapItem.ID);
            DeviceTapField.Save(MainActivity.this, _tapItemFields);
            SubeiDeviceInfo.getInstance().deviceTaps.Rows = DeviceTaps.GetRows();

            SubeiCommon.Toast(MainActivity.this, deviceTapItem.DeviceName + "-远程更新成功");
            SubeiSpeechUtils.getInstance(MainActivity.this).speakText(deviceTapItem.DeviceName + "-远程更新成功");
            return "ok";

        } catch (Exception ex) {
            ex.printStackTrace();
            SubeiCommon.Toast(MainActivity.this, ex.getMessage());
            return "err:处理错误---" + ex.getMessage();
        }
    }

    ///////////////////////////////////////////////////

    //endregion

    //region Socketet

    _task test = new _task();

    void SubeiIotSocket() {
        new UtilSubeiTask("").doTask(new UtilSubeiTask.Task() {
            @Override
            public SubeiReturnMessage onTask() {
                //socket
                test.InitServer(new _task.Callback() {
                    @Override
                    public void Print(String info) {
                    }
                });

                // 初始化完成后,将SocketServer实例传递给SubeiDeviceIotTcp
                SubeiDeviceIotTcp.getInstance().setSocketServer(test.socketServer);
                Log.i("MainActivity", "【SocketServer】已设置本地TCP Server实例");

                return null;
            }

            @Override
            public void onFinish(SubeiReturnMessage result) {

            }
        });

    }

    //endregion

    //region MQTT通讯

    void SubeiIotMqttWork() {
        //
        SubeiDeviceIot.getInstance().SetContext(this);
        //
        SubeiDeviceIot.getInstance().mqttAtCallback = new SubeiDeviceIot.MqttAtCallback() {
            @Override
            public String onAt(String tx) {
                return TaskAtMqtt(tx);
            }
        };
        //签到操作(1首次)
        SubeiDeviceIot.getInstance().TaskDeviceSign();
    }

    String TaskAtMqtt(String tx) {
        try {

            //AT+HexTran
            if (tx.startsWith("AT+HexTran=")) {
                return TaskDeviceHexTran(tx);
            }
            //AT+SwitchOn=
            if (tx.startsWith("AT+SwitchOn=")) {
                return TaskDeviceSwitchOn(tx.replace("AT+SwitchOn=", ""));
            }
            //AT+SwitchOff=
            else if (tx.startsWith("AT+SwitchOff=")) {
                return TaskDeviceSwitchOff(tx.replace("AT+SwitchOff=", ""));
            }
            //AT+Setting=
            else if (tx.startsWith("AT+Setting=")) {
                return TaskDeviceSetting(tx.replace("AT+Setting=", ""));
            }
            //AT+SettingTaps=
            else if (tx.startsWith("AT+SettingTaps=")) {
                String str = tx.replace("AT+SettingTaps=", "");
                List<String> strs = SubeiCommonUtils.getStrs(str, "|");
                if (strs.size() < 2) {
                    return "err:配置错误";
                }
                return TaskDeviceSettingTaps(strs.get(1));
            }
            //AT+SettingTapFields=
            else if (tx.startsWith("AT+SettingTapFields=")) {
                String str = tx.replace("AT+SettingTapFields=", "");
                List<String> strs = SubeiCommonUtils.getStrs(str, "|");
                if (strs.size() < 2) {
                    return "err:配置错误";
                }
                return TaskDeviceSettingTapFields(strs.get(0), strs.get(1));
            }
            //异常
            else {
                return "err:未知命令-" + tx;
            }
        }
        //
        catch (Exception ex) {
            return "err:未知命令-" + tx;
        }
    }

    //endregion

    //region TCP通讯

    void SubeiIotTcpWork() {
        //
        SubeiDeviceIotTcp.getInstance().SetContext(this);
        //连接TCP服务器
        SubeiDeviceIotTcp.getInstance().TaskDeviceTcpConnect();

        // 注意: SocketServer的初始化和设置已在SubeiIotSocket()中完成
        // 不需要在这里重复调用

        // 定时检查设备连接状态(每5秒)
        new UtilSubeiTimer("设备连接检查").doTask(5, new UtilSubeiTimer.Task() {
            @Override
            public SubeiReturnMessage onTask() {
                checkConnectedDevices();
                return null;
            }

            @Override
            public void onFinish(SubeiReturnMessage result) {
                // 继续下一次检查
                new UtilSubeiTimer("设备连接检查").doTask(5, this);
            }
        });
    }

    /**
     * 检查当前连接的设备状态
     */
    void checkConnectedDevices() {
        if (test.socketServer != null) {
            Log.i("MainActivity", "========================================");
            Log.i("MainActivity", "【设备连接检查】开始检查");
            Log.i("MainActivity", "【设备连接检查】当前连接的设备数量: " + test.socketServer.clients.size());

            // 输出已连接的设备IP列表
            for (String ip : test.socketServer.clients.keySet()) {
                Socket socket = test.socketServer.clients.get(ip);
                if (socket != null) {
                    boolean isConnected = socket.isConnected();
                    boolean isClosed = socket.isClosed();
                    Log.i("MainActivity", "【设备连接检查】设备IP: " + ip + ", isConnected: " + isConnected + ", isClosed: " + isClosed);
                } else {
                    Log.w("MainActivity", "【设备连接检查】设备IP: " + ip + ", Socket为null");
                }
            }

            // 输出子网关映射信息
            Log.i("MainActivity", "----------------------------------------");
            Log.i("MainActivity", "【子网关映射】子网关数量: " + SubeiDeviceInfo.getInstance().deviceGatways.Rows.size());

            if (SubeiDeviceInfo.getInstance().deviceGatways.Rows.size() > 0) {
                for (DeviceGatways.Item gateway : SubeiDeviceInfo.getInstance().deviceGatways.Rows) {
                    String statusText = gateway.GatwayStatus == 1 ? "在线" : (gateway.GatwayStatus == 2 ? "离线" : "未知");
                    Log.i("MainActivity", String.format("【子网关映射】编码: %s, IP: %s, 状态: %s(%d), 签到时间: %s, 心跳时间: %s",
                            gateway.GatwayNo,
                            gateway.GatwayIp,
                            statusText,
                            gateway.GatwayStatus,
                            gateway.GatwayDateSign != null ? gateway.GatwayDateSign.toString() : "null",
                            gateway.GatwayDateHeart != null ? gateway.GatwayDateHeart.toString() : "null"
                    ));
                }
            } else {
                Log.w("MainActivity", "【子网关映射】暂无子网关注册");
            }

            Log.i("MainActivity", "========================================");
        } else {
            Log.e("MainActivity", "【设备连接检查】SocketServer未初始化");
        }
    }

    //endregion

    //region 页面操作

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.device_room01_activity_main);

        // 注册订阅者
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }

        r_main = findViewById(R.id.r_main);

        if (SubeiDeviceInfo.getInstance().isStart) return;
        SubeiDeviceInfo.getInstance().isStart = true;

        //引入Fragment 内容
        addFragment();

        //添加测试页
        addPageTest();

        //Socket
        SubeiIotSocket();

        //MQTT事件 (已关闭,改用TCP)
        // SubeiIotMqttWork();

        //TCP事件
        SubeiIotTcpWork();

        //定时任务
        mMainHandler.postDelayed(r, 1000);//延时1000毫秒
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // 注销订阅者
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    @Override
    protected void afterRequestPermission(int requestCode, boolean isAllGranted) {
    }

    void addPageTest() {
        btn_test = findViewById(R.id.btn_test);
        btn_test.setOnClickListener(new View.OnClickListener() {

            final static int COUNTS = 5;//点击次数
            final static long DURATION = 3 * 1000;//规定有效时间
            long[] mHits = new long[COUNTS];

            @Override
            public void onClick(View view) {

                if (SubeiDeviceInfo.getInstance().DeviceStatus != EnumDeviceStatus.Status1Fee) {
                    SubeiCommon.Toast(MainActivity.this, "空闲中才能切换测试页面");
                    return;
                }

                System.arraycopy(mHits, 1, mHits, 0, mHits.length - 1);
                //实现左移，然后最后一个位置更新距离开机的时间，如果最后一个时间和最开始时间小于DURATION，即连续5次点击
                mHits[mHits.length - 1] = SystemClock.uptimeMillis();
                if (mHits[0] >= (SystemClock.uptimeMillis() - DURATION)) {

                    btn_test.setEnabled(false);

                    ActivityLauncher.init(MainActivity.this).startActivityForResult(MainIotTestActivity.class, new ActivityLauncher.Callback() {
                        @Override
                        public void onActivityResult(int resultCode, Intent data) {
                            btn_test.setEnabled(true);
                            SubeiDeviceInfo.getInstance().DeviceStatus = EnumDeviceStatus.Status1Fee;
                        }
                    });
                }

            }
        });
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent(EventMessage event) {
        //logo
        if (event.getType() == EventBusDefault.IotUpdateInfoPhotoBg) {
            Log.i("图片更新", "背景更新---" + SubeiDeviceInfo.getInstance().deviceInfoBase.DevicePhotoBg);
            SubeiUiUtils.SetRelativeLayoutPhoto(r_main, (Bitmap) event.getMessage());
        }
    }

    //endregion

    //region  页面切换
    public FragmentMenu fragmentMenu;
    FragmentHeader fragmentHeader;
    FragmentHome1 fragmentHome1;
    FragmentHome2Data fragmentHome2Hand;
    FragmentHome3Device fragmentHome3Temp;
    FragmentHome4Work fragmentHome4Work;
    FragmentHome5Devicewarn fragmentHome5setting;
    FragmentHome6Export fragmentHome6export;

    /**
     * 上一次显示的fragment
     */
    public EnumFragment LastFragmentMame = EnumFragment.fragmentHome1;

    //加载子页面
    private void addFragment() {

        fragmentHeader = new FragmentHeader();
        fragmentMenu = new FragmentMenu();

        fragmentHome1 = new FragmentHome1();
        fragmentHome2Hand = new FragmentHome2Data();
        fragmentHome3Temp = new FragmentHome3Device();
        fragmentHome4Work = new FragmentHome4Work();
        fragmentHome5setting = new FragmentHome5Devicewarn();
        fragmentHome6export = new FragmentHome6Export();

        FragmentTransaction fragmentTransaction = getSupportFragmentManager().beginTransaction();
        //
        fragmentTransaction.add(R.id.fragmentMain, fragmentHome6export).hide(fragmentHome6export);
        fragmentTransaction.add(R.id.fragmentMain, fragmentHome5setting).hide(fragmentHome5setting);
        fragmentTransaction.add(R.id.fragmentMain, fragmentHome4Work).hide(fragmentHome4Work);
        fragmentTransaction.add(R.id.fragmentMain, fragmentHome3Temp).hide(fragmentHome3Temp);
        fragmentTransaction.add(R.id.fragmentMain, fragmentHome2Hand).hide(fragmentHome2Hand);
        fragmentTransaction.add(R.id.fragmentMain, fragmentHome1);
        //
        fragmentTransaction.add(R.id.fragmentHeader, fragmentHeader);
        fragmentTransaction.add(R.id.fragmentMenu, fragmentMenu);
        //
        fragmentTransaction.add(R.id.fragmentCamera, new Camera2FragmentPhoto());
        //
        fragmentTransaction.commitAllowingStateLoss();

        ////////////////////////////////////////////////////

    }

    public BaseFragment GetFragment(EnumFragment fragmentMame) {
        //
        if (fragmentMame == EnumFragment.fragmentHome6export) {
            return fragmentHome6export;
        }
        //
        if (fragmentMame == EnumFragment.fragmentHome5setting) {
            return fragmentHome5setting;
        }
        //
        else if (fragmentMame == EnumFragment.fragmentHome4Work) {
            return fragmentHome4Work;
        }
        //
        else if (fragmentMame == EnumFragment.fragmentHome3Temp) {
            return fragmentHome3Temp;
        }
        //
        else if (fragmentMame == EnumFragment.fragmentHome2Hard) {
            return fragmentHome2Hand;
        }
        //
        else {
            return fragmentHome1;
        }
    }

    public boolean switchFragment(EnumFragment fragmentMame) {

        //如果上一个fragment跟当前要切换的fragment是同一个，那么不需要切换
        if (LastFragmentMame == fragmentMame) {
            return false;
        }

        FragmentTransaction fragmentTransaction = getSupportFragmentManager().beginTransaction();

        //修改成add和hide的方式来控制Fragment的切换
        fragmentTransaction.show(GetFragment(fragmentMame));
        fragmentTransaction.hide(GetFragment(LastFragmentMame));

        fragmentTransaction.commitAllowingStateLoss();
        LastFragmentMame = fragmentMame;
        return true;

    }

    //endregion
}