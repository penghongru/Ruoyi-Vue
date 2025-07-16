package com.subei.bt.ui.deviceBt.fragment;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.subei.bt.R;
import com.subei.bt.base.BaseFragment;
import com.subei.bt.ui.deviceBt.gridView.GridViewDataFieldHome1Adapter;
import com.subei.subei_ui.IotUI.DensityUtils;
import com.subei.subei_ui.IotUI.SubeiUiUtils;
import com.subei.bt.data.EntityIot.DeviceTapField;
import com.subei.bt.data.EntityIot.DeviceTaps;
import com.subei.bt.data.EntityIot._LayoutParam;
import com.subei.bt.data.Enum.EnumDeviceStatus;
import com.subei.bt.data.SubeiDeviceInfo;
import com.subei.subei_tools.common.SubeiConvert;

import java.util.ArrayList;
import java.util.List;

public class FragmentHome1 extends BaseFragment {

    //region 初始化
    RelativeLayout rl_home1;

    TextView txt_Device1Status1, txt_Device1Status2, txt_Device1Pressure, txt_Device1DewPoint, txt_Device1TotalElec, txt_Device1TotalFlow;
    //endregion

    //region handler

    Handler mMainHandler = new Handler(); //每隔1s循环执行run方法

    //检查任务-每秒
    Runnable r = new Runnable() {
        @Override
        public void run() {

            AddGroup();

            txt_Device1Status1.setText(SubeiDeviceInfo.getInstance().deviceTaps.GetLayoutDevice1Status());
            //2运行
            if (SubeiDeviceInfo.getInstance().deviceTaps.GetLayoutDevice1Status().equals(EnumDeviceStatus.Status2Run.getName())) {
                txt_Device1Status1.setBackgroundResource(R.drawable.btn_status_2run_big);
            }
            //3异常
            else if (SubeiDeviceInfo.getInstance().deviceTaps.GetLayoutDevice1Status().equals(EnumDeviceStatus.Status3Err.getName())) {
                txt_Device1Status1.setBackgroundResource(R.drawable.btn_status_3err_big);
            }
            //空闲
            else {
                txt_Device1Status1.setBackgroundResource(R.drawable.btn_status_1free_big);
            }

            ////////////////////////////////////////////////////////

            txt_Device1Status2.setText(SubeiDeviceInfo.getInstance().deviceTaps.GetLayoutDevice2Status());
            //2运行
            if (SubeiDeviceInfo.getInstance().deviceTaps.GetLayoutDevice2Status().equals(EnumDeviceStatus.Status2Run.getName())) {
                txt_Device1Status2.setBackgroundResource(R.drawable.btn_status_2run_big);
            }
            //3异常
            else if (SubeiDeviceInfo.getInstance().deviceTaps.GetLayoutDevice2Status().equals(EnumDeviceStatus.Status3Err.getName())) {
                txt_Device1Status2.setBackgroundResource(R.drawable.btn_status_3err_big);
            }
            //空闲
            else {
                txt_Device1Status2.setBackgroundResource(R.drawable.btn_status_1free_big);
            }

            ////////////////////////////////////////////////////////////////////////////////

            txt_Device1Pressure.setText(SubeiConvert.toQty(SubeiDeviceInfo.getInstance().deviceTaps.GetDevice2Pressure(), 2) + " bar");
            txt_Device1DewPoint.setText(SubeiConvert.toQty(SubeiDeviceInfo.getInstance().deviceTaps.GetDevice2DewPoint(), 2) + " ℃td");
            txt_Device1TotalElec.setText(SubeiConvert.toQty(SubeiDeviceInfo.getInstance().deviceTaps.GetDeviceTotalElec(), 2) + " Kw.h");
            txt_Device1TotalFlow.setText(SubeiConvert.toQty(SubeiDeviceInfo.getInstance().deviceTaps.GetDeviceTotalFlow(), 2) + " 万m³");

            ////////////////////////////////////////////////////////////////////////////////

            //每隔1s循环执行run方法
            mMainHandler.postDelayed(r, 1 * 1000);
        }
    };

    //endregion

