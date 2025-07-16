package com.subei.subei_ui.ActivityPup;

import android.content.Context;
import android.media.AudioManager;
import android.text.InputType;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;

import com.subei.bt.R;
import com.subei.bt.base.BaseActivity;
import com.subei.subei_tools.common.SubeiCommon;
import com.subei.subei_tools.common.SubeiConvert;

import java.math.BigDecimal;

/**
 * 数字键盘封装类
 */
public class PupInputNumber extends BaseActivity implements View.OnClickListener {

    //region 属性

    AlertDialog dialog_Number;
    //数字键盘VIEW
    View numberView;
    //数字编辑框
    TextView txtTitle, numEdit;
    AudioManager audioManager;
    //回调函数
    Callback _callback;


    //数字长度
    int len = 7;
    //小数位长度
    int scale = 0;
    double numberMin = 0.1;
    double numberMax = 999999;


    @Override
    protected void afterRequestPermission(int requestCode, boolean isAllGranted) {

    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {
        super.onPointerCaptureChanged(hasCapture);
    }

    //endregion

    //region 事件

    //接口
    public interface Callback {
        void Ok(String num);
    }

    /***
     * 构造函数
     *
     * @param callback 回调函数
     *
     */
    public PupInputNumber(Context context, String Number, Callback callback) {
        Init(context, Number, "", "", 0, callback);
    }

    /***
     * 构造函数
     *
     * @param callback 回调函数
     *
     */
    public PupInputNumber(Context context, String Number, int Scale, Callback callback) {
        Init(context, Number, "", "", Scale, callback);
    }

    /***
     * 构造函数
     *
     * @param callback 回调函数
     *
     */
    public PupInputNumber(Context context, String Number, String NumberMin, String NumberMax, int Scale, Callback callback) {
        Init(context, Number, NumberMin, NumberMax, Scale, callback);
    }

    private void Init(Context context, String Number, String NumberMin, String NumberMax, int Scale, Callback callback) {

        scale = Scale;
        _callback = callback;

        double number = SubeiConvert.convertStringToDouble(Number, 1);
        if (!NumberMin.equals("") && !NumberMax.equals("")) {
            numberMin = SubeiConvert.convertStringToDouble(NumberMin, 0.1);
            numberMax = SubeiConvert.convertStringToDouble(NumberMax, 999999);
            if (number < numberMin) number = numberMin;
            if (number > numberMax) number = numberMax;
            Number = number + "";
        } else {
            numberMin = 0.1;
            numberMax = 999999;
        }

        numberView = LayoutInflater.from(context).inflate(R.layout.common_activity_commonpup_input_num, null);
        numberView.findViewById(R.id.btn_number0).setOnClickListener(this);
        numberView.findViewById(R.id.btn_number1).setOnClickListener(this);
        numberView.findViewById(R.id.btn_number2).setOnClickListener(this);
        numberView.findViewById(R.id.btn_number3).setOnClickListener(this);
        numberView.findViewById(R.id.btn_number4).setOnClickListener(this);
        numberView.findViewById(R.id.btn_number5).setOnClickListener(this);
        numberView.findViewById(R.id.btn_number6).setOnClickListener(this);
        numberView.findViewById(R.id.btn_number7).setOnClickListener(this);
        numberView.findViewById(R.id.btn_number8).setOnClickListener(this);
        numberView.findViewById(R.id.btn_number9).setOnClickListener(this);
        numberView.findViewById(R.id.btn_numberdrop).setOnClickListener(this);
        numberView.findViewById(R.id.btn_ok).setOnClickListener(this);
        numberView.findViewById(R.id.point).setOnClickListener(this);

        txtTitle = numberView.findViewById(R.id.txtTitle);
        if (!NumberMin.equals("") && !NumberMax.equals("")) {
            txtTitle.setText("请输入" + numberMin + "-" + numberMax + "区间的值");
        }

        numEdit = numberView.findViewById(R.id.et_num);
        numEdit.setText(Number);
        numEdit.setInputType(InputType.TYPE_NULL);

        audioManager = (AudioManager) context.getSystemService(Context.AUDIO_SERVICE);
        dialog_Number = new AlertDialog.Builder(context).setView(numberView).create();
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
            case R.id.btn_number9:
            case R.id.btn_number8:
            case R.id.btn_number7:
            case R.id.btn_number6:
            case R.id.btn_number5:
            case R.id.btn_number4:
            case R.id.btn_number3:
            case R.id.btn_number2:
            case R.id.btn_number1:
            case R.id.btn_number0://数字按钮
                audioManager.playSoundEffect(AudioManager.FX_KEYPRESS_STANDARD, 1.0f);
                String var = ((Button) view).getText().toString();
                if (numEdit != null && numEdit.getText().length() < len) {
                    numEdit.setText(numEdit.getText().toString() + var);
                }
                break;
            case R.id.btn_numberdrop:
                audioManager.playSoundEffect(AudioManager.FX_KEYPRESS_STANDARD, 1.0f);
                if (numEdit != null && numEdit.getText().length() < len && numEdit.getText().toString().indexOf(".") == -1) {
                    if (numEdit.getText().toString().length() == 0)
                        numEdit.setText("0.");
                    else
                        numEdit.setText(numEdit.getText().toString() + ".");
                }
                break;

            case R.id.btn_ok://确认按钮

                audioManager.playSoundEffect(AudioManager.FX_KEYPRESS_RETURN, 1.0f);

                //
                double number = SubeiConvert.convertStringToDouble(numEdit.getText().toString(), numberMin);
                if (number < numberMin || number > numberMax) {
                    SubeiCommon.Toast(view.getContext(), "请输入合法的数字[" + numberMin + "-" + numberMax + "]");
                    return;
                }

                if (scale == 0) {
                    numEdit.setText((int) number + "");
                } else {
                    BigDecimal b = new BigDecimal(number);
                    number = b.setScale(scale, BigDecimal.ROUND_HALF_UP).doubleValue();
                    numEdit.setText(number + "");
                }

                _callback.Ok(numEdit.getText() + "");
                dialog_Number.hide();

                break;

            case R.id.point://退格
                audioManager.playSoundEffect(AudioManager.FX_KEYPRESS_DELETE, 1.0f);
                if (numEdit != null && numEdit.getText().length() > 0) {
                    numEdit.setText(numEdit.getText().toString().substring(0, numEdit.getText().length() - 1));
                }
                break;
        }
    }

    //endregion


}
