package com.subei.bt.ui.deviceBt.fragment;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.subei.bt.R;
import com.subei.bt.base.BaseFragment;
import com.subei.subei_tools.commonDate.SubeiDateUtils;
import com.subei.subei_ui.IotUI.SubeiUiUtils;
import com.subei.bt.data.SubeiDeviceInfo;
import com.subei.bt.data.eventBus.EventBusDefault;
import com.subei.bt.data.eventBus.EventMessage;
import com.subei.subei_tools.commonNet.SubeiNetUtils;

import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class FragmentHeader extends BaseFragment {

    //region 初始化

    TextView txtTitle, tv_currentTime, tv_currentImei;
    ImageView imgDeviceLogo, imgDeviceRssi;

    //endregion

    //region handler

    Handler mMainHandler = new Handler(); //每隔1s循环执行run方法

    //检查任务-每秒
    Runnable r = new Runnable() {
        @Override
        public void run() {

            //获取系统时间
            UpdateUI_Time();

            //每隔1s循环执行run方法
            mMainHandler.postDelayed(r, 1 * 1000);

        }
    };

    public void UpdateUI_Time() {

        String model = SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceRunIsTest ? "测试模式" : "";
        String info = model + " No:" + SubeiDeviceInfo.getInstance().DeviceImei + " Ver:" + SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceVersion;
        //Log.i("头部更新", "时间更新---" + info);

        //SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceTitle
        txtTitle.setText("贝腾气质量智控系统");

        tv_currentImei.setText(info);
        tv_currentTime.setText(SubeiDateUtils.getStringDate());

        try {

            SubeiNetUtils.GetNetRssi(getContext());
            imgDeviceRssi.setVisibility(SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceNetType.equals("") ? View.GONE : View.VISIBLE);
            if (SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceNetType.equals("")) {
                return;
            }

            boolean isWifi = SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceNetType.toLowerCase().startsWith("wifi");
            int dbm = Integer.parseInt(SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceRssi);

            if (dbm >= -55) {
                imgDeviceRssi.setImageResource(isWifi ? R.drawable.z_icon_wuxian0 : R.drawable.z_icon_wuxian0g);
            }
            //
            else if (dbm >= -66 && dbm < -55) {
                imgDeviceRssi.setImageResource(isWifi ? R.drawable.z_icon_wuxian1 : R.drawable.z_icon_wuxian1g);
            }
            //
            else if (dbm >= -88 && dbm < -66) {
                imgDeviceRssi.setImageResource(isWifi ? R.drawable.z_icon_wuxian2 : R.drawable.z_icon_wuxian2g);
            }
            //
            else if (dbm >= -100 && dbm < -88) {
                imgDeviceRssi.setImageResource(isWifi ? R.drawable.z_icon_wuxian3 : R.drawable.z_icon_wuxian3g);
            }

        } catch (Exception ex) {
        }

    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent(EventMessage event) {
        //logo
        if (event.getType() == EventBusDefault.IotUpdateInfoPhotoLogo) {
            Log.i("图片更新", "LOGO更新---" + SubeiDeviceInfo.getInstance().deviceInfoBase.DevicePhotoLogo);
            SubeiUiUtils.SetImageViewPhoto(imgDeviceLogo, (Bitmap) event.getMessage());
        }
    }

    //endregion

    //region 常用操作

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.device_room01_fragment_header, container, false);
        return view;
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
    }

    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        //double h = 55 * SubeiDeviceRunInfoApp.ScreenHeight / SubeiUi.design_h;
        //view.setLayoutParams(new FrameLayout.LayoutParams(SubeiDeviceRunInfoApp.ScreenWidth, (int) h));

        txtTitle = view.findViewById(R.id.txtTitle);
        tv_currentImei = view.findViewById(R.id.txtImei);
        tv_currentTime = view.findViewById(R.id.txtTime);

        imgDeviceLogo = view.findViewById(R.id.imgLogo);
        imgDeviceRssi = view.findViewById(R.id.imgRssi);

        mMainHandler.postDelayed(r, 1 * 1000);
    }

    @Override
    protected int getRootViewResId() {
        return 0;
    }

    //endregion

}