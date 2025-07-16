package com.subei.bt.ui.deviceBt;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.GridView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.subei.bt.R;
import com.subei.bt.base.BaseActivity;
import com.subei.bt.ui.deviceBt.adapter.AdapterIotDeviceAt;
import com.subei.bt.ui.deviceBt.adapter.AdapterIotDeviceGatway;
import com.subei.subei_ui.IotUI.Entity.EntityData;
import com.subei.bt.data.SubeiDeviceInfo;
import com.subei.bt.ui.deviceBt.data.SubeiDeviceData;
import com.subei.subei_ui.IotControls.ViewGroup.GridViewEntityFieldAdapter;
import com.subei.subei_tools.common.SubeiToastUtils;

import java.util.List;

public class MainIotTestActivity extends BaseActivity {

    //region 定义

    String TAG = "测试操作";

    Handler mMainHandler = new Handler(); //每隔1s循环执行run方法

    LinearLayout layDevicePlc, layDevicePlcAt, layDeviceLogs, layDeviceSetting;

    TextView txtTabPlc, txtTabPlcAt, txtTabLogs, txtTabSeting;

    TextView txtInfo;

    Button btnGoBack;
    Button btnDataClear, btnDataIsTest;

    //endregion

    //region 定时任务

    //检查任务-每秒
    Runnable r = new Runnable() {
        @Override
        public void run() {

            rvInit_Gatway();

            rvInit_At();

            //每隔1s循环执行run方法
            mMainHandler.postDelayed(r, 1 * 1000);

        }
    };

    //endregion

    //region 常规操作

    void pageInit() {

        layDevicePlc = findViewById(R.id.layDevicePlc);
        layDevicePlcAt = findViewById(R.id.layDevicePlcAt);
        layDeviceLogs = findViewById(R.id.layDeviceLogs);
        layDeviceSetting = findViewById(R.id.layDeviceSetting);

        txtTabPlc = findViewById(R.id.txtTabPlc);
        txtTabPlcAt = findViewById(R.id.txtTabPlcAt);
        txtTabLogs = findViewById(R.id.txtTabLogs);
        txtTabSeting = findViewById(R.id.txtTabSeting);

        txtInfo = findViewById(R.id.txtInfo);
        txtInfo.setText(txtInfo.getText() + " imei:" + SubeiDeviceInfo.getInstance().DeviceImei + " ver:" + SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceVersion);

        btnGoBack = findViewById(R.id.btnGoBack);

        btnDataClear = findViewById(R.id.btnDataClear);
        btnDataIsTest = findViewById(R.id.btnDataIsTest);

        OnClick onClick = new OnClick();
        txtTabPlc.setOnClickListener(onClick);
        txtTabPlcAt.setOnClickListener(onClick);
        txtTabLogs.setOnClickListener(onClick);
        txtTabSeting.setOnClickListener(onClick);
        btnGoBack.setOnClickListener(onClick);

        OnClickBtn onClickBtn = new OnClickBtn();
        btnDataClear.setOnClickListener(onClickBtn);
        btnDataIsTest.setOnClickListener(onClickBtn);

        PageShow("SettingLogs");
        //GetDeviceData();

        //定时任务
        mMainHandler.postDelayed(r, 10);//延时1000毫秒

    }

    void PageShow(String PageName) {

        Log.d(TAG, "PageName---" + PageName);

        layDevicePlc.setVisibility(PageName.equals("Plc") ? View.VISIBLE : View.GONE);
        layDevicePlcAt.setVisibility(PageName.equals("PlcAt") ? View.VISIBLE : View.GONE);
        layDeviceSetting.setVisibility(PageName.equals("Setting") ? View.VISIBLE : View.GONE);
        layDeviceLogs.setVisibility(PageName.equals("SettingLogs") ? View.VISIBLE : View.GONE);

        txtTabPlc.setBackgroundResource(PageName.equals("Plc") ? R.color.bgMain : R.color.line1);
        txtTabPlcAt.setBackgroundResource(PageName.equals("PlcAt") ? R.color.bgMain : R.color.line1);
        txtTabSeting.setBackgroundResource(PageName.equals("Setting") ? R.color.bgMain : R.color.line1);
        txtTabLogs.setBackgroundResource(PageName.equals("SettingLogs") ? R.color.bgMain : R.color.line1);

        //////////////////////////////////////////////////

        btnDataIsTest.setText(SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceRunIsTest ? "模拟使用" : "正常使用");
        btnDataIsTest.setBackgroundResource(SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceRunIsTest ? R.color.colorAccent : R.color.bgMemu);

    }

