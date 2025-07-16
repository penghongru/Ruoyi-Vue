package com.subei.subei_ui.ActivityPup;

import android.content.Context;
import android.media.AudioManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;

import com.subei.bt.R;
import com.subei.bt.base.BaseActivity;
import com.subei.subei_tools.common.SubeiConvert;
import com.subei.subei_tools.commonDate.SubeiDateUtils;

import java.util.Date;

/**
 * 数字键盘封装类
 */
public class PupInputDate extends BaseActivity implements View.OnClickListener {


    //region 属性

    AlertDialog dialog_Number;
    //数字键盘VIEW
    View view;
    //数字编辑框
    TextView et_year, et_month, et_day, et_hour, et_min;
    AudioManager audioManager;
    //回调函数
    Callback callback;

    //endregion

    //region 事件

    public String flag = "hour";

    @Override
    protected void afterRequestPermission(int requestCode, boolean isAllGranted) {

    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {
        super.onPointerCaptureChanged(hasCapture);
    }

    //接口
    public interface Callback {
        void Ok(String date);
    }

    /***
     * 构造函数
     *
     * @param callback 回调函数
     *
     */
    public PupInputDate(Context context, Date Date, Callback callback) {

        this.callback = callback;

        view = LayoutInflater.from(context).inflate(R.layout.common_activity_commonpup_input_date, null);
        view.findViewById(R.id.btn_number0).setOnClickListener(this);
        view.findViewById(R.id.btn_number1).setOnClickListener(this);
        view.findViewById(R.id.btn_number2).setOnClickListener(this);
        view.findViewById(R.id.btn_number3).setOnClickListener(this);
        view.findViewById(R.id.btn_number4).setOnClickListener(this);
        view.findViewById(R.id.btn_number5).setOnClickListener(this);
        view.findViewById(R.id.btn_number6).setOnClickListener(this);
        view.findViewById(R.id.btn_number7).setOnClickListener(this);
        view.findViewById(R.id.btn_number8).setOnClickListener(this);
        view.findViewById(R.id.btn_number9).setOnClickListener(this);
        view.findViewById(R.id.btn_numberdrop).setOnClickListener(this);
        view.findViewById(R.id.btn_ok).setOnClickListener(this);
        view.findViewById(R.id.point).setOnClickListener(this);

        et_year = view.findViewById(R.id.et_year);
        et_month = view.findViewById(R.id.et_month);
        et_day = view.findViewById(R.id.et_day);
        et_hour = view.findViewById(R.id.et_hour);
        et_min = view.findViewById(R.id.et_min);

        et_year.setText(SubeiDateUtils.getUserDate(Date, "yyyy"));
        et_year.setOnClickListener(this);

        et_month.setText(SubeiDateUtils.getUserDate(Date, "MM"));
        et_month.setOnClickListener(this);

        et_day.setText(SubeiDateUtils.getUserDate(Date, "dd"));
        et_day.setOnClickListener(this);

        et_hour.setText(SubeiDateUtils.getUserDate(Date, "HH"));
        et_hour.setOnClickListener(this);

        et_min.setText(SubeiDateUtils.getUserDate(Date, "mm"));
        et_min.setOnClickListener(this);

        audioManager = (AudioManager) context.getSystemService(Context.AUDIO_SERVICE);
        dialog_Number = new AlertDialog.Builder(context).setView(view).create();
        WindowManager.LayoutParams params = dialog_Number.getWindow().getAttributes();
        params.systemUiVisibility = View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_IMMERSIVE;
        dialog_Number.getWindow().setAttributes(params);
        dialog_Number.show();

    }

    /***
     * 按键事件
     *
     * @param view
     *
     */
    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.et_year:
                flag = "year";
                et_year.setText("");
                break;
            case R.id.et_month:
                flag = "month";
                et_month.setText("");
                break;
            case R.id.et_day:
                flag = "day";
                et_day.setText("");
                break;
            case R.id.et_hour:
                flag = "hour";
                et_hour.setText("");
                break;
            case R.id.et_min:
                flag = "min";
                et_min.setText("");
                break;
            case R.id.btn_number9:
            case R.id.btn_number8:
            case R.id.btn_number7:
            case R.id.btn_number6:
            case R.id.btn_number5:
            case R.id.btn_number4:
            case R.id.btn_number3:
            case R.id.btn_number2:
            case R.id.btn_number1:
            case R.id.btn_number0:

                //数字按钮
                audioManager.playSoundEffect(AudioManager.FX_KEYPRESS_STANDARD, 1.0f);
                String txt = ((Button) view).getText().toString();

                if (flag.equals("year")) {

                    int qty = SubeiConvert.convertStringToInt(et_year.getText().toString() + txt, 1);
                    if (qty < 2023 || qty > 9999) {
                        return;
                    }

                    et_year.setText(qty + "");

                }
                //月
                else if (flag.equals("month")) {

                    int qty = SubeiConvert.convertStringToInt(et_month.getText().toString() + txt, 1);
                    if (qty < 1 || qty > 12) {
                        return;
                    }

                    et_month.setText(qty + "");

                }
                //天
                else if (flag.equals("day")) {

                    int qty = SubeiConvert.convertStringToInt(et_day.getText().toString() + txt, 1);
                    if (qty < 1 || qty > 31) {
                        return;
                    }

                    et_day.setText(qty + "");

                }
                //小时
                else if (flag.equals("hour")) {

                    int qty = SubeiConvert.convertStringToInt(et_hour.getText().toString() + txt, 1);
                    if (qty < 0 || qty > 24) {
                        return;
                    }

                    et_hour.setText(qty + "");

                }
                //分钟
                else if (flag.equals("min")) {

                    int qty = SubeiConvert.convertStringToInt(et_min.getText().toString() + txt, 1);
                    if (qty < 0 || qty > 59) {
                        return;
                    }

                    et_min.setText(qty + "");

                }

                break;
            case R.id.btn_numberdrop:
                break;
            case R.id.btn_ok://确认按钮
                audioManager.playSoundEffect(AudioManager.FX_KEYPRESS_RETURN, 1.0f);
                String Year = et_year.getText().toString();
                String Month = et_month.getText().toString();
                if (Month.length() == 1) Month = "0" + Month;
                String Day = et_day.getText().toString();
                if (Day.length() == 1) Day = "0" + Day;
                String Hour = et_hour.getText().toString();
                if (Hour.length() == 1) Hour = "0" + Hour;
                String Min = et_min.getText().toString();
                if (Min.length() == 1) Min = "0" + Min;
                dialog_Number.hide();
                callback.Ok(Year + "-" + Month + "-" + Day + " " + Hour + ":" + Min + ":00");
                break;
            case R.id.point://退格

                audioManager.playSoundEffect(AudioManager.FX_KEYPRESS_DELETE, 1.0f);

                if (flag.equals("year")) {
                    if (et_year != null && et_year.getText().length() > 0) {
                        et_year.setText(et_year.getText().toString().substring(0, et_year.getText().length() - 1));
                    }
                }
                //月
                else if (flag.equals("month")) {
                    if (et_month != null && et_month.getText().length() > 0) {
                        et_month.setText(et_month.getText().toString().substring(0, et_month.getText().length() - 1));
                    }
                }
                //天
                else if (flag.equals("day")) {
                    if (et_day != null && et_day.getText().length() > 0) {
                        et_day.setText(et_day.getText().toString().substring(0, et_day.getText().length() - 1));
                    }
                }
                //小时
                else if (flag.equals("hour")) {
                    if (et_hour != null && et_hour.getText().length() > 0) {
                        et_hour.setText(et_hour.getText().toString().substring(0, et_hour.getText().length() - 1));
                    }
                }
                //分
                else if (flag.equals("min")) {
                    if (et_min != null && et_min.getText().length() > 0) {
                        et_min.setText(et_min.getText().toString().substring(0, et_min.getText().length() - 1));
                    }
                }

        }
    }

    //endregion

}
