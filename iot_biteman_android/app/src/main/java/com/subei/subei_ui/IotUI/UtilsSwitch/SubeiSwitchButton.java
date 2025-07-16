package com.subei.subei_ui.IotUI.UtilsSwitch;

import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.InputType;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.subei.IotApplication;
import com.subei.bt.R;
import com.subei.subei_ui.IotControls.Common.EntityIotStruct;
import com.subei.subei_tools.common.SubeiCommon;
import com.subei.subei_tools.common.SubeiConvert;
import com.subei.subei_tools.common.SubeiReturnMessage;
import com.subei.subei_ui.IotUI.SubeiUiUtils;
import com.subei.subei_ui.IotUI.UtilsSwitch.Enum.EnumControlsType;
import com.subei.subei_ui.IotUI.UtilsSwitch.Enum.EnumSwitchFlag;
import com.subei.subei_ui.IotUI.UtilsSwitch.Enum.EnumSwitchType;
import com.subei.subei_ui.ActivityPup.PupInputNumber;
import com.subei.bt.data.SubeiDeviceInfo;
import com.subei.bt.data.Entity.DeviceSetting;
import com.subei.bt.data.sqlite.common.SubeiSqliteDeviceSetting;

public class SubeiSwitchButton extends LinearLayout {

    public static String TAG = "开关按纽";
    private Context mContext;
    private View mView;
    private LinearLayout laySwitch, laySwitchOn, laySwitchOff, laySwitchSetting, laySwitchSetting1;
    private EditText editParam, editParam1;
    private TextView txtName, txtInfo, txtInfo1;

    private SubeiSwitch subeiSwitch;

    //布局配置
    EntityIotStruct _struct;

    Callback _callback;

    ///////////////////////////////////

    //真实的控制开关序号
    int SwitchNo = 0;
    String SwitchName = "";
    int SwitchTime = 60;
    double SwitchQty = 60;
    //判断的控制开关序号
    int SwitchStatusNo = 0;
    //开关状态
    boolean SwitchStatus = false; //开true或关false

    EnumSwitchFlag SwitchFlag = EnumSwitchFlag.Flag1;
    EnumSwitchType SwitchType = EnumSwitchType.Normal;

    ///////////////////////////////////

    private void UpdateUI(boolean status) {
        mHandlerUI_Status.sendMessage(mHandlerUI_Status.obtainMessage(1, status));
    }

