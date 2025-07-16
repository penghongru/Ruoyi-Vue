package com.subei.bt.ui.deviceBt;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.GridView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.RequiresApi;

import com.subei.bt.R;
import com.subei.bt.base.BaseActivity;
import com.subei.subei_tools.commonDate.SubeiDateUtils;
import com.subei.subei_ui.IotUI.Entity.EntityData;
import com.subei.bt.data.SubeiDeviceInfo;
import com.subei.bt.data.eventBus.EventBusDefault;
import com.subei.bt.data.eventBus.EventMessage;
import com.subei.subei_ui.IotControls.ViewGroup.GridViewEntityFieldAdapter;
import com.subei.bt.data.EntityIot.DeviceAT;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.List;

public class MainIotTestDataActivity extends BaseActivity {

    //region 定义

    String TAG = "测试数据";

    LinearLayout layFieldGroup, layFieldData;

    Handler mMainHandler = new Handler(); //每隔1s循环执行run方法


    //endregion

    //region 常规操作

    void pageInit() {
        GetViewInit();
    }

    void PageShow(String PageName) {

    }

    @Override
    protected void afterRequestPermission(int requestCode, boolean isAllGranted) {
        pageInit();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        // 注册订阅者
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }

        setContentView(R.layout.device_room01_activity_main_test_data);

        pageInit();

    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onDestroy() {

        super.onDestroy();

        // 注销订阅者
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
    }


    //endregion

    //region 数据展示


    public TextView AddTextView_FieldGroup(Context context, int id, String name) {

        TextView textView = new TextView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        textView.setLayoutParams(layoutParams);

        textView.setId(id);
        textView.setText(name);
        textView.setBackgroundColor(Color.BLUE);
        textView.setTextColor(Color.BLACK);
        textView.setGravity(Gravity.CENTER);

        textView.setClickable(true);
        textView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });

        return textView;
    }

    public LinearLayout AddLay_FieldGroup(Context context, int id, String name, boolean visible) {

        LinearLayout layout = new LinearLayout(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layout.setLayoutParams(layoutParams);

        layout.setId(id);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setVisibility(visible ? View.VISIBLE : View.GONE);

        return layout;
    }

    public void GetViewInit() {

        layFieldGroup = findViewById(R.id.layFieldGroup);
        layFieldData = findViewById(R.id.layFieldData);

        int i = 0;
        List<DeviceAT.Data> rows = SubeiDeviceInfo.getInstance().deviceAT.Rows;
        for (DeviceAT.Data row : rows) {
            layFieldGroup.addView(AddTextView_FieldGroup(MainIotTestDataActivity.this, 8000+i, row.DeviceName));
            layFieldData.addView(AddLay_FieldGroup(MainIotTestDataActivity.this, 9000+i, row.DeviceName, i > 0));
            i++;
        }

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

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent(EventMessage event) {
        if (event.getType() == EventBusDefault.IotLogs) {
            Log.d("收到数据", SubeiDateUtils.getStringDate());
        }
    }

    //endregion

}
