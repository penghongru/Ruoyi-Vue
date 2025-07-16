package com.subei.bt.ui.deviceBt.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import com.subei.bt.R;
import com.subei.bt.base.BaseFragment;
import com.subei.bt.ui.deviceBt.MainActivity;
import com.subei.subei_ui.IotUI.SubeiUi;
import com.subei.bt.data.EntityRun.SubeiDeviceRunInfoApp;

public class FragmentMenu extends BaseFragment {

    //region 初始化
    TextView txtMenu1, txtMenu2, txtMenu3, txtMenu4, txtMenu5,txtMenu6;
    MainActivity mActivity;

    //endregion

    //region 页面切换

    //事件-改变颜色 选择TAB
    public void changeTab(EnumFragment fragment) {

        switch (fragment.getIndex()) {

            case 1:
                mActivity.switchFragment(EnumFragment.fragmentHome1);
                changeTabUi(fragment);
                break;

            case 2:
                mActivity.switchFragment(EnumFragment.fragmentHome2Hard);
                changeTabUi(fragment);
                break;

            case 3:
                mActivity.switchFragment(EnumFragment.fragmentHome3Temp);
                changeTabUi(fragment);
                break;

            case 4:
                mActivity.switchFragment(EnumFragment.fragmentHome4Work);
                changeTabUi(fragment);
                break;

            case 5:
                mActivity.switchFragment(EnumFragment.fragmentHome5setting);
                changeTabUi(fragment);
                break;

            case 6:
                mActivity.switchFragment(EnumFragment.fragmentHome6export);
                changeTabUi(fragment);
                break;

            default:
                break;
        }
    }

    private void changeTabUi(EnumFragment fragment) {
//        txtMenu1.setBackground(getResources().getDrawable(fragment == EnumFragment.fragmentHome1 ? R.color.bgTabSelect : R.color.bgTab));
//        txtMenu2.setBackground(getResources().getDrawable(fragment == EnumFragment.fragmentHome2Hard ? R.color.bgTabSelect : R.color.bgTab));
//        txtMenu3.setBackground(getResources().getDrawable(fragment == EnumFragment.fragmentHome3Temp ? R.color.bgTabSelect : R.color.bgTab));
//        txtMenu4.setBackground(getResources().getDrawable(fragment == EnumFragment.fragmentHome4Work ? R.color.bgTabSelect : R.color.bgTab));
//        txtMenu5.setBackground(getResources().getDrawable(fragment == EnumFragment.fragmentHome5setting ? R.color.bgTabSelect : R.color.bgTab));
//        txtMenu6.setBackground(getResources().getDrawable(fragment == EnumFragment.fragmentHome5setting ? R.color.bgTabSelect : R.color.bgTab));


        txtMenu1.setTextColor(ContextCompat.getColor(mActivity,fragment == EnumFragment.fragmentHome1 ? R.color.white : R.color.bgTab));
        txtMenu2.setTextColor(ContextCompat.getColor(mActivity,fragment == EnumFragment.fragmentHome2Hard ? R.color.white : R.color.bgTab));
        txtMenu3.setTextColor(ContextCompat.getColor(mActivity,fragment == EnumFragment.fragmentHome3Temp ? R.color.white : R.color.bgTab));
        txtMenu4.setTextColor(ContextCompat.getColor(mActivity,fragment == EnumFragment.fragmentHome4Work ? R.color.white : R.color.bgTab));
        txtMenu5.setTextColor(ContextCompat.getColor(mActivity,fragment == EnumFragment.fragmentHome5setting ? R.color.white : R.color.bgTab));
        txtMenu6.setTextColor(ContextCompat.getColor(mActivity,fragment == EnumFragment.fragmentHome6export ? R.color.white : R.color.bgTab));

        txtMenu1.setBackground(getResources().getDrawable(fragment == EnumFragment.fragmentHome1 ? R.drawable.border_bg_select : R.drawable.border_bg));
        txtMenu2.setBackground(getResources().getDrawable(fragment == EnumFragment.fragmentHome2Hard ? R.drawable.border_bg_select : R.drawable.border_bg));
        txtMenu3.setBackground(getResources().getDrawable(fragment == EnumFragment.fragmentHome3Temp ? R.drawable.border_bg_select : R.drawable.border_bg));
        txtMenu4.setBackground(getResources().getDrawable(fragment == EnumFragment.fragmentHome4Work ? R.drawable.border_bg_select : R.drawable.border_bg));
        txtMenu5.setBackground(getResources().getDrawable(fragment == EnumFragment.fragmentHome5setting ? R.drawable.border_bg_select : R.drawable.border_bg));
        txtMenu6.setBackground(getResources().getDrawable(fragment == EnumFragment.fragmentHome6export ? R.drawable.border_bg_select : R.drawable.border_bg));
    }

    //endregion

    //region 常用操作

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.device_room01_fragment_menu, container, false);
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

        //初始化
        initView(view);

    }

    //初始化
    public void initView(View view) {

        txtMenu1 = view.findViewById(R.id.txtMenu1);
        txtMenu2 = view.findViewById(R.id.txtMenu2);
        txtMenu3 = view.findViewById(R.id.txtMenu3);
        txtMenu4 = view.findViewById(R.id.txtMenu4);
        txtMenu5 = view.findViewById(R.id.txtMenu5);
        txtMenu6 = view.findViewById(R.id.txtMenu6);

        OnClick onClick = new OnClick();
        txtMenu1.setOnClickListener(onClick);
        txtMenu2.setOnClickListener(onClick);
        txtMenu3.setOnClickListener(onClick);
        txtMenu4.setOnClickListener(onClick);
        txtMenu5.setOnClickListener(onClick);
        txtMenu6.setOnClickListener(onClick);

        mActivity = (MainActivity) getActivity();
        changeTabUi(mActivity.LastFragmentMame);
    }

    @Override
    protected int getRootViewResId() {
        return R.layout.device_room01_fragment_menu;
    }

    //事件-切换操作
    private class OnClick implements View.OnClickListener {

        @Override
        public void onClick(View v) {

            switch (v.getId()) {

                case R.id.txtMenu1:
                    changeTab(EnumFragment.fragmentHome1);
                    break;

                case R.id.txtMenu2:
                    changeTab(EnumFragment.fragmentHome2Hard);
                    break;

                case R.id.txtMenu3:
                    changeTab(EnumFragment.fragmentHome3Temp);
                    break;

                case R.id.txtMenu4:
                    changeTab(EnumFragment.fragmentHome4Work);
                    break;

                case R.id.txtMenu5:
                    changeTab(EnumFragment.fragmentHome5setting);
                    break;

                case R.id.txtMenu6:
                    changeTab(EnumFragment.fragmentHome6export);

                    break;

                default:
                    break;
            }
        }
    }

    //endregion

}