    final Handler mHandlerQty = new Handler(Looper.getMainLooper()) {
        @Override
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            SubeiUiUtils.SetTextViewFontSizeAuto(txtInfo, txtInfo.getWidth(), msg.obj + "");
        }
    };

    final Handler mHandlerUI_Status = new Handler(Looper.getMainLooper()) {
        @Override
        public void handleMessage(Message msg) {
            super.handleMessage(msg);

            SwitchStatus = (boolean) msg.obj;

            laySwitchOn.setEnabled(true);
            laySwitchOff.setEnabled(true);

            laySwitchOn.clearAnimation();
            laySwitchOn.setVisibility(SwitchStatus ? GONE : VISIBLE);

            laySwitchOff.clearAnimation();
            laySwitchOff.setVisibility(SwitchStatus ? VISIBLE : GONE);

            if (SwitchStatus) {
                Log.d(TAG, "按纽变化---开" + SwitchName + "---【" + SwitchStatus + "】" + laySwitchOn.getVisibility() + "-" + laySwitchOff.getVisibility() + "---" + SwitchQty + "," + SwitchTime);
            } else {
                Log.d(TAG, "按纽变化---关" + SwitchName + "---【" + SwitchStatus + "】" + laySwitchOn.getVisibility() + "-" + laySwitchOff.getVisibility());
            }

            txtInfo.setVisibility(SwitchStatus ? VISIBLE : GONE);
            txtInfo1.setVisibility(SwitchStatus ? VISIBLE : GONE);
            editParam.setVisibility(SwitchStatus ? GONE : VISIBLE);
            editParam1.setVisibility(SwitchStatus ? GONE : VISIBLE);
        }
    };

    ///////////////////////////////////

    public SubeiSwitchButton(@NonNull Context context) {
        super(context);
        init(context, null);
    }

    public SubeiSwitchButton(@NonNull Context context, EntityIotStruct struct) {
        super(context);

        _struct = struct;
        init(context, null);
    }

    private void init(Context context, AttributeSet attrs) {

        mContext = context;
        LayoutInflater inflater = (LayoutInflater) mContext.getSystemService(Context.LAYOUT_INFLATER_SERVICE);

        if (_struct.ElemType == EnumControlsType.ButtonSwitch) {
            mView = inflater.inflate(R.layout.common_controls_switch, this, true);
        } else {
            mView = inflater.inflate(R.layout.common_controls_switch, this, true);
        }

        laySwitch = mView.findViewById(R.id.laySwitch);
        laySwitchOn = mView.findViewById(R.id.laySwitchOn);
        laySwitchOff = mView.findViewById(R.id.laySwitchOff);
        laySwitchSetting = mView.findViewById(R.id.laySwitchSetting);
        laySwitchSetting1 = mView.findViewById(R.id.laySwitchSetting1);

        if (_struct.ElemIconSize > 0) {
            laySwitch.setLayoutParams(new LayoutParams(_struct.ElemIconSize, _struct.ElemIconSize));
        } else {
            laySwitch.setLayoutParams(new LayoutParams(mView.getWidth(), mView.getWidth()));
        }

        ///////////////////////////////////////////////

        txtName = mView.findViewById(R.id.txtName);
        txtName.setTextSize(18);
        txtName.setGravity(Gravity.CENTER);
        txtName.setText(SwitchName);

        txtInfo = mView.findViewById(R.id.txtInfo);
        txtInfo.setTextSize(18);
        txtInfo.setGravity(Gravity.CENTER);

        editParam = mView.findViewById(R.id.editParam);
        editParam.setTextColor(Color.BLACK);
        editParam.setTextSize(18);
        editParam.setGravity(Gravity.CENTER);
        editParam.setInputType(InputType.TYPE_NULL);// 禁用软键盘
        editParam.setFocusable(false);

        ///////////////////////////////////////////////

        txtInfo1 = mView.findViewById(R.id.txtInfo1);
        txtInfo1.setTextSize(18);
        txtInfo1.setGravity(Gravity.CENTER);

        editParam1 = mView.findViewById(R.id.editParam1);
        editParam1.setTextColor(Color.BLACK);
        editParam1.setTextSize(18);
        editParam1.setGravity(Gravity.CENTER);
        editParam1.setInputType(InputType.TYPE_NULL);// 禁用软键盘
        editParam1.setFocusable(false);

        ///////////////////////////////////////////////

        UpdateUI(false);

        ///////////////////////////////////////////////

        OnClick onClick = new OnClick();
        editParam.setOnClickListener(onClick);
        editParam1.setOnClickListener(onClick);
        laySwitchOn.setOnClickListener(onClick);
        laySwitchOff.setOnClickListener(onClick);

        if (!SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceRunIsTestUI) {

        } else {
            laySwitchSetting.setBackgroundColor(Color.parseColor("#40f30f30"));
            laySwitchSetting1.setBackgroundColor(Color.parseColor("#80f90f90"));
            txtInfo.setVisibility(VISIBLE);
            txtInfo1.setVisibility(VISIBLE);
            editParam.setVisibility(GONE);
            editParam1.setVisibility(GONE);
        }

    }

    //实现监听器接口
    private class OnClick implements OnClickListener {

        @Override
        public void onClick(View v) {

            switch (v.getId()) {

                case R.id.laySwitchOn:

                    if (SwitchType == EnumSwitchType.Normal) {
                        subeiSwitch.doSwitchOn();
                    }
                    //定时
                    else if (SwitchType == EnumSwitchType.CountTime) {
                        SwitchTime = SubeiConvert.convertStringToInt(editParam.getText().toString(), 1);
                        if (SwitchTime == 0) SwitchTime = 1;
                        subeiSwitch.doSwitchOnTime(SwitchTime);
                    }
                    //定量
                    else if (SwitchType == EnumSwitchType.CountQty) {
                        SwitchQty = SubeiConvert.convertStringToDouble(editParam.getText().toString(), 1);
                        if (SwitchTime == 0) SwitchTime = 1;
                        subeiSwitch.doSwitchOnQty(SwitchQty);
                    }
                    //定量-施肥
                    else if (SwitchType == EnumSwitchType.CountQtyFeed) {
                        SwitchQty = SubeiConvert.convertStringToDouble(editParam.getText().toString(), 1);
                        SwitchTime = SubeiConvert.convertStringToInt(editParam1.getText().toString(), 1);
                        subeiSwitch.doSwitchOnQtyFeed(SwitchTime, SwitchQty);
                    }

                    break;

                case R.id.laySwitchOff:

                    subeiSwitch.doSwitchOff();

                    break;

                case R.id.editParam:

                    int scale = 0;
                    if (SwitchType == EnumSwitchType.CountQtyFeed || SwitchType == EnumSwitchType.CountQty) {
                        scale = 2;
                    }

                    new PupInputNumber(editParam.getContext(), editParam.getText().toString(), scale, new PupInputNumber.Callback() {
                        @Override
                        public void Ok(String num) {
                            editParam.setText(num + "");
                            txtInfo.setText(num + "");
                            DeviceSetting.SetValue("s_" + SwitchName, SwitchName, num);
                            SubeiSqliteDeviceSetting subeiSqliteDeviceSetting = new SubeiSqliteDeviceSetting(editParam.getContext());
                            subeiSqliteDeviceSetting.AddOrUpdate(SubeiDeviceInfo.getInstance().deviceInfoSettings);
                            SubeiDeviceInfo.getInstance().deviceInfoSettings = DeviceSetting.GetRows();
                        }
                    });

                    break;

                case R.id.editParam1:

                    double qty = SubeiConvert.convertStringToDouble(editParam.getText().toString(), 1);
                    new PupInputNumber(editParam1.getContext(), editParam1.getText().toString(), 0, new PupInputNumber.Callback() {
                        @Override
                        public void Ok(String num) {
                            editParam1.setText(num + "");
                            txtInfo1.setText(num + "");
                            DeviceSetting.SetValue("s_" + SwitchName + "_1", SwitchName + "_1", num);
                            SubeiSqliteDeviceSetting subeiSqliteDeviceSetting = new SubeiSqliteDeviceSetting(editParam1.getContext());
                            subeiSqliteDeviceSetting.AddOrUpdate(SubeiDeviceInfo.getInstance().deviceInfoSettings);
                            SubeiDeviceInfo.getInstance().deviceInfoSettings = DeviceSetting.GetRows();
                        }
                    });

                    break;

                default:
                    break;
            }
        }
    }

    //////////////////////////////////////////////

    /**
     * 对外方法-开
     *
     * @param qty,time,callbackTask
     */
    public boolean SwitchWorkOn(double qty, int time, CallbackTask callbackTask) {

        if (SwitchStatus) return false;

        SwitchQty = qty;
        SwitchTime = time;

        //添加任务反馈
        subeiSwitch.setCallbackTask(callbackTask);

        //计量
        if (SwitchType == EnumSwitchType.CountQty) {
            editParam.setText(SwitchQty + "");
            txtInfo.setText(SwitchQty + "");
        }
        //计量-施肥
        else if (SwitchType == EnumSwitchType.CountQtyFeed) {
            editParam.setText(SwitchQty + "");
            txtInfo.setText(SwitchQty + "");
            editParam1.setText(SwitchTime + "");
            txtInfo1.setText(SwitchTime + "");
        }
        //计时
        else if (SwitchType == EnumSwitchType.CountTime) {
            editParam.setText(SwitchTime + "");
            txtInfo.setText(SwitchTime + "");
        }

        //执行
        laySwitchOn.performClick();
        return true;
    }

    /**
     * 对外方法-开
     */
    public boolean SwitchWorkOn() {

        if (SwitchStatus) {
            SubeiCommon.Toast(IotApplication.mContext, SwitchName + "已开");
            return false;
        }

        //添加任务反馈
        if (subeiSwitch != null) subeiSwitch.setCallbackTask(null);

        //执行
        laySwitchOn.performClick();
        return true;
    }

    /**
     * 对外方法-关
     *
     * @param
     */
    public boolean SwitchWorkOff() {

        if (!SwitchStatus) {
            SubeiCommon.Toast(IotApplication.mContext, SwitchName + "已关");
            return false;
        }

        laySwitchOff.performClick();
        return true;
    }

    /**
     * 对外方法-获取状态
     *
     * @param
     */
    public boolean getStatus() {
        return SwitchStatus;
    }

    /////////////////////////////////////////////

    /**
     * 设置属性
     *
     * @param switchNo,switchTime,switchName
     */
    public void setParam(int switchNo, EnumSwitchFlag switchFlag, EnumSwitchType switchType, String switchName, Callback callback) {

        _callback = callback;
        subeiSwitch = new SubeiSwitch(switchName, switchNo, 10, switchFlag, switchType, _callback, new CallbackUI() {
            @Override
            public void onStart() {
                UpdateUI(true);
            }

            @Override
            public void onStartOk(SubeiReturnMessage ret) {
                if (!ret.Status) {
                    UpdateUI(false);
                }
            }

            @Override
            public void onEnd() {
                UpdateUI(false);
            }

            @Override
            public void onEndOk(SubeiReturnMessage ret) {
                if (!ret.Status) {
                    UpdateUI(true);
                }
            }

            @Override
            public void onInfo(String info) {
                mHandlerQty.sendMessage(mHandlerQty.obtainMessage(1, info));
            }

            @Override
            public void onErr(String err) {

            }
        });

        laySwitchSetting.setVisibility(switchType != EnumSwitchType.Normal ? VISIBLE : GONE);

        SwitchNo = switchNo;
        SwitchName = switchName;
        SwitchFlag = switchFlag;
        SwitchType = switchType;

        laySwitchOn.setVisibility(VISIBLE);
        laySwitchOff.setVisibility(GONE);

        txtName.setText(switchName);

        txtInfo.setVisibility(switchType != EnumSwitchType.Normal ? VISIBLE : GONE);
        editParam.setVisibility(switchType != EnumSwitchType.Normal ? VISIBLE : GONE);

        txtInfo1.setVisibility(switchType != EnumSwitchType.Normal ? VISIBLE : GONE);
        editParam1.setVisibility(switchType != EnumSwitchType.Normal ? VISIBLE : GONE);
        laySwitchSetting1.setVisibility(SwitchType == EnumSwitchType.CountQtyFeed ? VISIBLE : GONE);

        double v = DeviceSetting.GetValueDouble("s_" + SwitchName);
        editParam.setText(v == 0 ? "1" : v + "");
        txtInfo.setText(v == 0 ? "1" : v + "");

        double v1 = DeviceSetting.GetValueDouble("s_" + SwitchName + "_1");
        editParam1.setText(v1 == 0 ? "2" : v1 + "");
        txtInfo1.setText(v1 == 0 ? "2" : v1 + "");

    }

    /**
     * 设置状态
     *
     * @param switchStatus
     */
    public void setStatus(boolean switchStatus) {
        SwitchStatus = switchStatus;
        UpdateUI(switchStatus);
    }

    /**
     * 设置Enablie
     *
     * @param switchEnable
     */
    public void setEnable(boolean switchEnable) {
        laySwitchOn.setEnabled(switchEnable);
        laySwitchOff.setEnabled(switchEnable);
    }

}
