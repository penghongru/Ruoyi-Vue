package com.subei.bt.ui.deviceBt.fragment;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentTransaction;

import com.subei.bt.R;
import com.subei.bt.base.BaseFragment;
import com.subei.subei_ui.Fragment.FragmentQrCode;
import com.subei.bt.data.eventBus.EventMessage;

import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class FragmentHome6Export extends BaseFragment {

    //region 初始化

    ImageView imageView1;
    ImageView imageView2;

    //endregion

    //region handler

    Handler mMainHandler = new Handler(); //每隔1s循环执行run方法

    //检查任务-每秒
    Runnable r = new Runnable() {
        @Override
        public void run() {

            //每隔1s循环执行run方法
            mMainHandler.postDelayed(r, 1 * 1000);

        }
    };

    //endregion

    //region 常用操作

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        return inflater.inflate(R.layout.device_room01_fragment_home6export, container, false);
    }

    @Override
    protected int getRootViewResId() {
        return R.layout.device_room01_fragment_home6export;
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
    }

    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);



    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }

    //endregion

    //region 数据操作

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent(EventMessage event) {

    }

    //endregion

    //region 数据处理

    //endregion

}
