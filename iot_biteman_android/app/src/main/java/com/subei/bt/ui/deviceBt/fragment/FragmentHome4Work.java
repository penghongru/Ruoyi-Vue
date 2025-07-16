package com.subei.bt.ui.deviceBt.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.subei.bt.R;
import com.subei.bt.base.BaseFragment;
import com.subei.bt.ui.deviceBt.adapter.AdapterIotDevice;
import com.subei.bt.data.SubeiDeviceInfo;
import com.subei.bt.data.eventBus.EventBusDefault;
import com.subei.bt.data.eventBus.EventMessage;

import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class FragmentHome4Work extends BaseFragment {


    //region 常用操作

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        return inflater.inflate(R.layout.device_room01_fragment_home4work, container, false);
    }

    @Override
    protected int getRootViewResId() {
        return R.layout.device_room01_fragment_home4work;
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

    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }

    //endregion

    //region 数据操作

    RecyclerView rv_Devices;

    AdapterIotDevice adapterIotDevice;

    void rvInit() {

        adapterIotDevice = new AdapterIotDevice(getContext(), new AdapterIotDevice.OnItemClickListener() {
            @Override
            public void onClick(int pos) {

            }
        });

        rv_Devices = getView().findViewById(R.id.rv_devices);
        if (rv_Devices == null) return;

        rv_Devices.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false));
        rv_Devices.setAdapter(adapterIotDevice);

        rvData();
    }

    void rvData() {
        if (rv_Devices == null) return;
        if (adapterIotDevice == null) return;
        adapterIotDevice.setData(SubeiDeviceInfo.getInstance().deviceTaps.Rows);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent(EventMessage event) {
        //处理逻辑-保存
        if (event.getType() == EventBusDefault.IotLogs) {
            rvData();
        }
    }

    //endregion

}