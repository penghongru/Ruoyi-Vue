package com.subei.bt.ui;

import android.Manifest;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Point;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;

import androidx.core.app.ActivityCompat;

import com.subei.bt.R;
import com.subei.bt.base.BaseActivity;
import com.subei.bt.data.EntityIot.RootDevice;
import com.subei.tools.commonLog.SubeiLogs;
import com.subei.tools.SubeiTask.UtilSubeiTask;
import com.subei.bt.data.EntityIot._task;
import com.subei.bt.data.SubeiDeviceInfo;
import com.subei.bt.data.EntityRun.SubeiDeviceRunInfoAction;
import com.subei.bt.data.EntityRun.SubeiDeviceRunInfoApp;
import com.subei.tools.common.SubeiCommon;
import com.subei.tools.common.SubeiCommonDisplay;
import com.subei.tools.common.SubeiReturnMessage;
import com.subei.tools.commonNet.SubeiNetUtils;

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

        // ========== 在请求权限之前输出详细的屏幕信息 ==========
        logScreenInfo();

        if (!checkPermissions(NEEDED_PERMISSIONS)) {
            ActivityCompat.requestPermissions(this, NEEDED_PERMISSIONS, ACTION_REQUEST_PERMISSIONS);
        } else {
            pageInit();
        }

    }

    /**
     * 输出详细的屏幕信息到Logcat
     * 包括：屏幕分辨率、DPR、密度、尺寸等
     */
    private void logScreenInfo() {
        String TAG = "ScreenInfo";

        Log.w(TAG, "╔══════════════════════════════════════════════════════════════════╗");
        Log.w(TAG, "║                    【设备屏幕信息详情】                           ║");
        Log.w(TAG, "╚══════════════════════════════════════════════════════════════════╝");

        try {
            // 获取WindowManager和Display
            WindowManager windowManager = (WindowManager) getSystemService(Context.WINDOW_SERVICE);
            Display display = windowManager.getDefaultDisplay();

            // 获取DisplayMetrics
            DisplayMetrics displayMetrics = new DisplayMetrics();
            display.getMetrics(displayMetrics);

            // 获取真实分辨率（包括系统栏）
            DisplayMetrics realMetrics = new DisplayMetrics();
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
                display.getRealMetrics(realMetrics);
            } else {
                display.getMetrics(realMetrics);
            }

            // 获取屏幕尺寸（Point方式）
            Point size = new Point();
            Point realSize = new Point();
            display.getSize(size);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
                display.getRealSize(realSize);
            } else {
                realSize = size;
            }

            Log.w(TAG, "┌──────────────────────────────────────────────────────────────────┐");
            Log.w(TAG, "│ 1. 基本屏幕信息                                                  │");
            Log.w(TAG, "└──────────────────────────────────────────────────────────────────┘");
            Log.w(TAG, "  ├─ 屏幕宽度(可用): " + displayMetrics.widthPixels + " px");
            Log.w(TAG, "  ├─ 屏幕高度(可用): " + displayMetrics.heightPixels + " px");
            Log.w(TAG, "  ├─ 屏幕宽度(真实): " + realMetrics.widthPixels + " px");
            Log.w(TAG, "  ├─ 屏幕高度(真实): " + realMetrics.heightPixels + " px");
            Log.w(TAG, "  ├─ Point尺寸(可用): " + size.x + " x " + size.y + " px");
            Log.w(TAG, "  └─ Point尺寸(真实): " + realSize.x + " x " + realSize.y + " px");

            Log.w(TAG, "┌──────────────────────────────────────────────────────────────────┐");
            Log.w(TAG, "│ 2. 屏幕密度信息                                                  │");
            Log.w(TAG, "└──────────────────────────────────────────────────────────────────┘");
            Log.w(TAG, "  ├─ 密度(density): " + displayMetrics.density);
            Log.w(TAG, "  ├─ 密度DPI(densityDpi): " + displayMetrics.densityDpi);
            Log.w(TAG, "  ├─ 缩放密度(scaledDensity): " + displayMetrics.scaledDensity);
            Log.w(TAG, "  ├─ X方向DPI(xdpi): " + displayMetrics.xdpi);
            Log.w(TAG, "  └─ Y方向DPI(ydpi): " + displayMetrics.ydpi);

            Log.w(TAG, "┌──────────────────────────────────────────────────────────────────┐");
            Log.w(TAG, "│ 3. DPR(设备像素比)计算                                           │");
            Log.w(TAG, "└──────────────────────────────────────────────────────────────────┘");
            float dpr = displayMetrics.density;
            Log.w(TAG, "  ├─ DPR(Device Pixel Ratio): " + dpr);
            Log.w(TAG, "  ├─ 说明: DPR=" + dpr + " 表示1个CSS像素=" + dpr + "个物理像素");
            Log.w(TAG, "  ├─ CSS像素宽度: " + (displayMetrics.widthPixels / dpr) + " px");
            Log.w(TAG, "  └─ CSS像素高度: " + (displayMetrics.heightPixels / dpr) + " px");

            Log.w(TAG, "┌──────────────────────────────────────────────────────────────────┐");
            Log.w(TAG, "│ 4. DP尺寸计算                                                    │");
            Log.w(TAG, "└──────────────────────────────────────────────────────────────────┘");
            float widthDp = displayMetrics.widthPixels / displayMetrics.density;
            float heightDp = displayMetrics.heightPixels / displayMetrics.density;
            float realWidthDp = realMetrics.widthPixels / displayMetrics.density;
            float realHeightDp = realMetrics.heightPixels / displayMetrics.density;
            Log.w(TAG, "  ├─ 屏幕宽度(可用): " + widthDp + " dp");
            Log.w(TAG, "  ├─ 屏幕高度(可用): " + heightDp + " dp");
            Log.w(TAG, "  ├─ 屏幕宽度(真实): " + realWidthDp + " dp");
            Log.w(TAG, "  └─ 屏幕高度(真实): " + realHeightDp + " dp");

            Log.w(TAG, "┌──────────────────────────────────────────────────────────────────┐");
            Log.w(TAG, "│ 5. WebView可用空间计算（基于当前布局）                           │");
            Log.w(TAG, "└──────────────────────────────────────────────────────────────────┘");
            // 根据布局文件计算WebView可用空间
            // 顶部统计区域: 80dp + 8dp(marginTop) = 88dp
            // WebView margin: 上下左右各10dp
            float topStatsHeight = 88; // dp
            float webViewMargin = 10; // dp
            float webViewWidthDp = widthDp - (webViewMargin * 2);
            float webViewHeightDp = heightDp - topStatsHeight - (webViewMargin * 2);
            float webViewWidthPx = webViewWidthDp * displayMetrics.density;
            float webViewHeightPx = webViewHeightDp * displayMetrics.density;
            Log.w(TAG, "  ├─ 顶部统计区域高度: " + topStatsHeight + " dp");
            Log.w(TAG, "  ├─ WebView边距: " + webViewMargin + " dp (上下左右)");
            Log.w(TAG, "  ├─ WebView可用宽度: " + webViewWidthDp + " dp = " + webViewWidthPx + " px");
            Log.w(TAG, "  ├─ WebView可用高度: " + webViewHeightDp + " dp = " + webViewHeightPx + " px");
            Log.w(TAG, "  ├─ WebView CSS像素宽度: " + (webViewWidthPx / dpr) + " px");
            Log.w(TAG, "  └─ WebView CSS像素高度: " + (webViewHeightPx / dpr) + " px");

            Log.w(TAG, "┌──────────────────────────────────────────────────────────────────┐");
            Log.w(TAG, "│ 6. 组态设计尺寸建议（scale=0.5）                                 │");
            Log.w(TAG, "└──────────────────────────────────────────────────────────────────┘");
            // 前端使用scale=0.5，所以设计尺寸 = CSS像素 * 2
            float designWidth = (webViewWidthPx / dpr) * 2;
            float designHeight = (webViewHeightPx / dpr) * 2;
            Log.w(TAG, "  ├─ 推荐设计宽度: " + designWidth + " px");
            Log.w(TAG, "  ├─ 推荐设计高度: " + designHeight + " px");
            Log.w(TAG, "  ├─ 当前配置尺寸: 1260 x 690 px");
            Log.w(TAG, "  └─ 差异: 宽度差=" + (designWidth - 1260) + "px, 高度差=" + (designHeight - 690) + "px");

            Log.w(TAG, "┌──────────────────────────────────────────────────────────────────┐");
            Log.w(TAG, "│ 7. 设备信息                                                      │");
            Log.w(TAG, "└──────────────────────────────────────────────────────────────────┘");
            Log.w(TAG, "  ├─ 设备型号: " + Build.MODEL);
            Log.w(TAG, "  ├─ 设备品牌: " + Build.BRAND);
            Log.w(TAG, "  ├─ 设备制造商: " + Build.MANUFACTURER);
            Log.w(TAG, "  ├─ Android版本: " + Build.VERSION.RELEASE);
            Log.w(TAG, "  └─ SDK版本: " + Build.VERSION.SDK_INT);

            // 计算屏幕物理尺寸（英寸）
            double widthInches = displayMetrics.widthPixels / displayMetrics.xdpi;
            double heightInches = displayMetrics.heightPixels / displayMetrics.ydpi;
            double diagonalInches = Math.sqrt(widthInches * widthInches + heightInches * heightInches);

            Log.w(TAG, "┌──────────────────────────────────────────────────────────────────┐");
            Log.w(TAG, "│ 8. 屏幕物理尺寸                                                  │");
            Log.w(TAG, "└──────────────────────────────────────────────────────────────────┘");
            Log.w(TAG, "  ├─ 屏幕宽度: " + String.format("%.2f", widthInches) + " 英寸");
            Log.w(TAG, "  ├─ 屏幕高度: " + String.format("%.2f", heightInches) + " 英寸");
            Log.w(TAG, "  └─ 屏幕对角线: " + String.format("%.2f", diagonalInches) + " 英寸");

        } catch (Exception e) {
            Log.e(TAG, "获取屏幕信息失败: " + e.getMessage(), e);
        }

        Log.w(TAG, "╔══════════════════════════════════════════════════════════════════╗");
        Log.w(TAG, "║                    【屏幕信息输出完成】                           ║");
        Log.w(TAG, "╚══════════════════════════════════════════════════════════════════╝");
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
