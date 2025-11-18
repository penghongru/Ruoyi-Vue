package com.subei.bt.ui.deviceBt.fragment;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.subei.bt.R;
import com.subei.bt.base.BaseFragment;
import com.subei.bt.data.EntityIot.DeviceWarns;
import com.subei.bt.ui.deviceBt.adapter.AdapterIotDeviceWarn;
import com.subei.bt.data.SubeiDeviceInfo;
import com.subei.bt.data.eventBus.EventBusDefault;
import com.subei.bt.data.eventBus.EventMessage;

import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.List;

public class FragmentHome5Devicewarn extends BaseFragment {

    //region 初始化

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

        return inflater.inflate(R.layout.device_room01_fragment_home5devicewarn, container, false);
    }

    @Override
    protected int getRootViewResId() {
        return R.layout.device_room01_fragment_home5devicewarn;
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
    }

    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);


        txt_DeviceWarn_DeleteAll = getView().findViewById(R.id.txt_DeviceWarn_DeleteAll);

        txt_DeviceWarn_DeleteAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SubeiDeviceInfo.getInstance().deviceWarns.DeleteAll(getContext());
            }
        });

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

    TextView txt_DeviceWarn_DeleteAll;

    RecyclerView rv_deviceWarns;

    AdapterIotDeviceWarn adapterIotDeviceWarn;

    void rvInit() {


        adapterIotDeviceWarn = new AdapterIotDeviceWarn(getContext(), new AdapterIotDeviceWarn.OnItemClickListener() {
            @Override
            public void onClick(int pos) {

            }
        });

        rv_deviceWarns = getView().findViewById(R.id.rv_deviceWarns);
        rv_deviceWarns.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false));
        rv_deviceWarns.setAdapter(adapterIotDeviceWarn);

        rvData();
    }

    void rvData() {
        if (rv_deviceWarns == null) return;
        if (adapterIotDeviceWarn == null) return;
        adapterIotDeviceWarn.setData(SubeiDeviceInfo.getInstance().deviceWarns.Rows);
    }


    //endregion
}