    @Override
    protected void afterRequestPermission(int requestCode, boolean isAllGranted) {
        pageInit();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.device_room01_activity_main_test);

        pageInit();

    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onDestroy() {
        super.onDestroy();
    }

    @Override
    protected void onResume() {
        super.onResume();
    }

    //实现监听器接口
    private class OnClick implements View.OnClickListener {

        @Override
        public void onClick(View v) {

            switch (v.getId()) {

                case R.id.txtTabPlc:
                    PageShow("Plc");
                    break;

                case R.id.txtTabPlcAt:
                    PageShow("PlcAt");
                    break;

                case R.id.txtTabSeting:
                    PageShow("Setting");
                    break;

                case R.id.txtTabLogs:
                    PageShow("SettingLogs");
                    break;

                ///////////////////////////////////

                case R.id.btnGoBack:
                    finish();
                    break;

                default:
                    break;
            }
        }
    }

    //实现监听器接口
    private class OnClickBtn implements View.OnClickListener {

        @Override
        public void onClick(View v) {

            switch (v.getId()) {

                case R.id.btnDataClear:
                    SubeiToastUtils.Toast("清除成功");
                    break;

                case R.id.btnDataIsTest:
                    SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceRunIsTest = !SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceRunIsTest;
                    SubeiDeviceInfo.getInstance().deviceInfoBase.UpdateDeviceSetup();
                    PageShow("Setting");
                    break;

                default:
                    break;
            }
        }
    }

    //endregion

    //region 数据展示-网关

    RecyclerView rv_DeviceGatways;

    AdapterIotDeviceGatway adapterIotDeviceGatway;

    void rvInit_Gatway() {

        adapterIotDeviceGatway = new AdapterIotDeviceGatway(this, new AdapterIotDeviceGatway.OnItemClickListener() {
            @Override
            public void onClick(int pos) {

            }
        });

        rv_DeviceGatways = findViewById(R.id.rv_deviceGatways);
        rv_DeviceGatways.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        rv_DeviceGatways.setAdapter(adapterIotDeviceGatway);

        rvData_Gatway();
    }

    void rvData_Gatway() {
        if (rv_DeviceGatways == null) return;
        if (adapterIotDeviceGatway == null) return;
        adapterIotDeviceGatway.setData(SubeiDeviceInfo.getInstance().deviceGatways.Rows);
    }

    //endregion

    //region 数据展示-指令

    RecyclerView rv_DeviceAts;

    AdapterIotDeviceAt adapterIotDeviceAt;

    void rvInit_At() {

        adapterIotDeviceAt = new AdapterIotDeviceAt(this, new AdapterIotDeviceAt.OnItemClickListener() {
            @Override
            public void onClick(int pos) {

            }
        });

        rv_DeviceAts = findViewById(R.id.rv_deviceAts);
        rv_DeviceAts.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        rv_DeviceAts.setAdapter(adapterIotDeviceAt);

        rvData_At();
    }

    void rvData_At() {
        if (rv_DeviceAts == null) return;
        if (adapterIotDeviceAt == null) return;
        adapterIotDeviceAt.setData(SubeiDeviceInfo.getInstance().deviceAT.Rows);
    }

    //endregion

    //region 数据展示-数据

    public void GetDeviceData() {

        //////////////////////////////////////////////////////////////
        View v_Plc = GetFieldGroup("PLC", 6, SubeiDeviceData.getInstance().GetFields(), new GridViewEntityFieldAdapter.OnItemClickListener() {
            @Override
            public void onClick(int pos) {

            }
        });

        layDevicePlc.removeAllViews();
        layDevicePlc.addView(v_Plc);

    }

    public View GetFieldGroup(String name, int number, List<EntityData> fields, GridViewEntityFieldAdapter.OnItemClickListener onItemClickListener) {

        LayoutInflater inflater = getLayoutInflater();
        View view = inflater.inflate(R.layout.common_controls_group, null);

        TextView txtTitle = view.findViewById(R.id.txtTitle);
        txtTitle.setText(name);

        GridView layMain = view.findViewById(R.id.layMain);
        layMain.setNumColumns(number);
        layMain.setVerticalSpacing(10);
        layMain.setHorizontalSpacing(10);
        layMain.setAdapter(new GridViewEntityFieldAdapter(this, fields, onItemClickListener));

        return view;
    }

    //endregion

}
