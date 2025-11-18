package com.subei.bt.ui.deviceBt.fragment;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.subei.bt.R;
import com.subei.bt.base.BaseFragment;
import com.subei.bt.data.EntityIot.DeviceTapField;
import com.subei.bt.data.EntityIot.DeviceTaps;
import com.subei.bt.data.SubeiDeviceInfo;
import com.subei.subei_ui.IotControls.ViewGroup.GridViewDataFieldAdapter;

import java.util.ArrayList;
import java.util.List;

public class FragmentHome2Data extends BaseFragment {

    //region 初始化

    LinearLayout rl_home2hand;

    Handler mMainHandler = new Handler(); //每隔1s循环执行run方法

    //检查任务-每秒
    Runnable r = new Runnable() {
        @Override
        public void run() {

            AddGroup();

            //每隔1s循环执行run方法
            mMainHandler.postDelayed(r, 1 * 1000);

        }
    };

    //endregion

    //region 常用操作

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        return inflater.inflate(R.layout.device_room01_fragment_home2data, container, false);
    }

    @Override
    protected int getRootViewResId() {
        return R.layout.device_room01_fragment_home2data;
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
    }

    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        rl_home2hand = getView().findViewById(R.id.rl_home2hand);

        mMainHandler.postDelayed(r, 10);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }

    //endregion

    //region 数据操作

    public void AddGroup() {

        rl_home2hand.removeAllViews();

        //////////////////////////////////////////////////////////////

        List<DeviceTaps.Item> rows = SubeiDeviceInfo.getInstance().deviceTaps.Rows;
        for (DeviceTaps.Item row : rows) {
            String name = row.DeviceName + (row.DeviceDateRead == null ? "" : "-" + row.DeviceDateRead);
            View v = GetFieldGroup(name, 8, row.detail_Fields);
            if (v != null) rl_home2hand.addView(v);
        }

    }

    View GetFieldGroup(String name, int number, List<DeviceTapField> fields) {

        try {

            List<DeviceTapField> fieldList = new ArrayList<>();
            for (DeviceTapField field : fields) {
                if (field.IsShow) {
                    fieldList.add(field);
                }
            }

            LayoutInflater inflater = getLayoutInflater();
            View view = inflater.inflate(R.layout.device_room01_fragment_home2data_group, null);

            TextView txtTitle = view.findViewById(R.id.txtTitle);
            txtTitle.setText(name);

            GridView layMain = view.findViewById(R.id.layMain);

            int height1 = fieldList.size() / number;
            int height2 = fieldList.size() % number > 0 ? 1 : 0;
            int height = (height1 + height2) * 70;

            ViewGroup.LayoutParams layoutParams = layMain.getLayoutParams();
            layoutParams.height = height;
            layMain.setLayoutParams(layoutParams);

            layMain.setNumColumns(number);
            layMain.setVerticalSpacing(5);
            layMain.setHorizontalSpacing(5);
            layMain.setPadding(5, 5, 5, 5);
            layMain.setAdapter(new GridViewDataFieldAdapter(getContext(), R.layout.device_room01_fragment_home2data_group_field, fieldList));

            return view;
        } catch (Exception ex) {
            return null;
        }
    }

    //endregion

}