package com.subei.bt.ui.deviceBt.fragment;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.subei.bt.R;
import com.subei.bt.base.BaseFragment;
import com.subei.bt.ui.deviceBt.adapter.AdapterIotDevice;
import com.subei.bt.data.EntityIot.DeviceTaps;
import com.subei.bt.data.SubeiDeviceInfo;
import com.subei.subei_tools.common.SubeiToastUtils;
import com.subei.subei_ui.IotUI.SubeiUiUtils;

public class FragmentHome3Device extends BaseFragment {

    //region 初始化

    RecyclerView rv_Devices;
    AdapterIotDevice adapterIotDevice;
    LinearLayout ll_home3Device, ll_home3DeviceInfo, ll_home3DevicePwd;
    EditText et_DeviceName, et_DeviceIntro, et_DeviceNo, et_DevicePwd;
    Button btn_deviceInfo_save, btn_deviceInfo_colse, btn_devicePwd_save;
    TextView txt_devicePwd_Close;

    DeviceTaps.Item deviceTapEdit;

    Handler mMainHandler = new Handler(); //每隔1s循环执行run方法

    //检查任务-每秒
    Runnable r = new Runnable() {
        @Override
        public void run() {

            rvData();

            //每隔1s循环执行run方法
            mMainHandler.postDelayed(r, 1 * 1000);
        }
    };

    //endregion

    //region 常用操作

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        return inflater.inflate(R.layout.device_room01_fragment_home3device, container, false);
    }

    @Override
    protected int getRootViewResId() {
        return R.layout.device_room01_fragment_home3device;
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
    }

    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        /////////////////////////////////////////////

        rvInit();

        mMainHandler.postDelayed(r, 10);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }

    //endregion

    //region 数据操作

    void rvInit() {

        ll_home3Device = getView().findViewById(R.id.ll_home3Device);
        ll_home3DeviceInfo = getView().findViewById(R.id.ll_home3DeviceInfo);
        ll_home3DevicePwd = getView().findViewById(R.id.ll_home3DevicePwd);
        PageShow("devicePwd");

        txt_devicePwd_Close = getView().findViewById(R.id.txt_devicePwd_Close);

        btn_devicePwd_save = getView().findViewById(R.id.btn_devicePwd_save);
        btn_deviceInfo_save = getView().findViewById(R.id.btn_deviceInfo_save);
        btn_deviceInfo_colse = getView().findViewById(R.id.btn_deviceInfo_colse);

        et_DeviceName = getView().findViewById(R.id.et_DeviceName);
        et_DeviceIntro = getView().findViewById(R.id.et_DeviceIntro);
        et_DeviceNo = getView().findViewById(R.id.et_DeviceNo);
        et_DevicePwd = getView().findViewById(R.id.et_DevicePwd);

        SubeiUiUtils.SetEditTextKeyword(et_DevicePwd);

        rv_Devices = getView().findViewById(R.id.rv_devices);
        adapterIotDevice = new AdapterIotDevice(getContext(), new AdapterIotDevice.OnItemClickListener() {
            @Override
            public void onClick(int pos) {
                deviceTapEdit = SubeiDeviceInfo.getInstance().deviceTaps.Rows.get(pos);
                GetDataEdit();
            }
        });
        rv_Devices.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false));
        rv_Devices.setAdapter(adapterIotDevice);

        txt_devicePwd_Close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                et_DevicePwd.setText("");
                PageShow("devicePwd");
            }
        });

        btn_deviceInfo_save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SaveData();
            }
        });
        btn_deviceInfo_colse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                PageShow("deviceList");
            }
        });
        btn_devicePwd_save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String pwd = SubeiDeviceInfo.getInstance().DeviceImei.substring(SubeiDeviceInfo.getInstance().DeviceImei.length() - 6);
                if (!et_DevicePwd.getText().toString().equals(pwd)) {
                    SubeiToastUtils.Toast("操作密码不正确");
                    return;
                }

                GetDataList();
            }
        });

    }

    void rvData() {
        if (rv_Devices == null) return;
        if (adapterIotDevice == null) return;
        adapterIotDevice.setData(SubeiDeviceInfo.getInstance().deviceTaps.Rows);
    }

    //endregion

    //region 数据处理
    void PageShow(String pageName) {
        ll_home3Device.setVisibility(pageName.equals("deviceList") ? View.VISIBLE : View.GONE);
        ll_home3DeviceInfo.setVisibility(pageName.equals("deviceEdit") ? View.VISIBLE : View.GONE);
        ll_home3DevicePwd.setVisibility(pageName.equals("devicePwd") ? View.VISIBLE : View.GONE);
    }

    //获得列表
    private void GetDataList() {

        if (rv_Devices == null) return;
        if (adapterIotDevice == null) return;

        SubeiDeviceInfo.getInstance().deviceTaps.Rows = DeviceTaps.GetRows();
        adapterIotDevice.setData(SubeiDeviceInfo.getInstance().deviceTaps.Rows);
        PageShow("deviceList");
    }

    //获取数据
    public void GetDataEdit() {
        et_DeviceName.setText(deviceTapEdit.DeviceName);
        et_DeviceIntro.setText(deviceTapEdit.DeviceStatusErr);
        et_DeviceNo.setText(deviceTapEdit.DeviceNo);
        PageShow("deviceEdit");
    }

    //获取数据
    public void SaveData() {

        deviceTapEdit.DeviceName = et_DeviceName.getText().toString();
        deviceTapEdit.DeviceWarnIntro = et_DeviceIntro.getText().toString();
        deviceTapEdit.DeviceNo = et_DeviceNo.getText().toString();
        DeviceTaps.Save(getContext(), deviceTapEdit);
        GetDataList();
    }

    //endregion
}