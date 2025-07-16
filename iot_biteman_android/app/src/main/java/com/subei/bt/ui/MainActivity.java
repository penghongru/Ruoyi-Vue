package com.subei.bt.ui;

import android.Manifest;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.widget.TextView;

import androidx.core.app.ActivityCompat;

import com.subei.bt.R;
import com.subei.bt.base.BaseActivity;
import com.subei.bt.data.EntityIot.RootDevice;
import com.subei.subei_tools.commonLog.SubeiLogs;
import com.subei.tools.SubeiTask.UtilSubeiTask;
import com.subei.bt.data.EntityIot._task;
import com.subei.bt.data.SubeiDeviceInfo;
import com.subei.bt.data.EntityRun.SubeiDeviceRunInfoAction;
import com.subei.bt.data.EntityRun.SubeiDeviceRunInfoApp;
import com.subei.subei_tools.common.SubeiCommon;
import com.subei.subei_tools.common.SubeiCommonDisplay;
import com.subei.subei_tools.common.SubeiReturnMessage;
import com.subei.subei_tools.commonNet.SubeiNetUtils;

public class MainActivity extends BaseActivity {


    //region Handler

    RootDevice rootDevice = new RootDevice();

    TextView txtDeviceTitle;

    static final int ACTION_REQUEST_PERMISSIONS = 0x001;

    Handler mMainHandler = new Handler(); //每隔1s循环执行run方法


    //检查任务-每秒
    Runnable r = new Runnable() {
        @Override
        public void run() {

            //每隔1s循环执行run方法
            mMainHandler.postDelayed(r, 6 * 1000);

        }
    };

    //endregion

    //region 页面操作

    /**
     * 所需的所有权限信息
     */
    static String[] NEEDED_PERMISSIONS = new String[]{
            Manifest.permission.CAMERA,
            Manifest.permission.RECORD_AUDIO,
            Manifest.permission.CHANGE_WIFI_STATE,
            Manifest.permission.READ_PHONE_STATE,
            Manifest.permission.ACCESS_WIFI_STATE,
            Manifest.permission.READ_EXTERNAL_STORAGE,
            Manifest.permission.WRITE_EXTERNAL_STORAGE,
            Manifest.permission.BLUETOOTH,
            Manifest.permission.BLUETOOTH_ADMIN,
    };

    @Override
    protected void afterRequestPermission(int requestCode, boolean isAllGranted) {
        if (isAllGranted) {
            pageInit();
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.common_activity_main);

        Display display = getWindowManager().getDefaultDisplay();
        SubeiCommonDisplay.DisplayWidth = display.getWidth();
        SubeiCommonDisplay.DisplayHeight = display.getHeight();

        if (!checkPermissions(NEEDED_PERMISSIONS)) {
            ActivityCompat.requestPermissions(this, NEEDED_PERMISSIONS, ACTION_REQUEST_PERMISSIONS);
        } else {
            pageInit();
        }

    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        //HouseInfo.getInstance().Close();
        broadcastDestroy();
    }

    private void pageInit() {

        //获得IP;
        SubeiCommon.GetLocalIPAddress();
        // 屏幕宽(像素，如：480px)
        SubeiDeviceRunInfoApp.ScreenWidth = getWindowManager().getDefaultDisplay().getWidth();
        // 屏幕高(像素，如：800p)
        SubeiDeviceRunInfoApp.ScreenHeight = getWindowManager().getDefaultDisplay().getHeight();

        Log.d("屏幕尺寸", "---w--- " + SubeiDeviceRunInfoApp.ScreenWidth + "---h---" + SubeiDeviceRunInfoApp.ScreenHeight);

        ////////////////////////////////////////////////////

        txtDeviceTitle = findViewById(R.id.txtDeviceTitle);
        txtDeviceTitle.setClickable(true);
        txtDeviceTitle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                txtDeviceTitle.setEnabled(false);
                txtDeviceTitle.setText("加载中");

                new UtilSubeiTask("").doTask(new UtilSubeiTask.Task() {
                    @Override
                    public SubeiReturnMessage onTask() {

                        SystemClock.sleep(3000);

                        rootDevice = RootDevice.Get();
                        if (rootDevice.success) {
                            SubeiDeviceInfo.getInstance().deviceTypes = rootDevice.data.deviceTypes;
                            _task.InitTapsRows(MainActivity.this, rootDevice.data.devices);
                            return SubeiReturnMessage.GetInfoOk("");
                        } else {
                            return SubeiReturnMessage.GetInfoError("");
                        }
                    }

                    @Override
                    public void onFinish(SubeiReturnMessage result) {

                        txtDeviceTitle.setText("贝腾智控系统");
                        txtDeviceTitle.setEnabled(true);

                        if (!SubeiNetUtils.isConnected(MainActivity.this)) {
                            SubeiCommon.Toast(MainActivity.this, "无网络请检查");
                            return;
                        }

                        if (SubeiDeviceInfo.getInstance().deviceTypes == null) {
                            SubeiCommon.Toast(MainActivity.this, "获得配置信息不成功，请点击");
                            return;
                        }

                        Intent intentSetting = new Intent(MainActivity.this, com.subei.bt.ui.deviceBt.MainActivity.class);
                        startActivity(intentSetting);

                    }
                });
            }
        });

        txtDeviceTitle.callOnClick();

        ////////////////////////////////////////////////////

        //注册广播
        broadcastReceiver();

        //
        mMainHandler.postDelayed(r, 1 * 1000);

    }

    //endregion

    //region 语音处理

    //广播注册
    protected void broadcastReceiver() {
        try {
            IntentFilter filterAudio = new IntentFilter(SubeiDeviceRunInfoAction.ACTION_Serial_audio);
            registerReceiver(broadcastReceiver_audio, filterAudio);
            SubeiLogs.w("广播操作", "广播注册成功：" + SubeiDeviceRunInfoAction.ACTION_Serial_audio);
        } catch (Exception ex) {
            SubeiLogs.e("广播操作", "广播注册失败：" + SubeiDeviceRunInfoAction.ACTION_Serial_audio);
        }
    }

    //广播注销
    protected void broadcastDestroy() {
        unregisterReceiver(broadcastReceiver_audio);
    }

    //广播处理
    BroadcastReceiver broadcastReceiver_audio = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {

            String action = intent.getAction();
            final String data = (intent.getExtras().getString("data"));
            SubeiLogs.i("广播接收", "audio---" + data);
        }
    };

    //endregion

}