    //region 常用操作

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        return inflater.inflate(R.layout.device_room01_fragment_home1, container, false);
    }

    @Override
    protected int getRootViewResId() {
        return R.layout.device_room01_fragment_home1;
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
    }

    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);


        rl_home1 = view.findViewById(R.id.rl_home1);

        //////////////////////////////////////////////////////////////

        txt_Device1Status1 = view.findViewById(R.id.txt_Device1Status1);
        txt_Device1Status2 = view.findViewById(R.id.txt_Device1Status2);
        txt_Device1Pressure = view.findViewById(R.id.txt_Device1Pressure);
        txt_Device1DewPoint = view.findViewById(R.id.txt_Device1DewPoint);
        txt_Device1TotalElec = view.findViewById(R.id.txt_Device1TotalElec);
        txt_Device1TotalFlow = view.findViewById(R.id.txt_Device1TotalFlow);

        /////////////////////////////////////////////////////////

        mMainHandler.postDelayed(r, 100);

    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }

    //endregion

    //region 数据操作

    public void AddGroup() {

        rl_home1.removeAllViews();

        for (DeviceTaps.Item row : SubeiDeviceInfo.getInstance().deviceTaps.Rows) {

            if (row.detail_LayoutParams == null) {
                row.detail_LayoutParams = new _LayoutParam();
            }

            if (row.DeviceType != null) {
                if (row.DeviceType.startsWith("A")) {
                    View v = GetFieldGroup(row, row.detail_Fields);
                    if (v != null) rl_home1.addView(v);
                }
                if (row.DeviceType.startsWith("K")) {
                    View v = GetFieldGroup(row, row.detail_Fields);
                    rl_home1.addView(v);
                }
            }
        }
    }

    View GetFieldGroup(DeviceTaps.Item deviceTap, List<DeviceTapField> fields) {

        try {

            LayoutInflater inflater = getLayoutInflater();
            View view = inflater.inflate(R.layout.device_room01_fragment_home1_group_device_field, null);

            ////////////////////////////////////////////////////

            ImageView txtDeviceStatus = view.findViewById(R.id.txtDeviceStatus);
            //2运行
            if (deviceTap.DeviceStatus.equals(EnumDeviceStatus.Status2Run.getName())) {
                txtDeviceStatus.setBackgroundResource(R.drawable.btn_status_2run);
            }
            //3异常
            else if (deviceTap.DeviceStatus.equals(EnumDeviceStatus.Status3Err.getName())) {
                txtDeviceStatus.setBackgroundResource(R.drawable.btn_status_3err);
            }
            //空闲
            else {
                txtDeviceStatus.setBackgroundResource(R.drawable.btn_status_1free);
            }

            ////////////////////////////////////////////////////

            List<DeviceTapField> fields_Show = new ArrayList<>();
            for (DeviceTapField field : fields) {
                if (field.IsShowMaster) {
                    fields_Show.add(field);
                }
            }

            ////////////////////////////////////////////////////

            TextView txtDeviceName = view.findViewById(R.id.txtDeviceName);
            txtDeviceName.setText(deviceTap.DeviceName);

            int columnNumber = deviceTap.detail_LayoutParams.GridViewColumnNumber;
            int columnWidth = deviceTap.detail_LayoutParams.LoyoutWidth > 0 ? deviceTap.detail_LayoutParams.LoyoutWidth : 200;
            columnWidth = Math.round(DensityUtils.px2dp(getContext(), columnWidth));

            GridView gvDeviceFields = view.findViewById(R.id.gvDeviceFields);
            ViewGroup.LayoutParams layoutParams = gvDeviceFields.getLayoutParams();
            layoutParams.width = columnWidth * columnNumber;
            gvDeviceFields.setLayoutParams(layoutParams);

            gvDeviceFields.setNumColumns(columnNumber);
            gvDeviceFields.setVerticalSpacing(10);
            gvDeviceFields.setHorizontalSpacing(10);
            gvDeviceFields.setPadding(10, 10, 10, 10);
            gvDeviceFields.setAdapter(new GridViewDataFieldHome1Adapter(getContext(), R.layout.device_room01_fragment_home1_group_device_field_item, fields_Show));

            RelativeLayout rr = SubeiUiUtils.GetRelativeLayout(getContext(), deviceTap.DeviceLayoutX, deviceTap.DeviceLayoutY);
            rr.addView(view);
            return rr;
        } catch (Exception ex) {
            return null;
        }
    }

    //endregion

}